package com.vehiclest.grse;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

import java.util.concurrent.TimeUnit;



public class IconRotationHelper {

    public static float ZOOM_LEVEL = 15;
    private boolean isMarkerRotating;
    private LatLng previousLatLng;
    private Marker mMarker;
    private LatLng currentLatLng;
    private float previousBearing = 0;

    public void animateMarker(GoogleMap mMap, double latitude, double longitude, Context context, String type) {
        if (previousLatLng == null) {
            previousLatLng = new LatLng(latitude, longitude);
            MarkerOptions markerOptions = setMarker(type, previousLatLng.latitude, previousLatLng.longitude, "Current position", context);
            mMarker = mMap.addMarker(markerOptions);
//            mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(previousLatLng, 15));
            moveCamera(previousLatLng, mMap);
        } else {
            mMap.clear();
            MarkerOptions markerOptions = setMarkerPrevious(type, previousLatLng.latitude, previousLatLng.longitude, "Current position", context);

            mMarker = mMap.addMarker(markerOptions);

            currentLatLng = new LatLng(latitude, longitude);
            double bearings = getBearingsTo(previousLatLng, currentLatLng);
//                    double bearings = bearingBetweenLocations(previousLatLng, currentLatLng);
//                    rotateMarker(mMarker,(float) bearings,previousBearing);

            float speed = getSpeed(previousLatLng, currentLatLng);
//                    animateMarker(currentLatLng, false);
            if (speed < 10) {
                ZOOM_LEVEL = 17.4f;
            } else if (speed < 20) {
                ZOOM_LEVEL = 17.2f;
            } else if (speed < 30) {
                ZOOM_LEVEL = 17f;
            } else if (speed < 40) {
                ZOOM_LEVEL = 16.5f;
            } else if (speed > 50) {
                ZOOM_LEVEL = 16;
            }
            float dist = getDistance(previousLatLng, currentLatLng);
            if (dist > 2) {
                if (bearings != -1) {
                    rotateMarker444(mMarker, (float) bearings);
                    previousBearing = (float) bearings;
                }
            }
            if (dist > 2) {
                animateMarkerNew(currentLatLng, mMarker);
            }
            moveCamera(currentLatLng, mMap);
            previousLatLng = new LatLng(latitude, longitude);


        }
    }

    private float getDistance(LatLng previous, LatLng current) {
        Location preLoc = new Location(LocationManager.GPS_PROVIDER);
        preLoc.setLatitude(previous.latitude);
        preLoc.setLongitude(previous.longitude);
        Location curLoc = new Location(LocationManager.GPS_PROVIDER);
        curLoc.setLatitude(current.latitude);
        curLoc.setLongitude(current.longitude);

        float distance = preLoc.distanceTo(curLoc);
        if (distance <= 0) {
            return 0;
        }
        return distance;
    }

    private float getSpeed(LatLng previous, LatLng current) {

        Location preLoc = new Location(LocationManager.GPS_PROVIDER);
        preLoc.setLatitude(previous.latitude);
        preLoc.setLongitude(previous.longitude);
        Location curLoc = new Location(LocationManager.GPS_PROVIDER);
        curLoc.setLatitude(current.latitude);
        curLoc.setLongitude(current.longitude);

        float distance = preLoc.distanceTo(curLoc) / 1000;
        if (distance <= 0) {
            return 0;
        }
        float time = getTimeDifference(curLoc.getTime(), preLoc.getTime());

        float speed = (distance / time) * 3600;

        return speed;
    }

    private float getTimeDifference(long current_Time, long last_Time) {


        float diffInMin = 0;
        try {

            long different = current_Time - last_Time;
            diffInMin = (float) TimeUnit.MILLISECONDS.toMillis(different);
            diffInMin = diffInMin / 1000;

            Log.d("Current Date...", "" + current_Time);
            Log.d("Last tap Date...", "" + last_Time);
            Log.d("Differernce Date...", "" + different);
            if (diffInMin <= 0) {
                return 0;
            }
        } catch (Exception e) {
            return 0;
        }
        return diffInMin;


    }

