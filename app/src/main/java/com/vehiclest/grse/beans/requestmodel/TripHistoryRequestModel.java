package com.vehiclest.grse.beans.requestmodel;

import java.io.Serializable;

/**
 * Created by user1 on 05-05-2018.
 */

public class TripHistoryRequestModel implements Serializable {
    private  String userid,dateFrom,DateTo;

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public String getDateFrom() {
        return dateFrom;
    }

    public void setDateFrom(String dateFrom) {
        this.dateFrom = dateFrom;
    }

    public String getDateTo() {
        return DateTo;
    }

    public void setDateTo(String dateTo) {
        DateTo = dateTo;
    }
}
