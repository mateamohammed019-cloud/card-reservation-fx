package com.advanced.cardreservation.models;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * نموذج حجز البطاقة / المعاملة في النسخة 2.
 * يرتبط بنوع الحجز والمحيل والمصرف وحالة المعاملة عبر معرّفاتها.
 */
public class Reservation {

    private Integer id;
    private String cardNumber;
    private String holderName;
    private String customerName;
    private String customerPersonalPhone;
    private String customerSystemPhone;
    private Integer customerBankAccountId;
    private String accountNumber;
    private Integer quotaTypeId;
    private String quotaTypeName;
    private BigDecimal buyPrice = BigDecimal.ZERO;
    private BigDecimal sellPrice = BigDecimal.ZERO;
    private BigDecimal shippingCost = BigDecimal.ZERO;
    private BigDecimal reservedUsd = BigDecimal.ZERO;
    private Integer typeId;
    private String typeName;
    private Integer referrerId;
    private String referrerName;
    private String referrerPhone;
    private String bankName;
    private Integer statusId;
    private String statusName;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private String notes;
    private LocalDateTime createdAt;

    public Reservation() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getCustomerPersonalPhone() { return customerPersonalPhone; }
    public void setCustomerPersonalPhone(String phone) { this.customerPersonalPhone = phone; }
    public String getCustomerSystemPhone() { return customerSystemPhone; }
    public void setCustomerSystemPhone(String phone) { this.customerSystemPhone = phone; }
    public Integer getCustomerBankAccountId() { return customerBankAccountId; }
    public void setCustomerBankAccountId(Integer id) { customerBankAccountId = id; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String number) { accountNumber = number; }
    public Integer getQuotaTypeId() { return quotaTypeId; }
    public void setQuotaTypeId(Integer id) { quotaTypeId = id; }
    public String getQuotaTypeName() { return quotaTypeName; }
    public void setQuotaTypeName(String name) { quotaTypeName = name; }
    public BigDecimal getBuyPrice() { return buyPrice; }
    public void setBuyPrice(BigDecimal value) { buyPrice = value; }
    public BigDecimal getSellPrice() { return sellPrice; }
    public void setSellPrice(BigDecimal value) { sellPrice = value; }
    public BigDecimal getShippingCost() { return shippingCost; }
    public void setShippingCost(BigDecimal value) { shippingCost = value; }
    public BigDecimal getReservedUsd() { return reservedUsd; }
    public void setReservedUsd(BigDecimal value) { reservedUsd = value; }

    public Integer getTypeId() {
        return typeId;
    }

    public void setTypeId(Integer typeId) {
        this.typeId = typeId;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public Integer getReferrerId() {
        return referrerId;
    }

    public void setReferrerId(Integer referrerId) {
        this.referrerId = referrerId;
    }

    public String getReferrerName() {
        return referrerName;
    }

    public void setReferrerName(String referrerName) {
        this.referrerName = referrerName;
    }

    public String getReferrerPhone() {
        return referrerPhone;
    }

    public void setReferrerPhone(String referrerPhone) {
        this.referrerPhone = referrerPhone;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public Integer getStatusId() {
        return statusId;
    }

    public void setStatusId(Integer statusId) {
        this.statusId = statusId;
    }

    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(String statusName) {
        this.statusName = statusName;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isNew() {
        return id == null;
    }
}
