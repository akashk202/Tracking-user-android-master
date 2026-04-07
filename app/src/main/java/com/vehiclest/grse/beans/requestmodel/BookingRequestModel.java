package com.vehiclest.grse.beans.requestmodel;

import com.vehiclest.grse.beans.base.BaseRequestModel;
import com.vehiclest.grse.beans.models.BookingModel;

/**
 * Created by user1 on 04-05-2018.
 */

public class BookingRequestModel extends BaseRequestModel {
    private BookingModel bookingModel;



    public BookingModel getBookingModel() {
        return bookingModel;
    }

    public void setBookingModel(BookingModel bookingModel) {
        this.bookingModel = bookingModel;
    }
}
