package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 14-06-2018.
 */

public class Vendor implements Serializable {
    private   String vendorid,name,cabno,rating,distance,mobileNo;
    private location location;

    public String getVendorid() {
        return vendorid;
    }

    public void setVendorid(String vendorid) {
        this.vendorid = vendorid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCabno() {
        return cabno;
    }

    public void setCabno(String cabno) {
        this.cabno = cabno;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getDistance() {
        return distance;
    }

    public void setDistance(String distance) {
        this.distance = distance;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public com.vehiclest.grse.beans.models.location getLocation() {
        return location;
    }

    public void setLocation(com.vehiclest.grse.beans.models.location location) {
        this.location = location;
    }
}
