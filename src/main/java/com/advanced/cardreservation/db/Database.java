package com.advanced.cardreservation.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * يحتوي عنوان الاتصال الثابت ويفتح الاتصالات؛ ينفذ DatabaseHelper الإجراءات المخزنة.
 */
public final class Database {

    private static final String CONNECTION_URL =
            "jdbc:jtds:sqlserver://localhost:1433/CardReservationsDB;useNTLMv2=true";
    private static final Database INSTANCE = new Database();

    private Database() { }

    public static Database get() {
        return INSTANCE;
    }

    Connection openConnection() throws SQLException {
        return DriverManager.getConnection(CONNECTION_URL);
    }
}
