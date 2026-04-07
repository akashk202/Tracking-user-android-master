package com.vehiclest.grse.beans.responsemodel;

import com.vehiclest.grse.beans.base.BaseResponseModel;
import com.vehiclest.grse.beans.models.HomePickDropUserModel;

import java.util.List;

/**
 * Created by user1 on 25-07-2018.
 */

public class HomePickDropResponseModel extends BaseResponseModel {
    private List<HomePickDropUserModel> data;

    public List<HomePickDropUserModel> getData() {
        return data;
    }

    public void setData(List<HomePickDropUserModel> data) {
        this.data = data;
    }
}
