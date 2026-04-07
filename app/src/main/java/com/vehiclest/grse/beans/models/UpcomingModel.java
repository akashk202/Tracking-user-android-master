package com.vehiclest.grse.beans.models;

import com.vehiclest.grse.beans.base.BaseResponseModel;

/**
 * Created by user1 on 05-05-2018.
 */

public class UpcomingModel extends BaseResponseModel {
    private String Date;
    private String Time;
    private String fromLocation;
    private String toLocation;
    private String driver;
    private String mobile;
    private String ScheduledID;
    private String vendorid;
    private String type;
    private String book_code;
    private int start_staus;

    public String getBook_code() {
        return book_code;
    }

    public void setBook_code(String book_code) {
        this.book_code = book_code;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getStart_staus() {
        return start_staus;
    }

    public void setStart_staus(int start_staus) {
        this.start_staus = start_staus;
    }

    public String getVendorid() {
        return vendorid;
    }

    public void setVendorid(String vendorid) {
        this.vendorid = vendorid;
    }

    public String getScheduledID() {
        return ScheduledID;
    }

    public void setScheduledID(String scheduledID) {
        ScheduledID = scheduledID;
    }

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

    public String getTime() {
        return Time;
    }

    public void setTime(String time) {
        Time = time;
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
