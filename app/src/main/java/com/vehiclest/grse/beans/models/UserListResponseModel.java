package com.vehiclest.grse.beans.models;

import java.util.List;

/**
 * Created by user1 on 21-06-2018.
 */

public class UserListResponseModel {

    private List<UserListModel> userList;

    public List<UserListModel> getUserList() {
        return userList;
    }

    public void setUserList(List<UserListModel> userList) {
        this.userList = userList;
    }
}
