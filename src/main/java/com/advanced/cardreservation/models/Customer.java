package com.advanced.cardreservation.models;

import java.time.LocalDateTime;

/** بيانات الزبون، مع فصل هاتفه الشخصي عن الهاتف المرتبط بالمنظومة. */
public class Customer {
    private Integer id;
    private String fullName;
    private String personalPhone;
    private String systemPhone;
    private LocalDateTime createdAt;
    private int reservationsCount;

    /**
     * ينشئ كائناً جديداً بقيم فارغة.
     */
    public Customer() {
    }

    /**
     * يعيد معرّف الزبون.
     *
     * @return المعرّف أو {@code null} إذا كان جديداً
     */
    public Integer getId() { return id; }
    /**
     * يُعيّن معرّف الزبون.
     *
     * @param id المعرّف
     */
    public void setId(Integer id) { this.id = id; }

    /**
     * يعيد الاسم الكامل للزبون.
     *
     * @return الاسم الكامل
     */
    public String getFullName() { return fullName; }

    /**
     * يُعيّن الاسم الكامل للزبون.
     *
     * @param fullName الاسم الكامل
     */
    public void setFullName(String fullName) { this.fullName = fullName; }

    /**
     * يعيد رقم الهاتف الشخصي.
     *
     * @return رقم الهاتف الشخصي
     */
    public String getPersonalPhone() { return personalPhone; }

    /**
     * يُعيّن رقم الهاتف الشخصي.
     *
     * @param personalPhone رقم الهاتف الشخصي
     */
    public void setPersonalPhone(String personalPhone) { this.personalPhone = personalPhone; }

    /**
     * يعيد رقم الهاتف المرتبط بالمنظومة.
     *
     * @return رقم الهاتف في المنظومة
     */
    public String getSystemPhone() { return systemPhone; }

    /**
     * يُعيّن رقم الهاتف المرتبط بالمنظومة.
     *
     * @param systemPhone رقم الهاتف في المنظومة
     */
    public void setSystemPhone(String systemPhone) { this.systemPhone = systemPhone; }

    /**
     * يعيد تاريخ ووقت الإنشاء.
     *
     * @return تاريخ ووقت الإنشاء
     */
    public LocalDateTime getCreatedAt() { return createdAt; }

    /**
     * يُعيّن تاريخ ووقت الإنشاء.
     *
     * @param createdAt تاريخ ووقت الإنشاء
     */
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    /**
     * يعيد عدد الحجوزات المرتبطة بالزبون.
     *
     * @return عدد الحجوزات
     */
    public int getReservationsCount() { return reservationsCount; }

    /**
     * يُعيّن عدد الحجوزات المرتبطة بالزبون.
     *
     * @param reservationsCount عدد الحجوزات
     */
    public void setReservationsCount(int reservationsCount) { this.reservationsCount = reservationsCount; }

    /**
     * يحدد ما إذا كان الزبون جديداً (لم يُحفظ بعد).
     *
     * @return {@code true} إذا كان المعرّف فارغاً
     */
    public boolean isNew() { return id == null; }

    /**
     * يعيد تمثيلاً نصياً للزبون.
     *
     * @return الاسم الكامل أو نص فارغ
     */
    @Override public String toString() { return fullName == null ? "" : fullName; }
}
