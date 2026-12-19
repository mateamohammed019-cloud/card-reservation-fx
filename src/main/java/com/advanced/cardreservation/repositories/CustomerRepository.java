package com.advanced.cardreservation.repositories;

import com.advanced.cardreservation.db.DatabaseHelper;
import com.advanced.cardreservation.db.DatabaseException;
import com.advanced.cardreservation.models.Customer;
import com.advanced.cardreservation.models.ReservationAction;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * مستودع الزبائن عبر dbo.sp_Customers؛ لا يحتاج إلى حالة.
 */
public final class CustomerRepository {

    /**
     * ينشئ مستودع العملاء الجديد؛ لا يحتفظ بحالة لأنه يستدعي الإجراءات المخزنة مباشرة.
     */
    public CustomerRepository() {
    }
    private static final String PROCEDURE = "dbo.sp_Customers";
    /**
     * يعيد كل الزبائن من dbo.sp_Customers.
     *
     * @return قائمة الزبائن
     */
    public List<Customer> findAll() { return query(ReservationAction.GET_ALL.name()); }
    /**
     * يحفظ زبوناً عبر dbo.sp_Customers (إضافة أو تعديل).
     *
     * @param customer الزبون المراد حفظه
     */
    public void save(Customer customer) {
        DatabaseHelper.execute(PROCEDURE, customer.isNew() ? ReservationAction.ADD.name() : ReservationAction.EDIT.name(),
                customer.getId(), customer.getFullName(), clean(customer.getPersonalPhone()), clean(customer.getSystemPhone()));
    }
    /**
     * يحذف زبوناً من dbo.sp_Customers.
     *
     * @param id معرّف الزبون المراد حذفه
     */
    public void delete(int id) { DatabaseHelper.execute(PROCEDURE, ReservationAction.DELETE.name(), id); }
    private static String clean(String value) { return value == null || value.isBlank() ? null : value.trim(); }
    private static List<Customer> query(Object... parameters) {
        try (ResultSet rows = DatabaseHelper.rows(PROCEDURE, parameters)) {
            return toList(rows);
        } catch (SQLException exception) {
            throw new DatabaseException(PROCEDURE, "read customers", exception);
        }
    }
    private static List<Customer> toList(ResultSet rows) throws SQLException {
        List<Customer> result = new ArrayList<>();
        while (rows.next()) {
            Customer c = new Customer(); c.setId(rows.getInt("CustomerId")); c.setFullName(rows.getString("FullName"));
            c.setPersonalPhone(rows.getString("PersonalPhone")); c.setSystemPhone(rows.getString("SystemPhone"));
            c.setCreatedAt(DatabaseHelper.localDateTime(rows, "CreatedAt"));
            c.setReservationsCount(rows.getInt("ReservationsCount")); result.add(c);
        }
        return result;
    }
}
