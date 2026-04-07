package com.vehiclest.grse.beans.requestmodel;

import java.io.Serializable;

/**
 * Created by user1 on 14-07-2018.
 */

public class ScheduleCancelRequestModel implements Serializable {
    private  String ScheduledID;

    public String getScheduledID() {
        return ScheduledID;
    }

    public void setScheduledID(String scheduledID) {
        ScheduledID = scheduledID;
    }
}
