package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 02-06-2018.
 */

public class scheduledTrip implements Serializable {
    private String userid;
    private String type;
    private String totaltime;
    private ScheduledModel scheduledModel;

    public String getTotaltime() {
        return totaltime;
    }

    public void setTotaltime(String totaltime) {
        this.totaltime = totaltime;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public ScheduledModel getScheduledModel() {
        return scheduledModel;
    }

    public void setScheduledModel(ScheduledModel scheduledModel) {
        this.scheduledModel = scheduledModel;
    }
}
