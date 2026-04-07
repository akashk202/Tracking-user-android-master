package com.vehiclest.grse.loc;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;

import androidx.core.app.ActivityCompat;

import com.vehiclest.grse.AppConstants;

import java.text.DateFormat;
import java.util.Date;

public class LocationHelper implements LocationListener {

    private final long TIME_INTERVAL = 1000;
    private final long DISTANCE_METER = 0;
    private Context mContext;
    private String bestProvider;
    private LocationManager locationManager;
    private boolean gpsEnabled;
    private boolean networkEnabled;
    private boolean displayed = false;
    private LocationChangeListner listner = null;

    public LocationHelper(Context context) {
        mContext = context;
        locationManager = (LocationManager) mContext.getSystemService(Context.LOCATION_SERVICE);

        gpsEnabled = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER);
        networkEnabled = locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER);

        Criteria criteria = new Criteria();
        criteria.setAccuracy(Criteria.ACCURACY_FINE);
        bestProvider = locationManager.getBestProvider(criteria, true);

        Log.d("BestProvider", bestProvider);

        if (ActivityCompat.checkSelfPermission(mContext, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(mContext, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) ) {
            locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER,
                    TIME_INTERVAL,
                    DISTANCE_METER, this);
        }
//        locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER,
//                TIME_INTERVAL,
//                DISTANCE_METER, this);

        if (locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)) {
            locationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER,
                    TIME_INTERVAL,
                    DISTANCE_METER, this);
        }
    }

    public Location lastKnowLocation() {

        if (ActivityCompat.checkSelfPermission(mContext, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(mContext, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return null;
        }
        Location gpsLocation = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
        Location networkLocation = locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);

        if (gpsLocation == null) {
            if (networkLocation == null) {

            } else {
                //   onLocationChanged(networkLocation);
                return networkLocation;
            }
        } else {
            //   onLocationChanged(gpsLocation);
            return gpsLocation;
        }

        return null;
    }

    @Override
    public void onLocationChanged(Location location) {
        String mLastUpdateTime = DateFormat.getTimeInstance().format(new Date());
        String result = "At Time: " + mLastUpdateTime + "\n" +
                "Latitude: " + location.getLatitude() + "\n" +
                "Longitude: " + location.getLongitude() + "\n" +
                "Accuracy: " + location.getAccuracy() + "\n" +
                "Provider: " + location.getProvider();
        Log.e("LocationChanged", result);
        if (listner != null) {
            listner.onLocationChanged(location);
        }
    }

    @Override
    public void onStatusChanged(String provider, int status, Bundle extras) {
        Log.d("OnStatusChanged", " " + provider + " Status :" + status);
    }

    @Override
    public void onProviderEnabled(String provider) {
        Log.d("onProviderEnabled", " " + provider);
        displayed = false;

    }

    @Override
    public void onProviderDisabled(String provider) {
        Log.d("onProviderDiasbled", " " + provider);
        if (displayed == false) {
            displayed = true;
//            Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
//            mContext.startActivity(intent);
            verifyLocationServices();
//            Toast.makeText(mContext, "Turn On GPS", Toast.LENGTH_SHORT).show();

        }
    }

    private void buildAlertMessageNoGps() {
        final AlertDialog.Builder builder = new AlertDialog.Builder(mContext);
        builder.setMessage("Please Turn on your GPS?")
                .setCancelable(false)
                .setPositiveButton("ok", new DialogInterface.OnClickListener() {
                    public void onClick(@SuppressWarnings("unused") final DialogInterface dialog, @SuppressWarnings("unused") final int id) {
                        mContext.startActivity(new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS));
                    }
                })
                .setNegativeButton("cancel", new DialogInterface.OnClickListener() {
                    public void onClick(final DialogInterface dialog, @SuppressWarnings("unused") final int id) {
                        dialog.cancel();
                    }
                });
        final AlertDialog alert = builder.create();
        alert.show();
    }

    public void setListner(LocationChangeListner listner) {
        this.listner = listner;
    }

    public interface LocationChangeListner {

        void onLocationChanged(Location location);

    }

    private void verifyLocationServices() {
        try {
            final LocationManager manager = (LocationManager) mContext.getSystemService(mContext.LOCATION_SERVICE);

            if (!manager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)) {
                final AlertDialog.Builder builder = new AlertDialog.Builder(mContext);
                builder.setTitle(" ");
                builder.setMessage( AppConstants.APP_NAME+" service requires the location services to be enabled. Please enable GPS in settings.")
                        .setCancelable(false)
                        .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                            public void onClick(final DialogInterface dialog, final int id) {
                                mContext.startActivity(new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS));
                            }
                        });
                final AlertDialog alert = builder.create();
                alert.show();
            }
        } catch (Exception e) {

        }
    }
}
