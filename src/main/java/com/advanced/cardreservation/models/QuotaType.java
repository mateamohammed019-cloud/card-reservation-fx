package com.advanced.cardreservation.models;

/**
 * نوع الحصة/الكوته المرتبط بالحجز.
 */
public class QuotaType {
    private Integer id;
    private int year;
    private int number;
    private String beneficiaryCategory;
    private String displayName;
    private int reservationsCount;

    /**
     * ينشئ كائناً جديداً بقيم فارغة.
     */
    public QuotaType() {
    }

    /**
     * يعيد معرّف نوع الحصة.
     *
     * @return المعرّف أو {@code null} إذا كان جديداً
     */
    public Integer getId() { return id; }
    /**
     * يُعيّن معرّف نوع الحصة.
     *
     * @param id المعرّف
     */
    public void setId(Integer id) { this.id = id; }

    /**
     * يعيد سنة الحصة.
     *
     * @return السنة
     */
    public int getYear() { return year; }

    /**
     * يُعيّن سنة الحصة.
     *
     * @param year السنة
     */
    public void setYear(int year) { this.year = year; }

    /**
     * يعيد رقم الحصة.
     *
     * @return رقم الحصة
     */
    public int getNumber() { return number; }

    /**
     * يُعيّن رقم الحصة.
     *
     * @param number رقم الحصة
     */
    public void setNumber(int number) { this.number = number; }

    /**
     * يعيد فئة المستفيد.
     *
     * @return فئة المستفيد
     */
    public String getBeneficiaryCategory() { return beneficiaryCategory; }

    /**
     * يُعيّن فئة المستفيد.
     *
     * @param value فئة المستفيد
     */
    public void setBeneficiaryCategory(String value) { beneficiaryCategory = value; }

    /**
     * يعيد الاسم المعروض للحصة.
     *
     * @return الاسم المعروض
     */
    public String getDisplayName() { return displayName; }

    /**
     * يُعيّن الاسم المعروض للحصة.
     *
     * @param value الاسم المعروض
     */
    public void setDisplayName(String value) { displayName = value; }

    /**
     * يعيد عدد الحجوزات المرتبطة بالحصة.
     *
     * @return عدد الحجوزات
     */
    public int getReservationsCount() { return reservationsCount; }

    /**
     * يُعيّن عدد الحجوزات المرتبطة بالحصة.
     *
     * @param value عدد الحجوزات
     */
    public void setReservationsCount(int value) { reservationsCount = value; }

    /**
     * يحدد ما إذا كان نوع الحصة جديداً (لم يُحفظ بعد).
     *
     * @return {@code true} إذا كان المعرّف فارغاً
     */
    public boolean isNew() { return id == null; }

    /**
     * يعيد تمثيلاً نصياً لنوع الحصة.
     *
     * @return الاسم المعروض أو نص فارغ
     */
    @Override public String toString() { return displayName == null ? "" : displayName; }
}
