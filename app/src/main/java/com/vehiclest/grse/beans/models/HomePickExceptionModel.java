package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 25-07-2018.
 */

public class HomePickExceptionModel implements Serializable {

    private String FromLocation;
    private String ToLocation;
    private String pickupTime;
    private String dropTime;
    private String pickupStatus;
    private String dropStatus;
    private String Date;
    private String Type;
    private String Cancel_Status;

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }

    public String getCancel_Status() {
        return Cancel_Status;
    }

    public void setCancel_Status(String cancel_Status) {
        Cancel_Status = cancel_Status;
    }

    public String getFromLocation() {
        return FromLocation;
    }

    public void setFromLocation(String fromLocation) {
        FromLocation = fromLocation;
    }

    public String getToLocation() {
        return ToLocation;
    }

    public void setToLocation(String toLocation) {
        ToLocation = toLocation;
    }

    public String getPickupTime() {
        return pickupTime;
    }

    public void setPickupTime(String pickupTime) {
        this.pickupTime = pickupTime;
    }

    public String getDropTime() {
        return dropTime;
    }

    public void setDropTime(String dropTime) {
        this.dropTime = dropTime;
    }

    public String getPickupStatus() {
        return pickupStatus;
    }

    public void setPickupStatus(String pickupStatus) {
        this.pickupStatus = pickupStatus;
    }

    public String getDropStatus() {
        return dropStatus;
    }

    public void setDropStatus(String dropStatus) {
        this.dropStatus = dropStatus;
    }

    public String getDate() {
        return Date;
    }

    public void setDate(String date) {
        Date = date;
    }
}
