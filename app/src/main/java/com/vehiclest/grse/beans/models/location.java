package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 21-05-2018.
 */

public class location implements Serializable{


    String latitude,longitude;

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }
}
