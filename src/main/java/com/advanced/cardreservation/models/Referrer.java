package com.advanced.cardreservation.models;

import java.time.LocalDateTime;

/** المحيل: الشخص الذي كان وسيطاً في جلب البطاقة. */
public class Referrer {

    private Integer id;
    private String fullName;
    private String phone;
    private String notes;
    private LocalDateTime createdAt;
    private int reservationsCount;

    /**
     * ينشئ كائناً جديداً بقيم فارغة.
     */
    public Referrer() {
    }

    /**
     * يعيد معرّف المحيل.
     *
     * @return المعرّف أو {@code null} إذا كان جديداً
     */
    public Integer getId() {
        return id;
    }

    /**
     * يُعيّن معرّف المحيل.
     *
     * @param id المعرّف
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * يعيد الاسم الكامل للمحيل.
     *
     * @return الاسم الكامل
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * يُعيّن الاسم الكامل للمحيل.
     *
     * @param fullName الاسم الكامل
     */
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    /**
     * يعيد رقم هاتف المحيل.
     *
     * @return رقم الهاتف
     */
    public String getPhone() {
        return phone;
    }

    /**
     * يُعيّن رقم هاتف المحيل.
     *
     * @param phone رقم الهاتف
     */
    public void setPhone(String phone) {
        this.phone = phone;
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
     * يعيد عدد الحجوزات المرتبطة بالمحيل.
     *
     * @return عدد الحجوزات
     */
    public int getReservationsCount() {
        return reservationsCount;
    }

    /**
     * يُعيّن عدد الحجوزات المرتبطة بالمحيل.
     *
     * @param reservationsCount عدد الحجوزات
     */
    public void setReservationsCount(int reservationsCount) {
        this.reservationsCount = reservationsCount;
    }

    /**
     * يحدد ما إذا كان المحيل جديداً (لم يُحفظ بعد).
     *
     * @return {@code true} إذا كان المعرّف فارغاً
     */
    public boolean isNew() {
        return id == null;
    }

    /**
     * يعيد تمثيلاً نصياً للمحيل.
     *
     * @return الاسم الكامل أو نص فارغ
     */
    @Override
    public String toString() {
        return fullName == null ? "" : fullName;
    }
}
