package com.vehiclest.grse.beans.responsemodel;

import com.vehiclest.grse.beans.base.BaseResponseModel;
import com.vehiclest.grse.beans.models.UserModel;

/**
 * Created by user1 on 03-05-2018.
 */

public class LoginResponseModel extends BaseResponseModel {
    private UserModel  userModel;
    private  String firstLogin;
    private  String HomePickup;
    private  String travel_allowance;


    public String getTravel_allowance() {
        return travel_allowance;
    }

    public void setTravel_allowance(String travel_allowance) {
        this.travel_allowance = travel_allowance;
    }

    public String getHomePickup() {
        return HomePickup;
    }

    public void setHomePickup(String homePickup) {
        HomePickup = homePickup;
    }

    public String getFirstLogin() {
        return firstLogin;
    }

    public void setFirstLogin(String firstLogin) {
        this.firstLogin = firstLogin;
    }

    public UserModel getUserModel() {
        return userModel;
    }

    public void setUserModel(UserModel userModel) {
        this.userModel = userModel;
    }
}
