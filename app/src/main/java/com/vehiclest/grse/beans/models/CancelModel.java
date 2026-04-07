package com.vehiclest.grse.beans.models;

/**
 * Created by user1 on 05-05-2018.
 */

public class CancelModel {

    private String date;
    private String time;
    private LocationModel locationFrom;
    private LocationModel locationTo;
    private String reason;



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

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
