package com.advanced.cardreservation.models;

/** صف من جدول dbo.TransactionStatuses. */
public class TransactionStatus {

    private Integer id;
    private String name;
    private int reservationsCount;

    /**
     * ينشئ كائناً جديداً بقيم فارغة.
     */
    public TransactionStatus() {
    }

    /**
     * ينشئ حالة معاملة بالمعرّف والاسم المحددين.
     *
     * @param id   معرّف الحالة
     * @param name اسم الحالة
     */
    public TransactionStatus(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * يعيد معرّف حالة المعاملة.
     *
     * @return المعرّف أو {@code null} إذا كان جديداً
     */
    public Integer getId() {
        return id;
    }

    /**
     * يُعيّن معرّف حالة المعاملة.
     *
     * @param id المعرّف
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * يعيد اسم حالة المعاملة.
     *
     * @return اسم الحالة
     */
    public String getName() {
        return name;
    }

    /**
     * يُعيّن اسم حالة المعاملة.
     *
     * @param name اسم الحالة
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * يعيد عدد الحجوزات المرتبطة بالحالة.
     *
     * @return عدد الحجوزات
     */
    public int getReservationsCount() {
        return reservationsCount;
    }

    /**
     * يُعيّن عدد الحجوزات المرتبطة بالحالة.
     *
     * @param reservationsCount عدد الحجوزات
     */
    public void setReservationsCount(int reservationsCount) {
        this.reservationsCount = reservationsCount;
    }

    /**
     * يحدد ما إذا كانت الحالة جديدة (لم تُحفظ بعد).
     *
     * @return {@code true} إذا كان المعرّف فارغاً
     */
    public boolean isNew() {
        return id == null;
    }

    /**
     * يعيد تمثيلاً نصياً لحالة المعاملة.
     *
     * @return اسم الحالة أو نص فارغ
     */
    @Override
    public String toString() {
        return name == null ? "" : name;
    }
}
