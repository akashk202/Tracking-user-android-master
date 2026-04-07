package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 23-05-2018.
 */

public class UserModel implements Serializable {


    private  String id,Name,EmployerID,MobileNo,Email;




    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getEmployerID() {
        return EmployerID;
    }

    public void setEmployerID(String employerID) {
        EmployerID = employerID;
    }

    public String getMobileNo() {
        return MobileNo;
    }

    public void setMobileNo(String mobileNo) {
        MobileNo = mobileNo;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }
}
