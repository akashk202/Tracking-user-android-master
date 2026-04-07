package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 21-05-2018.
 */

public class ShowOnline implements Serializable{

    private String userid;
    private location location_from;
    private location location_to;
    private String seat;
    private String type;

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public location getLocation_from() {
        return location_from;
    }

    public void setLocation_from(location location_from) {
        this.location_from = location_from;
    }

    public location getLocation_to() {
        return location_to;
    }

    public void setLocation_to(location location_to) {
        this.location_to = location_to;
    }

    public String getSeat() {
        return seat;
    }

    public void setSeat(String seat) {
        this.seat = seat;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
