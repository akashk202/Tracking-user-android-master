package com.vehiclest.grse.beans.responsemodel;

import com.vehiclest.grse.beans.base.BaseResponseModel;
import com.vehiclest.grse.beans.models.OfficialModel;

import java.util.List;

/**
 * Created by user1 on 11-07-2018.
 */

public class OfficialResponseModel  extends BaseResponseModel {
    private List<OfficialModel> upComing;

    public List<OfficialModel> getUpComing() {
        return upComing;
    }

    public void setUpComing(List<OfficialModel> upComing) {
        this.upComing = upComing;
    }
}

