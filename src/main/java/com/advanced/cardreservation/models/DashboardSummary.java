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

    public int getTotalTransactions() {
        return totalTransactions;
    }

    public void setTotalTransactions(int totalTransactions) {
        this.totalTransactions = totalTransactions;
    }

    public int getPurchasedCount() {
        return purchasedCount;
    }

    public void setPurchasedCount(int purchasedCount) {
        this.purchasedCount = purchasedCount;
    }

    public BigDecimal getTotalReservedUsd() {
        return totalReservedUsd;
    }

    public void setTotalReservedUsd(BigDecimal totalReservedUsd) {
        this.totalReservedUsd = totalReservedUsd == null ? BigDecimal.ZERO : totalReservedUsd;
    }

    public BigDecimal getTotalShippingCost() {
        return totalShippingCost;
    }

    public void setTotalShippingCost(BigDecimal totalShippingCost) {
        this.totalShippingCost = totalShippingCost == null ? BigDecimal.ZERO : totalShippingCost;
    }

    public int getBanksCount() {
        return banksCount;
    }

    public void setBanksCount(int banksCount) {
        this.banksCount = banksCount;
    }

    public int getReferrersCount() {
        return referrersCount;
    }

    public void setReferrersCount(int referrersCount) {
        this.referrersCount = referrersCount;
    }
}
