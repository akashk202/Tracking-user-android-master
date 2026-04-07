package com.vehiclest.grse.beans.responsemodel;

import com.vehiclest.grse.beans.base.BaseResponseModel;
import com.vehiclest.grse.beans.models.UpcomingModel;

import java.util.List;

/**
 * Created by user1 on 05-05-2018.
 */

public class UpcomingResponseModel extends BaseResponseModel {
    private List<UpcomingModel> upComing;

    public List<UpcomingModel> getUpComing() {
        return upComing;
    }

    public void setUpComing(List<UpcomingModel> upComing) {
        this.upComing = upComing;
    }
}
