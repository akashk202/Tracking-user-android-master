package com.vehiclest.grse.beans.models;

/**
 * Created by user1 on 17-05-2018.
 */

public class ChangePasswordModel {

    private String id;
    private String NewPassword;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNewPassword() {
        return NewPassword;
    }

    public void setNewPassword(String newPassword) {
        NewPassword = newPassword;
    }
}
