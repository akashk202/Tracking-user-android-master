package com.vehiclest.grse.network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Created by user1 on 21-05-2018.
 */

public class ApiClient {

  public static final String BASE_URL = "http://grse.vehiclest.com";
//    public static final String BASE_URL = "http://developer.grse.vehiclest.com";
    private static Retrofit retrofit = null;
//    Gson gson = new GsonBuilder()
//            .setLenient()
//            .create();


    public static Retrofit getClient() {
        if (retrofit==null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();



        }
        return retrofit;
    }
}