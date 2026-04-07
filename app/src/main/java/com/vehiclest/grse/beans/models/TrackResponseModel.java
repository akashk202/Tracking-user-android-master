package com.vehiclest.grse.beans.models;

import com.vehiclest.grse.beans.base.BaseResponseModel;

/**
 * Created by user1 on 03-07-2018.
 */

public class TrackResponseModel extends BaseResponseModel {
    private VendorLocation  vendorLocation;

    public VendorLocation getVendorLocation() {
        return vendorLocation;
    }

    public void setVendorLocation(VendorLocation vendorLocation) {
        this.vendorLocation = vendorLocation;
    }
}
