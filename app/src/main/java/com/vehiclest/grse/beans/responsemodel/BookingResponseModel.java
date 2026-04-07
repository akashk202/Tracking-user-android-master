package com.vehiclest.grse.beans.responsemodel;

import com.vehiclest.grse.beans.base.BaseResponseModel;
import com.vehiclest.grse.beans.models.BookingModel;
import com.vehiclest.grse.beans.models.VendorModel;

/**
 * Created by user1 on 04-05-2018.
 */

public class BookingResponseModel extends BaseResponseModel {
    private VendorModel vendorModel;
    private BookingModel bookingModel;


    public BookingModel getBookingModel() {
        return bookingModel;
    }

    public void setBookingModel(BookingModel bookingModel) {
        this.bookingModel = bookingModel;
    }

    public VendorModel getVendorModel() {
        return vendorModel;
    }

    public void setVendorModel(VendorModel vendorModel) {
        this.vendorModel = vendorModel;
    }
}
