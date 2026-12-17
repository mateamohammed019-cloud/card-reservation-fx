package com.advanced.cardreservation.models;

import java.time.LocalDateTime;

/** المصرف كجهة مرتبطة بالحجز. */
public class Bank {

    private Integer id;
    private String bankName;
    private String notes;
    private LocalDateTime createdAt;
    private int reservationsCount;

    public Bank() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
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

    public int getReservationsCount() {
        return reservationsCount;
    }

    public void setReservationsCount(int reservationsCount) {
        this.reservationsCount = reservationsCount;
    }

    public boolean isNew() {
        return id == null;
    }

    @Override
    public String toString() {
        return bankName == null ? "" : bankName;
    }
}
