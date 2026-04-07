package com.vehiclest.grse;

/**
 * Created by user1 on 21-08-2018.
 */

import android.Manifest;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.CountDownTimer;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.material.navigation.NavigationView;
import com.google.gson.Gson;
import com.onesignal.OSNotification;
import com.onesignal.OSNotificationAction;
import com.onesignal.OSNotificationOpenResult;
import com.onesignal.OneSignal;
import com.vehiclest.grse.beans.models.NotificationModel;
import com.vehiclest.grse.beans.models.TrackRequestModel;
import com.vehiclest.grse.beans.models.TrackResponseModel;
import com.vehiclest.grse.beans.models.VendorLocation;
import com.vehiclest.grse.cls.GetGeoAddress;
import com.vehiclest.grse.cls.LocationInfo;
import com.vehiclest.grse.cls.UserLocationManager;
import com.vehiclest.grse.cls.VSTDialogs;
import com.vehiclest.grse.database.TinyDB;
import com.vehiclest.grse.dsgn.CircleImageView;
import com.vehiclest.grse.loc.LocationHelper;
import com.vehiclest.grse.network.ApiClient;
import com.vehiclest.grse.network.ApiInterface;
import com.vehiclest.grse.utils.SharedPrefHelper;
import com.vehiclest.grse.utils.UserInfoPref;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ScheduleTrackDriverActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener,OnMapReadyCallback, View.OnClickListener, GoogleMap.OnInfoWindowClickListener,GoogleApiClient.ConnectionCallbacks,
        GoogleApiClient.OnConnectionFailedListener, LocationListener {

    private GoogleMap mMap;
    TextView ID_TrackInfo_progressText, ID_TrackInfo_DriverName, ID_TrackInfo_Seats, ID_TrackInfo_VehicleNumber, ID_TrackInfo_Distance;
    CardView ID_BidList_Call;
    String NAME;
    String CABNO;
    String RATING;
    String DISTANCE;
    String VENDORID;
    String MOBILENO;
    String type_local;
    NavigationView navigationView;
    String home;
    private RelativeLayout mMapContainer;
    private RelativeLayout mContainer;
    private boolean isLocationMapped = false;
    double LAT;
    private TextView mtoolTitle;
    double LNG;
    double LATITUDE, LONGITUDE,FROMLAT,FROMLONG,TOLAT,TOLONG;
    LinearLayout llMap;
    NotificationModel notificationModel;
    String startStatus, stopStatus, type, typename, message, vendor_id;
    private Marker mTrackIcon;
    private CardView mMyLocation, one_two_ways,pick_setting;
    ApiInterface apiInterface;
    private Marker mUserMarker;
    private CountDownTimer timerCheckUpdates;
    private boolean CAN_CHECK_UPDATES = true;
    private LocationHelper locationHelper;
    //update location

    private final static int PLAY_SERVICES_RESOLUTION_REQUEST = 1000;
    private static final int REQUEST_LOCATION = 0;
    private Location mLastLocation;
    // Google client to interact with Google API
    private GoogleApiClient mGoogleApiClient;
    // boolean flag to toggle periodic location updates
    private boolean mRequestingLocationUpdates = false;
    private LocationRequest mLocationRequest;
    private static final String TAG = "";
    private int markerCount;
    String homepick;
    IconRotationHelper iconRotationHelper;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    Gson gson;
    public static CircleImageView mUserImageView;
    private ImageButton mEditProfile;
    private boolean Nav_IS_Theme = false;
    public static boolean IS_MARKER_DESTINATION;
    private ImageView mManulaIconField, mManulaIconFieldCross;
    public static TextView mtoolTitleMain;
    private DrawerLayout drawer;
    TinyDB tinyDB;
    String from_lat,from_lng,to_lat,to_lng;
    String FROMLOC,TOLOC;
    Button cancel;
    AlertDialog alertDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_schedule_track);
        // initOneSignal();
        SetOneSignal.getInstance(ScheduleTrackDriverActivity.this).initOneSignal();
        // pref = getApplicationContext().getSharedPreferences("Grse", MODE_PRIVATE);



        llMap = (LinearLayout) findViewById(R.id.ll_map_container);
        tinyDB = new TinyDB(getApplicationContext());

        markerCount = 0;
        apiInterface = ApiClient.getClient().create(ApiInterface.class);
        initTimerForUpdateLoc();

        //Check If Google Services Is Available
        if (getServicesAvailable()) {
            // Building the GoogleApi client
            buildGoogleApiClient();
            createLocationRequest();
            //  Toast.makeText(this, "Google Service Is Available!!", Toast.LENGTH_SHORT).show();
        }
        drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        ImageButton drawer_icon = (ImageButton) findViewById(R.id.ID_nav_drawer);
        ImageButton panic_button = (ImageButton) findViewById(R.id.ID_panic_button);

        drawer_icon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drawer.openDrawer(GravityCompat.START);
            }
        });
        panic_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), PanicAct.class));
            }
        });
        navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);
        //timerCheckUpdates.start();
        locationHelper = new LocationHelper(ScheduleTrackDriverActivity.this);
        mtoolTitle = (TextView) findViewById(R.id.ID_title_tool_bar);
        mMapContainer = (RelativeLayout) findViewById(R.id.IDmapContainer);//LinearLayout
        mManulaIconField = (ImageView) findViewById(R.id.ID_Manual_Icon_field);
        mContainer = (RelativeLayout) findViewById(R.id.IDontainer);
//        mMyLocation = (CardView) findViewById(R.id.ID_My_Locaton_Map);
//        mMyLocation.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                refreshToMyLocation();
//            }
//        });
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.ID_track_map);
        mapFragment.getMapAsync(ScheduleTrackDriverActivity.this);

//        CircleImageView circleImageView = (CircleImageView) findViewById(R.id.ID_TrackInfo_driverImage);
//        circleImageView.setImageResource(R.drawable.icon_car_black);

//        ID_TrackInfo_progressText = (TextView) findViewById(R.id.ID_TrackInfo_progressText);
//        ID_TrackInfo_DriverName = (TextView) findViewById(R.id.ID_TrackInfo_DriverName);
//        ID_TrackInfo_Seats = (TextView) findViewById(R.id.ID_TrackInfo_Seats);
//        ID_TrackInfo_VehicleNumber = (TextView) findViewById(R.id.ID_TrackInfo_VehicleNumber);
//        ID_TrackInfo_Distance = (TextView) findViewById(R.id.ID_TrackInfo_Distance);
//        ID_BidList_Call = (CardView) findViewById(R.id.ID_BidList_Call);


//        NAME = getIntent().getStringExtra("name");
//        MOBILENO = getIntent().getStringExtra("mobileNo");
//        CABNO = getIntent().getStringExtra("cabno");
//        RATING = getIntent().getStringExtra("rating");
//        DISTANCE = getIntent().getStringExtra("distance");
//        VENDORID = getIntent().getStringExtra("vendorid");
//        LATITUDE = Double.parseDouble(getIntent().getStringExtra("latitude"));
//        LONGITUDE = Double.parseDouble(getIntent().getStringExtra("longitude"));



        FROMLOC = getIntent().getStringExtra("fromLoc");
        TOLOC = getIntent().getStringExtra("toLoc");


