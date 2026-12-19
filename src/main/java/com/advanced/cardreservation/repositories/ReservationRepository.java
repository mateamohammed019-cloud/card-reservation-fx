package com.advanced.cardreservation.repositories;

import com.advanced.cardreservation.db.DatabaseHelper;
import com.advanced.cardreservation.db.DatabaseException;
import com.advanced.cardreservation.models.Reservation;
import com.advanced.cardreservation.models.ReservationAction;
import com.advanced.cardreservation.models.ReservationFilter;

import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

/**
 * مستودع الحجوزات: كل العمليات تمر عبر dbo.sp_Reservations مع @Action؛ لا يحتاج إلى حالة.
 */
public final class ReservationRepository {

    /**
     * ينشئ مستودع الحجوزات الجديد؛ لا يحتفظ بحالة لأنه يستدعي الإجراءات المخزنة مباشرة.
     */
    public ReservationRepository() {
    }

    private static final String PROCEDURE = "dbo.sp_Reservations";

    /**
     * يعيد كل الحجوزات من dbo.sp_Reservations.
     *
     * @return قائمة الحجوزات
     */
    public List<Reservation> findAll() {
        return query(ReservationAction.GET_ALL.name());
    }

    /**
     * يبحث عن الحجوزات في dbo.sp_Reservations باستخدام فلاتر اختيارية.
     *
     * @param filter كائن الفلاتر (رقم البطاقة، اسم الحامل، النوع، المصرف، الحالة، نطاق التاريخ)
     * @return قائمة الحجوزات المطابقة
     */
    public List<Reservation> search(ReservationFilter filter) {
        return query(
                ReservationAction.FILTER.name(),
                null,       // ReservationId
                clean(filter.getCardNumber()),
                clean(filter.getHolderName()),
                null,       // CustomerBankAccountId
                null,       // QuotaTypeId
                filter.getTypeId(),
                null,       // ReferrerId (غير موجود في الفلتر)
                filter.getBankId(),
                filter.getStatusId(),
                null, null, null, null, // القيم المالية للحجز
                null,       // IssueDate
                null,       // ExpiryDate
                null,       // Notes
                filter.getDateFrom(),
                filter.getDateTo());
    }

    /**
     * يحفظ حجزاً عبر dbo.sp_Reservations (إضافة أو تعديل).
     *
     * @param reservation الحجز المراد حفظه
     */
    public void save(Reservation reservation) {
        ReservationAction action = reservation.isNew() ? ReservationAction.ADD : ReservationAction.EDIT;
        DatabaseHelper.execute(PROCEDURE,
                action.name(),
                reservation.getId(),
                clean(reservation.getCardNumber()),
                clean(reservation.getHolderName()),
                reservation.getCustomerBankAccountId(),
                reservation.getQuotaTypeId(),
                reservation.getTypeId(),
                reservation.getReferrerId(),
                null, // BankId filter parameter; bank is derived from the account
                reservation.getStatusId(),
                reservation.getBuyPrice(),
                reservation.getSellPrice(),
                reservation.getShippingCost(),
                reservation.getReservedUsd(),
                reservation.getIssueDate(),
                reservation.getExpiryDate(),
                clean(reservation.getNotes()));
    }

    /**
     * يحذف حجزاً من dbo.sp_Reservations.
     *
     * @param reservationId معرّف الحجز المراد حذفه
     */
    public void delete(int reservationId) {
        DatabaseHelper.execute(PROCEDURE, ReservationAction.DELETE.name(), reservationId);
    }

    private static String clean(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }

    private static List<Reservation> query(Object... parameters) {
        try (ResultSet rows = DatabaseHelper.rows(PROCEDURE, parameters)) {
            return toReservations(rows);
        } catch (SQLException exception) {
            throw new DatabaseException(PROCEDURE, "read reservations", exception);
        }
    }

    private static List<Reservation> toReservations(ResultSet rows) throws SQLException {
        List<Reservation> result = new ArrayList<>();
        while (rows.next()) {
            Reservation item = new Reservation();
            item.setId(rows.getInt("ReservationId"));
            item.setCardNumber(text(rows, "CardNumber"));
            item.setHolderName(text(rows, "HolderName"));
            item.setCustomerName(text(rows, "CustomerName"));
            item.setCustomerPersonalPhone(text(rows, "CustomerPersonalPhone"));
            item.setCustomerSystemPhone(text(rows, "CustomerSystemPhone"));
            item.setCustomerBankAccountId(nullableInteger(rows, "CustomerBankAccountId"));
            item.setAccountNumber(text(rows, "AccountNumber"));
            item.setQuotaTypeId(nullableInteger(rows, "QuotaTypeId"));
            item.setQuotaTypeName(text(rows, "QuotaTypeName"));
            item.setTypeId(nullableInteger(rows, "TypeId"));
            item.setTypeName(text(rows, "TypeName"));
            item.setReferrerId(nullableInteger(rows, "ReferrerId"));
            item.setReferrerName(text(rows, "ReferrerName"));
            item.setReferrerPhone(text(rows, "ReferrerPhone"));
            item.setBankName(text(rows, "BankName"));
            item.setStatusId(nullableInteger(rows, "StatusId"));
            item.setStatusName(text(rows, "StatusName"));
            item.setBuyPrice(decimal(rows, "BuyPrice"));
            item.setSellPrice(decimal(rows, "SellPrice"));
            item.setShippingCost(decimal(rows, "ShippingCost"));
            item.setReservedUsd(decimal(rows, "ReservedUsd"));
            Date issueDate = rows.getDate("IssueDate");
            Date expiryDate = rows.getDate("ExpiryDate");
            item.setIssueDate(issueDate == null ? null : issueDate.toLocalDate());
            item.setExpiryDate(expiryDate == null ? null : expiryDate.toLocalDate());
            item.setNotes(text(rows, "Notes"));
            item.setCreatedAt(DatabaseHelper.localDateTime(rows, "CreatedAt"));
            result.add(item);
        }
        return result;
    }

    private static String text(ResultSet row, String column) throws SQLException {
        String value = row.getString(column);
        return value == null ? "" : value.trim();
    }

    private static Integer nullableInteger(ResultSet row, String column) throws SQLException {
        Object value = row.getObject(column);
        return value instanceof Number ? ((Number) value).intValue() : null;
    }

    private static BigDecimal decimal(ResultSet row, String column) throws SQLException {
        Object value = row.getObject(column);
        if (value instanceof BigDecimal) return (BigDecimal) value;
        if (value instanceof Number) return BigDecimal.valueOf(((Number) value).doubleValue());
        String text = value == null ? "" : value.toString().trim();
        return text.isBlank() ? BigDecimal.ZERO : new BigDecimal(text);
    }
}
