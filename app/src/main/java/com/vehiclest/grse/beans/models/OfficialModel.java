package com.vehiclest.grse.beans.models;

import com.vehiclest.grse.beans.base.BaseResponseModel;

/**
 * Created by user1 on 11-07-2018.
 */

public class OfficialModel extends BaseResponseModel {
    private String tripID;
    private String trackID;
    private String trckUserID;
    private String pickupLocation;
    private String destination;
    private String driver;
    private String driverNumber;
    private String tripStatus;

    public String getTripStatus() {
        return tripStatus;
    }

    public void setTripStatus(String tripStatus) {
        this.tripStatus = tripStatus;
    }

    public String getTripID() {
        return tripID;
    }

    public void setTripID(String tripID) {
        this.tripID = tripID;
    }

    public String getTrackID() {
        return trackID;
    }

    public void setTrackID(String trackID) {
        this.trackID = trackID;
    }

    public String getTrckUserID() {
        return trckUserID;
    }

    public void setTrckUserID(String trckUserID) {
        this.trckUserID = trckUserID;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDriver() {
        return driver;
    }

    public void setDriver(String driver) {
        this.driver = driver;
    }

    public String getDriverNumber() {
        return driverNumber;
    }

    public void setDriverNumber(String driverNumber) {
        this.driverNumber = driverNumber;
    }
}
