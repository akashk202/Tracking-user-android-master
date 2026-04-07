package com.vehiclest.grse;

import android.content.Context;
import android.os.Handler;
import android.widget.RelativeLayout;
import android.widget.Toast;

import com.google.android.gms.maps.SupportMapFragment;

import java.util.ArrayList;


public class AppConstants {
    public static String APP_NAME = " GRSE CAB";
    public static String USER_NAME = "User";
    public static String USER_MOB = "123456789";
    public  static  String USERF="User";
    public  static  String VENDOR="Vendor";
    // Location updates intervals
    public static int UPDATE_INTERVAL = 3000; // 3 sec
    public static int FATEST_INTERVAL = 3000; // 5 sec
    public static int DISPLACEMENT = 10; // 10 meters
    public static String HOMEPICK = "HOMEPICK"; // 10 meters
    public static String TRAVEL_ALLOWANCE = "TRAVEL_ALLOWANCE"; // 10 meters
    public static String TRIPTYPE = "ONEWAY"; // 10 meters
    public static String TRACKING_START = "TRACKING_START"; // 10 meters
    public static String TRACKING_STOP = "TRACKING_STOP"; // 10 meters
    public static ArrayList<Double> EXTENDEDKMS=new ArrayList<>();
    public static SupportMapFragment MsupportMapFragment;
    public static RelativeLayout MmapContainer;
    private static RelativeLayout mOverMapContainer;
    public static TrackDriverActivity trackDriverActivity;
    public static MainActivity mainActivity;



    public static void showToast(Context context, String msg, int miliSec) {
        final Toast toast = Toast.makeText(context, msg, Toast.LENGTH_SHORT);
        toast.show();
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                toast.cancel();
            }
        }, miliSec);
    }
    public static RelativeLayout getMmapContainer() {
        return MmapContainer;
    }

    public static void setMmapContainer(RelativeLayout mmapContainer) {
        MmapContainer = mmapContainer;
    }

    public static SupportMapFragment getSupportMapFragment() {
        return MsupportMapFragment;
    }

    public static void setSupportMapFragment(SupportMapFragment supportMapFragment) {
        MsupportMapFragment = supportMapFragment;
    }

    public static RelativeLayout getOverMapContainer() {
        return mOverMapContainer;
    }

    public static void setOverMapContainer(RelativeLayout overMapContainer) {
        mOverMapContainer = overMapContainer;
    }


}
