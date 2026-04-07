package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 04-05-2018.
 */

public class VendorModel implements Serializable{

   private   String vendorid,name,cabno,rating,distance,TotalSeat,mobileNo;
    private location location;
   private   TrackDataModel TrackData;

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public TrackDataModel getTrackData() {
        return TrackData;
    }

    public void setTrackData(TrackDataModel trackData) {
        TrackData = trackData;
    }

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

    public String getTotalSeat() {
        return TotalSeat;
    }

    public void setTotalSeat(String totalSeat) {
        TotalSeat = totalSeat;
    }

    public location getLocation() {
        return location;
    }

    public void setLocation(location location) {
        this.location = location;
    }


}
