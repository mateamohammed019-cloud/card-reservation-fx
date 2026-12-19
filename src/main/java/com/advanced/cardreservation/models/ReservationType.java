package com.advanced.cardreservation.models;

/** صف من جدول dbo.ReservationTypes (كاش / بطاقة / حساب عملة أجنبية). */
public class ReservationType {

    private Integer id;
    private String name;
    private int reservationsCount;

    /**
     * ينشئ كائناً جديداً بقيم فارغة.
     */
    public ReservationType() {
    }

    /**
     * ينشئ نوع حجز بالمعرّف والاسم المحددين.
     *
     * @param id   معرّف النوع
     * @param name اسم النوع
     */
    public ReservationType(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * يعيد معرّف نوع الحجز.
     *
     * @return المعرّف أو {@code null} إذا كان جديداً
     */
    public Integer getId() {
        return id;
    }

    /**
     * يُعيّن معرّف نوع الحجز.
     *
     * @param id المعرّف
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * يعيد اسم نوع الحجز.
     *
     * @return اسم النوع
     */
    public String getName() {
        return name;
    }

    /**
     * يُعيّن اسم نوع الحجز.
     *
     * @param name اسم النوع
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * يعيد عدد الحجوزات المرتبطة بالنوع.
     *
     * @return عدد الحجوزات
     */
    public int getReservationsCount() {
        return reservationsCount;
    }

    /**
     * يُعيّن عدد الحجوزات المرتبطة بالنوع.
     *
     * @param reservationsCount عدد الحجوزات
     */
    public void setReservationsCount(int reservationsCount) {
        this.reservationsCount = reservationsCount;
    }

    /**
     * يحدد ما إذا كان النوع جديداً (لم يُحفظ بعد).
     *
     * @return {@code true} إذا كان المعرّف فارغاً
     */
    public boolean isNew() {
        return id == null;
    }

    /**
     * يعيد تمثيلاً نصياً لنوع الحجز.
     *
     * @return اسم النوع أو نص فارغ
     */
    @Override
    public String toString() {
        return name == null ? "" : name;
    }
}
