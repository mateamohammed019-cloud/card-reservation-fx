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

/** استدعاء مبسط للإجراءات المخزنة مع إغلاق موارد JDBC تلقائياً. */
public final class DatabaseHelper {

    private static volatile ConnectionProvider testConnectionProvider;

    private DatabaseHelper() { }

    /** ينفذ إجراء قراءة ويعيد نسخة منفصلة من النتائج ليتعامل معها Repository. */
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

    /** ينفذ إجراء إضافة أو تعديل أو حذف. */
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
     * Reads SQL Server datetime values from the detached CachedRowSet.
     * CachedRowSet exposes jTDS datetime2 values as strings, so getTimestamp()
     * cannot convert them reliably.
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
