package com.advanced.cardreservation.repositories;

import com.advanced.cardreservation.db.DatabaseHelper;
import com.advanced.cardreservation.db.DatabaseException;
import com.advanced.cardreservation.models.CustomerBankAccount;
import com.advanced.cardreservation.models.ReservationAction;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * مستودع حسابات مصرف الزبائن عبر dbo.sp_CustomerBankAccounts؛ لا يحتاج إلى حالة.
 */
public final class CustomerBankAccountRepository {

    /**
     * ينشئ مستودع حسابات العملاء البنكية الجديد؛ لا يحتفظ بحالة لأنه يستدعي الإجراءات المخزنة مباشرة.
     */
    public CustomerBankAccountRepository() {
    }
    private static final String PROCEDURE = "dbo.sp_CustomerBankAccounts";
    /**
     * يعيد كل حسابات مصرف الزبائن من dbo.sp_CustomerBankAccounts.
     *
     * @return قائمة حسابات مصرف الزبائن
     */
    public List<CustomerBankAccount> findAll() { return query(ReservationAction.GET_ALL.name()); }
    /**
     * يحفظ حساب مصرف زبون عبر dbo.sp_CustomerBankAccounts (إضافة أو تعديل).
     *
     * @param account حساب مصرف الزبون المراد حفظه
     */
    public void save(CustomerBankAccount account) {
        DatabaseHelper.execute(PROCEDURE, account.isNew() ? ReservationAction.ADD.name() : ReservationAction.EDIT.name(),
                account.getId(), account.getCustomerId(), account.getBankId(), clean(account.getAccountNumber()));
    }
    /**
     * يحذف حساب مصرف زبون من dbo.sp_CustomerBankAccounts.
     *
     * @param id معرّف حساب مصرف الزبون المراد حذفه
     */
    public void delete(int id) { DatabaseHelper.execute(PROCEDURE, ReservationAction.DELETE.name(), id); }
    private static String clean(String value) { return value == null || value.isBlank() ? null : value.trim(); }
    private static List<CustomerBankAccount> query(Object... parameters) {
        try (ResultSet rows = DatabaseHelper.rows(PROCEDURE, parameters)) {
            return map(rows);
        } catch (SQLException exception) {
            throw new DatabaseException(PROCEDURE, "read customer bank accounts", exception);
        }
    }
    private static List<CustomerBankAccount> map(ResultSet rows) throws SQLException {
        List<CustomerBankAccount> result = new ArrayList<>();
        while (rows.next()) {
            CustomerBankAccount a = new CustomerBankAccount(); a.setId(rows.getInt("CustomerBankAccountId"));
            a.setCustomerId(rows.getInt("CustomerId")); a.setCustomerName(rows.getString("CustomerName"));
            a.setBankId(rows.getInt("BankId")); a.setBankName(rows.getString("BankName"));
            a.setAccountNumber(rows.getString("AccountNumber"));
            a.setCreatedAt(DatabaseHelper.localDateTime(rows, "CreatedAt"));
            a.setReservationsCount(rows.getInt("ReservationsCount")); result.add(a);
        }
        return result;
    }
}
