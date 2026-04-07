package com.vehiclest.grse.beans.models;

/**
 * Created by user1 on 05-05-2018.
 */

public class SubmitReviewModel {

    private String rating;
    private String Text;
    private String vendorid;



    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getText() {
        return Text;
    }

    public void setText(String text) {
        Text = text;
    }

    public String getVendorid() {
        return vendorid;
    }

    public void setVendorid(String vendorid) {
        this.vendorid = vendorid;
    }
}
