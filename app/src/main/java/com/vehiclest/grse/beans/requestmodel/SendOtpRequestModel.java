package com.vehiclest.grse.beans.requestmodel;

import com.vehiclest.grse.beans.base.BaseRequestModel;
import com.vehiclest.grse.beans.models.SendOtpModel;

/**
 * Created by user1 on 03-05-2018.
 */

public class SendOtpRequestModel extends BaseRequestModel {
    private SendOtpModel sendOtpModel;

    public SendOtpModel getSendOtpModel() {
        return sendOtpModel;
    }

    public void setSendOtpModel(SendOtpModel sendOtpModel) {
        this.sendOtpModel = sendOtpModel;
    }
}
