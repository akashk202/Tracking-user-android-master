package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 18-05-2018.
 */

public class TrackDataModel implements Serializable {

    private String trackID,totalSeat,availableSeat;
    private TrackFromModel trackFrom;
    private TrackToModel trackTo;

    public String getTrackID() {
        return trackID;
    }

    public void setTrackID(String trackID) {
        this.trackID = trackID;
    }

    public String getTotalSeat() {
        return totalSeat;
    }

    public void setTotalSeat(String totalSeat) {
        this.totalSeat = totalSeat;
    }

    public String getAvailableSeat() {
        return availableSeat;
    }

    public void setAvailableSeat(String availableSeat) {
        this.availableSeat = availableSeat;
    }

    public TrackFromModel getTrackFrom() {
        return trackFrom;
    }

    public void setTrackFrom(TrackFromModel trackFrom) {
        this.trackFrom = trackFrom;
    }

    public TrackToModel getTrackTo() {
        return trackTo;
    }

    public void setTrackTo(TrackToModel trackTo) {
        this.trackTo = trackTo;
    }
}
