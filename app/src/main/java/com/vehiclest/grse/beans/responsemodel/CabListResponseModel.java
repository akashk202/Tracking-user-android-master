package com.vehiclest.grse.beans.responsemodel;

import com.vehiclest.grse.beans.base.BaseResponseModel;
import com.vehiclest.grse.beans.models.Vendor;

import java.util.List;

/**
 * Created by user1 on 14-06-2018.
 */

public class CabListResponseModel extends BaseResponseModel {
    private List<Vendor> vendorModel;

    public List<Vendor> getVendorModel() {
        return vendorModel;
    }

    public void setVendorModel(List<Vendor> vendorModel) {
        this.vendorModel = vendorModel;
    }
}
