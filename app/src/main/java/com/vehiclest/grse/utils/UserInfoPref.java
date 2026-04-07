package com.vehiclest.grse.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;

import static android.content.Context.MODE_PRIVATE;

public class UserInfoPref {

    public static final String G_MALE = "M";
    public static final String G_FEMALE = "F";
    public static final String G_OTHER = "O";

    private static UserInfoPref ourInstance;
    private final String USER_NAME = "UserName";
    private final String USER_Email = "UserEmail";
    private final String USER_Mobile = "UserMobile";
    private final String USER_Gender = "UserGender";
    private final String USER_Image = "UserImage";
    private final String USER_Image_Name = "UserImageName";
    private final String USER_Is_Developer = "UserIsDeveloper";
    private SharedPreferences.Editor editor;
    private SharedPreferences prefs;
    public static final String PREF_NAME = "VSTSharedPref";

    private UserInfoPref(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        editor = prefs.edit();
    }

    public static UserInfoPref getInstance(Context context) {
        if (ourInstance == null) {
            ourInstance = new UserInfoPref(context);
        }
        return ourInstance;
    }

    public String getUserName() {
        return prefs.getString(USER_NAME, "User");
    }

    public void setUserName(String name) {
        editor.putString(USER_NAME, name);
        editor.commit();
    }

    public String getUserEmail() {
        return prefs.getString(USER_Email, "email");
    }

    public void setUserEmail(String email) {
        editor.putString(USER_Email, email);
        editor.commit();
    }

    public String getUserMobile() {
        return prefs.getString(USER_Mobile, "");
    }

    public void setUserMobile(String mobile) {
        editor.putString(USER_Mobile, mobile);
        editor.commit();
    }

    public String getUserGender() {
        return prefs.getString(USER_Gender, "M");
    }

    public void setUserGender(String gender) {
        editor.putString(USER_Gender, gender);
        editor.commit();
    }

    public void setUserImage(String base64) {
        editor.putString(USER_Image, base64);
        editor.commit();
    }

    public Bitmap getUSerImage() {
        try {
            byte[] decodedString = Base64.decode(prefs.getString(USER_Image, ""), Base64.DEFAULT);
            return BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
        } catch (Exception e) {

        }
        return null;
    }

    public String getUserImageName() {
        return prefs.getString(USER_Image_Name, "");
    }

    public void setUserImageName(String name) {
        editor.putString(USER_Image_Name, name);
        editor.commit();
    }

    public boolean getIsDeveloper() {
        return prefs.getBoolean(USER_Is_Developer, false);
    }

    public void setIsDeveloper(boolean isDeveloper) {
        editor.putBoolean(USER_Is_Developer, isDeveloper);
        editor.commit();
    }
}
