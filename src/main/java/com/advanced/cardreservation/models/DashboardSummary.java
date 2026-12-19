package com.advanced.cardreservation.models;

import java.math.BigDecimal;

/** مؤشرات الشاشة الرئيسية. */
public class DashboardSummary {

    private int totalTransactions;
    private int purchasedCount;
    private BigDecimal totalReservedUsd = BigDecimal.ZERO;
    private BigDecimal totalShippingCost = BigDecimal.ZERO;
    private int banksCount;
    private int referrersCount;

    /**
     * ينشئ كائناً جديداً بقيم افتراضية.
     */
    public DashboardSummary() {
    }

    /**
     * يعيد إجمالي عدد المعاملات.
     *
     * @return عدد المعاملات
     */
    public int getTotalTransactions() {
        return totalTransactions;
    }

    /**
     * يُعيّن إجمالي عدد المعاملات.
     *
     * @param totalTransactions عدد المعاملات
     */
    public void setTotalTransactions(int totalTransactions) {
        this.totalTransactions = totalTransactions;
    }

    /**
     * يعيد عدد الحجوزات المشتراة.
     *
     * @return عدد الحجوزات المشتراة
     */
    public int getPurchasedCount() {
        return purchasedCount;
    }

    /**
     * يُعيّن عدد الحجوزات المشتراة.
     *
     * @param purchasedCount عدد الحجوزات المشتراة
     */
    public void setPurchasedCount(int purchasedCount) {
        this.purchasedCount = purchasedCount;
    }

    /**
     * يعيد إجمالي المبلغ المحجوز بالدولار.
     *
     * @return إجمالي المبلغ بالدولار
     */
    public BigDecimal getTotalReservedUsd() {
        return totalReservedUsd;
    }

    /**
     * يُعيّن إجمالي المبلغ المحجوز بالدولار.
     *
     * @param totalReservedUsd إجمالي المبلغ بالدولار (يُعامل {@code null} كصفر)
     */
    public void setTotalReservedUsd(BigDecimal totalReservedUsd) {
        this.totalReservedUsd = totalReservedUsd == null ? BigDecimal.ZERO : totalReservedUsd;
    }

    /**
     * يعيد إجمالي تكلفة الشحن.
     *
     * @return إجمالي تكلفة الشحن
     */
    public BigDecimal getTotalShippingCost() {
        return totalShippingCost;
    }

    /**
     * يُعيّن إجمالي تكلفة الشحن.
     *
     * @param totalShippingCost إجمالي تكلفة الشحن (يُعامل {@code null} كصفر)
     */
    public void setTotalShippingCost(BigDecimal totalShippingCost) {
        this.totalShippingCost = totalShippingCost == null ? BigDecimal.ZERO : totalShippingCost;
    }

    /**
     * يعيد عدد المصارف.
     *
     * @return عدد المصارف
     */
    public int getBanksCount() {
        return banksCount;
    }

    /**
     * يُعيّن عدد المصارف.
     *
     * @param banksCount عدد المصارف
     */
    public void setBanksCount(int banksCount) {
        this.banksCount = banksCount;
    }

    /**
     * يعيد عدد المحيلين.
     *
     * @return عدد المحيلين
     */
    public int getReferrersCount() {
        return referrersCount;
    }

    /**
     * يُعيّن عدد المحيلين.
     *
     * @param referrersCount عدد المحيلين
     */
    public void setReferrersCount(int referrersCount) {
        this.referrersCount = referrersCount;
    }
}
