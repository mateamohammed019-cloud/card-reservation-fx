package com.advanced.cardreservation.models;

import java.time.LocalDateTime;

/** بيانات الزبون، مع فصل هاتفه الشخصي عن الهاتف المرتبط بالمنظومة. */
public class Customer {
    private Integer id;
    private String fullName;
    private String personalPhone;
    private String systemPhone;
    private LocalDateTime createdAt;
    private int reservationsCount;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPersonalPhone() { return personalPhone; }
    public void setPersonalPhone(String personalPhone) { this.personalPhone = personalPhone; }
    public String getSystemPhone() { return systemPhone; }
    public void setSystemPhone(String systemPhone) { this.systemPhone = systemPhone; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public int getReservationsCount() { return reservationsCount; }
    public void setReservationsCount(int reservationsCount) { this.reservationsCount = reservationsCount; }
    public boolean isNew() { return id == null; }
    @Override public String toString() { return fullName == null ? "" : fullName; }
}
