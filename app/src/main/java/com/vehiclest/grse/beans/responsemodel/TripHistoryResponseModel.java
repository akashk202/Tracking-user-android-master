package com.vehiclest.grse.beans.responsemodel;

import com.vehiclest.grse.beans.base.BaseResponseModel;
import com.vehiclest.grse.beans.models.TripHistoryModel;

import java.util.List;

/**
 * Created by user1 on 05-05-2018.
 */

public class TripHistoryResponseModel extends BaseResponseModel {
    private List<TripHistoryModel> trip_history;

    public List<TripHistoryModel> getTrip_history() {
        return trip_history;
    }

    public void setTrip_history(List<TripHistoryModel> trip_history) {
        this.trip_history = trip_history;
    }
}
