package com.vehiclest.grse.beans.requestmodel;

import java.io.Serializable;

/**
 * Created by user1 on 25-07-2018.
 */

public class HomePickExceptionRequestModel implements Serializable {
    private String userid;

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }
}