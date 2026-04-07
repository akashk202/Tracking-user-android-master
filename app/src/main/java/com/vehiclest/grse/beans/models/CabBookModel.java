package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 22-05-2018.
 */

public class CabBookModel implements Serializable {

    private String userid;
    private BookdataVendorModel vendorModel;
    private BookingModel bookingModel;

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public BookdataVendorModel getVendorModel() {
        return vendorModel;
    }

    public void setVendorModel(BookdataVendorModel vendorModel) {
        this.vendorModel = vendorModel;
    }

    public BookingModel getBookingModel() {
        return bookingModel;
    }

    public void setBookingModel(BookingModel bookingModel) {
        this.bookingModel = bookingModel;
    }
}
