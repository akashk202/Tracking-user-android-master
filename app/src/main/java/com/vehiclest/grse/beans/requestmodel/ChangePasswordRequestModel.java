package com.vehiclest.grse.beans.requestmodel;

import com.vehiclest.grse.beans.base.BaseRequestModel;
import com.vehiclest.grse.beans.models.ChangePasswordModel;

/**
 * Created by user1 on 17-05-2018.
 */

public class ChangePasswordRequestModel extends BaseRequestModel {
    private ChangePasswordModel changePasswordModel;

    public ChangePasswordModel getChangePasswordModel() {
        return changePasswordModel;
    }

    public void setChangePasswordModel(ChangePasswordModel changePasswordModel) {
        this.changePasswordModel = changePasswordModel;
    }
}
