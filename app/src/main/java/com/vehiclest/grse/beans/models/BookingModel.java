package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 04-05-2018.
 */

public class BookingModel implements Serializable {

    private String date;
    private String time;
    private String trackID;
    private String type;
    private String seat;
    private TrackFromModel locationFrom;
    private TrackToModel locationTo;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSeat() {
        return seat;
    }

    public void setSeat(String seat) {
        this.seat = seat;
    }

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

    public String getTrackID() {
        return trackID;
    }

    public void setTrackID(String trackID) {
        this.trackID = trackID;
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
