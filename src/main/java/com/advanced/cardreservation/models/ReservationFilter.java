package com.advanced.cardreservation.models;

import java.time.LocalDate;

/**
 * فلاتر شاشة الحجوزات: رقم البطاقة، الاسم، النوع، الحالة، المصرف ونطاق التاريخ.
 */
public class ReservationFilter {

    private String cardNumber;
    private String holderName;
    private Integer typeId;
    private Integer statusId;
    private Integer bankId;
    private LocalDate dateFrom;
    private LocalDate dateTo;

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

    public Integer getTypeId() {
        return typeId;
    }

    public void setTypeId(Integer typeId) {
        this.typeId = typeId;
    }

    public Integer getStatusId() {
        return statusId;
    }

    public void setStatusId(Integer statusId) {
        this.statusId = statusId;
    }

    public Integer getBankId() {
        return bankId;
    }

    public void setBankId(Integer bankId) {
        this.bankId = bankId;
    }

    public LocalDate getDateFrom() {
        return dateFrom;
    }

    public void setDateFrom(LocalDate dateFrom) {
        this.dateFrom = dateFrom;
    }

    public LocalDate getDateTo() {
        return dateTo;
    }

    public void setDateTo(LocalDate dateTo) {
        this.dateTo = dateTo;
    }

    public boolean isEmpty() {
        return blank(cardNumber) && blank(holderName) && typeId == null
                && statusId == null && bankId == null && dateFrom == null && dateTo == null;
    }

    private static boolean blank(String value) {
        return value == null || value.isBlank();
    }
}
