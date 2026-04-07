package com.vehiclest.grse.beans.requestmodel;

import com.vehiclest.grse.beans.base.BaseRequestModel;
import com.vehiclest.grse.beans.models.ShowOnlineModel;

/**
 * Created by user1 on 04-05-2018.
 */

public class ShowOnlineRequestModel extends BaseRequestModel {
    private ShowOnlineModel showOnlineModel;

    public ShowOnlineModel getShowOnlineModel() {
        return showOnlineModel;
    }

    public void setShowOnlineModel(ShowOnlineModel showOnlineModel) {
        this.showOnlineModel = showOnlineModel;
    }
}
