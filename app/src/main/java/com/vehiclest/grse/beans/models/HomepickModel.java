package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 06-06-2018.
 */

public class HomepickModel implements Serializable {
    private String pickupTime;
    private String dropTime;
    private TrackFromModel locationFrom;
    private TrackToModel locationTo;



    public String getPickupTime() {
        return pickupTime;
    }

    public void setPickupTime(String pickupTime) {
        this.pickupTime = pickupTime;
    }

    public String getDropTime() {
        return dropTime;
    }

    public void setDropTime(String dropTime) {
        this.dropTime = dropTime;
    }

    public TrackFromModel getLocationFrom() {
        return locationFrom;
    }

    public void setLocationFrom(TrackFromModel locationFrom) {
        this.locationFrom = locationFrom;
    }

    public TrackToModel getLocationTo() {
        return locationTo;
    }

    public void setLocationTo(TrackToModel locationTo) {
        this.locationTo = locationTo;
    }
}
