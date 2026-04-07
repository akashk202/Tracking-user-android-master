package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 02-06-2018.
 */

public class ScheduledModel implements Serializable {

    private String date;
    private String time;
    private TrackFromModel locationFrom;
    private TrackToModel locationTo;

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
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