    private float getBearingsTo(LatLng previous, LatLng current) {

        Location preLoc = new Location(LocationManager.GPS_PROVIDER);
        preLoc.setLatitude(previous.latitude);
        preLoc.setLongitude(previous.longitude);
        Location curLoc = new Location(LocationManager.GPS_PROVIDER);
        curLoc.setLatitude(current.latitude);
        curLoc.setLongitude(current.longitude);
        float ber = preLoc.bearingTo(curLoc);

        int dis = (int) preLoc.distanceTo(curLoc);
        if (dis == 0) {
            ber = -1;
        }

        return ber;
    }

    private MarkerOptions setMarker(String type, double latitude, double longitude, String name, Context context) {

        LatLng mLatlng = new LatLng(latitude, longitude);
        Drawable circleDrawable = null;

//        if (type.equals(VSTVendorTypes.Taxi.TYPE_ID) || type.equalsIgnoreCase("Taxi")) {
//            circleDrawable = context.getResources().getDrawable(R.drawable.icon_car_black);
//        } else if (type.equals(VSTVendorTypes.Rickshaw.TYPE_ID) || type.equalsIgnoreCase("Rickshaw")) {
            circleDrawable = context.getResources().getDrawable(R.drawable.icon_car_black);
//        } else {
//            circleDrawable = context.getResources().getDrawable(R.drawable.icon_bus);
//        }
        BitmapDescriptor markerIcon = getMarkerIconFromDrawable(circleDrawable, type);

        MarkerOptions markerOptions = new MarkerOptions().position(mLatlng)
                .title(name)
                .anchor(0.5f, 0.5f)
//                .flat(true)
                .icon(markerIcon);

        return markerOptions;

    }

    private MarkerOptions setMarkerPrevious(String type, double latitude, double longitude, String name, Context context) {

        LatLng mLatlng = new LatLng(latitude, longitude);
        Drawable circleDrawable = null;
//        if (type.equals(VSTVendorTypes.Taxi.TYPE_ID) || type.equalsIgnoreCase("Taxi")) {
            circleDrawable = context.getResources().getDrawable(R.drawable.icon_car_black);
//        } else if (type.equals(VSTVendorTypes.Rickshaw.TYPE_ID) || type.equalsIgnoreCase("Rickshaw")) {
//            circleDrawable = context.getResources().getDrawable(R.drawable.icon_auto);
//        } else {
//            circleDrawable = context.getResources().getDrawable(R.drawable.icon_bus);
//        }

        BitmapDescriptor markerIcon = getMarkerIconFromDrawable(circleDrawable, type);

        MarkerOptions markerOptions = new MarkerOptions().position(mLatlng)
                .title(name)
                .anchor(0.5f, 0.5f)
//                .flat(true)
                .rotation(previousBearing)
                .icon(markerIcon);

        return markerOptions;

    }

    private BitmapDescriptor getMarkerIconFromDrawable(Drawable drawable, String type) {
        int width;
        int height;
//        if (type.equals(VSTVendorTypes.Tourist_Agents.TYPE_ID)) {
            width = 100;
            height = 100;
//        } else {
//            width = 100;
//            height = 100;
//        }

        Canvas canvas = new Canvas();
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
//        Bitmap bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        canvas.setBitmap(bitmap);
        drawable.setBounds(0, 0, width, height);
//        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return BitmapDescriptorFactory.fromBitmap(bitmap);
    }

    private interface LatLngInterpolatorNew {
        LatLng interpolate(float fraction, LatLng a, LatLng b);

        class LinearFixed implements LatLngInterpolatorNew {
            @Override
            public LatLng interpolate(float fraction, LatLng a, LatLng b) {
                double lat = (b.latitude - a.latitude) * fraction + a.latitude;
                double lngDelta = b.longitude - a.longitude;
                // Take the shortest path across the 180th meridian.
                if (Math.abs(lngDelta) > 180) {
                    lngDelta -= Math.signum(lngDelta) * 360;
                }
                double lng = lngDelta * fraction + a.longitude;
                return new LatLng(lat, lng);
            }
        }
    }

