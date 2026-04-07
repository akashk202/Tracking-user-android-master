package com.vehiclest.grse.beans.responsemodel;

import com.vehiclest.grse.beans.base.BaseResponseModel;
import com.vehiclest.grse.beans.models.RegisterModel;

/**
 * Created by user1 on 03-05-2018.
 */

public class RegisteResponseModel extends BaseResponseModel {
    private RegisterModel registerModel;

    public RegisterModel getRegisterModel() {
        return registerModel;
    }

    public void setRegisterModel(RegisterModel registerModel) {
        this.registerModel = registerModel;
    }
}