//        TOLAT = Double.parseDouble(getIntent().getStringExtra("tolat"));
//        TOLONG = Double.parseDouble(getIntent().getStringExtra("tolng"));
       VENDORID =getIntent().getStringExtra("vendorid");

//tinyDB.putString("vendorid",VENDORID);



        System.out.println("*******"+FROMLOC);
        System.out.println("*******"+TOLOC);
        System.out.println("*******"+TOLONG);
        System.out.println("*******"+FROMLAT);
        System.out.println("*******"+FROMLONG);

        getLocationFromAddress();
        getLocationToAddress();
//        ID_TrackInfo_progressText.setText(RATING);
//        ID_TrackInfo_DriverName.setText(NAME);
//        ID_TrackInfo_VehicleNumber.setText(CABNO);
//        ID_TrackInfo_Distance.setText(DISTANCE + " km away");
        // findViewById(R.id.ID_BidList_Share).setOnClickListener(this);
        //findViewById(R.id.ID_BidList_Review).setOnClickListener(this);
        //  findViewById(R.id.ID_BidList_Call).setOnClickListener(this);
        // findViewById(R.id.ID_BidList_Cancel).setOnClickListener(this);


//        ID_BidList_Call.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                callTonumber(MOBILENO);
//            }
//        });
        getTrack();


        /////User Information//////
        pref = getApplicationContext().getSharedPreferences("Grse", MODE_PRIVATE);

        home = pref.getString(AppConstants.HOMEPICK, "");
        // LoginResponseModel loginResponseModel = gson.fromJson(home, LoginResponseModel.class);

        if (home != null) {
            if (home.equals("0")) {

                hideItem();




            } else {


                unhideItem();



            }
        }

        TextView userName = (TextView) navigationView.getHeaderView(0).findViewById(R.id.ID_nav_User_Name);
        userName.setText(UserInfoPref.getInstance(ScheduleTrackDriverActivity.this).getUserName());
        TextView userNumber = (TextView) navigationView.getHeaderView(0).findViewById(R.id.ID_nav_User_Number);
        userNumber.setText(UserInfoPref.getInstance(ScheduleTrackDriverActivity.this).getUserMobile());

        mUserImageView = (CircleImageView) navigationView.getHeaderView(0).findViewById(R.id.ID_Nav_User_ImageView);
        mUserImageView.setDrawingCacheEnabled(true);
        mUserImageView.setImageResource(R.drawable.ic_default_avatar);

        mEditProfile = (ImageButton) navigationView.getHeaderView(0).findViewById(R.id.ID_nav_edit_profile);
        mEditProfile.setOnClickListener(this);

        mtoolTitleMain = mtoolTitle;
    }
    private void unhideItem() {
        Menu nav_Menu = navigationView.getMenu();
        nav_Menu.findItem(R.id.nav_homepick_exceptions).setVisible(true);
        nav_Menu.findItem(R.id.nav_homepick_drop).setVisible(true);
    }

    private void hideItem()
    {

        Menu nav_Menu = navigationView.getMenu();
        nav_Menu.findItem(R.id.nav_homepick_exceptions).setVisible(false);
        nav_Menu.findItem(R.id.nav_homepick_drop).setVisible(false);

    }

    private void initTimerForUpdateLoc() {
        timerCheckUpdates = new CountDownTimer(5000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {

            }

            @Override
            public void onFinish() {
                if (CAN_CHECK_UPDATES) {
                    loadDriverLocationonMap();
                } else {
                    try {
                        mTrackIcon.remove();
                    } catch (Exception e) {

                    }
                }
            }
        };
    }


    private void loadDriverLocationonMap() {

        TrackRequestModel trackRequestModel = new TrackRequestModel();
        //  acceptRequestModel.setId(userModel.getId());
        trackRequestModel.setVendorid(VENDORID);


        Call<TrackResponseModel> call = apiInterface.getTrackTrip(trackRequestModel);
        call.enqueue(new Callback<TrackResponseModel>() {
            @Override
            public void onResponse(Call<TrackResponseModel> call, Response<TrackResponseModel> response) {

                if (response.body() != null) {
                    Log.v("TRACKINGGG", new Gson().toJson(response.body()));

                    TrackResponseModel trackResponseModel = response.body();
                    LAT = Double.parseDouble(trackResponseModel.getVendorLocation().getLatitude());
                    LNG = Double.parseDouble(trackResponseModel.getVendorLocation().getLongitude());


                    if (CAN_CHECK_UPDATES) {
                        llMap.setVisibility(View.VISIBLE);
                        getPolyLine();
                        setTrackLocationOnMap(response.body().getVendorLocation());
                        getDriverDetails();
                    } else {
                        try {
                            mTrackIcon.remove();
                        } catch (Exception e) {

                        }


                    }

                }
            }
            // }

            @Override
            public void onFailure(Call<TrackResponseModel> call, Throwable t) {
                // Log error here since request failed
                // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
//                Log.e(TAG, t.toString());
            }
        });


        timerCheckUpdates.start();
    }



    private void getVendorUserPolyLine() {

        LatLng vendor = new LatLng(FROMLAT, FROMLONG);
        LatLng user = new LatLng(TOLAT, TOLONG);

//        MarkerOptions markerOptions = new MarkerOptions();
//        markerOptions.position(orgin);
//        markerOptions.icon(BitmapDescriptorFactory.fromResource(R.drawable.pin));
//        markerOptions.getPosition();
//        mMap.addMarker(markerOptions);



//        MarkerOptions markerOptions = new MarkerOptions();
//        markerOptions.position(vendor);
//        markerOptions.title("User Location");
//        markerOptions.icon(BitmapDescriptorFactory.fromResource(R.drawable.pin));
//        markerOptions.getPosition();
//        mMap.addMarker(markerOptions);


        System.out.println("HHHHHHHHH"+vendor);
        System.out.println("HHHHHHHHH"+user);

        String url = getDirectionsUrl(vendor, user);

        DownloadTask downloadTask = new DownloadTask();

        // Start downloading json data from Google Directions API
        downloadTask.execute(url);
        setLocationMarkerOfRoute(vendor,user);

    }

    private void setLocationMarkerOfRoute(LatLng start, LatLng stop) {
//        LatLng mLatlng1 = new LatLng(start.Latitude, start.Longitude);
//        LatLng mLatlng2 = new LatLng(stop.Latitude, stop.Longitude);
        Drawable circleDrawable1 = getResources().getDrawable(R.drawable.pin);//ic_person_pin_black_24dp}
        Drawable circleDrawable2 = getResources().getDrawable(R.drawable.ic_user_pin_main);//ic_person_pin_black_24dp}

        BitmapDescriptor markerIcon1 = getMarkerIconFromDrawable(circleDrawable1);
        BitmapDescriptor markerIcon2 = getMarkerIconFromDrawable(circleDrawable2);
        if (mMap != null) {
            //  mMap.clear(); remove only user loc
            MarkerOptions markerOptions1 = new MarkerOptions().position(start)
                    .title("Ride from")
                    .snippet(UserLocationManager.SELECTED_LOCATION_INFO.Text)
                    .icon(markerIcon1);
            mMap.addMarker(markerOptions1);
            MarkerOptions markerOptions2 = new MarkerOptions().position(stop)
                    .title("Ride to")
                    .snippet(UserLocationManager.SELECTED_DESTINATION_LOCATION_INFO.Text)
                    .icon(markerIcon2);
            mMap.addMarker(markerOptions2);


        }

    }

    private void setTrackLocationOnMap(VendorLocation trackLocInfo) {
//        if (mTrackIcon == null) {
//            mTrackIcon = mapAct.addMarker(trackLocInfo.Latitude, trackLocInfo.Longitude, trackLocInfo.Text, selectedVendorType);
//        }
//        if (iconRotationHelper == null) {
//            iconRotationHelper = new IconRotationHelper();
//        }
//        if (mapAct.getMap() != null) {
//            iconRotationHelper.animateMarker(mapAct.getMap(), trackLocInfo.Latitude, trackLocInfo.Longitude, mContext, selectedVendorType);
//        }
//        if (menuHolder != null) {
//            menuHolder.setVisibility(View.GONE);
//        }
        BitmapDrawable bitmapdraw = (BitmapDrawable) getResources().getDrawable(R.drawable.icon_car_black);
        Bitmap b = bitmapdraw.getBitmap();
        int height = 50;
        int width = 50;
        Bitmap smallMarker = Bitmap.createScaledBitmap(b, width, height, false);
//        try {
        LatLng latlong = new LatLng(Double.parseDouble(trackLocInfo.getLatitude()), Double.parseDouble(trackLocInfo.getLongitude()));

//        }catch (Exception e){
//
//            LatLng latlong = new LatLng(LATITUDE,LONGITUDE);
//
//        }
        if (mk != null) {
            mk.remove();
        }
        mk = mMap.addMarker(new MarkerOptions().position(new LatLng(Double.parseDouble(trackLocInfo.getLatitude()), Double.parseDouble(trackLocInfo.getLongitude())))
                //.icon(BitmapDescriptorFactory.fromResource(R.drawable.pin3))
                .icon(BitmapDescriptorFactory.fromBitmap((smallMarker))));
        // mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latlong, 16));

        if (iconRotationHelper == null) {
            iconRotationHelper = new IconRotationHelper();
        }

        if (mMap != null) {

            iconRotationHelper.animateMarker(mMap, Double.parseDouble(trackLocInfo.getLatitude()), Double.parseDouble(trackLocInfo.getLongitude()), this, "");
        }
        //  mPickLoc.setVisibility(View.GONE);

        //setTrackInfo


    }



