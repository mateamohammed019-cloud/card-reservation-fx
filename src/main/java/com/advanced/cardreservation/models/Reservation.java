package com.advanced.cardreservation.models;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * نموذج حجز البطاقة / المعاملة في النسخة 2.
 * يرتبط بنوع الحجز والمحيل والمصرف وحالة المعاملة عبر معرّفاتها.
 */
public class Reservation {

    private Integer id;
    private String cardNumber;
    private String holderName;
    private String customerName;
    private String customerPersonalPhone;
    private String customerSystemPhone;
    private Integer customerBankAccountId;
    private String accountNumber;
    private Integer quotaTypeId;
    private String quotaTypeName;
    private BigDecimal buyPrice = BigDecimal.ZERO;
    private BigDecimal sellPrice = BigDecimal.ZERO;
    private BigDecimal shippingCost = BigDecimal.ZERO;
    private BigDecimal reservedUsd = BigDecimal.ZERO;
    private Integer typeId;
    private String typeName;
    private Integer referrerId;
    private String referrerName;
    private String referrerPhone;
    private String bankName;
    private Integer statusId;
    private String statusName;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private String notes;
    private LocalDateTime createdAt;

    /**
     * ينشئ كائناً جديداً بقيم فارغة/افتراضية.
     */
    public Reservation() {
    }

    /**
     * يعيد معرّف الحجز.
     *
     * @return المعرّف أو {@code null} إذا كان جديداً
     */
    public Integer getId() {
        return id;
    }

    /**
     * يُعيّن معرّف الحجز.
     *
     * @param id المعرّف
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * يعيد رقم البطاقة.
     *
     * @return رقم البطاقة
     */
    public String getCardNumber() {
        return cardNumber;
    }

    /**
     * يُعيّن رقم البطاقة.
     *
     * @param cardNumber رقم البطاقة
     */
    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    /**
     * يعيد اسم حامل البطاقة.
     *
     * @return اسم الحامل
     */
    public String getHolderName() {
        return holderName;
    }

    /**
     * يُعيّن اسم حامل البطاقة.
     *
     * @param holderName اسم الحامل
     */
    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    /**
     * يعيد اسم الزبون.
     *
     * @return اسم الزبون
     */
    public String getCustomerName() { return customerName; }

    /**
     * يُعيّن اسم الزبون.
     *
     * @param customerName اسم الزبون
     */
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    /**
     * يعيد رقم الهاتف الشخصي للزبون.
     *
     * @return رقم الهاتف الشخصي
     */
    public String getCustomerPersonalPhone() { return customerPersonalPhone; }

    /**
     * يُعيّن رقم الهاتف الشخصي للزبون.
     *
     * @param phone رقم الهاتف الشخصي
     */
    public void setCustomerPersonalPhone(String phone) { this.customerPersonalPhone = phone; }

    /**
     * يعيد رقم هاتف المنظومة للزبون.
     *
     * @return رقم هاتف المنظومة
     */
    public String getCustomerSystemPhone() { return customerSystemPhone; }

    /**
     * يُعيّن رقم هاتف المنظومة للزبون.
     *
     * @param phone رقم هاتف المنظومة
     */
    public void setCustomerSystemPhone(String phone) { this.customerSystemPhone = phone; }

    /**
     * يعيد معرّف حساب الزبون المصرفي.
     *
     * @return معرّف الحساب المصرفي
     */
    public Integer getCustomerBankAccountId() { return customerBankAccountId; }

    /**
     * يُعيّن معرّف حساب الزبون المصرفي.
     *
     * @param id معرّف الحساب المصرفي
     */
    public void setCustomerBankAccountId(Integer id) { customerBankAccountId = id; }

    /**
     * يعيد رقم الحساب.
     *
     * @return رقم الحساب
     */
    public String getAccountNumber() { return accountNumber; }

    /**
     * يُعيّن رقم الحساب.
     *
     * @param number رقم الحساب
     */
    public void setAccountNumber(String number) { accountNumber = number; }

    /**
     * يعيد معرّف نوع الحصة.
     *
     * @return معرّف نوع الحصة
     */
    public Integer getQuotaTypeId() { return quotaTypeId; }

    /**
     * يُعيّن معرّف نوع الحصة.
     *
     * @param id معرّف نوع الحصة
     */
    public void setQuotaTypeId(Integer id) { quotaTypeId = id; }

    /**
     * يعيد اسم نوع الحصة.
     *
     * @return اسم نوع الحصة
     */
    public String getQuotaTypeName() { return quotaTypeName; }

    /**
     * يُعيّن اسم نوع الحصة.
     *
     * @param name اسم نوع الحصة
     */
    public void setQuotaTypeName(String name) { quotaTypeName = name; }

    /**
     * يعيد سعر الشراء.
     *
     * @return سعر الشراء
     */
    public BigDecimal getBuyPrice() { return buyPrice; }

    /**
     * يُعيّن سعر الشراء.
     *
     * @param value سعر الشراء
     */
    public void setBuyPrice(BigDecimal value) { buyPrice = value; }

