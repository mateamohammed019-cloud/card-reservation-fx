package com.advanced.cardreservation.repositories;

import com.advanced.cardreservation.db.DatabaseHelper;
import com.advanced.cardreservation.db.DatabaseException;
import com.advanced.cardreservation.models.ReservationAction;
import com.advanced.cardreservation.models.TransactionStatus;

import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * مستودع حالات المعاملة عبر dbo.sp_TransactionStatuses؛ لا يحتاج إلى حالة.
 */
public final class TransactionStatusRepository {

    /**
     * ينشئ مستودع حالات المعاملات الجديد؛ لا يحتفظ بحالة لأنه يستدعي الإجراءات المخزنة مباشرة.
     */
    public TransactionStatusRepository() {
    }

    private static final String PROCEDURE = "dbo.sp_TransactionStatuses";

    /**
     * يعيد كل حالات المعاملة من dbo.sp_TransactionStatuses.
     *
     * @return قائمة حالات المعاملة
     */
    public List<TransactionStatus> findAll() {
        return query(ReservationAction.GET_ALL.name());
    }

    /**
     * يبحث عن حالات المعاملة في dbo.sp_TransactionStatuses بالاسم.
     *
     * @param name اسم الحالة (أو جزء منه) للتصفية، أو {@code null} بدون تصفية
     * @return قائمة حالات المعاملة المطابقة
     */
    public List<TransactionStatus> search(String name) {
        return query(ReservationAction.FILTER.name(), null, name);
    }

    /**
     * يحفظ حالة معاملة عبر dbo.sp_TransactionStatuses (إضافة أو تعديل).
     *
     * @param status حالة المعاملة المراد حفظها
     */
    public void save(TransactionStatus status) {
        ReservationAction action = status.isNew() ? ReservationAction.ADD : ReservationAction.EDIT;
        DatabaseHelper.execute(PROCEDURE, action.name(), status.getId(), status.getName());
    }

    /**
     * يحذف حالة معاملة من dbo.sp_TransactionStatuses.
     *
     * @param id معرّف حالة المعاملة المراد حذفها
     */
    public void delete(int id) {
        DatabaseHelper.execute(PROCEDURE, ReservationAction.DELETE.name(), id);
    }

    private static List<TransactionStatus> query(Object... parameters) {
        try (ResultSet rows = DatabaseHelper.rows(PROCEDURE, parameters)) {
            return toList(rows);
        } catch (SQLException exception) {
            throw new DatabaseException(PROCEDURE, "read transaction statuses", exception);
        }
    }

    private static List<TransactionStatus> toList(ResultSet rows) throws SQLException {
        List<TransactionStatus> result = new ArrayList<>();
        while (rows.next()) {
            TransactionStatus status = new TransactionStatus();
            status.setId(rows.getInt("StatusId"));
            status.setName(rows.getString("Name"));
            status.setReservationsCount(rows.getInt("ReservationsCount"));
            result.add(status);
        }
        return result;
    }
}
