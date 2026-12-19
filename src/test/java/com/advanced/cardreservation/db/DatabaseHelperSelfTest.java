package com.advanced.cardreservation.db;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * اختبار ذاتي بسيط لـ {@link DatabaseHelper} باستخدام JDBC مزيف.
 * <p>
 * يتحقق هذا الاختبار من ربط المعاملات الموضعية، وبناء نص استدعاء الإجراء
 * المخزن، وإغلاق الموارد دون الاتصال بـ SQL Server ودون تعديل بيانات المشروع.
 * </p>
 */
public final class DatabaseHelperSelfTest {

    /**
     * ينفذ سيناريوهات التحقق الذاتي ويطبع النتيجة عند النجاح.
     *
     * @param args وسائط سطر الأوامر (غير مستخدمة)
     */
    public static void main(String[] args) {
        FakeJdbc oneParam = new FakeJdbc(null, null, 1, null);
        DatabaseHelper.setConnectionProviderForTests(oneParam::connection);
        DatabaseHelper.execute("test.AddStudent", new SqlParameter("Maha"));
        check("Maha".equals(oneParam.boundValues.get(1)), "one-parameter binding");
        check(oneParam.connectionClosed && oneParam.statementClosed, "update resources closed");

        FakeJdbc multiple = new FakeJdbc(null, null, 2, null);
        DatabaseHelper.setConnectionProviderForTests(multiple::connection);
        DatabaseHelper.execute("test.AddStudent",
                new SqlParameter("Ali"),
                22);
        check("Ali".equals(multiple.boundValues.get(1))
                && Integer.valueOf(22).equals(multiple.boundValues.get(2)), "multiple parameter binding");

        FakeJdbc unregistered = new FakeJdbc(null, null, 0, null);
        DatabaseHelper.setConnectionProviderForTests(unregistered::connection);
        DatabaseHelper.execute("test.UnregisteredProcedure");
        check("{call test.UnregisteredProcedure}".equals(unregistered.callSql),
                "procedure works without registration");

        DatabaseHelper.setConnectionProviderForTests(null);
        System.out.println("DatabaseHelperSelfTest: all checks passed (mock JDBC; no database writes).");
    }

    private static void check(boolean condition, String name) {
        if (!condition) throw new AssertionError("Failed: " + name);
    }

    private static final class FakeJdbc {
        private final String[] columns;
        private final Object[][] rows;
        private final int updateCount;
        private final Object outputValue;
        private final java.util.Map<Integer, Object> boundValues = new java.util.HashMap<>();
        private final List<Integer> registeredOutputs = new ArrayList<>();
        private String callSql;
        private boolean connectionClosed;
        private boolean statementClosed;
        private boolean resultClosed;
        private int rowIndex = -1;
        private int updateCountReads;

        FakeJdbc(String[] columns, Object[][] rows, int updateCount, Object outputValue) {
            this.columns = columns; this.rows = rows; this.updateCount = updateCount; this.outputValue = outputValue;
        }

        Connection connection() {
            return proxy(Connection.class, (proxy, method, args) -> {
                switch (method.getName()) {
                    case "prepareCall":
                        callSql = (String) args[0];
                        return statement();
                    case "close": connectionClosed = true; return null;
                    case "isClosed": return connectionClosed;
                    default: return defaultValue(method.getReturnType());
                }
            });
        }

        private CallableStatement statement() {
            return proxy(CallableStatement.class, (proxy, method, args) -> {
                switch (method.getName()) {
                    case "setObject": boundValues.put((Integer) args[0], args[1]); return null;
                    case "setString": case "setInt": case "setShort": case "setByte":
                    case "setLong": case "setDouble": case "setFloat": case "setBoolean":
                    case "setBigDecimal": case "setDate": case "setTimestamp": case "setBytes":
                        boundValues.put((Integer) args[0], args[1]); return null;
                    case "setNull": boundValues.put((Integer) args[0], null); return null;
                    case "registerOutParameter": registeredOutputs.add((Integer) args[0]); return null;
                    case "execute": return rows != null;
                    case "getResultSet": return rows == null ? null : resultSet();
                    case "getMoreResults": return false;
                    case "getUpdateCount": return updateCountReads++ == 0 ? updateCount : -1;
                    case "getObject": return outputValue;
                    case "close": statementClosed = true; return null;
                    case "isClosed": return statementClosed;
                    default: return defaultValue(method.getReturnType());
                }
            });
        }

        private ResultSet resultSet() {
            ResultSetMetaData metadata = proxy(ResultSetMetaData.class, (proxy, method, args) -> {
                if (method.getName().equals("getColumnCount")) return columns.length;
                if (method.getName().equals("getColumnLabel")) return columns[(Integer) args[0] - 1];
                return defaultValue(method.getReturnType());
            });
            return proxy(ResultSet.class, (proxy, method, args) -> {
                switch (method.getName()) {
                    case "getMetaData": return metadata;
                    case "next": rowIndex++; return rows != null && rowIndex < rows.length;
                    case "getObject": return rows[rowIndex][(Integer) args[0] - 1];
                    case "close": resultClosed = true; return null;
                    case "isClosed": return resultClosed;
                    default: return defaultValue(method.getReturnType());
                }
            });
        }

        @SuppressWarnings("unchecked")
        private static <T> T proxy(Class<T> type, InvocationHandler handler) {
            return (T) Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[]{type}, handler);
        }

        private static Object defaultValue(Class<?> type) {
            if (!type.isPrimitive() || type == void.class) return null;
            if (type == boolean.class) return false;
            if (type == byte.class) return (byte) 0;
            if (type == short.class) return (short) 0;
            if (type == int.class) return 0;
            if (type == long.class) return 0L;
            if (type == float.class) return 0f;
            if (type == double.class) return 0d;
            if (type == char.class) return '\0';
            return null;
        }
    }
}