    /**
     * يعيد سعر البيع.
     *
     * @return سعر البيع
     */
    public BigDecimal getSellPrice() { return sellPrice; }

    /**
     * يُعيّن سعر البيع.
     *
     * @param value سعر البيع
     */
    public void setSellPrice(BigDecimal value) { sellPrice = value; }

    /**
     * يعيد تكلفة الشحن.
     *
     * @return تكلفة الشحن
     */
    public BigDecimal getShippingCost() { return shippingCost; }

    /**
     * يُعيّن تكلفة الشحن.
     *
     * @param value تكلفة الشحن
     */
    public void setShippingCost(BigDecimal value) { shippingCost = value; }

    /**
     * يعيد المبلغ المحجوز بالدولار.
     *
     * @return المبلغ المحجوز بالدولار
     */
    public BigDecimal getReservedUsd() { return reservedUsd; }

    /**
     * يُعيّن المبلغ المحجوز بالدولار.
     *
     * @param value المبلغ المحجوز بالدولار
     */
    public void setReservedUsd(BigDecimal value) { reservedUsd = value; }

    /**
     * يعيد معرّف نوع الحجز.
     *
     * @return معرّف النوع
     */
    public Integer getTypeId() {
        return typeId;
    }

    /**
     * يُعيّن معرّف نوع الحجز.
     *
     * @param typeId معرّف النوع
     */
    public void setTypeId(Integer typeId) {
        this.typeId = typeId;
    }

    /**
     * يعيد اسم نوع الحجز.
     *
     * @return اسم النوع
     */
    public String getTypeName() {
        return typeName;
    }

    /**
     * يُعيّن اسم نوع الحجز.
     *
     * @param typeName اسم النوع
     */
    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    /**
     * يعيد معرّف المحيل.
     *
     * @return معرّف المحيل
     */
    public Integer getReferrerId() {
        return referrerId;
    }

    /**
     * يُعيّن معرّف المحيل.
     *
     * @param referrerId معرّف المحيل
     */
    public void setReferrerId(Integer referrerId) {
        this.referrerId = referrerId;
    }

    /**
     * يعيد اسم المحيل.
     *
     * @return اسم المحيل
     */
    public String getReferrerName() {
        return referrerName;
    }

    /**
     * يُعيّن اسم المحيل.
     *
     * @param referrerName اسم المحيل
     */
    public void setReferrerName(String referrerName) {
        this.referrerName = referrerName;
    }

    /**
     * يعيد رقم هاتف المحيل.
     *
     * @return رقم هاتف المحيل
     */
    public String getReferrerPhone() {
        return referrerPhone;
    }

    /**
     * يُعيّن رقم هاتف المحيل.
     *
     * @param referrerPhone رقم هاتف المحيل
     */
    public void setReferrerPhone(String referrerPhone) {
        this.referrerPhone = referrerPhone;
    }

    /**
     * يعيد اسم المصرف.
     *
     * @return اسم المصرف
     */
    public String getBankName() {
        return bankName;
    }

    /**
     * يُعيّن اسم المصرف.
     *
     * @param bankName اسم المصرف
     */
    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    /**
     * يعيد معرّف حالة المعاملة.
     *
     * @return معرّف الحالة
     */
    public Integer getStatusId() {
        return statusId;
    }

    /**
     * يُعيّن معرّف حالة المعاملة.
     *
     * @param statusId معرّف الحالة
     */
    public void setStatusId(Integer statusId) {
        this.statusId = statusId;
    }

    /**
     * يعيد اسم حالة المعاملة.
     *
     * @return اسم الحالة
     */
    public String getStatusName() {
        return statusName;
    }

    /**
     * يُعيّن اسم حالة المعاملة.
     *
     * @param statusName اسم الحالة
     */
    public void setStatusName(String statusName) {
        this.statusName = statusName;
    }

    /**
     * يعيد تاريخ الإصدار.
     *
     * @return تاريخ الإصدار
     */
    public LocalDate getIssueDate() {
        return issueDate;
    }

    /**
     * يُعيّن تاريخ الإصدار.
     *
     * @param issueDate تاريخ الإصدار
     */
    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    /**
     * يعيد تاريخ الانتهاء.
     *
     * @return تاريخ الانتهاء
     */
    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    /**
     * يُعيّن تاريخ الانتهاء.
     *
     * @param expiryDate تاريخ الانتهاء
     */
    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    /**
     * يعيد الملاحظات.
     *
     * @return الملاحظات
     */
    public String getNotes() {
        return notes;
    }

    /**
     * يُعيّن الملاحظات.
     *
     * @param notes الملاحظات
     */
    public void setNotes(String notes) {
        this.notes = notes;
    }

    /**
     * يعيد تاريخ ووقت الإنشاء.
     *
     * @return تاريخ ووقت الإنشاء
     */
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    /**
     * يُعيّن تاريخ ووقت الإنشاء.
     *
     * @param createdAt تاريخ ووقت الإنشاء
     */
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    /**
     * يحدد ما إذا كان الحجز جديداً (لم يُحفظ بعد).
     *
     * @return {@code true} إذا كان المعرّف فارغاً
     */
    public boolean isNew() {
        return id == null;
    }
}
