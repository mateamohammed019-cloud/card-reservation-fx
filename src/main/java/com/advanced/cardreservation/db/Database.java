package com.advanced.cardreservation.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * يوفر نقطة الوصول لاتصال JDBC بقاعدة بيانات SQL Server.
 * <p>
 * يحتفظ هذا الصنف بعنوان الاتصال الثابت ويفتح الاتصالات عند الطلب،
 * بينما يتولى {@link DatabaseHelper} تنفيذ الإجراءات المخزنة وتمرير المعاملات.
 * يستخدم هذا الصنف نمط Singleton عبر {@link #get()} لتوحيد موفر الاتصال.
 * </p>
 */
public final class Database {

    private static final String CONNECTION_URL =
            "jdbc:jtds:sqlserver://localhost:1433/CardReservationsDB;useNTLMv2=true";
    private static final Database INSTANCE = new Database();

    private Database() { }

    /**
     * يعيد النسخة الوحيدة من موفر الاتصال.
     *
     * @return كائن {@code Database} المشترك المستخدم لفتح الاتصالات
     */
    public static Database get() {
        return INSTANCE;
    }

    /**
     * يفتح اتصال JDBC جديد باستخدام عنوان الاتصال الثابت.
     *
     * @return اتصال {@link Connection} مفتوح جاهز لتنفيذ أوامر قاعدة البيانات
     * @throws SQLException إذا فشل فتح الاتصال بقاعدة البيانات
     */
    Connection openConnection() throws SQLException {
        return DriverManager.getConnection(CONNECTION_URL);
    }
}
