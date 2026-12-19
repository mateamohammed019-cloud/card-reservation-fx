package com.advanced.cardreservation.models;

import java.time.LocalDateTime;

/** رقم حساب زبون لدى مصرف محدد. */
public class CustomerBankAccount {
    private Integer id;
    private Integer customerId;
    private String customerName;
    private Integer bankId;
    private String bankName;
    private String accountNumber;
    private LocalDateTime createdAt;
    private int reservationsCount;

    /**
     * ينشئ كائناً جديداً بقيم فارغة.
     */
    public CustomerBankAccount() {
    }

    /**
     * يعيد معرّف سجل الحساب.
     *
     * @return المعرّف أو {@code null} إذا كان جديداً
     */
    public Integer getId() { return id; }
    /**
     * يُعيّن معرّف سجل الحساب.
     *
     * @param id المعرّف
     */
    public void setId(Integer id) { this.id = id; }

    /**
     * يعيد معرّف الزبون.
     *
     * @return معرّف الزبون
     */
    public Integer getCustomerId() { return customerId; }

    /**
     * يُعيّن معرّف الزبون.
     *
     * @param id معرّف الزبون
     */
    public void setCustomerId(Integer id) { customerId = id; }

    /**
     * يعيد اسم الزبون.
     *
     * @return اسم الزبون
     */
    public String getCustomerName() { return customerName; }

    /**
     * يُعيّن اسم الزبون.
     *
     * @param name اسم الزبون
     */
    public void setCustomerName(String name) { customerName = name; }

    /**
     * يعيد معرّف المصرف.
     *
     * @return معرّف المصرف
     */
    public Integer getBankId() { return bankId; }

    /**
     * يُعيّن معرّف المصرف.
     *
     * @param id معرّف المصرف
     */
    public void setBankId(Integer id) { bankId = id; }

    /**
     * يعيد اسم المصرف.
     *
     * @return اسم المصرف
     */
    public String getBankName() { return bankName; }

    /**
     * يُعيّن اسم المصرف.
     *
     * @param name اسم المصرف
     */
    public void setBankName(String name) { bankName = name; }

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
     * يعيد تاريخ ووقت الإنشاء.
     *
     * @return تاريخ ووقت الإنشاء
     */
    public LocalDateTime getCreatedAt() { return createdAt; }

    /**
     * يُعيّن تاريخ ووقت الإنشاء.
     *
     * @param date تاريخ ووقت الإنشاء
     */
    public void setCreatedAt(LocalDateTime date) { createdAt = date; }

    /**
     * يعيد عدد الحجوزات المرتبطة بالحساب.
     *
     * @return عدد الحجوزات
     */
    public int getReservationsCount() { return reservationsCount; }

    /**
     * يُعيّن عدد الحجوزات المرتبطة بالحساب.
     *
     * @param count عدد الحجوزات
     */
    public void setReservationsCount(int count) { reservationsCount = count; }

    /**
     * يحدد ما إذا كان السجل جديداً (لم يُحفظ بعد).
     *
     * @return {@code true} إذا كان المعرّف فارغاً
     */
    public boolean isNew() { return id == null; }

    /**
     * يعيد تمثيلاً نصياً للحساب.
     *
     * @return وصف الحساب أو نص بديل عند غياب البيانات
     */
    @Override public String toString() {
        if (id == null) return "— بدون حساب مرتبط —";
        String number = accountNumber == null || accountNumber.isBlank() ? "رقم الحساب غير مدخل" : accountNumber;
        return customerName + " | " + bankName + " | " + number;
    }
}
