package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 13-09-2018.
 */

public class LostModel implements Serializable {



    private String Type;
    private String Message;

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }

    public String getMessage() {
        return Message;
    }

    public void setMessage(String message) {
        Message = message;
    }
}
