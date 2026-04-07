package com.vehiclest.grse.cls;

import android.location.Location;

import android.location.LocationManager;

public class UserLocationManager {

    public static Location CURRENT_FINE_LOCATION;
    public static Location CURRENT_COARSE_LOCATION;

    public static LocationInfo SELECTED_DESTINATION_LOCATION_INFO;
    public static LocationInfo DROP_LOCATION;
    public static LocationInfo MODIFY_PICK;
    public static LocationInfo MODIFY_PICK_DROP;
    public static LocationInfo MODIFY_DROP;
    public static LocationInfo MODIFY_DROP_PICK;
    public static LocationInfo BOTH_PICK;
    public static LocationInfo BOTH_DROP;

    public static LocationInfo SELECTED_DES_CHANGE_LOC_INFO;
    public static LocationInfo SELECTED_LOCATION_INFO;
    public static LocationInfo CURRENT_LOCATION_INFO;
    public static LocationInfo CURRENT_COARSE_LOCATION_INFO;

    public static Location getAvailableLocation() {
        return CURRENT_FINE_LOCATION == null ? CURRENT_COARSE_LOCATION : CURRENT_FINE_LOCATION;
    }

    public static LocationInfo getAvailableLocationInfo() throws NullPointerException {
        //  throw new NullPointerException();

        return CURRENT_LOCATION_INFO == null ? CURRENT_COARSE_LOCATION_INFO : CURRENT_LOCATION_INFO;

    }

    public static float getDistanceOf(LocationInfo conctd_from_loc, LocationInfo conctd_to_loc) {

        Location locFrom = new Location(LocationManager.GPS_PROVIDER);
        locFrom.setLatitude(conctd_from_loc.Latitude);
        locFrom.setLongitude(conctd_from_loc.Longitude);

        Location locTo = new Location(LocationManager.GPS_PROVIDER);
        locTo.setLatitude(conctd_to_loc.Latitude);
        locTo.setLongitude(conctd_to_loc.Longitude);

        return locFrom.distanceTo(locTo)/1000;

    }
}
