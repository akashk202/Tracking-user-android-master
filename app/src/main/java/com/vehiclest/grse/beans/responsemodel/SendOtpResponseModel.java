package com.vehiclest.grse.beans.responsemodel;

import com.vehiclest.grse.beans.base.BaseResponseModel;
import com.vehiclest.grse.beans.models.RegisterModel;

/**
 * Created by user1 on 03-05-2018.
 */

public class SendOtpResponseModel extends BaseResponseModel {
   private boolean valid;
   private RegisterModel registerModel;

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public RegisterModel getRegisterModel() {
        return registerModel;
    }

    public void setRegisterModel(RegisterModel registerModel) {
        this.registerModel = registerModel;
    }
}

