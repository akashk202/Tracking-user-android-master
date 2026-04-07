package com.vehiclest.grse.beans.models;

/**
 * Created by user1 on 05-05-2018.
 */

public class HistoryModel {

    private String date;
    private String time;
    private String cabno;
    private String cancelledornot;
    private String amount;
    private LocationModel locationFrom;
    private LocationModel locationTo;



    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getCabno() {
        return cabno;
    }

    public void setCabno(String cabno) {
        this.cabno = cabno;
    }

    public String getCancelledornot() {
        return cancelledornot;
    }

    public void setCancelledornot(String cancelledornot) {
        this.cancelledornot = cancelledornot;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public LocationModel getLocationFrom() {
        return locationFrom;
    }

    public void setLocationFrom(LocationModel locationFrom) {
        this.locationFrom = locationFrom;
    }

    public LocationModel getLocationTo() {
        return locationTo;
    }

    public void setLocationTo(LocationModel locationTo) {
        this.locationTo = locationTo;
    }
}
