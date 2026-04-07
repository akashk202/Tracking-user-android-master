package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 13-06-2018.
 */

public class NotificationModel implements Serializable {


    private String start_status;
    private String stop_status;
    private String Type;
    private String Message;
    private String vendorID;
    private String locationFrom;
    private String locationTo;
    private String TripDate;
    private String TripTime;

    public String getLocationFrom() {
        return locationFrom;
    }

    public void setLocationFrom(String locationFrom) {
        this.locationFrom = locationFrom;
    }

    public String getLocationTo() {
        return locationTo;
    }

    public void setLocationTo(String locationTo) {
        this.locationTo = locationTo;
    }

    public String getTripDate() {
        return TripDate;
    }

    public void setTripDate(String tripDate) {
        TripDate = tripDate;
    }

    public String getTripTime() {
        return TripTime;
    }

    public void setTripTime(String tripTime) {
        TripTime = tripTime;
    }

    public String getVendorID() {
        return vendorID;
    }

    public void setVendorID(String vendorID) {
        this.vendorID = vendorID;
    }

    public String getMessage() {
        return Message;
    }

    public void setMessage(String message) {
        Message = message;
    }

    public String getStart_status() {
        return start_status;
    }

    public void setStart_status(String start_status) {
        this.start_status = start_status;
    }

    public String getStop_status() {
        return stop_status;
    }

    public void setStop_status(String stop_status) {
        this.stop_status = stop_status;
    }

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }
}