//    private void setTrackLocationOnMap(LocationInfo trackLocInfo) {
//        mTrackIcon = mapAct.addMarker(trackLocInfo.Latitude, trackLocInfo.Longitude, trackLocInfo.Text, SelectedVehicleType);
//        if (mTrackIcon == null) {
//            mTrackIcon = mapAct.addMarker(trackLocInfo.Latitude, trackLocInfo.Longitude, trackLocInfo.Text, SelectedVehicleType);
//        }
//        if (iconRotationHelper == null) {
//            iconRotationHelper = new IconRotationHelper();
//        }
//        if (mMap != null) {
//            iconRotationHelper.animateMarker(mapAct.getMap(), trackLocInfo.Latitude, trackLocInfo.Longitude, mContext, SelectedVehicleType);
//        }
//        if (menuHolder != null) {
//            menuHolder.setVisibility(View.GONE);
//        }        //setTrackInfo
//        // }
//    }


    private void getDriverDetails() {

        TrackRequestModel trackRequestModel = new TrackRequestModel();
        //  acceptRequestModel.setId(userModel.getId());
        trackRequestModel.setVendorid(VENDORID);

        try {

//            Call<TrackResponseModel> call = apiInterface.getTrackTrip(trackRequestModel);
//            call.enqueue(new Callback<TrackResponseModel>() {
//                @Override
//                public void onResponse(Call<TrackResponseModel> call, Response<TrackResponseModel> response) {
//
//                    if (response.body() != null) {
//
//                        TrackResponseModel trackResponseModel=response.body();
//                        LAT= Double.parseDouble(trackResponseModel.getVendorLocation().getLatitude());
//                        LNG= Double.parseDouble(trackResponseModel.getVendorLocation().getLongitude());
//
//
//
//
//
//
//
//                    } else {
//
//                        //     showMessage(response.body().getMessage()+"");
//                    }
//                }
//                // }
//
//                @Override
//                public void onFailure(Call<TrackResponseModel> call, Throwable t) {
//                    // Log error here since request failed
//                    // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
////                Log.e(TAG, t.toString());
//                }
//            });

        } catch (Exception e) {


        }


//            ServiceReqHandler.getVendorInfo(mContext, args, new Handler(new Handler.Callback() {
//                @Override
//                public boolean handleMessage(Message msg) {
//                    Log.d("DriverDetailsResult", "" + msg);
//                    try {
//                        if (msg != null && msg.obj != null) {
//                            String jsonStr = (String) msg.obj;
//                            Log.d("DriverDetailsResult", "Json = " + jsonStr);
//                            loadingScreen.cancelLoading(null);
//                            JSONObject obj = new JSONObject(jsonStr);
//                            VendorTrackInfo objectInfos = new Gson().fromJson(obj.getString("vendor"), VendorTrackInfo.class);
//                            if (objectInfos != null) {
//                                MdlTrackInfo mdlTrackInfo = new MdlTrackInfo(objectInfos.VendorID, objectInfos.IsOnline, objectInfos.Distance, dataModel.get(position).friend_name,
//                                        objectInfos.Name, objectInfos.Model, objectInfos.VehicleNo, objectInfos.ETA, objectInfos.DriverMobile,
//                                        objectInfos.Rating, objectInfos.Image, objectInfos.Latitude, objectInfos.Longitude);
//                                setTrackInfo(mdlTrackInfo);
//                            } else {
//                                Toast.makeText(mContext, "Failed to load Driver Details, please retry", Toast.LENGTH_SHORT).show();
//                            }
//
//                            //   mdlTrackInfo = new MdlTrackInfo(1, true, "3km away", DataModel.get(position).friend_name, DataModel.get(position).driver_name, "Maruthi", "KL 12-3032", "15 minutes", "1231231231", 4.5, R.drawable.test, DataModel.get(position).latitude, DataModel.get(position).longitude);
//
//                            return true;
//
//                        }
//                    } catch (Exception ex) {
//                        Log.e("DriverDetailsResult", "error " + ex);
//                    } finally {
//                    }
//                    loadingScreen.cancelLoading(null);
//                    return false;
//                }
//            }));
//        } catch (Exception ex) {
//            loadingScreen.cancelLoading(null);
//        }

    }

    private void callTonumber(String number) {
        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.fromParts("tel", number, null));
        startActivity(intent);
    }

    private void getTrack() {


//        String user = pref.getString(AppConstants.USERF, "");
//        UserModel userModel = gson.fromJson(user, UserModel.class);

        //    VSTMainLayoutInstance.getOnline();

        TrackRequestModel trackRequestModel = new TrackRequestModel();


        //  acceptRequestModel.setId(userModel.getId());
        trackRequestModel.setVendorid(VENDORID);


        Call<TrackResponseModel> call = apiInterface.getTrackTrip(trackRequestModel);
        call.enqueue(new Callback<TrackResponseModel>() {
            @Override
            public void onResponse(Call<TrackResponseModel> call, Response<TrackResponseModel> response) {

                if (response.body() != null) {

                    TrackResponseModel trackResponseModel = response.body();
                    LAT = Double.parseDouble(trackResponseModel.getVendorLocation().getLatitude());
                    LNG = Double.parseDouble(trackResponseModel.getVendorLocation().getLongitude());


                    // Toast.makeText(getApplicationContext(), response.body().getMessage(), Toast.LENGTH_LONG).show();


                    // VSTMainLayoutInstance.getOnline(acceptResponseModel.getTrackID());


                } else {

                    //     showMessage(response.body().getMessage()+"");
                }
                // getPolyLine();
            }
            // }

            @Override
            public void onFailure(Call<TrackResponseModel> call, Throwable t) {
                // Log error here since request failed
                // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
//                Log.e(TAG, t.toString());
            }
        });
        timerCheckUpdates.start();
    }


    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
