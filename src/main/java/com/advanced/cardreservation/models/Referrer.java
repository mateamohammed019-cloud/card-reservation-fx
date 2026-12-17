package com.advanced.cardreservation.models;

import java.time.LocalDateTime;

/** المحيل: الشخص الذي كان وسيطاً في جلب البطاقة. */
public class Referrer {

    private Integer id;
    private String fullName;
    private String phone;
    private String notes;
    private LocalDateTime createdAt;
    private int reservationsCount;

    public Referrer() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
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
        return fullName == null ? "" : fullName;
    }
}
