package com.vehiclest.grse.beans.base;

import java.io.Serializable;

/**
 * Created by user1 on 03-05-2018.
 */

public class BaseResponseModel implements Serializable {
    private String status;
    private String message;
    private int code;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }
}
