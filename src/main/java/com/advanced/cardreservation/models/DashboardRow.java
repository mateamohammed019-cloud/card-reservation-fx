package com.advanced.cardreservation.models;

import java.math.BigDecimal;

/** صف في جداول المؤشرات: اسم + قيمة + عدد اختياري. */
public class DashboardRow {

    private String label;
    private BigDecimal value;
    private int extra;

    public DashboardRow() {
    }

    public DashboardRow(String label, BigDecimal value, int extra) {
        this.label = label;
        this.value = value;
        this.extra = extra;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    public int getExtra() {
        return extra;
    }

    public void setExtra(int extra) {
        this.extra = extra;
    }
}
