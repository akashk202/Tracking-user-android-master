package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 02-06-2018.
 */

public class HomePickDropModel implements Serializable {

    private String userid;
    private String changed_param;
    private String date;
    private String pickStatus;
    private String dropStatus;
    private String cancel_status;
    private HomepickModel homepickModel;

    public String getCancel_status() {
        return cancel_status;
    }

    public void setCancel_status(String cancel_status) {
        this.cancel_status = cancel_status;
    }

    public String getChanged_param() {
        return changed_param;
    }

    public void setChanged_param(String changed_param) {
        this.changed_param = changed_param;
    }

    public String getPickStatus() {
        return pickStatus;
    }

    public void setPickStatus(String pickStatus) {
        this.pickStatus = pickStatus;
    }

    public String getDropStatus() {
        return dropStatus;
    }

    public void setDropStatus(String dropStatus) {
        this.dropStatus = dropStatus;
    }

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public HomepickModel getHomepickModel() {
        return homepickModel;
    }

    public void setHomepickModel(HomepickModel homepickModel) {
        this.homepickModel = homepickModel;
    }
}
