package com.vehiclest.grse.beans.responsemodel;

import com.vehiclest.grse.beans.base.BaseResponseModel;
import com.vehiclest.grse.beans.models.HomedropModel;
import com.vehiclest.grse.beans.models.HomepickModel;

/**
 * Created by user1 on 06-06-2018.
 */

public class HomeResponseModel extends BaseResponseModel {

    private HomepickModel pickup;
    private HomedropModel drop;


    public HomepickModel getPickup() {
        return pickup;
    }

    public void setPickup(HomepickModel pickup) {
        this.pickup = pickup;
    }

    public HomedropModel getDrop() {
        return drop;
    }

    public void setDrop(HomedropModel drop) {
        this.drop = drop;
    }
}
