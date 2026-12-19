package com.advanced.cardreservation.models;

import java.time.LocalDate;

/**
 * فلاتر شاشة الحجوزات: رقم البطاقة، الاسم، النوع، الحالة، المصرف ونطاق التاريخ.
 */
public class ReservationFilter {

    private String cardNumber;
    private String holderName;
    private Integer typeId;
    private Integer statusId;
    private Integer bankId;
    private LocalDate dateFrom;
    private LocalDate dateTo;

    /**
     * ينشئ كائناً جديداً بقيم فارغة.
     */
    public ReservationFilter() {
    }

    /**
     * يعيد رقم البطاقة المستخدم في التصفية.
     *
     * @return رقم البطاقة
     */
    public String getCardNumber() {
        return cardNumber;
    }

    /**
     * يُعيّن رقم البطاقة المستخدم في التصفية.
     *
     * @param cardNumber رقم البطاقة
     */
    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    /**
     * يعيد اسم الحامل المستخدم في التصفية.
     *
     * @return اسم الحامل
     */
    public String getHolderName() {
        return holderName;
    }

    /**
     * يُعيّن اسم الحامل المستخدم في التصفية.
     *
     * @param holderName اسم الحامل
     */
    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    /**
     * يعيد معرّف نوع الحجز للتصفية.
     *
     * @return معرّف النوع
     */
    public Integer getTypeId() {
        return typeId;
    }

    /**
     * يُعيّن معرّف نوع الحجز للتصفية.
     *
     * @param typeId معرّف النوع
     */
    public void setTypeId(Integer typeId) {
        this.typeId = typeId;
    }

    /**
     * يعيد معرّف حالة المعاملة للتصفية.
     *
     * @return معرّف الحالة
     */
    public Integer getStatusId() {
        return statusId;
    }

    /**
     * يُعيّن معرّف حالة المعاملة للتصفية.
     *
     * @param statusId معرّف الحالة
     */
    public void setStatusId(Integer statusId) {
        this.statusId = statusId;
    }

    /**
     * يعيد معرّف المصرف للتصفية.
     *
     * @return معرّف المصرف
     */
    public Integer getBankId() {
        return bankId;
    }

    /**
     * يُعيّن معرّف المصرف للتصفية.
     *
     * @param bankId معرّف المصرف
     */
    public void setBankId(Integer bankId) {
        this.bankId = bankId;
    }

    /**
     * يعيد تاريخ بداية النطاق.
     *
     * @return تاريخ البداية
     */
    public LocalDate getDateFrom() {
        return dateFrom;
    }

    /**
     * يُعيّن تاريخ بداية النطاق.
     *
     * @param dateFrom تاريخ البداية
     */
    public void setDateFrom(LocalDate dateFrom) {
        this.dateFrom = dateFrom;
    }

    /**
     * يعيد تاريخ نهاية النطاق.
     *
     * @return تاريخ النهاية
     */
    public LocalDate getDateTo() {
        return dateTo;
    }

    /**
     * يُعيّن تاريخ نهاية النطاق.
     *
     * @param dateTo تاريخ النهاية
     */
    public void setDateTo(LocalDate dateTo) {
        this.dateTo = dateTo;
    }

    /**
     * يتحقق مما إذا كانت جميع حقول التصفية فارغة.
     *
     * @return {@code true} إذا لم يتم تحديد أي معيار تصفية
     */
    public boolean isEmpty() {
        return blank(cardNumber) && blank(holderName) && typeId == null
                && statusId == null && bankId == null && dateFrom == null && dateTo == null;
    }

    private static boolean blank(String value) {
        return value == null || value.isBlank();
    }
}
