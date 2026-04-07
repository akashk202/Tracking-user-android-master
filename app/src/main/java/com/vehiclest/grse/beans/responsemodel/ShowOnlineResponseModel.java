package com.vehiclest.grse.beans.responsemodel;

import com.vehiclest.grse.beans.base.BaseResponseModel;
import com.vehiclest.grse.beans.models.VendorModel;

import java.util.List;

/**
 * Created by user1 on 04-05-2018.
 */

public class ShowOnlineResponseModel extends BaseResponseModel {
private List<VendorModel> vendorModel;

    public List<VendorModel> getVendorModel() {
        return vendorModel;
    }

    public void setVendorModel(List<VendorModel> vendorModel) {
        this.vendorModel = vendorModel;
    }
}
