package com.advanced.cardreservation.models;

import java.time.LocalDateTime;

/** المصرف كجهة مرتبطة بالحجز. */
public class Bank {

    private Integer id;
    private String bankName;
    private String notes;
    private LocalDateTime createdAt;
    private int reservationsCount;

    /**
     * ينشئ كائناً جديداً بقيم فارغة.
     */
    public Bank() {
    }

    /**
     * يعيد معرّف المصرف.
     *
     * @return المعرّف أو {@code null} إذا كان جديداً
     */
    public Integer getId() {
        return id;
    }

    /**
     * يُعيّن معرّف المصرف.
     *
     * @param id المعرّف
     */
    public void setId(Integer id) {
        this.id = id;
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
     * يعيد عدد الحجوزات المرتبطة بالمصرف.
     *
     * @return عدد الحجوزات
     */
    public int getReservationsCount() {
        return reservationsCount;
    }

    /**
     * يُعيّن عدد الحجوزات المرتبطة بالمصرف.
     *
     * @param reservationsCount عدد الحجوزات
     */
    public void setReservationsCount(int reservationsCount) {
        this.reservationsCount = reservationsCount;
    }

    /**
     * يحدد ما إذا كان المصرف جديداً (لم يُحفظ بعد).
     *
     * @return {@code true} إذا كان المعرّف فارغاً
     */
    public boolean isNew() {
        return id == null;
    }

    /**
     * يعيد تمثيلاً نصياً للمصرف.
     *
     * @return اسم المصرف أو نص فارغ
     */
    @Override
    public String toString() {
        return bankName == null ? "" : bankName;
    }
}
