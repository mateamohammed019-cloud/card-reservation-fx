package com.advanced.cardreservation.db;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalDateTime;
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetProvider;

/**
 * مساعد مبسط لاستدعاء الإجراءات المخزنة في قاعدة البيانات.
 * <p>
 * يبني أوامر استدعاء الإجراءات المخزنة باستخدام معاملات موضعية،
 * ويفتح الاتصال عبر {@link Database} (أو موفر اختبار بديل)، ثم ينفذ
 * القراءة أو التعديل مع إغلاق موارد JDBC تلقائياً. نتائج القراءة تُنسخ
 * إلى {@link CachedRowSet} منفصل حتى يبقى استخدامها ممكناً بعد إغلاق الاتصال.
 * </p>
 */
public final class DatabaseHelper {

    private static volatile ConnectionProvider testConnectionProvider;

    private DatabaseHelper() { }

    /**
     * ينفذ إجراءً مخزناً للقراءة ويعيد النتائج في نسخة منفصلة.
     * <p>
     * تُربط القيم الممررة كمعاملات موضعية حسب ترتيبها، ثم تُنسخ نتيجة
     * {@link ResultSet} الأصلية إلى {@link CachedRowSet} منفصل ليتمكن
     * المستودع من قراءتها بعد إغلاق الاتصال والعبارة.
     * </p>
     *
     * @param procedure اسم الإجراء المخزن المراد استدعاؤه
     * @param values قيم المعاملات الموضعية بالترتيب؛ يمكن تمرير {@link SqlParameter}
     *               أو قيم عادية سيتم تغليفها تلقائياً
     * @return {@link ResultSet} منفصل (من نوع {@link CachedRowSet}) يحتوي على صفوف النتيجة
     */
    public static ResultSet rows(String procedure, Object... values) {
        CachedRowSet cached = null;
        SqlParameter[] parameters = toParameters(values);
        try (Connection connection = openConnection();
             CallableStatement statement = connection.prepareCall(createCall(procedure, parameters.length))) {
            setParameters(statement, parameters);
            try (ResultSet resultSet = statement.executeQuery()) {
                cached = RowSetProvider.newFactory().createCachedRowSet();
                cached.populate(resultSet);
            }
            return cached;
        } catch (SQLException exception) {
            closeQuietly(cached);
            throw new DatabaseException(procedure, "rows", exception);
        }
    }

    /**
     * ينفذ إجراءً مخزناً لعمليات الإضافة أو التعديل أو الحذف.
     * <p>
     * تُربط القيم الممررة كمعاملات موضعية حسب ترتيبها ثم يُنفذ الاستدعاء
     * عبر {@link CallableStatement} مع إغلاق الاتصال والعبارة تلقائياً.
     * </p>
     *
     * @param procedure اسم الإجراء المخزن المراد استدعاؤه
     * @param values قيم المعاملات الموضعية بالترتيب؛ يمكن تمرير {@link SqlParameter}
     *               أو قيم عادية سيتم تغليفها تلقائياً
     */
    public static void execute(String procedure, Object... values) {
        SqlParameter[] parameters = toParameters(values);
        try (Connection connection = openConnection();
             CallableStatement statement = connection.prepareCall(createCall(procedure, parameters.length))) {
            setParameters(statement, parameters);
            statement.execute();
        } catch (SQLException exception) {
            throw new DatabaseException(procedure, "execute", exception);
        }
    }