//        Location location = UserLocationManager.getAvailableLocation();
//
//        mMap.getUiSettings().setRotateGesturesEnabled(false);
//        mMap.setPadding(0, 0, 0, (int) DiamensionManager.getInstance(TrackDriverActivity.this).convertDpToPixel(80));
//        //  mMap.getUiSettings().setRotateGesturesEnabled(false);
//        mMap.getUiSettings().setCompassEnabled(false);
//        mMap.getUiSettings().setMapToolbarEnabled(false);
//        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//            return;
//        }
////        LAT=location.getLatitude();
////        LNG=location.getLongitude();
//
//        setCurrentLocMarker(LAT,LNG,NAME);

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission
                (this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            return;
        }
        //Uncomment To Show Google Location Blue Pointer
        // mMap.setMyLocationEnabled(true);
    }


    Marker mk = null;

    // Add A Map Pointer To The MAp
    public void addMarker(GoogleMap googleMap, double lat, double lon) {

        if (markerCount == 1) {
            animateMarker(mLastLocation, mk);
        } else if (markerCount == 0) {
            //Set Custom BitMap for Pointer
            int height = 80;
            int width = 45;
            BitmapDrawable bitmapdraw = (BitmapDrawable) getResources().getDrawable(R.mipmap.icon_car);
            Bitmap b = bitmapdraw.getBitmap();
            Bitmap smallMarker = Bitmap.createScaledBitmap(b, width, height, false);
            mMap = googleMap;

            LatLng latlong = new LatLng(LATITUDE, LONGITUDE);
            System.out.println("################################ " + latlong);
            mk = mMap.addMarker(new MarkerOptions().position(new LatLng(LATITUDE, LONGITUDE))
                    //.icon(BitmapDescriptorFactory.fromResource(R.drawable.pin3))
                    .icon(BitmapDescriptorFactory.fromBitmap((smallMarker))));
            mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latlong, 16));

            //Set Marker Count to 1 after first marker is created
            markerCount = 1;

            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                // TODO: Consider calling
                return;
            }
            //mMap.setMyLocationEnabled(true);
            startLocationUpdates();
        }
    }

    public boolean getServicesAvailable() {
        GoogleApiAvailability api = GoogleApiAvailability.getInstance();
        int isAvailable = api.isGooglePlayServicesAvailable(this);
        if (isAvailable == ConnectionResult.SUCCESS) {
            return true;
        } else if (api.isUserResolvableError(isAvailable)) {

            Dialog dialog = api.getErrorDialog(this, isAvailable, 0);
            dialog.show();
        } else {
            //  Toast.makeText(this, "Cannot Connect To Play Services", Toast.LENGTH_SHORT).show();
        }
        return false;
    }

    /**
     * LOCATION LISTENER EVENTS
     */

    @Override
    protected void onStart() {
        super.onStart();
        if (mGoogleApiClient != null) {
            mGoogleApiClient.connect();
        }
//        startLocationUpdates();
    }

    @Override
    protected void onResume() {
        // LocalBroadcastManager.getInstance(this.getApplicationContext()).registerReceiver(mMessageReceiver, new IntentFilter("myFunction"));
        super.onResume();
        SetOneSignal.getInstance(ScheduleTrackDriverActivity.this).setListner(new SetOneSignal.NotificationListner() {
            @Override
            public void onNotificationReceived(String data) {
                Log.d("SignalPayLoad", "" + data);
                String notificationJasion = null;
                notificationJasion = data.toString();

                notificationModel = new Gson().fromJson(notificationJasion, NotificationModel.class);
                Log.v("SCGEDULEDDD", notificationJasion);
                // polyline details


                /////


                startStatus = notificationModel.getStart_status();
                stopStatus = notificationModel.getStop_status();
                type = notificationModel.getType();
                message = notificationModel.getMessage();
                vendor_id = notificationModel.getVendorID();

//            editor = pref.edit();
//            gson = new Gson();
//            editor.putString(AppConstants.TRACKING_START,notificationModel.getStart_status());
//            editor.commit();


                String json = new Gson().toJson(notificationModel);


                if(type.equals("ScheduleTrip")) {
                    typename = "ScheduleTrip";

                }
                Log.v("SCGEDULEDDD", stopStatus);
                //  VSTMainLayoutInstance.getOnline(Integer.parseInt(notificationModel.getTrackID()));


                Intent intent = new Intent("myFunction");
                // add data
                intent.putExtra("value1", startStatus);
                intent.putExtra("value2", stopStatus);
                intent.putExtra("value3", typename);
                intent.putExtra("value4", message);

                if(message.equals("Hi Your Schedule Trip is started")){
                    ScheduleTrackDriverActivity.this.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {


                            AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(ScheduleTrackDriverActivity.this);
                            LayoutInflater inflater = ScheduleTrackDriverActivity.this.getLayoutInflater();
                            View dialogView = inflater.inflate(R.layout.popupdalog, null);
                            dialogBuilder.setView(dialogView);


                            TextView type = (TextView) dialogView.findViewById(R.id.type);
                            final TextView typeMessage = (TextView) dialogView.findViewById(R.id.typeMessage);

                            //  Button accept = (Button) dialogView.findViewById(R.id.accept);
                            cancel = (Button) dialogView.findViewById(R.id.cancel);

                            type.setText(typename + " : ");
                            typeMessage.setText(message);

                            alertDialog = dialogBuilder.create();
                            alertDialog.setCancelable(false);
                            alertDialog.show();
                            cancel.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {


                                    alertDialog.cancel();
                                    // TOLAT,TOLONG;


//                            else{
//                                stopService(new Intent(getApplicationContext(), MyService.class));
//
//
//                                alertDialog.cancel();
//                            }


                                }
                            });

                        }
                    });
                } else if (message.equals("Hi Your Schedule Trip is completed")) {

                    stopService(new Intent(getApplicationContext(), MyService.class));
                    Intent intent1 = new Intent(ScheduleTrackDriverActivity.this, MainActivity.class);
                    startActivity(intent1);
                    finish();
                } else {

                    // clearMap();

                    //getPolyLine();


//                    LATITUDE =FROMLAT;
//                    LONGITUDE =FROMLONG;
//                    FROMLAT =TOLAT;
//                    FROMLONG =TOLONG;

//
//

                }







