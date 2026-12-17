package com.advanced.cardreservation.models;

public class QuotaType {
    private Integer id;
    private int year;
    private int number;
    private String beneficiaryCategory;
    private String displayName;
    private int reservationsCount;
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }
    public String getBeneficiaryCategory() { return beneficiaryCategory; }
    public void setBeneficiaryCategory(String value) { beneficiaryCategory = value; }
    public String getDisplayName() { return displayName; }
    public void setDisplayName(String value) { displayName = value; }
    public int getReservationsCount() { return reservationsCount; }
    public void setReservationsCount(int value) { reservationsCount = value; }
    public boolean isNew() { return id == null; }
    @Override public String toString() { return displayName == null ? "" : displayName; }
}
