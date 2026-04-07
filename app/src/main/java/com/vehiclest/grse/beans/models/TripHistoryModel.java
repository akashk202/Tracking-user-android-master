package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 29-06-2018.
 */

public class TripHistoryModel implements Serializable {
    private String Date,Pickup_Time,Drop_Time,Trip_Type,totalKM,totalTime,fromLocation,toLocation,driver,mobile;

    public String getDriver() {
        return driver;
    }

    public void setDriver(String driver) {
        this.driver = driver;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getDate() {
        return Date;
    }

    public void setDate(String date) {
        Date = date;
    }

    public String getPickup_Time() {
        return Pickup_Time;
    }

    public void setPickup_Time(String pickup_Time) {
        Pickup_Time = pickup_Time;
    }

    public String getDrop_Time() {
        return Drop_Time;
    }

    public void setDrop_Time(String drop_Time) {
        Drop_Time = drop_Time;
    }

    public String getTrip_Type() {
        return Trip_Type;
    }

    public void setTrip_Type(String trip_Type) {
        Trip_Type = trip_Type;
    }

    public String getTotalKM() {
        return totalKM;
    }

    public void setTotalKM(String totalKM) {
        this.totalKM = totalKM;
    }

    public String getTotalTime() {
        return totalTime;
    }

    public void setTotalTime(String totalTime) {
        this.totalTime = totalTime;
    }

    public String getFromLocation() {
        return fromLocation;
    }

    public void setFromLocation(String fromLocation) {
        this.fromLocation = fromLocation;
    }

    public String getToLocation() {
        return toLocation;
    }

    public void setToLocation(String toLocation) {
        this.toLocation = toLocation;
    }
}
