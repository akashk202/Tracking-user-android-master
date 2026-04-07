package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 03-07-2018.
 */

public class TrackRequestModel implements Serializable {
    private String vendorid;

    public String getVendorid() {
        return vendorid;
    }

    public void setVendorid(String vendorid) {
        this.vendorid = vendorid;
    }
}
