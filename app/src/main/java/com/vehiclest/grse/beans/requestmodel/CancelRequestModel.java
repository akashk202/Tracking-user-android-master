package com.vehiclest.grse.beans.requestmodel;

import com.vehiclest.grse.beans.base.BaseRequestModel;
import com.vehiclest.grse.beans.models.CancelModel;

/**
 * Created by user1 on 05-05-2018.
 */

public class CancelRequestModel extends BaseRequestModel {

    private CancelModel cancelModel;


    public CancelModel getCancelModel() {
        return cancelModel;
    }

    public void setCancelModel(CancelModel cancelModel) {
        this.cancelModel = cancelModel;
    }


}
