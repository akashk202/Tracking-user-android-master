package com.vehiclest.grse.beans.requestmodel;

import com.vehiclest.grse.beans.base.BaseRequestModel;
import com.vehiclest.grse.beans.models.RegisterModel;

/**
 * Created by user1 on 03-05-2018.
 */

public class RegisterRequestModel extends BaseRequestModel {
       private RegisterModel registerModel;

    public RegisterModel getRegisterModel() {
        return registerModel;
    }

    public void setRegisterModel(RegisterModel registerModel) {
        this.registerModel = registerModel;
    }
}
