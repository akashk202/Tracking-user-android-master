package com.vehiclest.grse.beans.models;

import java.io.Serializable;

/**
 * Created by user1 on 13-07-2018.
 */

public class PlayerIdArgs implements Serializable {

    private String id;
    private String token;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