    /**
     * يقرأ قيمة تاريخ/وقت SQL Server من {@link ResultSet} منفصل.
     * <p>
     * Reads SQL Server datetime values from the detached CachedRowSet.
     * CachedRowSet exposes jTDS datetime2 values as strings, so getTimestamp()
     * cannot convert them reliably.
     * يُستخدم هذا الأسلوب لأن {@link CachedRowSet} قد يعرض قيم {@code datetime2}
     * القادمة من jTDS كنصوص، مما يجعل {@code getTimestamp()} غير موثوق في هذه الحالة.
     * تتم قراءة القيمة كنص ثم تحويلها إلى {@link LocalDateTime}.
     * </p>
     *
     * @param rows مجموعة النتائج المنفصلة التي تحتوي على العمود المطلوب
     * @param column اسم العمود الذي يحتوي على قيمة التاريخ/الوقت
     * @return قيمة {@link LocalDateTime} المحولة، أو {@code null} إذا كانت القيمة فارغة
     * @throws SQLException إذا فشل قراءة العمود من مجموعة النتائج
     */
    public static LocalDateTime localDateTime(ResultSet rows, String column) throws SQLException {
        String value = rows.getString(column);
        if (value == null || value.isBlank()) return null;
        return Timestamp.valueOf(value.trim()).toLocalDateTime();
    }

    private static Connection openConnection() throws SQLException {
        ConnectionProvider provider = testConnectionProvider;
        return provider == null ? Database.get().openConnection() : provider.open();
    }

    private static SqlParameter[] toParameters(Object[] values) {
        if (values == null) return new SqlParameter[0];
        SqlParameter[] parameters = new SqlParameter[values.length];
        for (int i = 0; i < values.length; i++) {
            parameters[i] = values[i] instanceof SqlParameter
                    ? (SqlParameter) values[i]
                    : new SqlParameter(values[i]);
        }
        return parameters;
    }

    private static String createCall(String procedure, int count) {
        if (count == 0) return "{call " + procedure + "}";
        StringBuilder sql = new StringBuilder("{call ").append(procedure).append('(');
        for (int i = 0; i < count; i++) {
            if (i > 0) sql.append(',');
            sql.append('?');
        }
        return sql.append(")}").toString();
    }

    private static void setParameters(CallableStatement statement, SqlParameter[] parameters)
            throws SQLException {
        for (int i = 0; i < parameters.length; i++) {
            Object value = toJdbcValue(parameters[i].getValue());
            int index = i + 1;
            if (value == null) statement.setNull(index, Types.VARCHAR);
            else if (value instanceof String || value instanceof Character) statement.setString(index, value.toString());
            else if (value instanceof Integer) statement.setInt(index, (Integer) value);
            else if (value instanceof Short) statement.setShort(index, (Short) value);
            else if (value instanceof Byte) statement.setByte(index, (Byte) value);
            else if (value instanceof Long) statement.setLong(index, (Long) value);
            else if (value instanceof Double) statement.setDouble(index, (Double) value);
            else if (value instanceof Float) statement.setFloat(index, (Float) value);
            else if (value instanceof Boolean) statement.setBoolean(index, (Boolean) value);
            else if (value instanceof BigDecimal) statement.setBigDecimal(index, (BigDecimal) value);
            else if (value instanceof Date) statement.setDate(index, (Date) value);
            else if (value instanceof Timestamp) statement.setTimestamp(index, (Timestamp) value);
            else if (value instanceof byte[]) statement.setBytes(index, (byte[]) value);
            else statement.setObject(index, value);
        }
    }

    private static Object toJdbcValue(Object value) {
        if (value instanceof LocalDate) return Date.valueOf((LocalDate) value);
        if (value instanceof LocalDateTime) return Timestamp.valueOf((LocalDateTime) value);
        if (value instanceof java.util.Date && !(value instanceof Date) && !(value instanceof Timestamp)) {
            return new Timestamp(((java.util.Date) value).getTime());
        }
        return value;
    }

    private static void closeQuietly(CachedRowSet rowSet) {
        if (rowSet == null) return;
        try { rowSet.close(); } catch (SQLException ignored) { }
    }

    @FunctionalInterface
    interface ConnectionProvider { Connection open() throws SQLException; }

    static void setConnectionProviderForTests(ConnectionProvider provider) {
        testConnectionProvider = provider;
    }
}
