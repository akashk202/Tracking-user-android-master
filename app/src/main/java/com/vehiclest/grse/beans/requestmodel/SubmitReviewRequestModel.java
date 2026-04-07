package com.vehiclest.grse.beans.requestmodel;

import com.vehiclest.grse.beans.base.BaseRequestModel;
import com.vehiclest.grse.beans.models.SubmitReviewModel;

/**
 * Created by user1 on 05-05-2018.
 */

public class SubmitReviewRequestModel extends BaseRequestModel {
    private SubmitReviewModel submitReviewModel;

    public SubmitReviewModel getSubmitReviewModel() {
        return submitReviewModel;
    }

    public void setSubmitReviewModel(SubmitReviewModel submitReviewModel) {
        this.submitReviewModel = submitReviewModel;
    }
}
