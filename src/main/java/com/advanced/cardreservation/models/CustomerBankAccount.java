package com.advanced.cardreservation.models;

import java.time.LocalDateTime;

/** رقم حساب زبون لدى مصرف محدد. */
public class CustomerBankAccount {
    private Integer id;
    private Integer customerId;
    private String customerName;
    private Integer bankId;
    private String bankName;
    private String accountNumber;
    private LocalDateTime createdAt;
    private int reservationsCount;
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getCustomerId() { return customerId; }
    public void setCustomerId(Integer id) { customerId = id; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String name) { customerName = name; }
    public Integer getBankId() { return bankId; }
    public void setBankId(Integer id) { bankId = id; }
    public String getBankName() { return bankName; }
    public void setBankName(String name) { bankName = name; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String number) { accountNumber = number; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime date) { createdAt = date; }
    public int getReservationsCount() { return reservationsCount; }
    public void setReservationsCount(int count) { reservationsCount = count; }
    public boolean isNew() { return id == null; }
    @Override public String toString() {
        if (id == null) return "— بدون حساب مرتبط —";
        String number = accountNumber == null || accountNumber.isBlank() ? "رقم الحساب غير مدخل" : accountNumber;
        return customerName + " | " + bankName + " | " + number;
    }
}