    private void animateMarkerNew(final LatLng destination, final Marker marker) {

        if (marker != null) {


            final LatLng startPosition = marker.getPosition();
            final LatLng endPosition = new LatLng(destination.latitude, destination.longitude);
//            moveCamera(endPosition);

            final float startRotation = marker.getRotation();
            final LatLngInterpolatorNew latLngInterpolator = new LatLngInterpolatorNew.LinearFixed();

            ValueAnimator valueAnimator = ValueAnimator.ofFloat(0, 1);
            valueAnimator.setDuration(4900); // duration 1 second
            valueAnimator.setInterpolator(new LinearInterpolator());
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator animation) {
                    try {
                        float v = animation.getAnimatedFraction();
                        LatLng newPosition = latLngInterpolator.interpolate(v, startPosition, endPosition);
                        marker.setPosition(newPosition);

//                        double bearings = getBearing(startPosition, new LatLng(destination.getLatitude(), destination.getLongitude()));
//                        rotateMarker222(mMarker, (float) bearings);

//                        marker.setRotation(bearings);
                    } catch (Exception ex) {
                        //I don't care atm..
                    }
                }
            });
            valueAnimator.addListener(new AnimatorListenerAdapter() {
                @Override
                public void onAnimationEnd(Animator animation) {
                    super.onAnimationEnd(animation);

                    // if (mMarker != null) {
                    // mMarker.remove();
                    // }
                    // mMarker = googleMap.addMarker(new MarkerOptions().position(endPosition).icon(BitmapDescriptorFactory.fromResource(R.drawable.icon_car)));

                }
            });
            valueAnimator.start();
        }
    }

    private void moveCamera(LatLng endPosition, GoogleMap mMap) {

        double lat = endPosition.latitude - 0.00050;

        if (ZOOM_LEVEL <= 16.5) {
            lat = endPosition.latitude - 0.00180;
        }
        LatLng latLng = new LatLng(lat, endPosition.longitude);

        mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, ZOOM_LEVEL), 1000, new GoogleMap.CancelableCallback() {
            @Override
            public void onFinish() {

            }

            @Override
            public void onCancel() {

            }
        });

    }

    private void rotateMarker333(final Marker marker, final float toRotation) {
        if (!isMarkerRotating) {
            isMarkerRotating = true;
            final Handler handler = new Handler();
            final long start = SystemClock.uptimeMillis();
            final float startRotation = marker.getRotation();
            final long duration = 700;
            float deltaRotation = Math.abs(toRotation - startRotation) % 360;
            final float rotation = (deltaRotation > 180 ? 360 - deltaRotation : deltaRotation) *
                    ((toRotation - startRotation >= 0 && toRotation - startRotation <= 180)
                            || (toRotation - startRotation <= -180 && toRotation
                            - startRotation >= -360) ? 1 : -1);

            final LinearInterpolator interpolator = new LinearInterpolator();
            handler.post(new Runnable() {
                @Override
                public void run() {
                    long elapsed = SystemClock.uptimeMillis() - start;
                    float t = interpolator.getInterpolation((float) elapsed / duration);
                    marker.setRotation((startRotation + t * rotation) % 360);
                    if (t < 1.0) {
                        // Post again 16ms later.
                        handler.postDelayed(this, 16);
                    } else {
                        isMarkerRotating = false;
                    }
                }
            });
        }
    }

    private void rotateMarker444(final Marker marker, final float toRotation) {
        if (!isMarkerRotating) {
            final Handler handler = new Handler();
            final long start = SystemClock.uptimeMillis();
            final float startRotation = marker.getRotation();
            final long duration = 500;
            final Interpolator interpolator = new LinearInterpolator();

            handler.post(new Runnable() {
                @Override
                public void run() {
                    isMarkerRotating = true;

                    long elapsed = SystemClock.uptimeMillis() - start;
                    float t = interpolator.getInterpolation((float) elapsed / duration);

                    float rot = t * toRotation + (1 - t) * startRotation;

                    float bearing = -rot > 180 ? rot / 2 : rot;

                    marker.setRotation(bearing);

                    if (t < 1.0) {
                        // Post again 16ms later.
                        handler.postDelayed(this, 16);
                    } else {
                        isMarkerRotating = false;
                    }
                }
            });
        }
    }

}
