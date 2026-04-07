package com.vehiclest.grse.beans.models;

import com.vehiclest.grse.beans.base.BaseResponseModel;

/**
 * Created by user1 on 21-06-2018.
 */

public class UserListModel extends BaseResponseModel {
    private String Name,MobileNo,bookID;
    private LocationModelFrom locationFrom;
    private LocationModelTo locationTo;

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getMobileNo() {
        return MobileNo;
    }

    public void setMobileNo(String mobileNo) {
        MobileNo = mobileNo;
    }

    public String getBookID() {
        return bookID;
    }

    public void setBookID(String bookID) {
        this.bookID = bookID;
    }

    public LocationModelFrom getLocationFrom() {
        return locationFrom;
    }

    public void setLocationFrom(LocationModelFrom locationFrom) {
        this.locationFrom = locationFrom;
    }

    public LocationModelTo getLocationTo() {
        return locationTo;
    }

    public void setLocationTo(LocationModelTo locationTo) {
        this.locationTo = locationTo;
    }
}
