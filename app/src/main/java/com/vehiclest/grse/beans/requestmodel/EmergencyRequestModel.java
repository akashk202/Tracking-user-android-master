package com.vehiclest.grse.beans.requestmodel;

import java.io.Serializable;

/**
 * Created by user1 on 03-07-2018.
 */

public class EmergencyRequestModel implements Serializable {
    private String Type;
    private String TypeID;
    private String place;
    private String latitude;
    private String logitude;

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }

    public String getTypeID() {
        return TypeID;
    }

    public void setTypeID(String typeID) {
        TypeID = typeID;
    }

    public String getPlace() {
        return place;
    }

    public void setPlace(String place) {
        this.place = place;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLogitude() {
        return logitude;
    }

    public void setLogitude(String logitude) {
        this.logitude = logitude;
    }
}
