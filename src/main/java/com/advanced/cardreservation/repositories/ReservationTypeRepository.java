package com.advanced.cardreservation.repositories;

import com.advanced.cardreservation.db.DatabaseHelper;
import com.advanced.cardreservation.db.DatabaseException;
import com.advanced.cardreservation.models.ReservationAction;
import com.advanced.cardreservation.models.ReservationType;

import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * مستودع أنواع الحجز عبر dbo.sp_ReservationTypes؛ لا يحتاج إلى حالة.
 */
public final class ReservationTypeRepository {

    /**
     * ينشئ مستودع أنواع الحجوزات الجديد؛ لا يحتفظ بحالة لأنه يستدعي الإجراءات المخزنة مباشرة.
     */
    public ReservationTypeRepository() {
    }

    private static final String PROCEDURE = "dbo.sp_ReservationTypes";

    /**
     * يعيد كل أنواع الحجز من dbo.sp_ReservationTypes.
     *
     * @return قائمة أنواع الحجز
     */
    public List<ReservationType> findAll() {
        return query(ReservationAction.GET_ALL.name());
    }

    /**
     * يبحث عن أنواع الحجز في dbo.sp_ReservationTypes بالاسم.
     *
     * @param name اسم النوع (أو جزء منه) للتصفية، أو {@code null} بدون تصفية
     * @return قائمة أنواع الحجز المطابقة
     */
    public List<ReservationType> search(String name) {
        return query(ReservationAction.FILTER.name(), null, name);
    }

    /**
     * يحفظ نوع حجز عبر dbo.sp_ReservationTypes (إضافة أو تعديل).
     *
     * @param type نوع الحجز المراد حفظه
     */
    public void save(ReservationType type) {
        ReservationAction action = type.isNew() ? ReservationAction.ADD : ReservationAction.EDIT;
        DatabaseHelper.execute(PROCEDURE, action.name(), type.getId(), type.getName());
    }

    /**
     * يحذف نوع حجز من dbo.sp_ReservationTypes.
     *
     * @param id معرّف نوع الحجز المراد حذفه
     */
    public void delete(int id) {
        DatabaseHelper.execute(PROCEDURE, ReservationAction.DELETE.name(), id);
    }

    private static List<ReservationType> query(Object... parameters) {
        try (ResultSet rows = DatabaseHelper.rows(PROCEDURE, parameters)) {
            return toList(rows);
        } catch (SQLException exception) {
            throw new DatabaseException(PROCEDURE, "read reservation types", exception);
        }
    }

    private static List<ReservationType> toList(ResultSet rows) throws SQLException {
        List<ReservationType> result = new ArrayList<>();
        while (rows.next()) {
            ReservationType type = new ReservationType();
            type.setId(rows.getInt("TypeId"));
            type.setName(rows.getString("Name"));
            type.setReservationsCount(rows.getInt("ReservationsCount"));
            result.add(type);
        }
        return result;
    }
}
