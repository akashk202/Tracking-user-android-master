package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 23-07-2018.
 */

public class ReviewRequestModel implements Serializable {
    private String userId;
    private String vendorId;
    private float Rating;
    private String Text;

    public float getRating() {
        return Rating;
    }

    public void setRating(float rating) {
        Rating = rating;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getVendorId() {
        return vendorId;
    }

    public void setVendorId(String vendorId) {
        this.vendorId = vendorId;
    }



    public String getText() {
        return Text;
    }

    public void setText(String text) {
        Text = text;
    }
}
