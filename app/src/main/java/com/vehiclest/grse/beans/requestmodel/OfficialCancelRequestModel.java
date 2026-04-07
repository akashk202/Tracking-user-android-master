package com.vehiclest.grse.beans.requestmodel;

import java.io.Serializable;

/**
 * Created by user1 on 11-07-2018.
 */

public class OfficialCancelRequestModel implements Serializable {
    private  String tripID,trackID,trckUserID;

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
}
