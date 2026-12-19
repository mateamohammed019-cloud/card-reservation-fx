package com.advanced.cardreservation.repositories;

import com.advanced.cardreservation.db.DatabaseHelper;
import com.advanced.cardreservation.db.DatabaseException;
import com.advanced.cardreservation.models.QuotaType;
import com.advanced.cardreservation.models.ReservationAction;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * مستودع أنواع الكوتا عبر dbo.sp_QuotaTypes؛ لا يحتاج إلى حالة.
 */
public final class QuotaTypeRepository {

    /**
     * ينشئ مستودع أنواع الحصص الجديد؛ لا يحتفظ بحالة لأنه يستدعي الإجراءات المخزنة مباشرة.
     */
    public QuotaTypeRepository() {
    }
    private static final String PROCEDURE = "dbo.sp_QuotaTypes";
    /**
     * يعيد كل أنواع الكوتا من dbo.sp_QuotaTypes.
     *
     * @return قائمة أنواع الكوتا
     */
    public List<QuotaType> findAll() { return query(ReservationAction.GET_ALL.name()); }
    /**
     * يحفظ نوع كوتا عبر dbo.sp_QuotaTypes (إضافة أو تعديل).
     *
     * @param item نوع الكوتا المراد حفظه
     */
    public void save(QuotaType item) {
        DatabaseHelper.execute(PROCEDURE, item.isNew() ? ReservationAction.ADD.name() : ReservationAction.EDIT.name(),
                item.getId(), item.getYear(), item.getNumber(), item.getBeneficiaryCategory());
    }
    /**
     * يحذف نوع كوتا من dbo.sp_QuotaTypes.
     *
     * @param id معرّف نوع الكوتا المراد حذفه
     */
    public void delete(int id) { DatabaseHelper.execute(PROCEDURE, ReservationAction.DELETE.name(), id); }
    private static List<QuotaType> query(Object... parameters) {
        try (ResultSet rows = DatabaseHelper.rows(PROCEDURE, parameters)) {
            return map(rows);
        } catch (SQLException exception) {
            throw new DatabaseException(PROCEDURE, "read quota types", exception);
        }
    }
    private static List<QuotaType> map(ResultSet rows) throws SQLException {
        List<QuotaType> result = new ArrayList<>();
        while (rows.next()) {
            QuotaType q = new QuotaType(); q.setId(rows.getInt("QuotaTypeId")); q.setYear(rows.getInt("QuotaYear"));
            q.setNumber(rows.getInt("QuotaNumber")); q.setBeneficiaryCategory(rows.getString("BeneficiaryCategory"));
            q.setDisplayName(rows.getString("DisplayName")); q.setReservationsCount(rows.getInt("ReservationsCount")); result.add(q);
        }
        return result;
    }
}
