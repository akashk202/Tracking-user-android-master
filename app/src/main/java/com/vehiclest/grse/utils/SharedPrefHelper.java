package com.vehiclest.grse.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.vehiclest.grse.AppConstants;

import static android.content.Context.MODE_PRIVATE;

public class SharedPrefHelper {

    private static SharedPrefHelper ourInstance;

    private final SharedPreferences prefs;
    private final SharedPreferences.Editor editor;
    private final String KEY_ISLOGIN = "IsLogin";
    private final String KEY_ISREVIEWED = "IsReviewed";
    private final String KEY_ISNOTIFIED = "IsNotified";


    private SharedPrefHelper(Context context) {

        prefs = context.getSharedPreferences("NFCsharedPref", MODE_PRIVATE);
        editor = prefs.edit();
    }

    public static SharedPrefHelper getInstance(Context context) {

        if (ourInstance == null) {
            ourInstance = new SharedPrefHelper(context);
        }
        return ourInstance;
    }

    public void setIsLogin(boolean isLogin) {
        editor.putBoolean(KEY_ISLOGIN, isLogin);
        editor.commit();
    }

    public boolean getIsLogin() {
        return prefs.getBoolean(KEY_ISLOGIN, false);
    }

    public void setIsReviewed(boolean isReviewed) {
        editor.putBoolean(KEY_ISREVIEWED, isReviewed);
        editor.commit();
    }

    public boolean getIsReviewed() {
        return prefs.getBoolean(KEY_ISREVIEWED, false);
    }

    public void setIsNotified(boolean isNotify) {
        editor.putBoolean(KEY_ISNOTIFIED, isNotify);
        editor.commit();

    }

    public boolean getIsNotified() {
        return prefs.getBoolean(KEY_ISNOTIFIED, false);
    }

    public void getUser() {
        AppConstants.USER_NAME = prefs.getString("name", "User");
        AppConstants.USER_NAME = prefs.getString("num", "123456789");

    }

    public void setUser(String name, String num) {
        editor.putString("name", name);
        editor.commit();
        editor.putString("num", num);
        editor.commit();
    }


}