//                LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(intent);
//
//
//                String customKey;
//
//
//                Log.i("OneSignalExample", "NotificationID received: " + notificationID);
//
//                if (data != null) {
//                    customKey = data.optString("customkey", null);
//
//                    if (customKey != null)
//                        Log.i("OneSignalExample", "customkey set with value: " + customKey);
//                }

            }

        });

        getServicesAvailable();

        // Resuming the periodic location updates
        if (mGoogleApiClient.isConnected() && mRequestingLocationUpdates) {
            startLocationUpdates();
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (mGoogleApiClient.isConnected()) {
            mGoogleApiClient.disconnect();
        }
    }

    @Override
    protected void onPause() {
       // LocalBroadcastManager.getInstance(this.getApplicationContext()).unregisterReceiver(mMessageReceiver);
        super.onPause();
    }

    //Method to display the location on UI
    private void displayLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // TODO: Consider calling
            // Check Permissions Now
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    REQUEST_LOCATION);
        } else {


            mLastLocation = LocationServices.FusedLocationApi
                    .getLastLocation(mGoogleApiClient);

            if (mLastLocation != null) {
                double latitude = mLastLocation.getLatitude();
                double longitude = mLastLocation.getLongitude();
                String loc = "" + latitude + " ," + longitude + " ";
                System.out.println("$$$$$$$$$$$$$ " + loc);
                //  Toast.makeText(this,loc, Toast.LENGTH_SHORT).show();

                //Add pointer to the map at location
                addMarker(mMap, latitude, longitude);


            } else {

                //  Toast.makeText(this, "Couldn't get the location. Make sure location is enabled on the device", Toast.LENGTH_SHORT).show();
            }
        }
    }


    // Creating google api client object
    protected synchronized void buildGoogleApiClient() {
        mGoogleApiClient = new GoogleApiClient.Builder(this)
                .addConnectionCallbacks(this)
                .addOnConnectionFailedListener(this)
                .addApi(LocationServices.API).build();
    }

    //Creating location request object
    protected void createLocationRequest() {
        mLocationRequest = new LocationRequest();
        mLocationRequest.setInterval(AppConstants.UPDATE_INTERVAL);
        mLocationRequest.setFastestInterval(AppConstants.FATEST_INTERVAL);
        mLocationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        mLocationRequest.setSmallestDisplacement(AppConstants.DISPLACEMENT);
    }


    //Starting the location updates
    protected void startLocationUpdates() {

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission
                (this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            // Check Permissions Now
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    REQUEST_LOCATION);
        } else {
            LocationServices.FusedLocationApi.requestLocationUpdates(
                    mGoogleApiClient, mLocationRequest, this);
        }
    }

    //Stopping location updates
    protected void stopLocationUpdates() {
        LocationServices.FusedLocationApi.removeLocationUpdates(
                mGoogleApiClient, this);
    }

    /**
     * Google api callback methods
     */
    @Override
    public void onConnectionFailed(ConnectionResult result) {
        Log.i(TAG, "Connection failed: ConnectionResult.getErrorCode() = "
                + result.getErrorCode());
    }

    @Override
    public void onConnected(Bundle arg0) {

        // Once connected with google api, get the location
        displayLocation();

        if (mRequestingLocationUpdates) {
            startLocationUpdates();
        }
    }

    @Override
    public void onConnectionSuspended(int arg0) {
        mGoogleApiClient.connect();
    }


    public void onLocationChanged(Location location) {
        // Assign the new location
        mLastLocation = location;

        //  Toast.makeText(getApplicationContext(), "Location changed!", Toast.LENGTH_SHORT).show();

        // Displaying the new location on UI
        displayLocation();
    }


    public static void animateMarker(final Location destination, final Marker marker) {
        if (marker != null) {
            final LatLng startPosition = marker.getPosition();
            final LatLng endPosition = new LatLng(destination.getLatitude(), destination.getLongitude());

            final float startRotation = marker.getRotation();

            final LatLngInterpolator latLngInterpolator = new LatLngInterpolator.LinearFixed();
            ValueAnimator valueAnimator = ValueAnimator.ofFloat(0, 1);
            valueAnimator.setDuration(1000); // duration 1 second
            valueAnimator.setInterpolator(new LinearInterpolator());
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator animation) {
                    try {
                        float v = animation.getAnimatedFraction();
                        LatLng newPosition = latLngInterpolator.interpolate(v, startPosition, endPosition);
                        marker.setPosition(newPosition);
                        marker.setRotation(computeRotation(v, startRotation, destination.getBearing()));
                    } catch (Exception ex) {
                        // I don't care atm..
                    }
                }
            });

            valueAnimator.start();
        }
    }

    private static float computeRotation(float fraction, float start, float end) {
        float normalizeEnd = end - start; // rotate start to 0
        float normalizedEndAbs = (normalizeEnd + 360) % 360;

        float direction = (normalizedEndAbs > 180) ? -1 : 1; // -1 = anticlockwise, 1 = clockwise
        float rotation;
        if (direction > 0) {
            rotation = normalizedEndAbs;
        } else {
            rotation = normalizedEndAbs - 360;
        }

        float result = fraction * rotation + start;
        return (result + 360) % 360;
    }

    @Override
    public void onInfoWindowClick(Marker marker) {
        //  Toast.makeText(this, marker.getTitle(), Toast.LENGTH_LONG).show();
    }

    @Override
    public boolean onNavigationItemSelected(MenuItem item) {
        // Handle navigation view item clicks here.
        int id = item.getItemId();
        mtoolTitle.setText(item.getTitle());
        // closeWhereToGo();


        switch (id) {
            case R.id.nav_home_id:
                // nav_home();
                Intent intent=new Intent(ScheduleTrackDriverActivity.this,MainActivity.class);
                startActivity(intent);
                finish();

                break;
            case R.id.nav_scheduled_trip_id:
                mMapContainer.setVisibility(View.GONE);
                mContainer.setVisibility(View.VISIBLE);
                UpcomingFragment fragmentMyBids = new UpcomingFragment();
                getFragmentManager().beginTransaction().replace(R.id.IDontainer, fragmentMyBids, "fragment").commit();


                break;

            case R.id.nav_my_bids_id:
                mMapContainer.setVisibility(View.GONE);
                mContainer.setVisibility(View.VISIBLE);
                TripHistory fragmentMyBidss = new TripHistory();
                getFragmentManager().beginTransaction().replace(R.id.IDontainer, fragmentMyBidss, "fragment").commit();

                break;

            case R.id.nav_official:
                mMapContainer.setVisibility(View.GONE);
                mContainer.setVisibility(View.VISIBLE);
                OfficialHistory fragmentMyBids1 = new OfficialHistory();
                getFragmentManager().beginTransaction().replace(R.id.IDontainer, fragmentMyBids1, "fragment").commit();

                break;
            case R.id.nav_homepick_exceptions:


                mMapContainer.setVisibility(View.GONE);
                mContainer.setVisibility(View.VISIBLE);
                HomePickExceptionList homePickExceptionList = new HomePickExceptionList();
                getFragmentManager().beginTransaction().replace(R.id.IDontainer, homePickExceptionList, "fragment").commit();

                break;

            case R.id. nav_homepick_drop:


                mMapContainer.setVisibility(View.GONE);
                mContainer.setVisibility(View.VISIBLE);
                HomePickDropList homePickDropList = new HomePickDropList();
                getFragmentManager().beginTransaction().replace(R.id.IDontainer, homePickDropList, "fragment").commit();

                break;



            case R.id.nav_sign_out_id:
                new VSTDialogs(ScheduleTrackDriverActivity.this, (ViewGroup) getWindow().getDecorView().getRootView()).showConfirmation("LogOut", "Are you sure to logout ?", new LstnConfirmDialog() {
                    @Override
                    public void onProceed() {
                        SharedPrefHelper.getInstance(ScheduleTrackDriverActivity.this).setIsLogin(false);
                        startActivity(new Intent(ScheduleTrackDriverActivity.this, LoginACt.class));
                        finish();
                    }

                    @Override
                    public void onCanceled() {

                    }
                });
                break;


        }

        checkHasOverMap();

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }
    private void checkHasOverMap() {
        if (!Nav_IS_Theme) {

//            else {
//                AppConstants.HAS_OVER_MAP = false;
//            }

        } else {
            Nav_IS_Theme = false;
        }

    }
    private void closeWhereToGo() {
        IS_MARKER_DESTINATION = false;
//        mSelectedRideTime = "";
//        mSelectedRideDate = "";
        //  rideLaterContainer.setVisibility(View.VISIBLE);
        mManulaIconField.setImageResource(R.drawable.ic_user_pin_main);
//        mManulaIconField.setImageResource(R.drawable.ic_user_pin);
        mMap.clear();//added
        try {
            setCurrentLocMarker(UserLocationManager.SELECTED_LOCATION_INFO.Latitude, UserLocationManager.SELECTED_LOCATION_INFO.Longitude, UserLocationManager.SELECTED_LOCATION_INFO.Text,true);
        } catch (Exception e) {
            e.printStackTrace();
        }
//        rideButonConatiner.startAnimation(AnimationUtils.loadAnimation(MainActivity.this, android.R.anim.fade_out));
//        rideButonConatiner.setVisibility(View.GONE);
        //  searchDestinationName.setText("");
//        vst_menu_container_holder.startAnimation(AnimationUtils.loadAnimation(MainActivity.this, android.R.anim.fade_in));
//        vst_menu_container_holder.setVisibility(View.VISIBLE);
        // mCloseWheretogoContainer.startAnimation(AnimationUtils.loadAnimation(MainActivity.this, R.anim.zoom_in_out));
        //  mWheretogoContainer.setVisibility(View.VISIBLE);
    }

    public void nav_home() {

        refreshToMyLocation();
        mContainer.setVisibility(View.INVISIBLE);
        // mMap.clear();
        mMapContainer.setVisibility(View.VISIBLE);
        //getLastCurrentLocation(true);
        mtoolTitle.setText("" + AppConstants.APP_NAME + "");
        if (!setAccuratePosition(true, true)) {

            if (UserLocationManager.SELECTED_LOCATION_INFO == null) {
                return;
            }
            setCurrentLocMarker(UserLocationManager.SELECTED_LOCATION_INFO.Latitude, UserLocationManager.SELECTED_LOCATION_INFO.Longitude, "",true);

        }
        checkHomeIcons();


    }
    private void checkHomeIcons() {
//        if (AppConstants.IS_MAP_CLEARED) {
//            setNearIcons(AppConstants.nearestIcon);
//            AppConstants.IS_MAP_CLEARED = false;
//        }
    }
    private boolean setAccuratePosition(boolean addMarker, boolean animateCamera) {
        try {
            if (UserLocationManager.CURRENT_FINE_LOCATION != null) {
                //            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(location.getLatitude(),location.getLongitude()),17));
                if (animateCamera) {
                    animateToLocation(UserLocationManager.CURRENT_FINE_LOCATION.getLatitude(), UserLocationManager.CURRENT_FINE_LOCATION.getLongitude());
                }
                if (addMarker) {
                    UserLocationManager.CURRENT_LOCATION_INFO = new LocationInfo(UserLocationManager.CURRENT_FINE_LOCATION.getLatitude(), UserLocationManager.CURRENT_FINE_LOCATION.getLongitude(), "My location");
                    UserLocationManager.SELECTED_LOCATION_INFO = UserLocationManager.CURRENT_LOCATION_INFO;
                    setCurrentLocMarker(UserLocationManager.CURRENT_FINE_LOCATION.getLatitude(), UserLocationManager.CURRENT_FINE_LOCATION.getLongitude(), "Vishnu", false);
                    isLocationMapped = true;
                }
                //  return CURRENT_LOCATION;
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        //  return null;
        return false;
    }
    private void refreshToMyLocation() {

        IS_MARKER_DESTINATION = false;
        mManulaIconField.setImageResource(R.drawable.ic_user_pin_main);
//        mManulaIconField.setImageResource(R.drawable.ic_user_pin);
        mMyLocation.startAnimation(AnimationUtils.loadAnimation(ScheduleTrackDriverActivity.this, R.anim.zoom_in_out));

        Location location = UserLocationManager.getAvailableLocation();
        if (location == null) {
            location = locationHelper.lastKnowLocation();
            if (location != null) {
                UserLocationManager.SELECTED_LOCATION_INFO = new LocationInfo(location.getLatitude(), location.getLongitude(), "");
                UserLocationManager.CURRENT_COARSE_LOCATION = location;
                UserLocationManager.CURRENT_COARSE_LOCATION_INFO = new LocationInfo(location.getLatitude(), location.getLongitude(), "");
                animateToLocation(location.getLatitude(), location.getLongitude());
                setCurrentLocMarker(location.getLatitude(), location.getLongitude(), "", false);
                new GetGeoAddress(ScheduleTrackDriverActivity.this, UserLocationManager.SELECTED_LOCATION_INFO).start();

            }
        } else {
            UserLocationManager.SELECTED_LOCATION_INFO = new LocationInfo(location.getLatitude(), location.getLongitude(), "");
            animateToLocation(location.getLatitude(), location.getLongitude());
            setCurrentLocMarker(location.getLatitude(), location.getLongitude(), "", false);
            new GetGeoAddress(ScheduleTrackDriverActivity.this, UserLocationManager.SELECTED_LOCATION_INFO).start();
        }
        try {
            setMapCabIcons();
        } catch (Exception e) {

        }

    }
    private void setMapCabIcons() {

    }
    private void animateToLocation(double latitude, double longitude) {
        try {
            mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(latitude, longitude), 14), 2000, new GoogleMap.CancelableCallback() {
                @Override
                public void onFinish() {
                    mMap.animateCamera(CameraUpdateFactory.newCameraPosition(new CameraPosition.Builder(mMap.getCameraPosition())
                            .bearing(0)
                            .tilt(60)
                            .build()));
                }

                @Override
                public void onCancel() {

                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private interface LatLngInterpolator {
        LatLng interpolate(float fraction, LatLng a, LatLng b);

        class LinearFixed implements LatLngInterpolator {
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

    public void setCurrentLocMarker(double latitude, double longitude, String name, boolean animate) {
        try {
            mUserMarker.remove();
        } catch (Exception e) {

        }
        String mTitle = name;
        String mSnippet = name;
        LatLng mLatlng = new LatLng(latitude, longitude);
        Drawable circleDrawable;
        if (IS_MARKER_DESTINATION) {
            mTitle = "Ride to";
            circleDrawable = getResources().getDrawable(R.drawable.ic_user_pin_main);//ic_person_pin_black_24dp}
//            circleDrawable = getResources().getDrawable(R.drawable.ic_user_pin_destination);//ic_person_pin_black_24dp}
        } else {
            mTitle = "Ride from";
            circleDrawable = getResources().getDrawable(R.drawable.ic_user_pin_main);//ic_person_pin_black_24dp}
//            circleDrawable = getResources().getDrawable(R.drawable.ic_user_pin);//ic_person_pin_black_24dp}
        }
        BitmapDescriptor markerIcon = getMarkerIconFromDrawable(circleDrawable);
        if (mMap != null) {
            //  mMap.clear(); remove only user loc
            MarkerOptions markerOptions = new MarkerOptions().position(mLatlng)
                    .title(mTitle)
                    .snippet(mSnippet)
                    .icon(markerIcon);
            mUserMarker = mMap.addMarker(markerOptions);


        }
        if (animate) {
            animateToLocation(latitude, longitude);
        }
    }

    private BitmapDescriptor getMarkerIconFromDrawable(Drawable drawable) {
        int width = 50;
        int height = 50;
        Canvas canvas = new Canvas();
        Bitmap bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        canvas.setBitmap(bitmap);
        drawable.setBounds(0, 0, width, height);
        drawable.draw(canvas);
        return BitmapDescriptorFactory.fromBitmap(bitmap);
    }

    @Override
    public void onClick(View v) {
        v.startAnimation(AnimationUtils.loadAnimation(ScheduleTrackDriverActivity.this, R.anim.pulse_short));

    }

    @Override
    public void onBackPressed() {


    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        CAN_CHECK_UPDATES = false;
    }

    public void initOneSignal() {


        OneSignal.startInit(this)
                .autoPromptLocation(true)
                .setNotificationReceivedHandler(new ExampleNotificationReceivedHandler())
                .setNotificationOpenedHandler(new ExampleNotificationOpenedHandler())
                .inFocusDisplaying(OneSignal.OSInFocusDisplayOption.Notification)
                .unsubscribeWhenNotificationsAreDisabled(true)
                .init();

    }

    private class ExampleNotificationReceivedHandler implements OneSignal.NotificationReceivedHandler {
        @Override
        public void notificationReceived(OSNotification notification) {
            JSONObject data = notification.payload.additionalData;
            String notificationID = notification.payload.notificationID;
            String title = notification.payload.title;
            String body = notification.payload.body;

            String a = data.toString();
            String notificationJasion = null;
            try {
                notificationJasion = data.getString("data");

            } catch (JSONException e) {
                e.printStackTrace();
            }

            notificationModel = new Gson().fromJson(notificationJasion, NotificationModel.class);
            Log.v("SCGEDULEDDD", notificationJasion);
            // polyline details


            /////


            startStatus = notificationModel.getStart_status();
            stopStatus = notificationModel.getStop_status();
            type = notificationModel.getType();
            message = notificationModel.getMessage();
            vendor_id = notificationModel.getVendorID();

//            editor = pref.edit();
//            gson = new Gson();
//            editor.putString(AppConstants.TRACKING_START,notificationModel.getStart_status());
//            editor.commit();


            String json = new Gson().toJson(notificationModel);


            if (type.equals("Official")) {
                typename = "Official";

            }

            //  VSTMainLayoutInstance.getOnline(Integer.parseInt(notificationModel.getTrackID()));


            Intent intent = new Intent("myFunction");
            // add data
            intent.putExtra("value1", startStatus);
            intent.putExtra("value2", stopStatus);
            intent.putExtra("value3", typename);
            intent.putExtra("value4", message);

            LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(intent);


            String customKey;


            Log.i("OneSignalExample", "NotificationID received: " + notificationID);

            if (data != null) {
                customKey = data.optString("customkey", null);

                if (customKey != null)
                    Log.i("OneSignalExample", "customkey set with value: " + customKey);
            }

        }

    }


    private class ExampleNotificationOpenedHandler implements OneSignal.NotificationOpenedHandler {
        // This fires when a notification is opened by tapping on it.
        @Override
        public void notificationOpened(OSNotificationOpenResult result) {
            OSNotificationAction.ActionType actionType = result.action.type;
            JSONObject data = result.notification.payload.additionalData;
            String launchUrl = result.notification.payload.launchURL; // update docs launchUrl

            String customKey;
            String openURL = null;
            //  Object activityToLaunch = MainActivity.class;

            if (data != null) {
                customKey = data.optString("customkey", null);
                openURL = data.optString("openURL", null);

                if (customKey != null)
                    Log.i("OneSignalExample", "customkey set with value: " + customKey);

                if (openURL != null)
                    Log.i("OneSignalExample", "openURL to webview with URL value: " + openURL);
            }

            if (actionType == OSNotificationAction.ActionType.ActionTaken) {
                Log.i("OneSignalExample", "Button pressed with id: " + result.action.actionID);
                if (result.action.actionID.equals("id1")) {
                    Log.i("OneSignalExample", "button id called: " + result.action.actionID);
                    //   activityToLaunch = GreenActivity.class;
                } else {
                    Log.i("OneSignalExample", "button id called: " + result.action.actionID);
                }

            }
            // The following can be used to open an Activity of your choice.
            // Replace - getApplicationContext() - with any Android Context.
            // Intent intent = new Intent(getApplicationContext(), YourActivity.class);
            // Intent intent = new Intent(getApplicationContext(), (Class<?>) activityToLaunch);
            // intent.setFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT | Intent.FLAG_ACTIVITY_NEW_TASK);
            //intent.setFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT | Intent.FLAG_ACTIVITY_NEW_TASK);
            //intent.putExtra("openURL", openURL);
            Log.i("OneSignalExample", "openURL = " + openURL);
            // startActivity(intent);
            //startActivity(intent);

            // Add the following to your AndroidManifest.xml to prevent the launching of your main Activity
            //   if you are calling startActivity above.
     /*
        <application ...>
          <meta-data android:name="com.onesignal.NotificationOpened.DEFAULT" android:value="DISABLE" />
        </application>
     */


        }
    }

    private BroadcastReceiver mMessageReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, final Intent intent) {

            if (intent.getAction().equals("myFunction")) {
                // Action 1


                // Extract data included in the Intent
                String t = intent.getStringExtra("value1");
                String t1 = intent.getStringExtra("value2");
                String t2 = intent.getStringExtra("value3");
                String t3 = intent.getStringExtra("value4");


                if (t2.equals("null")) {

                    Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT).show();

                } else {


                    startService(new Intent(getApplicationContext(), MyService.class));
                    AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(ScheduleTrackDriverActivity.this);
                    LayoutInflater inflater = ScheduleTrackDriverActivity.this.getLayoutInflater();
                    View dialogView = inflater.inflate(R.layout.popupdalog, null);
                    dialogBuilder.setView(dialogView);


                    TextView type = (TextView) dialogView.findViewById(R.id.type);
                    final TextView typeMessage = (TextView) dialogView.findViewById(R.id.typeMessage);

                    //  Button accept = (Button) dialogView.findViewById(R.id.accept);
                    Button cancel = (Button) dialogView.findViewById(R.id.cancel);


                    type.setText(t2 + " : ");
                    typeMessage.setText(t3);


                    final AlertDialog alertDialog = dialogBuilder.create();
                    alertDialog.setCanceledOnTouchOutside(false);
                    alertDialog.setCancelable(false);
                    alertDialog.show();


                    cancel.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {

                            pref = getApplicationContext().getSharedPreferences("Grse", MODE_PRIVATE);
                            type_local = pref.getString(AppConstants.TRIPTYPE, "");
                            System.out.println("TTTTTTTTTTTTTTTTT" + type_local);


                            if (typeMessage.getText().equals("Hi Your trip is stopped.")) {
                                if (type_local.equals("one_way")) {
                                    stopService(new Intent(getApplicationContext(), MyService.class));
                                    Intent intent1 = new Intent(ScheduleTrackDriverActivity.this, ReviewAct.class);
                                    intent1.putExtra("vendorID", vendor_id);
                                    startActivity(intent1);
                                    finish();
                                } else if (type_local.equals("two_way")) {
                                    editor = pref.edit();
                                    editor.putString(AppConstants.TRIPTYPE, "one_way");
                                    editor.commit();
                                    stopService(new Intent(getApplicationContext(), MyService.class));
                                    Intent intent = getIntent();
                                    finish();
                                    startActivity(intent);
                                    // alertDialog.cancel();


                                }
                            } else {
                                //   AppConstants.trackDriverActivity.clearMap();

                                //  getPolyLine();
                                stopService(new Intent(getApplicationContext(), MyService.class));
//
//
                                alertDialog.cancel();
                            }
//                            else{
//                                stopService(new Intent(getApplicationContext(), MyService.class));
//
//
//                                alertDialog.cancel();
//                            }


                        }
                    });
                }

            } else {

            }


        }
    };
    public  void  clearMap(){
        mMap.clear();
    }

    public void getPolyLine() {
//        try{
//
//        }catch (Exception e){
//
//        }


        LatLng orgin = new LatLng(Double.valueOf(from_lat),Double.valueOf(from_lng));
        LatLng destination = new LatLng(Double.valueOf(to_lat),Double.valueOf(to_lng));

//        MarkerOptions markerOptions = new MarkerOptions();
//        markerOptions.position(orgin);
//        markerOptions.icon(BitmapDescriptorFactory.fromResource(R.drawable.pin));
//        markerOptions.getPosition();
//        mMap.addMarker(markerOptions);



//        MarkerOptions markerOptions = new MarkerOptions();
//        markerOptions.position(orgin);
//        markerOptions.title("User Location");
//        markerOptions.icon(BitmapDescriptorFactory.fromResource(R.drawable.pin));
//        markerOptions.getPosition();
//        mMap.addMarker(markerOptions);

        System.out.println("^^^^^^^^^^"+orgin);
        System.out.println("^^^^^^^^^^"+destination);

        String url = getDirectionsUrl(orgin, destination);

        DownloadTask downloadTask = new DownloadTask();

        // Start downloading json data from Google Directions API
        downloadTask.execute(url);


    }


    private class DownloadTask extends AsyncTask<String, Void, String> {

        @Override
        protected String doInBackground(String... url) {

            String data = "";

            try {
                data = downloadUrl(url[0]);
            } catch (Exception e) {
                Log.d("Background Task", e.toString());
            }
            return data;
        }

        @Override
        protected void onPostExecute(String result) {
            super.onPostExecute(result);

            ParserTask parserTask = new ParserTask();


            parserTask.execute(result);

        }
    }


    /**
     * A class to parse the Google Places in JSON format
     */
    private class ParserTask extends AsyncTask<String, Integer, List<List<HashMap<String, String>>>> {

        // Parsing the data in non-ui thread
        @Override
        protected List<List<HashMap<String, String>>> doInBackground(String... jsonData) {

            JSONObject jObject;
            List<List<HashMap<String, String>>> routes = null;

            try {
                jObject = new JSONObject(jsonData[0]);
                DirectionsJSONParser parser = new DirectionsJSONParser();

                routes = parser.parse(jObject);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return routes;
        }

        @Override
        protected void onPostExecute(List<List<HashMap<String, String>>> result) {
            ArrayList points = null;
            PolylineOptions lineOptions = null;
            MarkerOptions markerOptions = new MarkerOptions();

            for (int i = 0; i < result.size(); i++) {
                points = new ArrayList();
                lineOptions = new PolylineOptions();

                List<HashMap<String, String>> path = result.get(i);

                for (int j = 0; j < path.size(); j++) {
                    HashMap<String, String> point = path.get(j);

                    double lat = Double.parseDouble(point.get("lat"));
                    double lng = Double.parseDouble(point.get("lng"));
                    LatLng position = new LatLng(lat, lng);

                    points.add(position);
                }

                lineOptions.addAll(points);
                lineOptions.width(12);
                lineOptions.color(Color.BLACK);
                lineOptions.geodesic(true);

            }

// Drawing polyline in the Google Map for the i-th route
            try {
                mMap.addPolyline(lineOptions);
            } catch (Exception e) {

            }

        }
    }

    private String getDirectionsUrl(LatLng origin, LatLng dest) {

        // Origin of route
        String str_origin = "origin=" + origin.latitude + "," + origin.longitude;

        // Destination of route
        String str_dest = "destination=" + dest.latitude + "," + dest.longitude;

        // Sensor enabled
        String sensor = "sensor=false";
        String mode = "mode=driving";
        // Building the parameters to the web service
        String parameters = str_origin + "&" + str_dest + "&" + sensor + "&" + mode;

        // Output format
        String output = "json";

        // Building the url to the web service
        String url = "https://maps.googleapis.com/maps/api/directions/" + output + "?" + parameters+"&key=AIzaSyB0NZG-1R-Pi1T_A2KNsheXK6PwILYMhsY";


        return url;
    }

    /**
     * A method to download json data from url
     */
    private String downloadUrl(String strUrl) throws IOException {
        String data = "";
        InputStream iStream = null;
        HttpURLConnection urlConnection = null;
        try {
            URL url = new URL(strUrl);

            urlConnection = (HttpURLConnection) url.openConnection();

            urlConnection.connect();

            iStream = urlConnection.getInputStream();

            BufferedReader br = new BufferedReader(new InputStreamReader(iStream));

            StringBuffer sb = new StringBuffer();

            String line = "";
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }

            data = sb.toString();

            br.close();

        } catch (Exception e) {
            Log.d("Exception", e.toString());
        } finally {
            iStream.close();
            urlConnection.disconnect();
        }
        return data;
    }

    public void getLocationFromAddress(){

        Geocoder coder = new Geocoder(getApplicationContext());
        try {
            ArrayList<Address> adresses = (ArrayList<Address>) coder.getFromLocationName(FROMLOC, 50);
            for(Address add : adresses){
                double longitude = add.getLongitude();
                double latitude = add.getLatitude();
               from_lat=String.valueOf(latitude);
                from_lng=String.valueOf(longitude);
                System.out.println("FROMM"+latitude);
                System.out.println("FROMM"+longitude);

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void getLocationToAddress(){

        Geocoder coder = new Geocoder(getApplicationContext());
        try {
            ArrayList<Address> adresses = (ArrayList<Address>) coder.getFromLocationName(TOLOC, 50);
            for(Address add : adresses){
                double longitude = add.getLongitude();
                double latitude = add.getLatitude();
                to_lat=String.valueOf(latitude);
                to_lng=String.valueOf(longitude);
                System.out.println("FROMM11"+latitude);
                System.out.println("FROMM11"+longitude);

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

