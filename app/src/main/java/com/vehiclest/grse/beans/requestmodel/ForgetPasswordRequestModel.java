package com.vehiclest.grse.beans.requestmodel;

import com.vehiclest.grse.beans.base.BaseRequestModel;
import com.vehiclest.grse.beans.models.ForgetPasswordModel;

/**
 * Created by user1 on 17-05-2018.
 */

public class ForgetPasswordRequestModel extends BaseRequestModel {
    private ForgetPasswordModel forgetPasswordModel;

    public ForgetPasswordModel getForgetPasswordModel() {
        return forgetPasswordModel;
    }

    public void setForgetPasswordModel(ForgetPasswordModel forgetPasswordModel) {
        this.forgetPasswordModel = forgetPasswordModel;
    }
}
