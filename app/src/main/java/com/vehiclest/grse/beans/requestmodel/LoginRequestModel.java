package com.vehiclest.grse.beans.requestmodel;

import com.vehiclest.grse.beans.base.BaseRequestModel;
import com.vehiclest.grse.beans.models.LoginModel;

/**
 * Created by user1 on 03-05-2018.
 */

public class LoginRequestModel extends BaseRequestModel {
    private LoginModel loginModel;

    public LoginModel getLoginModel() {
        return loginModel;
    }

    public void setLoginModel(LoginModel loginModel) {
        this.loginModel = loginModel;
    }
}
