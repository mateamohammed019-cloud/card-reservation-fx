package com.advanced.cardreservation.models;

import java.math.BigDecimal;

/** صف في جداول المؤشرات: اسم + قيمة + عدد اختياري. */
public class DashboardRow {

    private String label;
    private BigDecimal value;
    private int extra;

    /**
     * ينشئ كائناً جديداً بقيم فارغة.
     */
    public DashboardRow() {
    }

    /**
     * ينشئ صف مؤشر بالقيم المحددة.
     *
     * @param label التسمية المعروضة
     * @param value القيمة الرقمية
     * @param extra قيمة إضافية اختيارية (مثل عدد العناصر)
     */
    public DashboardRow(String label, BigDecimal value, int extra) {
        this.label = label;
        this.value = value;
        this.extra = extra;
    }

    /**
     * يعيد التسمية المعروضة.
     *
     * @return التسمية
     */
    public String getLabel() {
        return label;
    }

    /**
     * يُعيّن التسمية المعروضة.
     *
     * @param label التسمية
     */
    public void setLabel(String label) {
        this.label = label;
    }

    /**
     * يعيد القيمة الرقمية.
     *
     * @return القيمة
     */
    public BigDecimal getValue() {
        return value;
    }

    /**
     * يُعيّن القيمة الرقمية.
     *
     * @param value القيمة
     */
    public void setValue(BigDecimal value) {
        this.value = value;
    }

    /**
     * يعيد القيمة الإضافية.
     *
     * @return القيمة الإضافية
     */
    public int getExtra() {
        return extra;
    }

    /**
     * يُعيّن القيمة الإضافية.
     *
     * @param extra القيمة الإضافية
     */
    public void setExtra(int extra) {
        this.extra = extra;
    }
}
