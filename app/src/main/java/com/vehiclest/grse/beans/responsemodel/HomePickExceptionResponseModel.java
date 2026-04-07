package com.vehiclest.grse.beans.responsemodel;

import com.vehiclest.grse.beans.base.BaseResponseModel;
import com.vehiclest.grse.beans.models.HomePickExceptionModel;

import java.util.List;

/**
 * Created by user1 on 25-07-2018.
 */

public class HomePickExceptionResponseModel extends BaseResponseModel {
    private List<HomePickExceptionModel> homePickupUpdates;

    public List<HomePickExceptionModel> getHomePickupUpdates() {
        return homePickupUpdates;
    }

    public void setHomePickupUpdates(List<HomePickExceptionModel> homePickupUpdates) {
        this.homePickupUpdates = homePickupUpdates;
    }
}
