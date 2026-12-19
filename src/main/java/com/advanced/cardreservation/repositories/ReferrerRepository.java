package com.advanced.cardreservation.repositories;

import com.advanced.cardreservation.db.DatabaseHelper;
import com.advanced.cardreservation.db.DatabaseException;
import com.advanced.cardreservation.models.Referrer;
import com.advanced.cardreservation.models.ReservationAction;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * مستودع المحيلين عبر dbo.sp_Referrers؛ لا يحتاج إلى حالة.
 */
public final class ReferrerRepository {

    /**
     * ينشئ مستودع المُحيلين الجديد؛ لا يحتفظ بحالة لأنه يستدعي الإجراءات المخزنة مباشرة.
     */
    public ReferrerRepository() {
    }

    private static final String PROCEDURE = "dbo.sp_Referrers";

    /**
     * يعيد كل المحيلين من dbo.sp_Referrers.
     *
     * @return قائمة المحيلين
     */
    public List<Referrer> findAll() {
        return query(ReservationAction.GET_ALL.name());
    }

    /**
     * يبحث عن المحيلين في dbo.sp_Referrers باستخدام فلاتر اختيارية.
     *
     * @param fullName الاسم الكامل (أو جزء منه) للتصفية، أو {@code null} بدون تصفية
     * @param phone رقم الهاتف للتصفية، أو {@code null} بدون تصفية
     * @param from تاريخ البداية للتصفية، أو {@code null} بدون حد أدنى
     * @param to تاريخ النهاية للتصفية، أو {@code null} بدون حد أعلى
     * @return قائمة المحيلين المطابقين
     */
    public List<Referrer> search(String fullName, String phone, LocalDate from, LocalDate to) {
        return query(
                ReservationAction.FILTER.name(),
                null,       // ReferrerId
                fullName,
                phone,
                null,       // Notes
                from,
                to);
    }

    /**
     * يحفظ محيلاً عبر dbo.sp_Referrers (إضافة أو تعديل).
     *
     * @param referrer المحيل المراد حفظه
     */
    public void save(Referrer referrer) {
        ReservationAction action = referrer.isNew() ? ReservationAction.ADD : ReservationAction.EDIT;
        DatabaseHelper.execute(PROCEDURE,
                action.name(),
                referrer.getId(),
                referrer.getFullName(),
                referrer.getPhone(),
                referrer.getNotes());
    }

    /**
     * يحذف محيلاً من dbo.sp_Referrers.
     *
     * @param id معرّف المحيل المراد حذفه
     */
    public void delete(int id) {
        DatabaseHelper.execute(PROCEDURE, ReservationAction.DELETE.name(), id);
    }

    private static List<Referrer> query(Object... parameters) {
        try (ResultSet rows = DatabaseHelper.rows(PROCEDURE, parameters)) {
            return toList(rows);
        } catch (SQLException exception) {
            throw new DatabaseException(PROCEDURE, "read referrers", exception);
        }
    }

    private static List<Referrer> toList(ResultSet rows) throws SQLException {
        List<Referrer> result = new ArrayList<>();
        while (rows.next()) {
            Referrer referrer = new Referrer();
            referrer.setId(rows.getInt("ReferrerId"));
            referrer.setFullName(rows.getString("FullName"));
            referrer.setPhone(rows.getString("Phone"));
            referrer.setNotes(rows.getString("Notes"));
            referrer.setCreatedAt(DatabaseHelper.localDateTime(rows, "CreatedAt"));
            referrer.setReservationsCount(rows.getInt("ReservationsCount"));
            result.add(referrer);
        }
        return result;
    }
}
