package com.advanced.cardreservation.models;

/** صف من جدول dbo.TransactionStatuses. */
public class TransactionStatus {

    private Integer id;
    private String name;
    private int reservationsCount;

    public TransactionStatus() {
    }

    public TransactionStatus(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
        return name == null ? "" : name;
    }
}
