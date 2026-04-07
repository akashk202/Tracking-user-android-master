package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 19-06-2018.
 */

public class TripListRequestModel implements Serializable {

    private String VendorID;
    private String trackID;

    public String getVendorID() {
        return VendorID;
    }

    public void setVendorID(String vendorID) {
        VendorID = vendorID;
    }

    public String getTrackID() {
        return trackID;
    }

    public void setTrackID(String trackID) {
        this.trackID = trackID;
    }
}
