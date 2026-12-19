package com.advanced.cardreservation.repositories;

import com.advanced.cardreservation.db.DatabaseHelper;
import com.advanced.cardreservation.db.DatabaseException;
import com.advanced.cardreservation.models.Bank;
import com.advanced.cardreservation.models.ReservationAction;

import java.time.LocalDate;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * مستودع المصارف عبر dbo.sp_Banks؛ لا يحتاج إلى حالة.
 */
public final class BankRepository {

    /**
     * ينشئ مستودع البنوك الجديد؛ لا يحتفظ بحالة لأنه يستدعي الإجراءات المخزنة مباشرة.
     */
    public BankRepository() {
    }

    private static final String PROCEDURE = "dbo.sp_Banks";

    /**
     * يعيد كل المصارف من dbo.sp_Banks.
     *
     * @return قائمة المصارف
     */
    public List<Bank> findAll() {
        return query(ReservationAction.GET_ALL.name());
    }

    /**
     * يبحث عن المصارف في dbo.sp_Banks باستخدام فلاتر اختيارية.
     *
     * @param bankName اسم المصرف (أو جزء منه) للتصفية، أو {@code null} بدون تصفية
     * @param from تاريخ البداية للتصفية، أو {@code null} بدون حد أدنى
     * @param to تاريخ النهاية للتصفية، أو {@code null} بدون حد أعلى
     * @return قائمة المصارف المطابقة
     */
    public List<Bank> search(String bankName, LocalDate from, LocalDate to) {
        return query(
                ReservationAction.FILTER.name(),
                null,       // BankId
                bankName,
                null,       // Notes
                from,
                to);
    }

    /**
     * يحفظ مصرفاً عبر dbo.sp_Banks (إضافة إذا كان جديداً أو تعديل إذا كان موجوداً).
     *
     * @param bank المصرف المراد حفظه
     */
    public void save(Bank bank) {
        ReservationAction action = bank.isNew() ? ReservationAction.ADD : ReservationAction.EDIT;
        DatabaseHelper.execute(PROCEDURE,
                action.name(),
                bank.getId(),
                bank.getBankName(),
                bank.getNotes());
    }

    /**
     * يحذف مصرفاً من dbo.sp_Banks.
     *
     * @param id معرّف المصرف المراد حذفه
     */
    public void delete(int id) {
        DatabaseHelper.execute(PROCEDURE, ReservationAction.DELETE.name(), id);
    }

    private static List<Bank> query(Object... parameters) {
        try (ResultSet rows = DatabaseHelper.rows(PROCEDURE, parameters)) {
            return toList(rows);
        } catch (SQLException exception) {
            throw new DatabaseException(PROCEDURE, "read banks", exception);
        }
    }

    private static List<Bank> toList(ResultSet rows) throws SQLException {
        List<Bank> result = new ArrayList<>();
        while (rows.next()) {
            Bank bank = new Bank();
            bank.setId(rows.getInt("BankId"));
            bank.setBankName(rows.getString("BankName"));
            bank.setNotes(rows.getString("Notes"));
            bank.setCreatedAt(DatabaseHelper.localDateTime(rows, "CreatedAt"));
            bank.setReservationsCount(rows.getInt("ReservationsCount"));
            result.add(bank);
        }
        return result;
    }

}
