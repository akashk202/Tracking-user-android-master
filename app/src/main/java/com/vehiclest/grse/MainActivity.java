package com.vehiclest.grse;

import android.Manifest;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Vibrator;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.DatePicker;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextClock;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;


import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.widget.Autocomplete;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.google.android.material.navigation.NavigationView;
import com.google.gson.Gson;
import com.vehiclest.grse.adp.UpcomingListAdapter;
import com.vehiclest.grse.adp.VenderListAdapter;
import com.vehiclest.grse.beans.models.HomeModel;
import com.vehiclest.grse.beans.models.HomePickDropModel;
import com.vehiclest.grse.beans.models.HomepickModel;
import com.vehiclest.grse.beans.models.NotificationModel;
import com.vehiclest.grse.beans.models.ScheduledModel;
import com.vehiclest.grse.beans.models.TrackFromModel;
import com.vehiclest.grse.beans.models.TrackToModel;
import com.vehiclest.grse.beans.models.UserModel;
import com.vehiclest.grse.beans.models.Vendor;
import com.vehiclest.grse.beans.models.VendorModel;
import com.vehiclest.grse.beans.models.location;
import com.vehiclest.grse.beans.models.scheduledTrip;
import com.vehiclest.grse.beans.responsemodel.CabListResponseModel;
import com.vehiclest.grse.beans.responsemodel.HomePickResponseModel;
import com.vehiclest.grse.beans.responsemodel.HomeResponseModel;
import com.vehiclest.grse.beans.responsemodel.ScheduleTripResponseModel;
import com.vehiclest.grse.beans.responsemodel.ServerDateResponseModel;
import com.vehiclest.grse.cls.GetGeoAddress;
import com.vehiclest.grse.cls.HttpConnection;
import com.vehiclest.grse.cls.LocationInfo;
import com.vehiclest.grse.cls.UserLocationManager;
import com.vehiclest.grse.cls.VSTDialogs;
import com.vehiclest.grse.database.TinyDB;
import com.vehiclest.grse.distance.GoogleDirection;
import com.vehiclest.grse.dsgn.CircleImageView;
import com.vehiclest.grse.dsgn.CustomButton;
import com.vehiclest.grse.dsgn.CustomLayoutTabMenu;
import com.vehiclest.grse.loc.LocationFused;
import com.vehiclest.grse.loc.LocationHelper;
import com.vehiclest.grse.network.ApiClient;
import com.vehiclest.grse.network.ApiInterface;
import com.vehiclest.grse.utils.AnimationHelper;
import com.vehiclest.grse.utils.DayTime;
import com.vehiclest.grse.utils.DiamensionManager;
import com.vehiclest.grse.utils.LoadingScreen;
import com.vehiclest.grse.utils.NotificationExtenderBareBonesExample;
import com.vehiclest.grse.utils.PathJSONParser;
import com.vehiclest.grse.utils.SharedPrefHelper;
import com.vehiclest.grse.utils.UserInfoPref;

import org.json.JSONObject;
import org.w3c.dom.Document;

import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener, OnMapReadyCallback, View.OnClickListener, AdapterView.OnItemSelectedListener {

    NotificationExtenderBareBonesExample notificationExtenderBareBonesExample;
    private long ROUTE_DISTANCE = 0;
    public static TextView mtoolTitleMain;
    SharedPreferences pref;
    CardView new_drop, new_drop_pick;
    Gson gson;
    String item;
    SharedPreferences.Editor editor;
    Button OK_DONE;
    String type_local;
    String yesterdayAsString;
    Date tomorrowdrop;
    String newTime;
    String server_day,server_date;
    String tomorrowofficial;
    String start_date, startTime, startDate, compareString;
    String[] startdate;
    TextView got_it, main_pick, main_drops, main_pick_drop, main_drops_pick;
    TextView home_date, home_pickup, home_dropoff, home_picktime, home_droptime, home_success, home_failure;
    TextView sh_source, sh_dest, sh_date, sh_time, sh_success;
    String value;
    String seat, shift_from, shift_time, new_time, shift_lat, shift_lng;
    public static boolean ALERT_INVALID_SHOWN;
    public static TextView searchLocationName;
    public static CircleImageView mUserImageView;
    boolean isCameraMoveStrated = false;
    private RelativeLayout mContainer;
    private RelativeLayout mMapContainer;
    private GoogleMap mMap;
    private boolean canExit = false;
    private LocationHelper locationHelper;
    private TextView mtoolTitle;
    private DrawerLayout drawer;
    private ImageButton mEditProfile;
    private RelativeLayout mMapMenu;
    private RelativeLayout mContainerOverMap;
    private boolean Nav_IS_Theme = false;
    private int PLACE_AUTOCOMPLETE_REQUEST_CODE = 222;
    private LoadingScreen loadingScreen;
    private boolean isSearchActive = false;
    private boolean isLocationMapped = false;
    private RelativeLayout vst_menu_container_holder;
    private ImageView mManulaIconField, mManulaIconFieldCross;
    private Marker mUserMarker;
    private CountDownTimer resetExit;
    private CardView mMyLocation, one_two_ways, pick_setting, pick_setting_drop;
    private boolean EMG_SLIDED;
    private RelativeLayout mMainContainer;
    public static TextView searchDestinationName;
    private LinearLayout ll_drop;
    public static TextView searchDropLocation;
    public static TextView modify_pick_up_location;
    public static TextView modify_pick_up_location_drop;
    public static TextView modify_drop_off_location;
    public static TextView modify_drop_off_location_pick;
    public static TextView both_pick_location;
    public static TextView both_drop_location;
    private CardView mWheretogoContainer, overnight;
    private ImageButton mCloseWheretogoContainer;
    private boolean START_LOC_RESULT = true;
    private boolean MODIFY_RESULT = true;
    private boolean MODIFY_RESULT_PICK = false;
    private boolean DROP_RESULT_PICK = false;
    private boolean DROP_RESULT_DROP = false;
    private boolean DROP_RESULT = true;
    private boolean BOTH_RESULT = true;
    private boolean PICK_DROP_RESULT = true;
    private boolean Pick = true;
    public static boolean IS_MARKER_DESTINATION;
    private LinearLayout rideButonConatiner;
    public static String mSelectedRideTime;
    public static String mSelectedRideDate;
    private Button rideLater;
    private Button rideNow;
    private CardView rideLaterContainer;
    private boolean IS_TODAY = true;
    private boolean mPreparedExit = false;
    private CustomButton menuTaxi, book_ways, ID_RideHome, book_overnight, Shift_extend, ID_Req_Bt_Submit, ID_Req_Bt_Submit1, ID_Req_Bt_Submit3, cancel_pick, cancel_drop, cancel_both;
    private Button buttonOK;
    String ID, homepick, travel_allowance;
    private String selectedplace;
    ApiInterface apiInterface;
    LinearLayout PICK, DROP, BOTH;
    String m_lat, m_lng;
    String home, travel;
    VenderListAdapter venderListAdapter;
    UpcomingListAdapter upcomingListAdapter;
    RecyclerView recyclerView;
    RecyclerView recycler_View;
    Drawable circleDrawable;
    List<scheduledTrip> scheduledTrips;
    String pickupTime, dropTime, from_place, from_lat, from_lng, to_place, to_lat, to_lng, vehicle_id;
    String drop_pickupTime, drop_dropTime, drop_from_place, drop_from_lat, drop_from_lng, drop_to_place, drop_to_lat, drop_to_lng, drop_vehicle_id;
    String vendorid, name, cabno, rating, distance, TotalSeat;
    String trackID, totalSeat, availableSeat;
    String placeName_to, latitude_to, longitude_to;
    String placeName_from, latitude_from, longitude_from;
    double lat;
    double lng;
    LatLng mLatlng;
    String x, y;
    Date previous_time;
    double LATITUDE, LONGITUDE, FROMLAT, FROMLONG, TOLAT, TOLONG;
    CardView pick_card, drop_card, both_pick, both_drop, drop_card_pick;
    LinearLayout pick_date, pick_time, drop_dates, drop_times, both_dates, both_picktime, both_droptime, drop_time_pick;
    String a, b, dest_name, origin_name, start_name;
    BitmapDescriptor markerIcon1;
    List<VendorModel> vendorModel;
    List<Vendor> vendorList;
    CardView searchLocation;
    CardView main_drop;
    String overnight_s1, overnight_s2, official_s1, official_s2;

    private RadioGroup radioGroup, category;
    private RadioButton radioButton1, radioButton2, pick, drops, both;
    private CardView mMapRefresh;
    String selectedSuperStar;
    long total_mins;
    private double exkm;
    String totalTime;
    int selectedRadioButtonID;
    private LinearLayout home_pick;
    Spinner spinner, spinner1, spinner2;
    String selectedRadioButtonText;
    int pickedTime, currentTime;
    Marker marker;
    String formattedDate;
    int result, result1, result2, result3, result4;
    String currentDateTimeString, nextDate, currentDateTimeString1;
    Calendar c;
    String drop, g, h, z, e, modifyPick, f, i, modifyDrop, t, n, bothPick, w, q, bothDrop, modifyPick_drop, pick_z, pick_e, modifyDrop_pick, f_pick, i_pick;
    String shift_date, modify_date, modify_time, drop_time, drop_date, both_pick_time, both_drop_time, both_date;
    private static final LatLngBounds BOUNDS_MOUNTAIN_VIEW = new LatLngBounds(
            new LatLng(37.398160, -122.180831), new LatLng(37.430610, -121.972090));
    private static final int REQUEST_SELECT_PLACE = 1000;
    private static final int REQUEST_PICK_PLACE = 1000;
    HomeResponseModel homeResponseModel;
    ImageView btnDatePicker, btnDatePicker4;
    TextView txtDate, txtDate1, txtTime, txtDate2, txtTime1, txtDate3, txtTime3, txtTime4, in_time_drop, in_time1_pick;
    CustomLayoutTabMenu btnDatePicker1, btnTimePicker, btnDatePicker2, btnTimePicker1, btnDatePicker3, btnTimePicker2, btnTimePicker3, btn_time_drop, btn_time1_pick;
    private int mYear, mMonth, mDay, mHour, mMinute;
    String format;
    String playerId;

    String string1, string2;
    String pickString, dropString, schedule_string;
    int pickResult, dropResult, overnight_result, overnight_result1, official_result, official_result1;
    private LatLng mLatlng1, mLatlng2;
    String dis_restriction;
    long normal_kilometre;
    DatePickerDialog datePickerDialog1;
    String pickHomeTime, dropHomeTime, bothPickHomeTime, bothDropHomeTime, pickHomeTime_drop, dropHomeTime_Pick;
    NavigationView navigationView;
    public static boolean triptatus;
    NotificationModel notificationModel;
    String vendorID;
    TinyDB tinyDB;
    String startStatus, stopStatus, type, typename, message, vendor_id, re_date, re_time, re_source, re_dest;
    Button cancel;
    AlertDialog alertDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.KITKAT) {
            //  getSupportActionBar().hide();
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS,
                    WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
            (findViewById(R.id.ID_status_bar)).setVisibility(View.VISIBLE);
        }

        tinyDB = new TinyDB(getApplicationContext());
        SetOneSignal.getInstance(MainActivity.this).initOneSignal();
        vendorID = tinyDB.getString("vendorid");

        System.out.println("LLLLLAAAAAA " + vendorID);


        gson = new Gson();
        // initOneSignal();
//        getOneSignalID();

        ID = getIntent().getStringExtra("id");
        homepick = getIntent().getStringExtra("HomePickup");
        travel_allowance = getIntent().getStringExtra("travel_allowance");
        System.out.println("LLLLL " + ID);


        //  scheduledTrips=new ArrayList<>();
        recyclerView = (RecyclerView) findViewById(R.id.venders_recycler_view);
        recycler_View = (RecyclerView) findViewById(R.id.RecyclerView);
        navigationView = (NavigationView) findViewById(R.id.nav_view);
        apiInterface = ApiClient.getClient().create(ApiInterface.class);
        mtoolTitle = (TextView) findViewById(R.id.ID_title_tool_bar);
        PICK = (LinearLayout) findViewById(R.id.PICK);
        DROP = (LinearLayout) findViewById(R.id.DROP);
        BOTH = (LinearLayout) findViewById(R.id.BOTH);
        home_pick = (LinearLayout) findViewById(R.id.home_pick);
        ID_RideHome = (CustomButton) findViewById(R.id.ID_RideHome);
        cancel_pick = (CustomButton) findViewById(R.id.cancel_pick);
        cancel_drop = (CustomButton) findViewById(R.id.cancel_drop);
        cancel_both = (CustomButton) findViewById(R.id.cancel_both);
        book_overnight = (CustomButton) findViewById(R.id.book_overnight);
        Shift_extend = (CustomButton) findViewById(R.id.Shift_extend);
        ID_Req_Bt_Submit = (CustomButton) findViewById(R.id.ID_Req_Bt_Submit);
        ID_Req_Bt_Submit1 = (CustomButton) findViewById(R.id.ID_Req_Bt_Submit1);
        ID_Req_Bt_Submit3 = (CustomButton) findViewById(R.id.ID_Req_Bt_Submit3);
        txtDate1 = (TextView) findViewById(R.id.in_date1);
        txtDate2 = (TextView) findViewById(R.id.in_date11);
        txtDate3 = (TextView) findViewById(R.id.in_date3);
        btnTimePicker = (CustomLayoutTabMenu) findViewById(R.id.btn_time);
        btnTimePicker1 = (CustomLayoutTabMenu) findViewById(R.id.btn_time1);
        btn_time1_pick = (CustomLayoutTabMenu) findViewById(R.id.btn_time1_pick);
        txtTime = (TextView) findViewById(R.id.in_time);
        txtTime1 = (TextView) findViewById(R.id.in_time1);
        in_time1_pick = (TextView) findViewById(R.id.in_time1_pick);
        txtTime3 = (TextView) findViewById(R.id.in_time3);
        txtTime4 = (TextView) findViewById(R.id.in_time4);
        in_time_drop = (TextView) findViewById(R.id.in_time_drop);
        btnDatePicker = (ImageView) findViewById(R.id.btn_date);
        btnDatePicker1 = (CustomLayoutTabMenu) findViewById(R.id.btn_date1);
        btnDatePicker2 = (CustomLayoutTabMenu) findViewById(R.id.btn_date11);
        btnDatePicker3 = (CustomLayoutTabMenu) findViewById(R.id.btn_date3);
        btnTimePicker2 = (CustomLayoutTabMenu) findViewById(R.id.btn_time3);
        btnTimePicker3 = (CustomLayoutTabMenu) findViewById(R.id.btn_time4);
        btn_time_drop = (CustomLayoutTabMenu) findViewById(R.id.btn_time_drop);
        pick_card = (CardView) findViewById(R.id.pick_card);
        pick_date = (LinearLayout) findViewById(R.id.pick_date);
        pick_time = (LinearLayout) findViewById(R.id.pick_time);
        drop_card = (CardView) findViewById(R.id.drop_card);
        drop_card_pick = (CardView) findViewById(R.id.drop_card_pick);
        drop_dates = (LinearLayout) findViewById(R.id.drop_date);
        drop_times = (LinearLayout) findViewById(R.id.drop_time);
        drop_time_pick = (LinearLayout) findViewById(R.id.drop_time_pick);
        both_pick = (CardView) findViewById(R.id.both_pick);
        both_drop = (CardView) findViewById(R.id.both_drop);
        both_dates = (LinearLayout) findViewById(R.id.both_date);
        both_picktime = (LinearLayout) findViewById(R.id.both_picktime);
        both_droptime = (LinearLayout) findViewById(R.id.both_droptime);
        searchLocation = (CardView) findViewById(R.id.ID_SeachLocation);
        main_drop = (CardView) findViewById(R.id.main_drop);
        new_drop = (CardView) findViewById(R.id.new_drop);
        new_drop_pick = (CardView) findViewById(R.id.new_drop_pick);
        pick_setting = (CardView) findViewById(R.id.pick_setting);
        pick_setting_drop = (CardView) findViewById(R.id.pick_setting_drop);

        mMapRefresh = (CardView) findViewById(R.id.ID_Refresh_Map);

        if (SharedPrefHelper.getInstance(MainActivity.this).getIsNotified()) {
            if (SharedPrefHelper.getInstance(MainActivity.this).getIsReviewed()) {


                try {

                    mMapRefresh.setOnTouchListener(new View.OnTouchListener() {
                        @Override
                        public boolean onTouch(View v, MotionEvent event) {
                            refreshMap(v);
                            getCabList();
                            return true;
                        }
                    });
                } catch (Exception e) {

                }


            } else {
                Intent intent1 = new Intent(MainActivity.this, ReviewAct.class);
                intent1.putExtra("vendorID", vendorID);
                startActivity(intent1);
                finish();
                // Toast.makeText(MainActivity.this, "Heloooo", Toast.LENGTH_SHORT).show();


            }


        } else {

            try {
                SharedPrefHelper.getInstance(getApplicationContext()).setIsReviewed(false);
                mMapRefresh.setOnTouchListener(new View.OnTouchListener() {
                    @Override
                    public boolean onTouch(View v, MotionEvent event) {
                        refreshMap(v);
                        getCabList();
                        return true;
                    }
                });
            } catch (Exception e) {

            }

        }


        btnTimePicker1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                mHour = c.get(Calendar.HOUR_OF_DAY);
                mMinute = c.get(Calendar.MINUTE);

                // Launch Time Picker Dialog
                TimePickerDialog timePickerDialog = new TimePickerDialog(MainActivity.this,
                        new TimePickerDialog.OnTimeSetListener() {


                            public void onTimeSet(TimePicker view, int hourOfDay,
                                                  int minute) {
                                if (hourOfDay == 0) {

                                    hourOfDay += 24;

                                    format = " am";
                                } else if (hourOfDay == 24) {

                                    format = " pm";

                                } else if (hourOfDay > 24) {

                                    hourOfDay -= 24;

                                    format = " pm";

                                } else {

                                    format = " am";
                                }

                                drop_time = hourOfDay + ":" + minute + format;
                                SimpleDateFormat sdfs = new SimpleDateFormat("HH:mm");
                                Date dt = null;
                                try {
                                    dt = sdfs.parse(drop_time);
                                } catch (ParseException e) {
                                    // TODO Auto-generated catch block
                                    e.printStackTrace();
                                }
                                dropHomeTime = sdfs.format(dt);
                                txtTime1.setText(dropHomeTime + ":" + "00");
                                System.out.println("Time Display: " + dropHomeTime);
                            }
                        }, mHour, mMinute, false);
                timePickerDialog.show();

            }
        });

        btn_time1_pick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                mHour = c.get(Calendar.HOUR_OF_DAY);
                mMinute = c.get(Calendar.MINUTE);

                // Launch Time Picker Dialog
                TimePickerDialog timePickerDialog = new TimePickerDialog(MainActivity.this,
                        new TimePickerDialog.OnTimeSetListener() {


                            public void onTimeSet(TimePicker view, int hourOfDay,
                                                  int minute) {
                                if (hourOfDay == 0) {

                                    hourOfDay += 24;

                                    format = " am";
                                } else if (hourOfDay == 24) {

                                    format = " pm";

                                } else if (hourOfDay > 24) {

                                    hourOfDay -= 24;

                                    format = " pm";

                                } else {

                                    format = " am";
                                }

                                drop_time = hourOfDay + ":" + minute + format;
                                SimpleDateFormat sdfs = new SimpleDateFormat("HH:mm");
                                Date dt = null;
                                try {
                                    dt = sdfs.parse(drop_time);
                                } catch (ParseException e) {
                                    // TODO Auto-generated catch block
                                    e.printStackTrace();
                                }
                                dropHomeTime_Pick = sdfs.format(dt);
                                in_time1_pick.setText(dropHomeTime_Pick + ":" + "00");
                                System.out.println("Time Display: " + dropHomeTime_Pick);
                            }
                        }, mHour, mMinute, false);
                timePickerDialog.show();

            }
        });


        btnTimePicker3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                mHour = c.get(Calendar.HOUR_OF_DAY);
                mMinute = c.get(Calendar.MINUTE);

                // Launch Time Picker Dialog
                TimePickerDialog timePickerDialog = new TimePickerDialog(MainActivity.this,
                        new TimePickerDialog.OnTimeSetListener() {


                            public void onTimeSet(TimePicker view, int hourOfDay,
                                                  int minute) {
                                if (hourOfDay == 0) {

                                    hourOfDay += 24;

                                    format = " am";
                                } else if (hourOfDay == 24) {

                                    format = " pm";

                                } else if (hourOfDay > 24) {

                                    hourOfDay -= 24;

                                    format = " pm";

                                } else {

                                    format = " am";
                                }

                                both_drop_time = hourOfDay + ":" + minute + format;
                                SimpleDateFormat sdfs = new SimpleDateFormat("HH:mm");
                                Date dt = null;
                                try {
                                    dt = sdfs.parse(both_drop_time);
                                } catch (ParseException e) {
                                    // TODO Auto-generated catch block
                                    e.printStackTrace();
                                }
                                bothDropHomeTime = sdfs.format(dt);
                                txtTime4.setText(bothDropHomeTime + ":" + "00");
                                System.out.println("Time Display: " + bothDropHomeTime);
                            }
                        }, mHour, mMinute, false);
                timePickerDialog.show();

            }
        });


        btnTimePicker2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                mHour = c.get(Calendar.HOUR_OF_DAY);
                mMinute = c.get(Calendar.MINUTE);

                // Launch Time Picker Dialog
                TimePickerDialog timePickerDialog = new TimePickerDialog(MainActivity.this,
                        new TimePickerDialog.OnTimeSetListener() {


                            public void onTimeSet(TimePicker view, int hourOfDay,
                                                  int minute) {
                                if (hourOfDay == 0) {

                                    hourOfDay += 24;

                                    format = " am";
                                } else if (hourOfDay == 24) {

                                    format = " pm";

                                } else if (hourOfDay > 24) {

                                    hourOfDay -= 24;

                                    format = " pm";

                                } else {

                                    format = " am";
                                }

                                both_pick_time = hourOfDay + ":" + minute + format;
                                SimpleDateFormat sdfs = new SimpleDateFormat("HH:mm");
                                Date dt = null;
                                try {
                                    dt = sdfs.parse(both_pick_time);
                                } catch (ParseException e) {
                                    // TODO Auto-generated catch block
                                    e.printStackTrace();
                                }
                                bothPickHomeTime = sdfs.format(dt);
                                txtTime3.setText(bothPickHomeTime + ":" + "00");
                                System.out.println("Time Display: " + bothPickHomeTime);
                            }
                        }, mHour, mMinute, false);
                timePickerDialog.show();

            }
        });


        btnTimePicker.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                mHour = c.get(Calendar.HOUR_OF_DAY);
                mMinute = c.get(Calendar.MINUTE);

                // Launch Time Picker Dialog
                TimePickerDialog timePickerDialog = new TimePickerDialog(MainActivity.this,
                        new TimePickerDialog.OnTimeSetListener() {


                            public void onTimeSet(TimePicker view, int hourOfDay,
                                                  int minute) {
                                if (hourOfDay == 0) {

                                    hourOfDay += 24;

                                    format = " am";
                                } else if (hourOfDay == 24) {

                                    format = " pm";

                                } else if (hourOfDay > 24) {

                                    hourOfDay -= 24;

                                    format = " pm";

                                } else {

                                    format = " am";
                                }

                                modify_time = hourOfDay + ":" + minute + format;
                                SimpleDateFormat sdfs = new SimpleDateFormat("HH:mm");
                                Date dt = null;
                                try {
                                    dt = sdfs.parse(modify_time);
                                    // <-- I got result here
                                } catch (ParseException e) {
                                    // TODO Auto-generated catch block
                                    e.printStackTrace();
                                }
                                pickHomeTime = sdfs.format(dt);
                                txtTime.setText(pickHomeTime + ":" + "00");
                                System.out.println("Time Display: " + pickHomeTime);
                            }
                        }, mHour, mMinute, false);
                timePickerDialog.show();

            }
        });
        btn_time_drop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                mHour = c.get(Calendar.HOUR_OF_DAY);
                mMinute = c.get(Calendar.MINUTE);

                // Launch Time Picker Dialog
                TimePickerDialog timePickerDialog = new TimePickerDialog(MainActivity.this,
                        new TimePickerDialog.OnTimeSetListener() {


                            public void onTimeSet(TimePicker view, int hourOfDay,
                                                  int minute) {
                                if (hourOfDay == 0) {

                                    hourOfDay += 24;

                                    format = " am";
                                } else if (hourOfDay == 24) {

                                    format = " pm";

                                } else if (hourOfDay > 24) {

                                    hourOfDay -= 24;

                                    format = " pm";

                                } else {

                                    format = " am";
                                }

                                modify_time = hourOfDay + ":" + minute + format;
                                SimpleDateFormat sdfs = new SimpleDateFormat("HH:mm");
                                Date dt = null;
                                try {
                                    dt = sdfs.parse(modify_time);
                                    // <-- I got result here
                                } catch (ParseException e) {
                                    // TODO Auto-generated catch block
                                    e.printStackTrace();
                                }
                                pickHomeTime_drop = sdfs.format(dt);
                                in_time_drop.setText(pickHomeTime_drop + ":" + "00");
                                System.out.println("Time Display: " + pickHomeTime_drop);
                            }
                        }, mHour, mMinute, false);
                timePickerDialog.show();

            }
        });


        btnDatePicker1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                final Calendar c = Calendar.getInstance();
                mYear = c.get(Calendar.YEAR);
                mMonth = c.get(Calendar.MONTH);
                mDay = c.get(Calendar.DAY_OF_MONTH);


                datePickerDialog1 = new DatePickerDialog(MainActivity.this,
                        new DatePickerDialog.OnDateSetListener() {

                            @Override
                            public void onDateSet(DatePicker view, int year,
                                                  int monthOfYear, int dayOfMonth) {

                                modify_date = dayOfMonth + "-" + (monthOfYear + 1) + "-" + year;

                                String dateString = String.format("%d-%d-%d", year, monthOfYear + 1, dayOfMonth);
                                Date date = null;
                                try {
                                    date = new SimpleDateFormat("yyyy-M-d").parse(dateString);
                                } catch (ParseException e1) {
                                    e1.printStackTrace();
                                }


                                String dayOfWeek = new SimpleDateFormat("EEEE", Locale.ENGLISH).format(date);

                                System.out.println(dayOfWeek); // Friday

// Then get the day of week from the Date based on specific locale.
                                //   String dayOfWeek = new SimpleDateFormat("EEEE", Locale.ENGLISH).format(date);

                                System.out.println(dayOfWeek); // Friday


                                if (dayOfWeek.equals("Sunday")) {
                                    Toast.makeText(MainActivity.this, "Cab service not available on Sunday..!", Toast.LENGTH_SHORT).show();
                                } else {
                                    txtDate1.setText(modify_date);

                                    System.out.println("yyyyy " + modify_date);
                                }


                            }
                        }, mYear, mMonth, mDay);
                datePickerDialog1.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
                datePickerDialog1.show();


            }
        });


        btnDatePicker2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                final Calendar c = Calendar.getInstance();
                mYear = c.get(Calendar.YEAR);
                mMonth = c.get(Calendar.MONTH);
                mDay = c.get(Calendar.DAY_OF_MONTH);


                DatePickerDialog datePickerDialog = new DatePickerDialog(MainActivity.this,
                        new DatePickerDialog.OnDateSetListener() {

                            @Override
                            public void onDateSet(DatePicker view, int year,
                                                  int monthOfYear, int dayOfMonth) {

                                drop_date = dayOfMonth + "-" + (monthOfYear + 1) + "-" + year;

                                String dateString = String.format("%d-%d-%d", year, monthOfYear + 1, dayOfMonth);
                                Date date = null;
                                try {
                                    date = new SimpleDateFormat("yyyy-M-d").parse(dateString);
                                } catch (ParseException e1) {
                                    e1.printStackTrace();
                                }


                                String dayOfWeek = new SimpleDateFormat("EEEE", Locale.ENGLISH).format(date);

                                System.out.println(dayOfWeek); // Friday

// Then get the day of week from the Date based on specific locale.
                                //   String dayOfWeek = new SimpleDateFormat("EEEE", Locale.ENGLISH).format(date);

                                System.out.println(dayOfWeek); // Friday


                                if (dayOfWeek.equals("Sunday")) {
                                    Toast.makeText(MainActivity.this, "Cab service not available on Sunday..!", Toast.LENGTH_SHORT).show();
                                } else {

                                    txtDate2.setText(drop_date);
                                    System.out.println("XXXXXXXXX " + drop_date);
                                }
                            }
                        }, mYear, mMonth, mDay);
                datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
                datePickerDialog.show();

            }
        });


        btnDatePicker3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                final Calendar c = Calendar.getInstance();
                mYear = c.get(Calendar.YEAR);
                mMonth = c.get(Calendar.MONTH);
                mDay = c.get(Calendar.DAY_OF_MONTH);


                DatePickerDialog datePickerDialog = new DatePickerDialog(MainActivity.this,
                        new DatePickerDialog.OnDateSetListener() {

                            @Override
                            public void onDateSet(DatePicker view, int year,
                                                  int monthOfYear, int dayOfMonth) {

                                both_date = dayOfMonth + "-" + (monthOfYear + 1) + "-" + year;


                                String dateString = String.format("%d-%d-%d", year, monthOfYear + 1, dayOfMonth);
                                Date date = null;
                                try {
                                    date = new SimpleDateFormat("yyyy-M-d").parse(dateString);
                                } catch (ParseException e1) {
                                    e1.printStackTrace();
                                }


                                String dayOfWeek = new SimpleDateFormat("EEEE", Locale.ENGLISH).format(date);

                                System.out.println(dayOfWeek); // Friday

// Then get the day of week from the Date based on specific locale.
                                //   String dayOfWeek = new SimpleDateFormat("EEEE", Locale.ENGLISH).format(date);

                                System.out.println(dayOfWeek); // Friday


                                if (dayOfWeek.equals("Sunday")) {
                                    Toast.makeText(MainActivity.this, "Cab service not available on Sunday..!", Toast.LENGTH_SHORT).show();
                                } else {
                                    txtDate3.setText(both_date);
                                    System.out.println("XXXXXXXXX " + both_date);
                                }
                            }
                        }, mYear, mMonth, mDay);
                datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
                datePickerDialog.show();

            }
        });


        txtDate = (TextView) findViewById(R.id.in_date);
        rideNow = (Button) findViewById(R.id.ID_RideNowBt);
        rideLater = (Button) findViewById(R.id.ID_RideLaterBt);


        pref = getApplicationContext().getSharedPreferences("Grse", MODE_PRIVATE);
        home = pref.getString(AppConstants.HOMEPICK, "");
        travel = pref.getString(AppConstants.TRAVEL_ALLOWANCE, "");
        // LoginResponseModel loginResponseModel = gson.fromJson(home, LoginResponseModel.class);

        if (home != null) {
            if (home.equals("0")) {
                if (travel.equals("0")) {
                    rideNow.setVisibility(View.VISIBLE);
                    rideLater.setVisibility(View.VISIBLE);
                    ID_RideHome.setVisibility(View.GONE);
                    Shift_extend.setVisibility(View.VISIBLE);
                    hideItem();
                } else {
                    rideNow.setVisibility(View.VISIBLE);
                    rideLater.setVisibility(View.VISIBLE);
                    ID_RideHome.setVisibility(View.GONE);
                    Shift_extend.setVisibility(View.GONE);
                    hideItem();
                }


            } else {
                getHome();
                rideNow.setVisibility(View.VISIBLE);
                rideLater.setVisibility(View.VISIBLE);
                ID_RideHome.setVisibility(View.VISIBLE);
                Shift_extend.setVisibility(View.GONE);
                unhideItem();


            }
        }


        Calendar calendarpick = Calendar.getInstance();


        SimpleDateFormat pickformat = new SimpleDateFormat("d-M-yyyy", Locale.ENGLISH);

        calendarpick.add(Calendar.DAY_OF_MONTH, 1);
        nextDate = pickformat.format(calendarpick.getTime());
        calendarpick.set(Calendar.MILLISECOND, 0);
        calendarpick.set(Calendar.SECOND, 0);
        calendarpick.set(Calendar.MINUTE, 0);
        calendarpick.set(Calendar.HOUR_OF_DAY, 6);


// now get "tomorrow"
        final Date tomorrowpick = calendarpick.getTime();

        //drop time
        Calendar calendardrop = Calendar.getInstance();
        SimpleDateFormat dropformat = new SimpleDateFormat("k:m", Locale.ENGLISH);
        calendardrop.add(Calendar.DAY_OF_MONTH, 1);
        calendardrop.set(Calendar.MILLISECOND, 0);
        calendardrop.set(Calendar.SECOND, 0);
        calendardrop.set(Calendar.MINUTE, 30);
        calendardrop.set(Calendar.HOUR_OF_DAY, 4);


// now get "tomorrow"
        tomorrowdrop = calendardrop.getTime();


        c = Calendar.getInstance();

        Date d = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
        SimpleDateFormat time1 = new SimpleDateFormat("kk:mm");  // for 24 hour time
        currentDateTimeString = sdf.format(d);
        currentDateTimeString1 = time1.format(d);
        System.out.println("Current time => " + currentDateTimeString1);
        SimpleDateFormat df = new SimpleDateFormat("d-M-yyyy");
        formattedDate = df.format(c.getTime());

        System.out.println("Current date => " + formattedDate);
        spinner = (Spinner) findViewById(R.id.spinner);
        spinner1 = (Spinner) findViewById(R.id.spinner1);
        spinner2 = (Spinner) findViewById(R.id.spinner2);
        // Button button=(Button)findViewById(R.id.button);

        // Spinner click listener
        spinner.setOnItemSelectedListener(this);
        spinner1.setOnItemSelectedListener(this);
        spinner2.setOnItemSelectedListener(this);

        // Spinner Drop down elements
        List<String> categories = new ArrayList<String>();
        categories.add("1");
        categories.add("2");
        categories.add("3");
        categories.add("4");


        // Creating adapter for spinner
        ArrayAdapter<String> dataAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, categories);

        // Drop down layout style - list view with radio button
        dataAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // attaching data adapter to spinner
        spinner.setAdapter(dataAdapter);


        // Spinner Drop down elements
        List<String> picks = new ArrayList<String>();
        picks.add("Main Unit: 43/46 Garden Reach Road");
        picks.add("61 Park Unit");
        picks.add("FOJ Unit");
        picks.add("Rajabagan Dockyard");
        picks.add("Taratala Unit");
        picks.add("Baranagar Unit");


        // Creating adapter for spinner
        ArrayAdapter<String> dataAdapter1 = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, picks);

        // Drop down layout style - list view with radio button
        dataAdapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // attaching data adapter to spinner
        spinner1.setAdapter(dataAdapter1);


        List<String> time_interval = new ArrayList<String>();


        if (server_day != null && server_day.equals("Sat")) {


            time_interval.add("13:00:00 - 13:30:00");
            time_interval.add("13:30:00 - 14:00:00");
            time_interval.add("14:00:00 - 14:30:00");
            time_interval.add("14:30:00 - 15:00:00");
            time_interval.add("15:00:00 - 15:30:00");
            time_interval.add("15:30:00 - 16:00:00");
            time_interval.add("16:00:00 - 16:30:00");
            time_interval.add("16:30:00 - 17:00:00");
            time_interval.add("17:00:00 - 17:30:00");
            time_interval.add("17:30:00 - 18:00:00");
            time_interval.add("18:00:00 - 18:30:00");
            time_interval.add("18:30:00 - 19:00:00");
            time_interval.add("19:00:00 - 19:30:00");
            time_interval.add("19:30:00 - 20:00:00");
            time_interval.add("20:00:00 - 20:30:00");
            time_interval.add("20:30:00 - 21:00:00");
            time_interval.add("21:00:00 - 21:30:00");
            time_interval.add("21:30:00 - 22:00:00");
            time_interval.add("22:00:00 - 22:30:00");

        } else {
            time_interval.add("18:00:00 - 18:30:00");
            time_interval.add("18:30:00 - 19:00:00");
            time_interval.add("19:00:00 - 19:30:00");
            time_interval.add("19:30:00 - 20:00:00");
            time_interval.add("20:00:00 - 20:30:00");
            time_interval.add("20:30:00 - 21:00:00");
            time_interval.add("21:00:00 - 21:30:00");
            time_interval.add("21:30:00 - 22:00:00");
            time_interval.add("22:00:00 - 22:30:00");
            time_interval.add("22:30:00 - 23:00:00");
            time_interval.add("23:00:00 - 23:30:00");
            time_interval.add("23:30:00 - 24:00:00");
        }


        // Creating adapter for spinner
        ArrayAdapter<String> dataAdapter2 = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, time_interval);

        // Drop down layout style - list view with radio button
        dataAdapter2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // attaching data adapter to spinner
        spinner2.setAdapter(dataAdapter2);


//        int spinnerPosition = dataAdapter.getPosition(a);
//        spinner.setSelection(spinnerPosition);
        for (int i = 0; i < categories.size(); i++) {
            String a = categories.get(i).toString();
            System.out.println("SSSSSSSSSS = " + a);


        }


        vendorModel = new ArrayList<>();
        vendorList = new ArrayList<>();

        mtoolTitleMain = mtoolTitle;

        resetExit = new CountDownTimer(1000, 1000) {

            public void onTick(long millisUntilFinished) {
            }

            public void onFinish() {
                canExit = false;
                mPreparedExit = false;
            }
        };


        radioGroup = (RadioGroup) findViewById(R.id.radioGroup);
        category = (RadioGroup) findViewById(R.id.category);
        radioButton1 = (RadioButton) findViewById(R.id.radioButton1);
        radioButton2 = (RadioButton) findViewById(R.id.radioButton2);
        pick = (RadioButton) findViewById(R.id.pick);
        drops = (RadioButton) findViewById(R.id.drops);
        both = (RadioButton) findViewById(R.id.both);

        radioGroup.clearCheck();
        category.clearCheck();


        mMainContainer = (RelativeLayout) findViewById(R.id.ID_Main_Container);

        mManulaIconField = (ImageView) findViewById(R.id.ID_Manual_Icon_field);
        book_ways = (CustomButton) findViewById(R.id.book_ways);
        buttonOK = (Button) findViewById(R.id.buttonOK);
        mManulaIconFieldCross = (ImageView) findViewById(R.id.ID_Manual_Icon_Cross);

        rideLaterContainer = (CardView) findViewById(R.id.ID_ridelater_container);
        mMyLocation = (CardView) findViewById(R.id.ID_My_Locaton_Map);
        mMyLocation.setOnClickListener(this);
        //  mWheretogoContainer = (CardView) findViewById(R.id.ID_WhereToGo_Container);
        one_two_ways = (CardView) findViewById(R.id.one_two_ways);
        overnight = (CardView) findViewById(R.id.overnight);

        rideNow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // searchDestinationName.setText("");
                searchLocation.setVisibility(View.VISIBLE);
                main_drop.setVisibility(View.VISIBLE);
                radioGroup.clearCheck();

                if (one_two_ways.getVisibility() == View.VISIBLE) {
                    one_two_ways.setVisibility(View.GONE);

                } else {
                    one_two_ways.setVisibility(View.VISIBLE);
                }

                if (rideLaterContainer.getVisibility() == View.VISIBLE) {
                    rideLaterContainer.setVisibility(View.GONE);

                }
                if (home_pick.getVisibility() == View.VISIBLE) {
                    home_pick.setVisibility(View.GONE);

                }
                if (overnight.getVisibility() == View.VISIBLE) {
                    overnight.setVisibility(View.GONE);

                }

//                if (rideLaterContainer.getVisibility() != View.VISIBLE) {
//                    mSelectedRideDate = "";
//                    mSelectedRideTime = "";
//                }


                radioButton1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                        if (isChecked) {

                            selectedRadioButtonText = radioButton1.getText().toString();


                        }
                    }
                });


                radioButton2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                        if (isChecked) {

                            selectedRadioButtonText = radioButton2.getText().toString();


                        }
                    }
                });


                //  requestBid();

            }
        });
        book_ways.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

//                Calendar calendardrop = Calendar.getInstance();
//               // SimpleDateFormat pickformat = new SimpleDateFormat("dd-mm-yyyy", Locale.ENGLISH);
//
//                SimpleDateFormat df = new SimpleDateFormat("dd-MM-yyyy HH:mm");
//
//                calendardrop.add(Calendar.DAY_OF_MONTH, 1);
//                calendardrop.set(Calendar.MILLISECOND, 0);
//                calendardrop.set(Calendar.SECOND, 0);
//                calendardrop.set(Calendar.MINUTE, 00);
//                calendardrop.set(Calendar.HOUR_OF_DAY, 13);
//
//
//// now get "tomorrow"
//                tomorrowofficial = df.format(calendardrop.getTime());
//                System.out.println("SATURDAY "+tomorrowofficial);


                //String str = DateFormat.getDateTimeInstance().format(new Date());
//                Calendar c = Calendar.getInstance();
//                System.out.println("Current time => "+c.getTime());
//                SimpleDateFormat df1 = new SimpleDateFormat("dd-MM-yyyy HH:mm");
//                String str = df1.format(c.getTime());
//                System.out.println("SATURDAY "+str);

                //   int sat_official=str.compareTo(tomorrowofficial);

                //  Calendar c = Calendar.getInstance();
                //  SimpleDateFormat df1 = new SimpleDateFormat("dd-MM-yyyy HH:mm");
//                c.add(Calendar.DAY_OF_MONTH, 1);
//                c.set(Calendar.MILLISECOND, 0);
//                c.set(Calendar.SECOND, 0);
//                c.set(Calendar.MINUTE, 00);
//                c.set(Calendar.HOUR_OF_DAY, 13);
                //   String str = df1.format(c.getTime());


                if (searchDestinationName.getText() == "") {
                    Toast.makeText(MainActivity.this, "Please enter Destination Name", Toast.LENGTH_SHORT).show();


                } else if (radioGroup.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(MainActivity.this, "Please select one-way or two_way", Toast.LENGTH_SHORT).show();
                } else if (c.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY) {
                    one_two_ways.setVisibility(View.GONE);
                    String official_sat = "13:00";
                    int sat_time = currentDateTimeString.compareTo(official_sat);
                    if (sat_time > 0) {
                        Toast.makeText(MainActivity.this, "Booking is available only till 1 pm", Toast.LENGTH_SHORT).show();

                    } else {
                        requestBid();
                    }

                } else {
                    one_two_ways.setVisibility(View.GONE);
                    official_s1 = "08:00";
                    official_s2 = "17:30";
                    official_result = currentDateTimeString.compareTo(official_s1);
                    official_result1 = currentDateTimeString.compareTo(official_s2);
                    if (official_result < 0 || official_result1 > 0) {
                        mMap.clear();
                        Toast.makeText(MainActivity.this, "Booking is available only between 8 am to 5:30 pm", Toast.LENGTH_SHORT).show();

                    } else {
                        requestBid();
                    }
                }

                {


                }


            }
        });
        book_overnight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                if (searchDropLocation.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter location", Toast.LENGTH_LONG).show();
                } else {

                    overnight.setVisibility(View.GONE);
                    overnight_s1 = "09:00 am";
                    overnight_s2 = "16:30 pm";
                    overnight_result = currentDateTimeString.compareTo(overnight_s1);
                    overnight_result1 = currentDateTimeString.compareTo(overnight_s2);
                    if (overnight_result > 0 || overnight_result1 < 0) {
                        getOvernight();
                    } else {
                        Toast.makeText(MainActivity.this, "Booking is available only between 9 am to 4:30 pm", Toast.LENGTH_SHORT).show();
                    }


                }


            }
        });
        rideLater.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                refreshToMyLocation();
                searchLocation.setVisibility(View.VISIBLE);
                main_drop.setVisibility(View.VISIBLE);
                // searchDestinationName.setText("");
                // rideLaterContainer.setVisibility(View.VISIBLE);
                int moveto = DiamensionManager.getInstance(MainActivity.this).getHeight(MainActivity.this) / 2 - (int) DiamensionManager.getInstance(MainActivity.this).convertDpToPixel(140);
//                mWheretogoContainer.animate().translationY(moveto - 100).setDuration(300).setInterpolator(new AccelerateInterpolator()).setListener(null).start();
//                searchDestinationName.setText("");
//                mMap.clear();
                initRideLaterContainer();
            }
        });
        ID_RideHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                searchLocation.setVisibility(View.GONE);
                main_drop.setVisibility(View.GONE);
                searchDestinationName.setText("");
                mMap.clear();
                category.clearCheck();
                if (home_pick.getVisibility() == View.VISIBLE) {
                    home_pick.setVisibility(View.GONE);

                } else {
                    home_pick.setVisibility(View.VISIBLE);


                    pick_card.setVisibility(View.VISIBLE);
                    pick_time.setVisibility(View.VISIBLE);
                    ID_Req_Bt_Submit.setVisibility(View.VISIBLE);

                    drop_card.setVisibility(View.VISIBLE);
                    drop_times.setVisibility(View.VISIBLE);
                    ID_Req_Bt_Submit1.setVisibility(View.VISIBLE);


                    both_pick.setVisibility(View.VISIBLE);
                    both_drop.setVisibility(View.VISIBLE);
                    both_picktime.setVisibility(View.VISIBLE);
                    both_droptime.setVisibility(View.VISIBLE);
                    ID_Req_Bt_Submit3.setVisibility(View.VISIBLE);


                    modify_pick_up_location.setText("");
                    modify_pick_up_location_drop.setText("");
                    modify_drop_off_location.setText("");
                    both_pick_location.setText("");
                    both_drop_location.setText("");


                    txtDate1.setText("");
                    txtDate2.setText("");
                    txtDate3.setText("");
                    txtTime.setText("");
                    txtTime1.setText("");
                    txtTime3.setText("");
                    txtTime4.setText("");

                    drops.setVisibility(View.VISIBLE);
                    pick.setVisibility(View.VISIBLE);
                    both.setVisibility(View.GONE);

                    PICK.setVisibility(View.GONE);
                    DROP.setVisibility(View.GONE);
                    BOTH.setVisibility(View.GONE);
                }

//                if (homepick.equals("1")) {
//                    getHome();
//
//                }


                if (one_two_ways.getVisibility() == View.VISIBLE) {
                    one_two_ways.setVisibility(View.GONE);

                }
                if (rideLaterContainer.getVisibility() == View.VISIBLE) {
                    rideLaterContainer.setVisibility(View.GONE);

                }
                if (overnight.getVisibility() == View.VISIBLE) {
                    overnight.setVisibility(View.GONE);

                }


            }
        });

        Shift_extend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //  scheduledTrips.clear();
                getServerDate();
                searchLocation.setVisibility(View.GONE);
                main_drop.setVisibility(View.GONE);
                searchDestinationName.setText("");
                mMap.clear();
                searchDropLocation.setText("");
                // txtDate.setText("");
                txtDate.setText(formattedDate);

                if (overnight.getVisibility() == View.VISIBLE) {
                    overnight.setVisibility(View.GONE);

                } else {
                    overnight.setVisibility(View.VISIBLE);
                }

                if (one_two_ways.getVisibility() == View.VISIBLE) {
                    one_two_ways.setVisibility(View.GONE);

                }
                if (rideLaterContainer.getVisibility() == View.VISIBLE) {
                    rideLaterContainer.setVisibility(View.GONE);

                }
                if (home_pick.getVisibility() == View.VISIBLE) {
                    home_pick.setVisibility(View.GONE);

                }


            }
        });


        pick.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {

                    pick_setting.setVisibility(View.VISIBLE);
                    pick_setting_drop.setVisibility(View.VISIBLE);
                    // selectedRadioButtonText = radioButton1.getText().toString();
                    drops.setVisibility(View.GONE);
                    both.setVisibility(View.GONE);

                    PICK.setVisibility(View.VISIBLE);
                    main_pick = (TextView) findViewById(R.id.main_pick);
                    main_pick_drop = (TextView) findViewById(R.id.main_pick_drop);
                    main_pick.setText(from_place);
                    main_pick_drop.setText(to_place);
                    main_pick.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            modify_pick_up_location.setText(from_place);
                            //  modify_pick_up_location_drop.setText(to_place);
                            pick_setting.setVisibility(View.GONE);
                            // pick_setting_drop.setVisibility(View.GONE);
                            pick_z = from_lat;
                            pick_e = from_lng;
                            modifyPick_drop = from_place;
//                            z=from_lat;
//                            e=from_lng;
//                        modifyPick=to_place;
                            // modifyPick_drop=to_place;
                        }
                    });
                    main_pick_drop.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {

                            modify_pick_up_location_drop.setText(to_place);

                            pick_setting_drop.setVisibility(View.GONE);
                            z = from_lat;
                            e = from_lng;
                            modifyPick = to_place;
//                            z=from_lat;
//                            e=from_lng;
//                        modifyPick=to_place;
                            // modifyPick_drop=to_place;
                        }
                    });

                    DROP.setVisibility(View.GONE);
                    BOTH.setVisibility(View.GONE);


                }
            }
        });


        drops.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {

                    //  selectedRadioButtonText = radioButton2.getText().toString();
                    new_drop.setVisibility(View.VISIBLE);
                    new_drop_pick.setVisibility(View.VISIBLE);
                    pick.setVisibility(View.GONE);
                    both.setVisibility(View.GONE);

                    DROP.setVisibility(View.VISIBLE);
                    main_drops = (TextView) findViewById(R.id.main_drops);
                    main_drops_pick = (TextView) findViewById(R.id.main_drops_pick);
                    main_drops.setText(drop_from_place);
                    main_drops_pick.setText(drop_to_place);
                    main_drops.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            modify_drop_off_location.setText(drop_to_place);
                            new_drop.setVisibility(View.GONE);

                            f = to_lat;
                            i = to_lng;
                            modifyDrop = drop_to_place;
                        }
                    });
                    main_drops_pick.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            modify_drop_off_location_pick.setText(drop_from_place);
                            new_drop_pick.setVisibility(View.GONE);

                            f_pick = to_lat;
                            i_pick = to_lng;
                            modifyDrop_pick = drop_from_place;
                        }
                    });
                    PICK.setVisibility(View.GONE);
                    BOTH.setVisibility(View.GONE);


                }
            }
        });
        both.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {

                    //  selectedRadioButtonText = radioButton2.getText().toString();

                    pick.setVisibility(View.GONE);
                    drops.setVisibility(View.GONE);

                    BOTH.setVisibility(View.GONE);
                    DROP.setVisibility(View.GONE);
                    PICK.setVisibility(View.GONE);


                }
            }
        });

        cancel_pick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                pick_card.setVisibility(View.GONE);
//                pick_time.setVisibility(View.GONE);
                ID_Req_Bt_Submit.setVisibility(View.GONE);

                if (modify_pick_up_location.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter location", Toast.LENGTH_LONG).show();
                } else if (modify_pick_up_location_drop.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter location", Toast.LENGTH_LONG).show();
                } else if (txtDate1.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter date", Toast.LENGTH_LONG).show();
                } else if (txtTime.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter time", Toast.LENGTH_LONG).show();
                } else if (in_time_drop.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter time", Toast.LENGTH_LONG).show();
                } else {
                    getCancelPick();
                    home_pick.setVisibility(View.GONE);
                }
            }
        });

        ID_Req_Bt_Submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (modify_pick_up_location.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter location", Toast.LENGTH_LONG).show();
                } else if (modify_pick_up_location_drop.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter location", Toast.LENGTH_LONG).show();
                } else if (txtDate1.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter date", Toast.LENGTH_LONG).show();
                } else if (txtTime.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter time", Toast.LENGTH_LONG).show();
                } else if (in_time_drop.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter time", Toast.LENGTH_LONG).show();
                } else {
                    pickString = "06:00";

                    dropString = "16:30";


//                    Calendar startDate = Calendar.getInstance();
//                    startDate.set(2012, 12, 02);
//                    if (startDate.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY) {
//                        System.out.println("true");
//                    }else {
//                        System.out.println("FALSE");
//                    }

                    if (modify_date.compareTo(formattedDate) == 0) {
                        if (currentDateTimeString1.compareTo(pickString) > 0) {
                            Toast.makeText(MainActivity.this, "Pick Change is available only till 6:00 am", Toast.LENGTH_SHORT).show();

                        } else if ((currentDateTimeString1.compareTo(dropString) < 0)) {
                            Toast.makeText(MainActivity.this, "Drop Change is available only till 4:30 pm", Toast.LENGTH_SHORT).show();

                        } else {
                            AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
                            LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
                            View dialogView = mInflater.inflate(R.layout.home_success_dialog, null);
                            dialogBuilder.setView(dialogView);


                            home_date = (TextView) dialogView.findViewById(R.id.home_date);
                            home_pickup = (TextView) dialogView.findViewById(R.id.home_pickup);
                            home_dropoff = (TextView) dialogView.findViewById(R.id.home_dropoff);
                            home_picktime = (TextView) dialogView.findViewById(R.id.home_picktime);
                            home_droptime = (TextView) dialogView.findViewById(R.id.home_droptime);
                            home_success = (Button) dialogView.findViewById(R.id.home_success);
                            home_failure = (Button) dialogView.findViewById(R.id.home_failure);


                            final AlertDialog alertDialog = dialogBuilder.create();
                            alertDialog.setCanceledOnTouchOutside(false);
                            alertDialog.setCancelable(false);
                            alertDialog.show();


                            home_date.setText(modify_date);
                            home_pickup.setText(modifyPick_drop);
                            home_dropoff.setText(modifyPick);
                            home_picktime.setText(pickHomeTime);
                            home_droptime.setText(pickHomeTime_drop);

                            home_success.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    if (pickHomeTime.compareTo(pickHomeTime_drop) >= 0) {
                                        Toast.makeText(MainActivity.this, "Pick time has exceeded drop time.Please select another time.", Toast.LENGTH_SHORT).show();
                                        alertDialog.cancel();
                                    } else {
                                        getPickDrop();
                                        alertDialog.cancel();
                                        home_pick.setVisibility(View.GONE);
                                    }


                                }
                            });

                            home_failure.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    alertDialog.cancel();

                                }
                            });
                        }
                        // checktimings(currentDateTimeString1,pickString);
                    } else if (c.getTime().compareTo(tomorrowpick) >= 0) {
                        Toast.makeText(MainActivity.this, "Pick Change is available only till 6:00 am", Toast.LENGTH_SHORT).show();

                    } else if (c.getTime().compareTo(tomorrowdrop) >= 0) {
                        Toast.makeText(MainActivity.this, "Drop Change is available only till 4:30 pm", Toast.LENGTH_SHORT).show();


                    } else {


                        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
                        LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
                        View dialogView = mInflater.inflate(R.layout.home_success_dialog, null);
                        dialogBuilder.setView(dialogView);


                        home_date = (TextView) dialogView.findViewById(R.id.home_date);
                        home_pickup = (TextView) dialogView.findViewById(R.id.home_pickup);
                        home_dropoff = (TextView) dialogView.findViewById(R.id.home_dropoff);
                        home_picktime = (TextView) dialogView.findViewById(R.id.home_picktime);
                        home_droptime = (TextView) dialogView.findViewById(R.id.home_droptime);
                        home_success = (Button) dialogView.findViewById(R.id.home_success);
                        home_failure = (Button) dialogView.findViewById(R.id.home_failure);


                        final AlertDialog alertDialog = dialogBuilder.create();
                        alertDialog.setCanceledOnTouchOutside(false);
                        alertDialog.setCancelable(false);
                        alertDialog.show();


                        home_date.setText(modify_date);
                        home_pickup.setText(modifyPick_drop);
                        home_dropoff.setText(modifyPick);
                        home_picktime.setText(pickHomeTime);
                        home_droptime.setText(pickHomeTime_drop);

                        home_success.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                if (pickHomeTime.compareTo(pickHomeTime_drop) >= 0) {
                                    Toast.makeText(MainActivity.this, "Pick time has exceeded drop time.Please select another time.", Toast.LENGTH_SHORT).show();
                                    alertDialog.cancel();
                                } else {
                                    getPickDrop();
                                    alertDialog.cancel();
                                    home_pick.setVisibility(View.GONE);
                                }

                            }
                        });

                        home_failure.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                alertDialog.cancel();

                            }
                        });


                        ////

                    }


                }

            }
        });
        cancel_drop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                drop_card.setVisibility(View.GONE);
//                drop_times.setVisibility(View.GONE);
                ID_Req_Bt_Submit1.setVisibility(View.GONE);

                if (modify_drop_off_location.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter location", Toast.LENGTH_LONG).show();
                }
                if (modify_drop_off_location_pick.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter location", Toast.LENGTH_LONG).show();
                } else if (txtDate2.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter date", Toast.LENGTH_LONG).show();
                } else if (txtTime1.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter time", Toast.LENGTH_LONG).show();
                } else if (in_time1_pick.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter time", Toast.LENGTH_LONG).show();
                } else {
                    getCancelDrop();
                    home_pick.setVisibility(View.GONE);
                }
            }
        });


        ID_Req_Bt_Submit1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                if (modify_drop_off_location.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter location", Toast.LENGTH_LONG).show();
                }
                if (modify_drop_off_location_pick.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter location", Toast.LENGTH_LONG).show();
                } else if (txtDate2.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter date", Toast.LENGTH_LONG).show();
                } else if (txtTime1.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter time", Toast.LENGTH_LONG).show();
                } else if (in_time1_pick.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter time", Toast.LENGTH_LONG).show();
                } else {

                    pickString = "06:00";

                    dropString = "16:30";

                    if (drop_date.compareTo(formattedDate) == 0) {
//                        if (currentDateTimeString1.compareTo(dropString)>0){
//                            Toast.makeText(MainActivity.this, "Drop Change is available only till 4:30 pm", Toast.LENGTH_SHORT).show();
//
//                        }
                        if ((currentDateTimeString1.compareTo(pickString) > 0)) {
                            //Toast.makeText(MainActivity.this, "Success", Toast.LENGTH_SHORT).show();

                            Toast.makeText(MainActivity.this, "Pick Change is available only till 6:00 am", Toast.LENGTH_SHORT).show();

                        } else if ((currentDateTimeString1.compareTo(dropString) < 0)) {
                            Toast.makeText(MainActivity.this, "Drop Change is available only till 4:30 pm", Toast.LENGTH_SHORT).show();

                        } else {
                            AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
                            LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
                            View dialogView = mInflater.inflate(R.layout.home_success_dialog, null);
                            dialogBuilder.setView(dialogView);


                            home_date = (TextView) dialogView.findViewById(R.id.home_date);
                            home_pickup = (TextView) dialogView.findViewById(R.id.home_pickup);
                            home_dropoff = (TextView) dialogView.findViewById(R.id.home_dropoff);
                            home_picktime = (TextView) dialogView.findViewById(R.id.home_picktime);
                            home_droptime = (TextView) dialogView.findViewById(R.id.home_droptime);
                            home_success = (Button) dialogView.findViewById(R.id.home_success);
                            home_failure = (Button) dialogView.findViewById(R.id.home_failure);


                            final AlertDialog alertDialog = dialogBuilder.create();
                            alertDialog.setCanceledOnTouchOutside(false);
                            alertDialog.setCancelable(false);
                            alertDialog.show();


                            home_date.setText(drop_date);
                            home_pickup.setText(modifyDrop);
                            home_dropoff.setText(modifyDrop_pick);
                            home_picktime.setText(dropHomeTime);
                            home_droptime.setText(dropHomeTime_Pick);

                            home_success.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    if (dropHomeTime.compareTo(dropHomeTime_Pick) >= 0) {
                                        Toast.makeText(MainActivity.this, "Pick time has exceeded drop time.Please select another time.", Toast.LENGTH_SHORT).show();
                                        alertDialog.cancel();
                                    } else {
                                        getDrop();
                                        alertDialog.cancel();
                                        home_pick.setVisibility(View.GONE);
                                    }


                                }
                            });

                            home_failure.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    alertDialog.cancel();

                                }
                            });
                        }
                    }
                    if (c.getTime().compareTo(tomorrowpick) >= 0) {
                        Toast.makeText(MainActivity.this, "Pick Change is available only till 6:00 am", Toast.LENGTH_SHORT).show();

                    } else if (c.getTime().compareTo(tomorrowdrop) >= 0) {
                        Toast.makeText(MainActivity.this, "Drop Change is available only till 4:30 pm", Toast.LENGTH_SHORT).show();


                    } else {
                        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
                        LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
                        View dialogView = mInflater.inflate(R.layout.home_success_dialog, null);
                        dialogBuilder.setView(dialogView);


                        home_date = (TextView) dialogView.findViewById(R.id.home_date);
                        home_pickup = (TextView) dialogView.findViewById(R.id.home_pickup);
                        home_dropoff = (TextView) dialogView.findViewById(R.id.home_dropoff);
                        home_picktime = (TextView) dialogView.findViewById(R.id.home_picktime);
                        home_droptime = (TextView) dialogView.findViewById(R.id.home_droptime);
                        home_success = (Button) dialogView.findViewById(R.id.home_success);
                        home_failure = (Button) dialogView.findViewById(R.id.home_failure);


                        final AlertDialog alertDialog = dialogBuilder.create();
                        alertDialog.setCanceledOnTouchOutside(false);
                        alertDialog.setCancelable(false);
                        alertDialog.show();


                        home_date.setText(drop_date);
                        home_pickup.setText(modifyDrop);
                        home_dropoff.setText(modifyDrop_pick);
                        home_picktime.setText(dropHomeTime);
                        home_droptime.setText(dropHomeTime_Pick);

                        home_success.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                if (dropHomeTime.compareTo(dropHomeTime_Pick) >= 0) {
                                    Toast.makeText(MainActivity.this, "Pick time has exceeded drop time.Please select another time.", Toast.LENGTH_SHORT).show();
                                    alertDialog.cancel();
                                } else {
                                    getDrop();
                                    alertDialog.cancel();
                                    home_pick.setVisibility(View.GONE);
                                }


                            }
                        });

                        home_failure.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                alertDialog.cancel();

                            }
                        });


                        //////////////

                    }


                }


            }
        });

        cancel_both.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                both_pick.setVisibility(View.GONE);
                both_drop.setVisibility(View.GONE);
                both_picktime.setVisibility(View.GONE);
                both_droptime.setVisibility(View.GONE);
                ID_Req_Bt_Submit3.setVisibility(View.GONE);

                if (txtDate3.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter date", Toast.LENGTH_LONG).show();
                } else {
                    getCancelBoth();
                    home_pick.setVisibility(View.GONE);
                }
            }
        });

        ID_Req_Bt_Submit3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (both_pick_location.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter pick location", Toast.LENGTH_LONG).show();
                } else if (both_drop_location.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter drop location", Toast.LENGTH_LONG).show();
                } else if (txtDate3.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter date", Toast.LENGTH_LONG).show();
                } else if (txtTime3.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter pick time", Toast.LENGTH_LONG).show();
                } else if (txtTime4.getText().equals("")) {
                    Toast.makeText(getApplicationContext(), "please enter drop time", Toast.LENGTH_LONG).show();
                } else {


                    pickString = "06:00";

                    dropString = "16:30";


                    if (both_date.equals(formattedDate)) {
                        if ((currentDateTimeString.compareTo(pickString) > 0)) {
                            //Toast.makeText(MainActivity.this, "Success", Toast.LENGTH_SHORT).show();

                            Toast.makeText(MainActivity.this, "Pick Change is available only till 6:00 am", Toast.LENGTH_SHORT).show();

                        } else if ((currentDateTimeString.compareTo(dropString) < 0)) {
                            Toast.makeText(MainActivity.this, "Drop Change is available only till 4:30 pm", Toast.LENGTH_SHORT).show();

                        } else {


                            AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
                            LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
                            View dialogView = mInflater.inflate(R.layout.home_success_dialog, null);
                            dialogBuilder.setView(dialogView);

                            home_date = (TextView) dialogView.findViewById(R.id.home_date);
                            home_pickup = (TextView) dialogView.findViewById(R.id.home_pickup);
                            home_dropoff = (TextView) dialogView.findViewById(R.id.home_dropoff);
                            home_picktime = (TextView) dialogView.findViewById(R.id.home_picktime);
                            home_droptime = (TextView) dialogView.findViewById(R.id.home_droptime);
                            home_success = (Button) dialogView.findViewById(R.id.home_success);
                            home_failure = (Button) dialogView.findViewById(R.id.home_failure);


                            final AlertDialog alertDialog = dialogBuilder.create();
                            alertDialog.setCanceledOnTouchOutside(false);
                            alertDialog.setCancelable(false);
                            alertDialog.show();

                            home_date.setText(both_date);
                            home_pickup.setText(bothPick);
                            home_dropoff.setText(bothDrop);
                            home_picktime.setText(bothPickHomeTime);
                            home_droptime.setText(bothDropHomeTime);

                            home_success.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    if (bothPickHomeTime.compareTo(bothDropHomeTime) >= 0) {
                                        Toast.makeText(MainActivity.this, "Pick time has exceeded drop time.Please select another time.", Toast.LENGTH_SHORT).show();
                                        alertDialog.cancel();
                                    } else {
                                        getBoth();
                                        alertDialog.cancel();
                                        home_pick.setVisibility(View.GONE);
                                    }

                                }
                            });

                            home_failure.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    alertDialog.cancel();

                                }
                            });


                            ////////////////


                        }

                    } else if (both_date.equals(nextDate)) {
                        if (c.getTime().compareTo(tomorrowpick) >= 0) {
                            Toast.makeText(MainActivity.this, "Pick Change is available only till 6:00 am", Toast.LENGTH_SHORT).show();

                        } else if (c.getTime().compareTo(tomorrowdrop) >= 0) {
                            Toast.makeText(MainActivity.this, "Drop Change is available only till 4:30 pm", Toast.LENGTH_SHORT).show();


                        } else {

                            AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
                            LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
                            View dialogView = mInflater.inflate(R.layout.home_success_dialog, null);
                            dialogBuilder.setView(dialogView);

                            home_date = (TextView) dialogView.findViewById(R.id.home_date);
                            home_pickup = (TextView) dialogView.findViewById(R.id.home_pickup);
                            home_dropoff = (TextView) dialogView.findViewById(R.id.home_dropoff);
                            home_picktime = (TextView) dialogView.findViewById(R.id.home_picktime);
                            home_droptime = (TextView) dialogView.findViewById(R.id.home_droptime);
                            home_success = (Button) dialogView.findViewById(R.id.home_success);
                            home_failure = (Button) dialogView.findViewById(R.id.home_failure);


                            final AlertDialog alertDialog = dialogBuilder.create();
                            alertDialog.setCanceledOnTouchOutside(false);
                            alertDialog.setCancelable(false);
                            alertDialog.show();

                            home_date.setText(both_date);
                            home_pickup.setText(bothPick);
                            home_dropoff.setText(bothDrop);
                            home_picktime.setText(bothPickHomeTime);
                            home_droptime.setText(bothDropHomeTime);

                            home_success.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    if (bothPickHomeTime.compareTo(bothDropHomeTime) >= 0) {
                                        Toast.makeText(MainActivity.this, "Pick time has exceeded drop time.Please select another time.", Toast.LENGTH_SHORT).show();
                                        alertDialog.cancel();
                                    } else {
                                        getBoth();
                                        alertDialog.cancel();
                                        home_pick.setVisibility(View.GONE);
                                    }

                                }
                            });

                            home_failure.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    alertDialog.cancel();

                                }
                            });
                        }
                    } else {
                        if (c.getTime().compareTo(tomorrowpick) >= 0) {
                            Toast.makeText(MainActivity.this, "Pick Change is available only till 6:00 am", Toast.LENGTH_SHORT).show();

                        } else if (c.getTime().compareTo(tomorrowdrop) >= 0) {
                            Toast.makeText(MainActivity.this, "Drop Change is available only till 4:30 pm", Toast.LENGTH_SHORT).show();


                        } else {

                            AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
                            LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
                            View dialogView = mInflater.inflate(R.layout.home_success_dialog, null);
                            dialogBuilder.setView(dialogView);

                            home_date = (TextView) dialogView.findViewById(R.id.home_date);
                            home_pickup = (TextView) dialogView.findViewById(R.id.home_pickup);
                            home_dropoff = (TextView) dialogView.findViewById(R.id.home_dropoff);
                            home_picktime = (TextView) dialogView.findViewById(R.id.home_picktime);
                            home_droptime = (TextView) dialogView.findViewById(R.id.home_droptime);
                            home_success = (Button) dialogView.findViewById(R.id.home_success);
                            home_failure = (Button) dialogView.findViewById(R.id.home_failure);


                            final AlertDialog alertDialog = dialogBuilder.create();
                            alertDialog.setCanceledOnTouchOutside(false);
                            alertDialog.setCancelable(false);
                            alertDialog.show();

                            home_date.setText(both_date);
                            home_pickup.setText(bothPick);
                            home_dropoff.setText(bothDrop);
                            home_picktime.setText(bothPickHomeTime);
                            home_droptime.setText(bothDropHomeTime);

                            home_success.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    if (bothPickHomeTime.compareTo(bothDropHomeTime) >= 0) {
                                        Toast.makeText(MainActivity.this, "Pick time has exceeded drop time.Please select another time.", Toast.LENGTH_SHORT).show();
                                        alertDialog.cancel();
                                    } else {
                                        getBoth();
                                        alertDialog.cancel();
                                        home_pick.setVisibility(View.GONE);
                                    }

                                }
                            });

                            home_failure.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    alertDialog.cancel();

                                }
                            });
                        }
                    }
                    System.out.println("HAIII" + c.getTime());
                    System.out.println("HAIII" + tomorrowpick);
                    System.out.println("HAIII" + nextDate);
                    System.out.println("HAIII" + both_date);
                    System.out.println("HAIII" + tomorrowdrop);


                }


            }
        });

//        vst_menu_container_holder = (RelativeLayout) findViewById(R.id.ID_vst_menu_container_holder);
//        vst_menu_container_holder.setVisibility(View.GONE);

        locationHelper = new LocationHelper(MainActivity.this);
        loadingScreen = new LoadingScreen(MainActivity.this, (ViewGroup) getWindow().getDecorView().getRootView());

        initVSTMenus();

        loadingScreen.showLocationLoading(new LoadingScreen.LoadingLocationListner() {
            @Override
            public void onLoadingStarted() {
                locationHelper.lastKnowLocation();
                locationHelper.setListner(new LocationHelper.LocationChangeListner() {
                    @Override
                    public void onLocationChanged(Location location) {
                        if (location.getAccuracy() <= 6) {
                            UserLocationManager.CURRENT_FINE_LOCATION = location;
                            UserLocationManager.CURRENT_LOCATION_INFO = new LocationInfo(location.getLatitude(), location.getLongitude(), "");
                            if (mMap != null && !isLocationMapped && UserLocationManager.SELECTED_LOCATION_INFO == null) {
                                isLocationMapped = true;
                                UserLocationManager.SELECTED_LOCATION_INFO = new LocationInfo(location.getLatitude(), location.getLongitude(), "");
                                loadingScreen.cancelLocationLoading();
                                setAccuratePosition(true, true);
//                                vst_menu_container_holder.setVisibility(View.VISIBLE);
                            }
                        }
                    }
                });
            }

            @Override
            public void onManualPickLocation(boolean isManual) {
                if (isManual) {

                    loadingScreen.cancelLocationLoading();
                    new LocationFused(MainActivity.this, new LocationFused.LocationObtainedListner() {
                        @Override
                        public void OnLocationReceived(Location coarselocation) {
                            if (coarselocation != null) {
                                try {
                                    //check it has accuracy < 25 to 100  is display//has gone upto acuracy 2599.99
                                    Date date = new Date(coarselocation.getTime());
                                    String stringDate = DateFormat.getDateTimeInstance().format(date);
                                    Log.e("CoarseAccuracy", "Acc:" + coarselocation.getAccuracy()
                                            + "\nTime: " + stringDate
                                            + "\nprovider: " + coarselocation.getProvider());

                                    animateToLocation(coarselocation.getLatitude(), coarselocation.getLongitude());
                                    UserLocationManager.CURRENT_COARSE_LOCATION = coarselocation;
                                    UserLocationManager.CURRENT_COARSE_LOCATION_INFO = new LocationInfo(coarselocation.getLatitude(), coarselocation.getLongitude(), "");
                                    UserLocationManager.SELECTED_LOCATION_INFO = new LocationInfo(coarselocation.getLatitude(), coarselocation.getLongitude(), "");


//                        setAddressofLocation(UserLocationManager.SELECTED_LOCATION_INFO);
                                    new GetGeoAddress(MainActivity.this, UserLocationManager.SELECTED_LOCATION_INFO).start();


                                    m_lat = String.valueOf(coarselocation.getLatitude());
                                    m_lng = String.valueOf(coarselocation.getLongitude());
                                    lat = coarselocation.getLatitude();
                                    lng = coarselocation.getLongitude();

                                    tinyDB.putString("panic_lat", m_lat);
                                    tinyDB.putString("panic_lng", m_lng);


                                    Geocoder gcd = new Geocoder(getApplicationContext(), Locale.getDefault());
                                    List<Address> addresses = gcd.getFromLocation(lat, lng, 1);
                                    if (addresses.size() > 0) {
                                        origin_name = addresses.get(0).getAddressLine(0);
                                        //  String addressLine = addresses.get(0).getAddressLine(0);
                                        //  System.out.println("jjjjjjjjjjj " + addressLine);

                                    } else {
                                        // do your stuff
                                    }
                                    System.out.println("444444444444444444444444" + m_lat);
                                    System.out.println("444444444444444444444444" + origin_name);

                                    System.out.println("444444444444444444444444" + m_lng);
                                    getCabList();
                                } catch (Exception e) {

                                }
                            }
                        }
                    });
                    //mManulaIconField.setVisibility(View.VISIBLE);

                    selectManualLocatio(true);
                    //  vst_menu_container_holder.setVisibility(View.VISIBLE);
                }
            }

        });

        if (UserLocationManager.CURRENT_FINE_LOCATION != null) {
            isLocationMapped = true;
            loadingScreen.cancelLocationLoading();
            setAccuratePosition(true, true);
//            vst_menu_container_holder.setVisibility(View.VISIBLE);
        }

//        mMapMenu = (RelativeLayout) findViewById(R.id.ID_vst_menu_container_holder);
        ImageButton drawer_icon = (ImageButton) findViewById(R.id.ID_nav_drawer);
        ImageButton panic_button = (ImageButton) findViewById(R.id.ID_panic_button);


        rideButonConatiner = (LinearLayout) findViewById(R.id.ID_RideButtonsContainer);
//        rideButonConatiner.setVisibility(View.GONE);
        searchLocationName = (TextView) findViewById(R.id.ID_Req_et_SearchLocation);
        searchLocationName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                selectManualLocatio(false);
                START_LOC_RESULT = true;
                IS_MARKER_DESTINATION = false;
                mManulaIconField.setImageResource(R.drawable.ic_user_pin_main);
//                mManulaIconField.setImageResource(R.drawable.ic_user_pin);
                findPlace();

                // mWheretogoContainer.animate().translationY(0).setDuration(300).setInterpolator(new AccelerateInterpolator()).setListener(null).start();
                //drawallLatLng();
            }
        });
//        mCloseWheretogoContainer = (ImageButton) findViewById(R.id.ID_Close_wheretogoContainer);


        searchDropLocation = (TextView) findViewById(R.id.ID_Req_et_SearchLocation11);
        searchDropLocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // selectManualLocatio(false);
                // START_LOC_RESULT = true;
                //  IS_MARKER_DESTINATION = false;
                // mManulaIconField.setImageResource(R.drawable.ic_user_pin_main);
//                mManulaIconField.setImageResource(R.drawable.ic_user_pin);
                //findPlace(PlaceAutocomplete.MODE_FULLSCREEN);

                //  selectedplace = "origin";

                DROP_RESULT = false;
                MODIFY_RESULT = true;
                findPlaces();

            }

        });


        modify_pick_up_location = (TextView) findViewById(R.id.ID_Req_et_SearchLocation111);
        modify_pick_up_location.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // selectManualLocatio(false);
                // START_LOC_RESULT = true;
                //  IS_MARKER_DESTINATION = false;
                // mManulaIconField.setImageResource(R.drawable.ic_user_pin_main);
//                mManulaIconField.setImageResource(R.drawable.ic_user_pin);
                //findPlace(PlaceAutocomplete.MODE_FULLSCREEN);

                //  selectedplace = "origin";

                DROP_RESULT = false;
                MODIFY_RESULT_PICK = true;
                PICK_DROP_RESULT = false;
                MODIFY_RESULT = false;
                findPlaces();

            }

        });
        modify_pick_up_location_drop = (TextView) findViewById(R.id.ID_Req_et_SearchLocation111_drop);
        modify_pick_up_location_drop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // selectManualLocatio(false);
                // START_LOC_RESULT = true;
                //  IS_MARKER_DESTINATION = false;
                // mManulaIconField.setImageResource(R.drawable.ic_user_pin_main);
//                mManulaIconField.setImageResource(R.drawable.ic_user_pin);
                //findPlace(PlaceAutocomplete.MODE_FULLSCREEN);

                //  selectedplace = "origin";

                DROP_RESULT = false;
                MODIFY_RESULT_PICK = false;
                PICK_DROP_RESULT = true;
                MODIFY_RESULT = false;
                findPlaces();

            }

        });

        modify_drop_off_location = (TextView) findViewById(R.id.ID_Req_et_SearchLocation2);
        modify_drop_off_location.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // selectManualLocatio(false);
                // START_LOC_RESULT = true;
                //  IS_MARKER_DESTINATION = false;
                // mManulaIconField.setImageResource(R.drawable.ic_user_pin_main);
//                mManulaIconField.setImageResource(R.drawable.ic_user_pin);
                //findPlace(PlaceAutocomplete.MODE_FULLSCREEN);

                //  selectedplace = "origin";
                MODIFY_RESULT = false;
                DROP_RESULT = true;
                DROP_RESULT_PICK = false;
                DROP_RESULT_DROP = true;
                findPlaces();

            }

        });

        modify_drop_off_location_pick = (TextView) findViewById(R.id.ID_Req_et_SearchLocation22);
        modify_drop_off_location_pick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // selectManualLocatio(false);
                // START_LOC_RESULT = true;
                //  IS_MARKER_DESTINATION = false;
                // mManulaIconField.setImageResource(R.drawable.ic_user_pin_main);
//                mManulaIconField.setImageResource(R.drawable.ic_user_pin);
                //findPlace(PlaceAutocomplete.MODE_FULLSCREEN);

                //  selectedplace = "origin";
                MODIFY_RESULT = false;
                DROP_RESULT = true;
                DROP_RESULT_PICK = true;
                DROP_RESULT_DROP = false;
                findPlaces();

            }

        });
        both_pick_location = (TextView) findViewById(R.id.ID_Req_et_SearchLocation3);
        both_pick_location.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // selectManualLocatio(false);
                // START_LOC_RESULT = true;
                //  IS_MARKER_DESTINATION = false;
                // mManulaIconField.setImageResource(R.drawable.ic_user_pin_main);
//                mManulaIconField.setImageResource(R.drawable.ic_user_pin);
                //findPlace(PlaceAutocomplete.MODE_FULLSCREEN);

                //  selectedplace = "origin";
                MODIFY_RESULT = false;
                BOTH_RESULT = true;
                selectedplace = "pick";
                findPlaces();

            }

        });


        both_drop_location = (TextView) findViewById(R.id.ID_Req_et_SearchLocation4);
        both_drop_location.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // selectManualLocatio(false);
                // START_LOC_RESULT = true;
                //  IS_MARKER_DESTINATION = false;
                // mManulaIconField.setImageResource(R.drawable.ic_user_pin_main);
//                mManulaIconField.setImageResource(R.drawable.ic_user_pin);
                //findPlace(PlaceAutocomplete.MODE_FULLSCREEN);

                //  selectedplace = "origin";
                MODIFY_RESULT = false;
                BOTH_RESULT = false;
                selectedplace = "drop";
                findPlaces();

            }

        });
//        ll_drop=(LinearLayout)findViewById(R.id.ll_drop);
//        ll_drop.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                selectManualLocatio(false);
//                START_LOC_RESULT = false;
//                IS_MARKER_DESTINATION = true;
//                mManulaIconField.setImageResource(R.drawable.ic_user_pin_main);
////                mManulaIconField.setImageResource(R.drawable.ic_user_pin_destination);
//                findPlace(PlaceAutocomplete.MODE_FULLSCREEN);
//
//            }
//        });

        searchDestinationName = (TextView) findViewById(R.id.ID_Req_et_SearchLocation1);
        searchDestinationName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                selectManualLocatio(false);
                START_LOC_RESULT = false;
                IS_MARKER_DESTINATION = true;
                mManulaIconField.setImageResource(R.drawable.ic_user_pin_main);
//                mManulaIconField.setImageResource(R.drawable.ic_user_pin_destination);
                findPlace();
                //drawallLatLng();
            }
        });
//        mCloseWheretogoContainer.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                closeWhereToGo();
//            }
//        });


        searchLocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                START_LOC_RESULT = true;
                findPlace();
            }
        });

        panic_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), PanicAct.class));
            }
        });

        drawer = (DrawerLayout) findViewById(R.id.drawer_layout);

        drawer_icon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drawer.openDrawer(GravityCompat.START);
            }
        });


        navigationView.setNavigationItemSelectedListener(this);

/////User Information//////
        pref = getApplicationContext().getSharedPreferences("Grse", MODE_PRIVATE);

        String user = pref.getString(AppConstants.USERF, "");
        UserModel userModel = gson.fromJson(user, UserModel.class);
        UserInfoPref.getInstance(MainActivity.this).setUserMobile(userModel.getMobileNo());
        UserInfoPref.getInstance(MainActivity.this).setUserName(userModel.getName());

        TextView userName = (TextView) navigationView.getHeaderView(0).findViewById(R.id.ID_nav_User_Name);
        userName.setText(userModel.getName());
        TextView userNumber = (TextView) navigationView.getHeaderView(0).findViewById(R.id.ID_nav_User_Number);
        userNumber.setText(userModel.getMobileNo());

        mUserImageView = (CircleImageView) navigationView.getHeaderView(0).findViewById(R.id.ID_Nav_User_ImageView);
        mUserImageView.setDrawingCacheEnabled(true);
        mUserImageView.setImageResource(R.drawable.ic_default_avatar);

        mEditProfile = (ImageButton) navigationView.getHeaderView(0).findViewById(R.id.ID_nav_edit_profile);
        mEditProfile.setOnClickListener(this);

        //////////////
        mContainerOverMap = (RelativeLayout) findViewById(R.id.IDContainerOverMap);
        mContainer = (RelativeLayout) findViewById(R.id.IDontainer);
        mMapContainer = (RelativeLayout) findViewById(R.id.IDmapContainer);//LinearLayout
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map1);


        mapFragment.getMapAsync(MainActivity.this);


    }

    private void unhideItem() {
        Menu nav_Menu = navigationView.getMenu();
        nav_Menu.findItem(R.id.nav_homepick_exceptions).setVisible(true);
        nav_Menu.findItem(R.id.nav_homepick_drop).setVisible(true);
    }

    private void hideItem() {

        Menu nav_Menu = navigationView.getMenu();
        nav_Menu.findItem(R.id.nav_homepick_exceptions).setVisible(false);
        nav_Menu.findItem(R.id.nav_homepick_drop).setVisible(false);

    }

    private void getCancelBoth() {

        String user = pref.getString(AppConstants.USERF, "");
        UserModel userModel = gson.fromJson(user, UserModel.class);

        HomePickDropModel homePickDropModel = new HomePickDropModel();
        homePickDropModel.setUserid(userModel.getId());
        homePickDropModel.setDate(both_date);
        homePickDropModel.setPickStatus("0");
        homePickDropModel.setDropStatus("0");
        homePickDropModel.setChanged_param("BOTH");

        HomepickModel homepickModel = new HomepickModel();
        homepickModel.setDropTime(dropTime);
        homepickModel.setPickupTime(pickupTime);

        TrackFromModel trackFromModel = new TrackFromModel();
        trackFromModel.setLatitude(from_lat);
        trackFromModel.setLongitude(from_lng);
        trackFromModel.setPlaceName(from_place);
        homepickModel.setLocationFrom(trackFromModel);

        TrackToModel trackToModel = new TrackToModel();
        trackToModel.setLatitude(to_lat);
        trackToModel.setLongitude(to_lng);
        trackToModel.setPlaceName(to_place);
        homepickModel.setLocationTo(trackToModel);

        homePickDropModel.setHomepickModel(homepickModel);

        loadingScreen.showLoading();
        Call<HomePickResponseModel> call = apiInterface.getHome(homePickDropModel);
        call.enqueue(new Callback<HomePickResponseModel>() {
            @Override
            public void onResponse(Call<HomePickResponseModel> call, Response<HomePickResponseModel> response) {

                if (response.body() != null) {
                    loadingScreen.cancelLoadingImediate();


                    if (response.body().getMessage().equals("Success")) {


                        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
                        LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
                        View dialogView = mInflater.inflate(R.layout.both_cancelled, null);
                        dialogBuilder.setView(dialogView);

                        home_date = (TextView) dialogView.findViewById(R.id.home_date);

                        home_success = (Button) dialogView.findViewById(R.id.home_success);


                        final AlertDialog alertDialog = dialogBuilder.create();
                        alertDialog.setCanceledOnTouchOutside(false);
                        alertDialog.setCancelable(false);
                        alertDialog.show();

                        home_date.setText(both_date);


                        home_success.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                alertDialog.cancel();

                            }
                        });


                    } else {


                        final AlertDialog alertDialog = new AlertDialog.Builder(
                                MainActivity.this).create();
                        alertDialog.setCanceledOnTouchOutside(false);
                        alertDialog.setCancelable(false);

                        alertDialog.setTitle("Alert");

                        // Setting Dialog Message
                        alertDialog.setMessage(response.body().getMessage());

                        // Setting Icon to Dialog
                        alertDialog.setIcon(R.drawable.alert);

                        // Setting OK Button
                        alertDialog.setButton("OK", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                alertDialog.dismiss();
                                // Write your code here to execute after dialog closed
                                //  Toast.makeText(getApplicationContext(), "You clicked on OK", Toast.LENGTH_SHORT).show();
                            }
                        });

                        // Showing Alert Message
                        alertDialog.show();


                    }


                } else {

                    //     showMessage(response.body().getMessage()+"");
                }
            }
            // }

            @Override
            public void onFailure(Call<HomePickResponseModel> call, Throwable t) {

            }
        });


    }

    private void getCancelDrop() {

        String user = pref.getString(AppConstants.USERF, "");
        UserModel userModel = gson.fromJson(user, UserModel.class);

        HomePickDropModel homePickDropModel = new HomePickDropModel();
        homePickDropModel.setUserid(userModel.getId());
        homePickDropModel.setDate(drop_date);
        homePickDropModel.setCancel_status("1");
        homePickDropModel.setChanged_param("DROP");

        HomepickModel homepickModel = new HomepickModel();
        homepickModel.setDropTime(dropHomeTime_Pick + ":" + "00");
        homepickModel.setPickupTime(dropHomeTime);

        TrackFromModel trackFromModel = new TrackFromModel();
        trackFromModel.setLatitude(f);
        trackFromModel.setLongitude(i);
        trackFromModel.setPlaceName(modifyDrop);
        homepickModel.setLocationFrom(trackFromModel);

        TrackToModel trackToModel = new TrackToModel();
        trackToModel.setLatitude(f_pick);
        trackToModel.setLongitude(i_pick);
        trackToModel.setPlaceName(modifyDrop_pick);
        homepickModel.setLocationTo(trackToModel);

        homePickDropModel.setHomepickModel(homepickModel);

        Log.e("PICK CHANGESSS", new Gson().toJson(homePickDropModel));

        loadingScreen.showLoading();


        Call<HomePickResponseModel> call = apiInterface.getHome(homePickDropModel);
        call.enqueue(new Callback<HomePickResponseModel>() {
            @Override
            public void onResponse(Call<HomePickResponseModel> call, Response<HomePickResponseModel> response) {

                if (response.body() != null) {

                    loadingScreen.cancelLoadingImediate();


                    if (response.body().getMessage().equals("Success")) {


//                        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
//                        LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
//                        View dialogView = mInflater.inflate(R.layout.drop_cancelled, null);
//                        dialogBuilder.setView(dialogView);
//
//                        home_date = (TextView) dialogView.findViewById(R.id.home_date);
//                        home_pickup = (TextView) dialogView.findViewById(R.id.home_pickup);
//                        home_picktime = (TextView) dialogView.findViewById(R.id.home_picktime);
//                        home_success = (Button) dialogView.findViewById(R.id.home_success);
//
//
//                        final AlertDialog alertDialog = dialogBuilder.create();
//                        alertDialog.setCanceledOnTouchOutside(false);
//                        alertDialog.setCancelable(false);
//                        alertDialog.show();
//
//                        home_date.setText(drop_date);
//                        home_pickup.setText(from_place);
//                        home_picktime.setText(pickupTime);
//
//
//                        home_success.setOnClickListener(new View.OnClickListener() {
//                            @Override
//                            public void onClick(View view) {
//                                alertDialog.cancel();
//
//                            }
//                        });

                        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
                        LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
                        View dialogView = mInflater.inflate(R.layout.list_cancel, null);
                        dialogBuilder.setView(dialogView);
                        OK_DONE = (Button) dialogView.findViewById(R.id.OK_DONE);

                        final AlertDialog alertDialog = dialogBuilder.create();
                        alertDialog.setCanceledOnTouchOutside(false);
                        alertDialog.setCancelable(false);
                        alertDialog.show();

                        OK_DONE.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                alertDialog.cancel();

                            }
                        });


                    } else {
                        // Toast.makeText(MainActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();


                        final AlertDialog alertDialog = new AlertDialog.Builder(
                                MainActivity.this).create();
                        alertDialog.setCanceledOnTouchOutside(false);
                        alertDialog.setCancelable(false);

                        alertDialog.setTitle("Alert");

                        // Setting Dialog Message
                        alertDialog.setMessage(response.body().getMessage());

                        // Setting Icon to Dialog
                        alertDialog.setIcon(R.drawable.alert);

                        // Setting OK Button
                        alertDialog.setButton("OK", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                alertDialog.dismiss();
                                // Write your code here to execute after dialog closed
                                //  Toast.makeText(getApplicationContext(), "You clicked on OK", Toast.LENGTH_SHORT).show();
                            }
                        });

                        // Showing Alert Message
                        alertDialog.show();


                    }


                } else {

                    //     showMessage(response.body().getMessage()+"");
                }
            }
            // }

            @Override
            public void onFailure(Call<HomePickResponseModel> call, Throwable t) {
                // Log error here since request failed
                // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
//                Log.e(TAG, t.toString());
            }
        });


    }

    private void refreshMap(View v) {
        final View view = v;

        TranslateAnimation mAnimation = new TranslateAnimation(
                TranslateAnimation.ABSOLUTE, 0f,
                TranslateAnimation.ABSOLUTE, 0f,
                TranslateAnimation.RELATIVE_TO_PARENT, 0f,
                TranslateAnimation.RELATIVE_TO_PARENT, 0.15f);
        mAnimation.setDuration(250);
        mAnimation.setRepeatCount(1);
        mAnimation.setRepeatMode(Animation.REVERSE);
        mAnimation.setInterpolator(new AnticipateInterpolator());
        view.setAnimation(mAnimation);
        view.startAnimation(mAnimation);

        view.animate().rotationBy(720).setDuration(1200).start();


        try {
            // getMenuList(UserLocationManager.SELECTED_LOCATION_INFO);
        } catch (Exception e) {

        }
    }

    private void getCancelPick() {


        // DecimalFormat df2 = new DecimalFormat(".##");


// Now formattedDate have current date/time
        String user = pref.getString(AppConstants.USERF, "");
        UserModel userModel = gson.fromJson(user, UserModel.class);

        HomePickDropModel homePickDropModel = new HomePickDropModel();
        homePickDropModel.setUserid(userModel.getId());
        homePickDropModel.setDate(modify_date);
        homePickDropModel.setCancel_status("1");
        homePickDropModel.setChanged_param("PICK");

        HomepickModel homepickModel = new HomepickModel();
        homepickModel.setDropTime(pickHomeTime_drop);
        homepickModel.setPickupTime(pickHomeTime + ":" + "00");

        TrackFromModel trackFromModel = new TrackFromModel();
        trackFromModel.setLatitude(pick_z);
        trackFromModel.setLongitude(pick_e);
        trackFromModel.setPlaceName(modifyPick_drop);
        homepickModel.setLocationFrom(trackFromModel);

        TrackToModel trackToModel = new TrackToModel();
        trackToModel.setLatitude(z);
        trackToModel.setLongitude(e);
        trackToModel.setPlaceName(modifyPick);
        homepickModel.setLocationTo(trackToModel);

        homePickDropModel.setHomepickModel(homepickModel);

        Log.v("PICK CHANGE", new Gson().toJson(homePickDropModel));
        loadingScreen.showLoading();
        Call<HomePickResponseModel> call = apiInterface.getHome(homePickDropModel);
        call.enqueue(new Callback<HomePickResponseModel>() {
            @Override
            public void onResponse(Call<HomePickResponseModel> call, Response<HomePickResponseModel> response) {

                if (response.body() != null) {
                    loadingScreen.cancelLoadingImediate();


                    if (response.body().getMessage().equals("Success")) {


//                        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
//                        LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
//                        View dialogView = mInflater.inflate(R.layout.pick_cancelled, null);
//                        dialogBuilder.setView(dialogView);
//
//                        home_date = (TextView) dialogView.findViewById(R.id.home_date);
//                        home_dropoff = (TextView) dialogView.findViewById(R.id.home_dropoff);
//                        home_droptime = (TextView) dialogView.findViewById(R.id.home_droptime);
//                        home_success = (Button) dialogView.findViewById(R.id.home_success);
//
//
//                        final AlertDialog alertDialog = dialogBuilder.create();
//                        alertDialog.setCanceledOnTouchOutside(false);
//                        alertDialog.setCancelable(false);
//                        alertDialog.show();
//
//                        home_date.setText(modify_date);
//                        home_dropoff.setText(to_place);
//                        home_droptime.setText(dropTime);
//
//                        home_success.setOnClickListener(new View.OnClickListener() {
//                            @Override
//                            public void onClick(View view) {
//                                alertDialog.cancel();
//
//                            }
//                        });

                        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
                        LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
                        View dialogView = mInflater.inflate(R.layout.list_cancel, null);
                        dialogBuilder.setView(dialogView);
                        OK_DONE = (Button) dialogView.findViewById(R.id.OK_DONE);

                        final AlertDialog alertDialog = dialogBuilder.create();
                        alertDialog.setCanceledOnTouchOutside(false);
                        alertDialog.setCancelable(false);
                        alertDialog.show();

                        OK_DONE.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                alertDialog.cancel();

                            }
                        });


                    } else {
                        // Toast.makeText(MainActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();


                        final AlertDialog alertDialog = new AlertDialog.Builder(
                                MainActivity.this).create();

                        alertDialog.setCanceledOnTouchOutside(false);
                        alertDialog.setCancelable(false);
                        alertDialog.setTitle("Alert");

                        // Setting Dialog Message
                        alertDialog.setMessage(response.body().getMessage());

                        // Setting Icon to Dialog
                        alertDialog.setIcon(R.drawable.alert);

                        // Setting OK Button
                        alertDialog.setButton("OK", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                alertDialog.dismiss();
                                // Write your code here to execute after dialog closed
                                //  Toast.makeText(getApplicationContext(), "You clicked on OK", Toast.LENGTH_SHORT).show();
                            }
                        });

                        // Showing Alert Message
                        alertDialog.show();


                    }


                } else {

                    //     showMessage(response.body().getMessage()+"");
                }
            }
            // }

            @Override
            public void onFailure(Call<HomePickResponseModel> call, Throwable t) {
                // Log error here since request failed
                // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
//                Log.e(TAG, t.toString());
            }
        });


    }

    private void getBoth() {


        // DecimalFormat df2 = new DecimalFormat(".##");


// Now formattedDate have current date/time
        String user = pref.getString(AppConstants.USERF, "");
        UserModel userModel = gson.fromJson(user, UserModel.class);

        HomePickDropModel homePickDropModel = new HomePickDropModel();
        homePickDropModel.setUserid(userModel.getId());
        homePickDropModel.setDate(both_date);
        homePickDropModel.setPickStatus("1");
        homePickDropModel.setDropStatus("1");
        homePickDropModel.setChanged_param("BOTH");


        HomepickModel homepickModel = new HomepickModel();
        homepickModel.setDropTime(bothDropHomeTime + ":" + "00");
        homepickModel.setPickupTime(bothPickHomeTime + ":" + "00");

        TrackFromModel trackFromModel = new TrackFromModel();
        trackFromModel.setLatitude(t);
        trackFromModel.setLongitude(n);
        trackFromModel.setPlaceName(bothPick);
        homepickModel.setLocationFrom(trackFromModel);

        TrackToModel trackToModel = new TrackToModel();
        trackToModel.setLatitude(w);
        trackToModel.setLongitude(q);
        trackToModel.setPlaceName(bothDrop);
        homepickModel.setLocationTo(trackToModel);

        homePickDropModel.setHomepickModel(homepickModel);

        loadingScreen.showLoading();
        Call<HomePickResponseModel> call = apiInterface.getHome(homePickDropModel);
        call.enqueue(new Callback<HomePickResponseModel>() {
            @Override
            public void onResponse(Call<HomePickResponseModel> call, Response<HomePickResponseModel> response) {

                if (response.body() != null) {
                    loadingScreen.cancelLoadingImediate();


                    if (response.body().getMessage().equals("Success")) {

                        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
                        LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
                        View dialogView = mInflater.inflate(R.layout.list_cancel, null);
                        dialogBuilder.setView(dialogView);
                        OK_DONE = (Button) dialogView.findViewById(R.id.OK_DONE);

                        final AlertDialog alertDialog = dialogBuilder.create();
                        alertDialog.setCanceledOnTouchOutside(false);
                        alertDialog.setCancelable(false);
                        alertDialog.show();

                        OK_DONE.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                alertDialog.cancel();

                            }
                        });


                    } else {
                        Toast.makeText(MainActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }


                } else {

                    //     showMessage(response.body().getMessage()+"");

                }
            }
            // }

            @Override
            public void onFailure(Call<HomePickResponseModel> call, Throwable t) {
                // Log error here since request failed
                // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
//                Log.e(TAG, t.toString());
            }
        });


    }

    private void getDrop() {


        // DecimalFormat df2 = new DecimalFormat(".##");


// Now formattedDate have current date/time
        String user = pref.getString(AppConstants.USERF, "");
        UserModel userModel = gson.fromJson(user, UserModel.class);

        HomePickDropModel homePickDropModel = new HomePickDropModel();
        homePickDropModel.setUserid(userModel.getId());
        homePickDropModel.setDate(drop_date);
        homePickDropModel.setCancel_status("0");
        homePickDropModel.setChanged_param("DROP");

        HomepickModel homepickModel = new HomepickModel();
        homepickModel.setDropTime(dropHomeTime_Pick + ":" + "00");
        homepickModel.setPickupTime(dropHomeTime);

        TrackFromModel trackFromModel = new TrackFromModel();
        trackFromModel.setLatitude(f);
        trackFromModel.setLongitude(i);
        trackFromModel.setPlaceName(modifyDrop);
        homepickModel.setLocationFrom(trackFromModel);

        TrackToModel trackToModel = new TrackToModel();
        trackToModel.setLatitude(f_pick);
        trackToModel.setLongitude(i_pick);
        trackToModel.setPlaceName(modifyDrop_pick);
        homepickModel.setLocationTo(trackToModel);

        homePickDropModel.setHomepickModel(homepickModel);

        Log.e("PICK CHANGESSS", new Gson().toJson(homePickDropModel));

        loadingScreen.showLoading();
        Call<HomePickResponseModel> call = apiInterface.getHome(homePickDropModel);
        call.enqueue(new Callback<HomePickResponseModel>() {
            @Override
            public void onResponse(Call<HomePickResponseModel> call, Response<HomePickResponseModel> response) {

                if (response.body() != null) {
                    loadingScreen.cancelLoadingImediate();


                    if (response.body().getMessage().equals("Success")) {


                        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
                        LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
                        View dialogView = mInflater.inflate(R.layout.list_cancel, null);
                        dialogBuilder.setView(dialogView);
                        OK_DONE = (Button) dialogView.findViewById(R.id.OK_DONE);

                        final AlertDialog alertDialog = dialogBuilder.create();
                        alertDialog.setCanceledOnTouchOutside(false);
                        alertDialog.setCancelable(false);
                        alertDialog.show();

                        OK_DONE.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                alertDialog.cancel();

                            }
                        });


                    } else {
                        Toast.makeText(MainActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }


                } else {


                }
            }
            // }

            @Override
            public void onFailure(Call<HomePickResponseModel> call, Throwable t) {
                // Log error here since request failed
                // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
//                Log.e(TAG, t.toString());
            }
        });


    }

    public void findPlacess() {


        try {
            if (!Places.isInitialized()) {
                Places.initialize(getApplicationContext(), "AIzaSyB0NZG-1R-Pi1T_A2KNsheXK6PwILYMhsY");
            }


            // Set the fields to specify which types of place data to return.
            List<Place.Field> fields = Arrays.asList(Place.Field.ID, Place.Field.NAME,Place.Field.ADDRESS, Place.Field.LAT_LNG);

            // Start the autocomplete intent.
            Intent intent = new Autocomplete.IntentBuilder(
                    AutocompleteActivityMode.FULLSCREEN, fields)
                    .build(this);
            startActivityForResult(intent, REQUEST_SELECT_PLACE);
        } catch (Exception e) {
            // TODO: Handle the error.
        }

    }


    private void getPickDrop() {


        // DecimalFormat df2 = new DecimalFormat(".##");


// Now formattedDate have current date/time
        String user = pref.getString(AppConstants.USERF, "");
        UserModel userModel = gson.fromJson(user, UserModel.class);

        HomePickDropModel homePickDropModel = new HomePickDropModel();
        homePickDropModel.setUserid(userModel.getId());
        homePickDropModel.setDate(modify_date);
        homePickDropModel.setCancel_status("0");
        homePickDropModel.setChanged_param("PICK");

        HomepickModel homepickModel = new HomepickModel();
        homepickModel.setDropTime(pickHomeTime_drop);
        homepickModel.setPickupTime(pickHomeTime + ":" + "00");

        TrackFromModel trackFromModel = new TrackFromModel();
        trackFromModel.setLatitude(pick_z);
        trackFromModel.setLongitude(pick_e);
        trackFromModel.setPlaceName(modifyPick_drop);
        homepickModel.setLocationFrom(trackFromModel);

        TrackToModel trackToModel = new TrackToModel();
        trackToModel.setLatitude(z);
        trackToModel.setLongitude(e);
        trackToModel.setPlaceName(modifyPick);
        homepickModel.setLocationTo(trackToModel);

        homePickDropModel.setHomepickModel(homepickModel);

        Log.v("PICK CHANGE", new Gson().toJson(homePickDropModel));
        loadingScreen.showLoading();


        Call<HomePickResponseModel> call = apiInterface.getHome(homePickDropModel);
        call.enqueue(new Callback<HomePickResponseModel>() {
            @Override
            public void onResponse(Call<HomePickResponseModel> call, Response<HomePickResponseModel> response) {

                if (response.body() != null) {
                    loadingScreen.cancelLoadingImediate();


                    if (response.body().getStatus().equals("success")) {


                        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
                        LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
                        View dialogView = mInflater.inflate(R.layout.list_cancel, null);
                        dialogBuilder.setView(dialogView);
                        OK_DONE = (Button) dialogView.findViewById(R.id.OK_DONE);

                        final AlertDialog alertDialog = dialogBuilder.create();
                        alertDialog.setCanceledOnTouchOutside(false);
                        alertDialog.setCancelable(false);
                        alertDialog.show();

                        OK_DONE.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                alertDialog.cancel();

                            }
                        });


                    } else if (response.body().getStatus().equals("failed")) {

                        Toast.makeText(MainActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(MainActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }


                } else {

                    //     showMessage(response.body().getMessage()+"");
                }
            }
            // }

            @Override
            public void onFailure(Call<HomePickResponseModel> call, Throwable t) {
                // Log error here since request failed
                // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
//                Log.e(TAG, t.toString());
            }
        });


    }

    private void getHome() {

        pref = getApplicationContext().getSharedPreferences("Grse", MODE_PRIVATE);

        String user = pref.getString(AppConstants.USERF, "");
        UserModel userModel = gson.fromJson(user, UserModel.class);


        HomeModel homeModel = new HomeModel();
        homeModel.setUserid(userModel.getId());


        Call<HomeResponseModel> call = apiInterface.getDataHome(homeModel);
        call.enqueue(new Callback<HomeResponseModel>() {
            @Override
            public void onResponse(Call<HomeResponseModel> call, Response<HomeResponseModel> response) {

                if (response.body() != null) {

                    if (response.body().getCode() == 1) {


                        homeResponseModel = response.body();
                        pickupTime = homeResponseModel.getPickup().getPickupTime();
                        dropTime = homeResponseModel.getPickup().getDropTime();
                        from_lat = homeResponseModel.getPickup().getLocationFrom().getLatitude();
                        from_lng = homeResponseModel.getPickup().getLocationFrom().getLongitude();
                        from_place = homeResponseModel.getPickup().getLocationFrom().getPlaceName();
                        to_lat = homeResponseModel.getPickup().getLocationTo().getLatitude();
                        to_lng = homeResponseModel.getPickup().getLocationTo().getLongitude();
                        to_place = homeResponseModel.getPickup().getLocationTo().getPlaceName();
                        //drop

                        drop_pickupTime = homeResponseModel.getDrop().getPickupTime();
                        drop_dropTime = homeResponseModel.getDrop().getDropTime();
                        drop_from_lat = homeResponseModel.getDrop().getLocationFrom().getLatitude();
                        drop_from_lng = homeResponseModel.getDrop().getLocationFrom().getLongitude();
                        drop_from_place = homeResponseModel.getDrop().getLocationFrom().getPlaceName();
                        drop_to_lat = homeResponseModel.getDrop().getLocationTo().getLatitude();
                        drop_to_lng = homeResponseModel.getDrop().getLocationTo().getLongitude();
                        drop_to_place = homeResponseModel.getDrop().getLocationTo().getPlaceName();

                        Log.v("RESPONSE", new Gson().toJson(homeResponseModel));


                        System.out.println("HHHHHHF" + from_place);
                        System.out.println("HHHHHHFT" + to_place);


                    }

                    //   Toast.makeText(MainActivity.this, response.body().getMessage(), Toast.LENGTH_LONG).show();


                } else {

                    //     showMessage(response.body().getMessage()+"");
                }
            }
            // }

            @Override
            public void onFailure(Call<HomeResponseModel> call, Throwable t) {
                // Log error here since request failed
                // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
//                Log.e(TAG, t.toString());
            }
        });
    }


    public void findPlaces() {


        try {
            if (!Places.isInitialized()) {
                Places.initialize(getApplicationContext(), "AIzaSyB0NZG-1R-Pi1T_A2KNsheXK6PwILYMhsY");
            }



            // Set the fields to specify which types of place data to return.
            List<Place.Field> fields = Arrays.asList(Place.Field.ID, Place.Field.NAME,Place.Field.ADDRESS, Place.Field.LAT_LNG);

            // Start the autocomplete intent.
            Intent intent = new Autocomplete.IntentBuilder(
                    AutocompleteActivityMode.FULLSCREEN, fields)
                    .build(this);
            startActivityForResult(intent, REQUEST_SELECT_PLACE);
        } catch (Exception e) {
            // TODO: Handle the error.
        }
    }

    private void closeWhereToGo() {
        IS_MARKER_DESTINATION = false;
        mSelectedRideTime = "";
        mSelectedRideDate = "";
        //  rideLaterContainer.setVisibility(View.VISIBLE);
        mManulaIconField.setImageResource(R.drawable.ic_user_pin_main);
//        mManulaIconField.setImageResource(R.drawable.ic_user_pin);
        mMap.clear();//added
        try {
            setCurrentLocMarker(UserLocationManager.SELECTED_LOCATION_INFO.Latitude, UserLocationManager.SELECTED_LOCATION_INFO.Longitude, UserLocationManager.SELECTED_LOCATION_INFO.Text, true);
        } catch (Exception e) {
            e.printStackTrace();
        }
//        rideButonConatiner.startAnimation(AnimationUtils.loadAnimation(MainActivity.this, android.R.anim.fade_out));
//        rideButonConatiner.setVisibility(View.GONE);
        searchDestinationName.setText("");
//        vst_menu_container_holder.startAnimation(AnimationUtils.loadAnimation(MainActivity.this, android.R.anim.fade_in));
//        vst_menu_container_holder.setVisibility(View.VISIBLE);
        // mCloseWheretogoContainer.startAnimation(AnimationUtils.loadAnimation(MainActivity.this, R.anim.zoom_in_out));
        //  mWheretogoContainer.setVisibility(View.VISIBLE);
    }

    private void setMarginAnimation(final RelativeLayout view, final boolean isdown) {
        final int marginTop = (int) DiamensionManager.getInstance(MainActivity.this).convertDpToPixel(50);
        ValueAnimator varl = ValueAnimator.ofInt(marginTop);
        varl.setDuration(100);
        varl.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {

            @Override
            public void onAnimationUpdate(ValueAnimator animation) {
                RelativeLayout.LayoutParams lp = (RelativeLayout.LayoutParams) view.getLayoutParams();
                int margin = (isdown ? (Integer) animation.getAnimatedValue() : marginTop - (Integer) animation.getAnimatedValue());
                lp.setMargins(0, margin, 0, 0);
                view.setLayoutParams(lp);
            }
        });
        varl.start();
    }


    private void initVSTMenus() {


    }


    @Override
    public void onBackPressed() {

        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {

            checkBackPressed();
        }
    }


    private void checkBackPressed() {

        if (rideLaterContainer.getVisibility() == View.VISIBLE) {
            rideLaterContainer.setVisibility(View.GONE);
            getCabList();
            refreshToMyLocation();
        } else if (one_two_ways.getVisibility() == View.VISIBLE) {
            one_two_ways.setVisibility(View.GONE);
            getCabList();
            refreshToMyLocation();
        } else if (home_pick.getVisibility() == View.VISIBLE) {
            home_pick.setVisibility(View.GONE);
            getCabList();
            refreshToMyLocation();
        } else if (overnight.getVisibility() == View.VISIBLE) {
            overnight.setVisibility(View.GONE);
            getCabList();
            refreshToMyLocation();
        }

        if (mMapContainer.getVisibility() == View.VISIBLE) {
            if (mContainer.getVisibility() == View.VISIBLE) {
                getCabList();
                refreshToMyLocation();
                canExit = false;
                mPreparedExit = false;
                mMapContainer.setVisibility(View.GONE);
            } else {
                exitApp();
            }
        } else {
            if (mContainer.getVisibility() == View.VISIBLE) {
                // mMapRefresh.setVisibility(View.VISIBLE);
                canExit = false;
                mPreparedExit = false;

                mMapContainer.setVisibility(View.VISIBLE);
                getCabList();
                refreshToMyLocation();
                // mMapMenu.setVisibility(View.VISIBLE);
                //  mPickLocationMap.setVisibility(View.VISIBLE);
                mContainer.setVisibility(View.GONE);
                //   mMap.clear(); clear user loc and navigate to selected
                mtoolTitle.setText("" + AppConstants.APP_NAME + "");
                if (UserLocationManager.SELECTED_LOCATION_INFO == null) {
                    return;
                }
                setCurrentLocMarker(UserLocationManager.SELECTED_LOCATION_INFO.Latitude, UserLocationManager.SELECTED_LOCATION_INFO.Longitude, "", true);
                // checkHomeIcons();
            } else {
                exitApp();
            }
        }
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
            setCurrentLocMarker(UserLocationManager.SELECTED_LOCATION_INFO.Latitude, UserLocationManager.SELECTED_LOCATION_INFO.Longitude, "", true);

        }
        checkHomeIcons();


    }

    private void checkHomeIcons() {
//        if (AppConstants.IS_MAP_CLEARED) {
//            setNearIcons(AppConstants.nearestIcon);
//            AppConstants.IS_MAP_CLEARED = false;
//        }
    }


    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
        mMap.getUiSettings().setRotateGesturesEnabled(false);
        mMap.setPadding(0, 0, 0, (int) DiamensionManager.getInstance(MainActivity.this).convertDpToPixel(80));
        //  mMap.getUiSettings().setRotateGesturesEnabled(false);
        mMap.getUiSettings().setCompassEnabled(false);
        mMap.getUiSettings().setMapToolbarEnabled(false);
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        //  googleMap.setMyLocationEnabled(true);
        setAccuratePosition(true, true);

    }

    private void selectManualLocatio(boolean activate) {
        if (activate) {
            try {
                mMap.setOnCameraMoveStartedListener(new GoogleMap.OnCameraMoveStartedListener() {
                    @Override
                    public void onCameraMoveStarted(int i) {
                        isCameraMoveStrated = true;

                        mManulaIconField.setVisibility(View.VISIBLE);
                        mManulaIconFieldCross.setVisibility(View.VISIBLE);

                        AnimationHelper.animateMapMarkerUp(mManulaIconField);
                        //       mMap.clear(); // remove only marker
                        try {
                            mUserMarker.remove();
                        } catch (Exception e) {

                        }

                    }
                });

                mMap.setOnCameraIdleListener(new GoogleMap.OnCameraIdleListener() {
                    @Override
                    public void onCameraIdle() {
                        isCameraMoveStrated = false;
                        final CameraPosition cameraPosition = mMap.getCameraPosition();
                        AnimationHelper.animateMapMarkerDown(mManulaIconField, new AnimationHelper.AnimationCompleteListner() {
                            @Override
                            public void onComplete() {
                                if (!isCameraMoveStrated) {
                                    setCurrentLocMarker(cameraPosition.target.latitude, cameraPosition.target.longitude, "", false);

                                    ((Vibrator) getSystemService(Context.VIBRATOR_SERVICE)).vibrate(50);

                                    mManulaIconField.setVisibility(View.INVISIBLE);
                                    mManulaIconFieldCross.setVisibility(View.INVISIBLE);


                                }
                            }
                        });
                        if (!isCameraMoveStrated) {
                            if (IS_MARKER_DESTINATION) {
                                selectManualLocatio(false);
                                UserLocationManager.SELECTED_DESTINATION_LOCATION_INFO = new LocationInfo(cameraPosition.target.latitude, cameraPosition.target.longitude, "");

                                //                        setAddressofLocation(UserLocationManager.SELECTED_LOCATION_INFO);
                                new GetGeoAddress(MainActivity.this, UserLocationManager.SELECTED_DESTINATION_LOCATION_INFO).start();
                                drawRoutetoStop();
                            } else {
                                UserLocationManager.SELECTED_LOCATION_INFO = new LocationInfo(cameraPosition.target.latitude, cameraPosition.target.longitude, "");
                                //                        setAddressofLocation(UserLocationManager.SELECTED_LOCATION_INFO);
                                new GetGeoAddress(MainActivity.this, UserLocationManager.SELECTED_LOCATION_INFO).start();

                            }

                        }
                    }
                });
            } catch (Exception e) {

            }
        } else {
            mMap.setOnCameraMoveStartedListener(null);
            mMap.setOnCameraIdleListener(null);
            if (mManulaIconField.getVisibility() == View.VISIBLE) {
                //  mMap.clear(); //remove userLoc
                final CameraPosition cameraPosition = mMap.getCameraPosition();
                setCurrentLocMarker(cameraPosition.target.latitude, cameraPosition.target.longitude, "", false);
                mManulaIconField.setVisibility(View.INVISIBLE);
                mManulaIconFieldCross.setVisibility(View.INVISIBLE);
            }
        }


    }

    //    private boolean checktimings(String time, String endtime) {
//
//        String pattern = "H:m";
//        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
//
//        try {
//            Date date1 = sdf.parse(time);
//            Date date2 = sdf.parse(endtime);
//
//            if(date1.before(date2)) {
//
//                AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
//                LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
//                View dialogView = mInflater.inflate(R.layout.home_success_dialog, null);
//                dialogBuilder.setView(dialogView);
//
//
//                home_date = (TextView) dialogView.findViewById(R.id.home_date);
//                home_pickup = (TextView) dialogView.findViewById(R.id.home_pickup);
//                home_dropoff = (TextView) dialogView.findViewById(R.id.home_dropoff);
//                home_picktime = (TextView) dialogView.findViewById(R.id.home_picktime);
//                home_droptime = (TextView) dialogView.findViewById(R.id.home_droptime);
//                home_success = (Button) dialogView.findViewById(R.id.home_success);
//                home_failure = (Button) dialogView.findViewById(R.id.home_failure);
//
//
//                final AlertDialog alertDialog = dialogBuilder.create();
//                alertDialog.setCanceledOnTouchOutside(false);
//                alertDialog.setCancelable(false);
//                alertDialog.show();
//
//
//                home_date.setText(modify_date);
//                home_pickup.setText(modifyPick);
//                home_dropoff.setText(to_place);
//                home_picktime.setText(pickHomeTime);
//                home_droptime.setText(dropTime);
//
//                home_success.setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View view) {
//                        if(pickHomeTime.compareTo(dropTime) >= 0){
//                            Toast.makeText(MainActivity.this, "Pick time has exceeded drop time.Please select another time.", Toast.LENGTH_SHORT).show();
//                            alertDialog.cancel();
//                        }else{
//                            getPickDrop();
//                            alertDialog.cancel();
//                            home_pick.setVisibility(View.GONE);
//                        }
//
//                    }
//                });
//
//                home_failure.setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View view) {
//                        alertDialog.cancel();
//
//                    }
//                });
//
//
//
///////////////////////////////////
////                getPickDrop();
////                home_pick.setVisibility(View.GONE);
//
//                return true;
//            } else {
//                Toast.makeText(this, "Pick Change is available only till 6:00 am", Toast.LENGTH_SHORT).show();
//
//                return false;
//            }
//        } catch (ParseException e){
//            e.printStackTrace();
//        }
//        return false;
//    }
//
//    private boolean checktimings1(String time, String endtime) {
//
//        String pattern = "H:m";
//        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
//
//        try {
//            Date date1 = sdf.parse(time);
//            Date date2 = sdf.parse(endtime);
//
//            if(date1.before(date2)) {
//                Toast.makeText(this, "Drop Change is available only till 4:30 pm", Toast.LENGTH_SHORT).show();
//
//
//                return true;
//            } else {
//
//
//
//                AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
//                LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
//                View dialogView = mInflater.inflate(R.layout.home_success_dialog, null);
//                dialogBuilder.setView(dialogView);
//
//
//                home_date = (TextView) dialogView.findViewById(R.id.home_date);
//                home_pickup = (TextView) dialogView.findViewById(R.id.home_pickup);
//                home_dropoff = (TextView) dialogView.findViewById(R.id.home_dropoff);
//                home_picktime = (TextView) dialogView.findViewById(R.id.home_picktime);
//                home_droptime = (TextView) dialogView.findViewById(R.id.home_droptime);
//                home_success = (Button) dialogView.findViewById(R.id.home_success);
//                home_failure = (Button) dialogView.findViewById(R.id.home_failure);
//
//
//                final AlertDialog alertDialog = dialogBuilder.create();
//                alertDialog.setCanceledOnTouchOutside(false);
//                alertDialog.setCancelable(false);
//                alertDialog.show();
//
//
//                home_date.setText(drop_date);
//                home_pickup.setText(from_place);
//                home_dropoff.setText(modifyDrop);
//                home_picktime.setText(pickupTime);
//                home_droptime.setText(dropHomeTime);
//
//                home_success.setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View view) {
//                        if(dropHomeTime.compareTo(pickupTime) <= 0){
//                            Toast.makeText(MainActivity.this, "Drop time less than pick time.Please select another time.", Toast.LENGTH_SHORT).show();
//                            alertDialog.cancel();
//                        }else{
//                            getDrop();
//                            alertDialog.cancel();
//                            home_pick.setVisibility(View.GONE);
//                        }
//
//                    }
//                });
//
//                home_failure.setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View view) {
//                        alertDialog.cancel();
//
//                    }
//                });
//
//                //////
////                getDrop();
////                home_pick.setVisibility(View.GONE);
//
//                return false;
//            }
//        } catch (ParseException e){
//            e.printStackTrace();
//        }
//        return false;
//    }
//    private boolean checktimings2(String time, String endtime) {
//
//        String pattern = "H:m";
//        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
//
//        try {
//            Date date1 = sdf.parse(time);
//            Date date2 = sdf.parse(endtime);
//
//            if(date1.before(date2)) {
//              //  Toast.makeText(this, "alfyy", Toast.LENGTH_SHORT).show();
//
//
//                return true;
//            } else {
////                getDrop();
////                home_pick.setVisibility(View.GONE);
//              //  Toast.makeText(this, "statttt", Toast.LENGTH_SHORT).show();
//
//                return false;
//            }
//        } catch (ParseException e){
//            e.printStackTrace();
//        }
//        return false;
//    }
    private void drawRoutetoStop() {
        mMap.clear();
        String url = getMapsApiDirectionsUrl(UserLocationManager.SELECTED_LOCATION_INFO, UserLocationManager.SELECTED_DESTINATION_LOCATION_INFO);
        ReadTask downloadTask = new ReadTask();
        downloadTask.execute(url);
        setLocationMarkerOfRoute(UserLocationManager.SELECTED_LOCATION_INFO, UserLocationManager.SELECTED_DESTINATION_LOCATION_INFO);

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

    private void exitApp() {
        if (canExit) {
            super.onBackPressed();
        } else {
            if (mPreparedExit) {
                Toast.makeText(this, "Press again to exit", Toast.LENGTH_SHORT).show();
                canExit = true;
                resetExit.start();
            }
            mPreparedExit = true;
        }
    }


    @Override
    public void onClick(final View v) {
        switch (v.getId()) {

            case R.id.ID_My_Locaton_Map:
                refreshToMyLocation();
                break;


        }
    }


    public void clearMap() {
        mMap.clear();
    }

    private void refreshToMyLocation() {

        IS_MARKER_DESTINATION = false;
        mManulaIconField.setImageResource(R.drawable.ic_user_pin_main);
//        mManulaIconField.setImageResource(R.drawable.ic_user_pin);
        mMyLocation.startAnimation(AnimationUtils.loadAnimation(MainActivity.this, R.anim.zoom_in_out));

        Location location = UserLocationManager.getAvailableLocation();
        if (location == null) {
            location = locationHelper.lastKnowLocation();
            if (location != null) {
                UserLocationManager.SELECTED_LOCATION_INFO = new LocationInfo(location.getLatitude(), location.getLongitude(), "");
                UserLocationManager.CURRENT_COARSE_LOCATION = location;
                UserLocationManager.CURRENT_COARSE_LOCATION_INFO = new LocationInfo(location.getLatitude(), location.getLongitude(), "");
                animateToLocation(location.getLatitude(), location.getLongitude());
                setCurrentLocMarker(location.getLatitude(), location.getLongitude(), "", false);
                new GetGeoAddress(MainActivity.this, UserLocationManager.SELECTED_LOCATION_INFO).start();

            }
        } else {
            UserLocationManager.SELECTED_LOCATION_INFO = new LocationInfo(location.getLatitude(), location.getLongitude(), "");
            animateToLocation(location.getLatitude(), location.getLongitude());
            setCurrentLocMarker(location.getLatitude(), location.getLongitude(), "", false);
            new GetGeoAddress(MainActivity.this, UserLocationManager.SELECTED_LOCATION_INFO).start();
        }
        try {
            setMapCabIcons();
        } catch (Exception e) {

        }

    }

    private void setMapCabIcons() {

    }

    private BitmapDescriptor getMarkerIconFromDrawable(Drawable drawable) {
        int width = 100;
        int height = 100;
        Canvas canvas = new Canvas();
        Bitmap bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        canvas.setBitmap(bitmap);
        drawable.setBounds(0, 0, width, height);
        drawable.draw(canvas);
        return BitmapDescriptorFactory.fromBitmap(bitmap);
    }

    public void findPlace() {

        if (!isSearchActive) {
            loadingScreen.showLoading();
            isSearchActive = true;
            try {
                if (!Places.isInitialized()) {
                    Places.initialize(getApplicationContext(), "AIzaSyB0NZG-1R-Pi1T_A2KNsheXK6PwILYMhsY");
                }


                // Set the fields to specify which types of place data to return.
                List<Place.Field> fields = Arrays.asList(Place.Field.ID, Place.Field.NAME,Place.Field.ADDRESS, Place.Field.LAT_LNG);

                // Start the autocomplete intent.
                Intent intent = new Autocomplete.IntentBuilder(
                        AutocompleteActivityMode.FULLSCREEN, fields)
                        .build(this);
                startActivityForResult(intent, PLACE_AUTOCOMPLETE_REQUEST_CODE);
            } catch (Exception e) {
                // TODO: Handle the error.
            }
        }
    }

    private void loadChangedEstimation(LatLng source, LatLng destination) {
        GoogleDirection direction = new GoogleDirection(MainActivity.this);
        if (source == null || destination == null ||
                (source.latitude == 0 && source.longitude == 0) ||
                (destination.latitude == 0 && destination.longitude == 0)) {
            return;
        }
        direction.setOnDirectionResponseListener(new GoogleDirection.OnDirectionResponseListener() {
            @Override
            public void onResponse(String status, Document doc, GoogleDirection gd) {
                if (GoogleDirection.STATUS_OK.compareTo(status) == 0) {
                    long total_seconds = gd.getTotalDurationValue(doc);
                    int durattion = Integer.parseInt(String.valueOf(total_seconds));
                    long total_meters = gd.getTotalDistanceValue(doc);
                    double tkm = total_meters;
                    total_mins = total_seconds / 60;
                    exkm = tkm / 1000;
                    dis_restriction = String.valueOf(total_meters);
                    AppConstants.EXTENDEDKMS.add(exkm);
                    int days = (int) (durattion / 86400);
                    int hours = (int) ((durattion - days * 86400) / 3600);
                    int minutes = (int) ((durattion - days * 86400 - hours * 3600) / 60);
                    int seconds = (int) (durattion - days * 86400 - hours * 3600 - minutes * 60);
                    //totalTime=hours + " hours " + minutes + " mins" + seconds + " seconds";
                    totalTime = hours + ":" + minutes + ":" + seconds;

                    String myTime = totalTime;
                    SimpleDateFormat df = new SimpleDateFormat("HH:mm:ss");
                    Date d = null;
                    try {
                        d = df.parse(myTime);
                    } catch (ParseException e1) {
                        e1.printStackTrace();
                    }
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(d);
                    cal.add(Calendar.MINUTE, 10);
                    newTime = df.format(cal.getTime());


                    Log.d("duration", days + " days " + hours + " hours " + minutes + " mins" + seconds + " seconds");
                    System.out.println("KMMMMMMM" + total_meters);
                    System.out.println("SCHEDULED" + totalTime);
                    System.out.println("SCHEDULED" + newTime);
                    normal_kilometre = 75441;

                    if (total_meters >= normal_kilometre) {
                        // Toast.makeText(MainActivity.this, "Km radius is above 75 Kilometres", Toast.LENGTH_SHORT).show();
                        final AlertDialog alertDialog = new AlertDialog.Builder(
                                MainActivity.this).create();
                        alertDialog.setCanceledOnTouchOutside(false);
                        alertDialog.setCancelable(false);

                        // Setting Dialog Title
                        alertDialog.setTitle("Alert");

                        // Setting Dialog Message
                        alertDialog.setMessage("Km exeeded.Cab Facility is not available");

                        // Setting Icon to Dialog
                        alertDialog.setIcon(R.drawable.alert);

                        // Setting OK Button
                        alertDialog.setButton("OK", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                alertDialog.dismiss();
                                mMap.clear();
                                rideLaterContainer.setVisibility(View.GONE);
                                one_two_ways.setVisibility(View.GONE);
                                home_pick.setVisibility(View.GONE);
                                overnight.setVisibility(View.GONE);


                                // Write your code here to execute after dialog closed
                                // Toast.makeText(getApplicationContext(), "You clicked on OK", Toast.LENGTH_SHORT).show();
                            }
                        });

                        // Showing Alert Message
                        alertDialog.show();
                    } else {
                        //Toast.makeText(MainActivity.this, "Km correct", Toast.LENGTH_SHORT).show();
                    }

                }

            }
        });
        direction.request(source, destination, GoogleDirection.MODE_DRIVING);

    }

    @Override
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
        // item = adapterView.getItemAtPosition(i).toString();
        seat = spinner.getSelectedItem().toString();

        shift_from = spinner1.getSelectedItem().toString();
        if (shift_from.equals("Main Unit:43/46 Garden Reach Road")) {
            shift_lat = "22.549722";
            shift_lng = "88.282938";
        } else if (shift_from.equals("61 Park Unit")) {
            shift_lat = "22.552403";
            shift_lng = "88.353871";
        } else if (shift_from.equals("FOJ Unit")) {
            shift_lat = "22.537529";
            shift_lng = "88.297502";
        } else if (shift_from.equals("Rajabagan Dockyard")) {
            shift_lat = "22.551823";
            shift_lng = "88.275922";
        } else if (shift_from.equals("Taratala Unit")) {
            shift_lat = "22.516838";
            shift_lng = "88.301768";
        } else if (shift_from.equals("Baranagar Unit")) {
            shift_lat = "22.646018";
            shift_lng = "88.376263";
        } else {
            shift_lat = "22.549722";
            shift_lng = "88.282938";
        }


        shift_time = spinner2.getSelectedItem().toString();
        //saturday

        if (shift_time.equals("12:30:00 - 13:00:00")) {
            new_time = "13:00:00";

        } else if (shift_time.equals("13:00:00 - 13:30:00")) {
            new_time = "13:30:00";

        } else if (shift_time.equals("13:30:00 - 14:00:00")) {
            new_time = "14:00:00";

        } else if (shift_time.equals("14:00:00 - 14:30:00")) {
            new_time = "14:30:00";

        } else if (shift_time.equals("14:30:00 - 15:00:00")) {
            new_time = "15:00:00";

        } else if (shift_time.equals("15:00:00 - 15:30:00")) {
            new_time = "15:30:00";

        } else if (shift_time.equals("15:30:00 - 16:00:00")) {
            new_time = "16:00:00";

        } else if (shift_time.equals("16:00:00 - 16:30:00")) {
            new_time = "16:30:00";

        } else if (shift_time.equals("16:30:00 - 17:00:00")) {
            new_time = "17:00:00";

        } else if (shift_time.equals("17:00:00 - 17:30:00")) {
            new_time = "17:30:00";

        } else if (shift_time.equals("17:30:00 - 18:00:00")) {
            new_time = "18:00:00";

        } else if (shift_time.equals("18:00:00 - 18:30:00")) {
            new_time = "18:30:00";

        } else if (shift_time.equals("18:30:00 - 19:00:00")) {
            new_time = "19:00:00";

        } else if (shift_time.equals("19:00:00 - 19:30:00")) {
            new_time = "19:30:00";

        } else if (shift_time.equals("19:30:00 - 20:00:00")) {
            new_time = "20:00:00";

        } else if (shift_time.equals("20:00:00 - 20:30:00")) {
            new_time = "20:30:00";

        } else if (shift_time.equals("20:30:00 - 21:00:00")) {
            new_time = "21:00:00";

        } else if (shift_time.equals("21:00:00 - 21:30:00")) {
            new_time = "21:30:00";

        } else if (shift_time.equals("21:30:00 - 22:00:00")) {
            new_time = "22:00:00";

        } else if (shift_time.equals("22:00:00 - 22:30:00")) {
            new_time = "22:30:00";

        } else if (shift_time.equals("22:30:00 - 23:00:00")) {
            new_time = "23:00:00";

        } else if (shift_time.equals("23:00:00 - 23:30:00")) {
            new_time = "23:30:00";

        } else if (shift_time.equals("23:30:00 - 24:00:00")) {
            new_time = "24:00:00";

        }
        System.out.println("777777 = " + new_time);
        System.out.println("88888 = " + shift_lat);
        System.out.println("99999 = " + g);
        System.out.println("99999 = " + h);


        //  mLatlng1 = new LatLng(Double.parseDouble(shift_lat),Double.parseDouble(shift_lng));


        //    loadChangedEstimation(mLatlng1,mLatlng2);


        // Showing selected spinner item
        // Toast.makeText(adapterView.getContext(), "Selected: " + item, Toast.LENGTH_LONG).show();
    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {

    }

    private void getOvernight() {


        pref = getApplicationContext().getSharedPreferences("Grse", MODE_PRIVATE);

        String user = pref.getString(AppConstants.USERF, "");
        UserModel userModel = gson.fromJson(user, UserModel.class);


        scheduledTrip scheduledTrip = new scheduledTrip();
        scheduledTrip.setUserid(userModel.getId());
        scheduledTrip.setType("overnight");


        ScheduledModel scheduledModel = new ScheduledModel();
        scheduledModel.setDate(formattedDate);
        scheduledModel.setTime(new_time);

        TrackFromModel trackFromModel = new TrackFromModel();
        trackFromModel.setPlaceName(shift_from);
        trackFromModel.setLatitude(shift_lat);
        trackFromModel.setLongitude(shift_lng);
        scheduledModel.setLocationFrom(trackFromModel);

        TrackToModel trackToModel = new TrackToModel();
        trackToModel.setPlaceName(drop);
        trackToModel.setLatitude(g);
        trackToModel.setLongitude(h);
        scheduledModel.setLocationTo(trackToModel);

        scheduledTrip.setScheduledModel(scheduledModel);
        //  scheduledTrips.add(scheduledTrip);
        loadingScreen.showLoading();

          Log.d("overnight" ,new Gson().toJson(scheduledTrip));


        Call<ScheduleTripResponseModel> call = apiInterface.getScheduleTrip(scheduledTrip);
        call.enqueue(new Callback<ScheduleTripResponseModel>() {
            @Override
            public void onResponse(Call<ScheduleTripResponseModel> call, Response<ScheduleTripResponseModel> response) {

                if (response.body() != null) {
                    loadingScreen.cancelLoadingImediate();


                    if (response.body().getMessage().equals("Success")) {


                        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
                        LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
                        View dialogView = mInflater.inflate(R.layout.success_dialog, null);
                        dialogBuilder.setView(dialogView);

                        sh_source = (TextView) dialogView.findViewById(R.id.sh_source);
                        sh_dest = (TextView) dialogView.findViewById(R.id.sh_dest);
                        sh_date = (TextView) dialogView.findViewById(R.id.sh_date);
                        sh_time = (TextView) dialogView.findViewById(R.id.sh_time);
                        sh_success = (Button) dialogView.findViewById(R.id.sh_success);


                        final AlertDialog alertDialog = dialogBuilder.create();
                        alertDialog.setCanceledOnTouchOutside(false);
                        alertDialog.setCancelable(false);
                        alertDialog.show();

                        sh_source.setText(shift_from);
                        sh_dest.setText(drop);
                        sh_date.setText(formattedDate);
                        sh_time.setText(new_time);

                        sh_success.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                alertDialog.cancel();

                            }
                        });


                    } else {
                        // Toast.makeText(MainActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();


                        final AlertDialog alertDialog = new AlertDialog.Builder(
                                MainActivity.this).create();

                        alertDialog.setCanceledOnTouchOutside(false);
                        alertDialog.setCancelable(false);
                        alertDialog.setTitle("Alert");

                        // Setting Dialog Message
                        alertDialog.setMessage(response.body().getMessage());

                        // Setting Icon to Dialog
                        alertDialog.setIcon(R.drawable.alert);

                        // Setting OK Button
                        alertDialog.setButton("OK", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                alertDialog.dismiss();
                                // Write your code here to execute after dialog closed
                                //  Toast.makeText(getApplicationContext(), "You clicked on OK", Toast.LENGTH_SHORT).show();
                            }
                        });

                        // Showing Alert Message
                        alertDialog.show();

                    }


                } else {

                    //     showMessage(response.body().getMessage()+"");
                }
            }
            // }

            @Override
            public void onFailure(Call<ScheduleTripResponseModel> call, Throwable t) {
                loadingScreen.cancelLoadingImediate();
                // Log error here since request failed
                // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
//                Log.e(TAG, t.toString());
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == PLACE_AUTOCOMPLETE_REQUEST_CODE) {

            PathJSONParser.distance = null;
            PathJSONParser.duration = null;


            if (resultCode == RESULT_OK) {

                // retrive the data by using getPlace() method.
                Place place = Autocomplete.getPlaceFromIntent( data);
                Log.e("Tag", "Place: " + place.getAddress() + place.getPhoneNumber());
                if (START_LOC_RESULT) {
                    searchLocationName.setText(place.getName() + ",\n" + place.getAddress());


                    UserLocationManager.SELECTED_LOCATION_INFO = new LocationInfo(place.getLatLng().latitude, place.getLatLng().longitude, place.getName() + ",\n" + place.getAddress());
                    IS_MARKER_DESTINATION = false;
                    setCurrentLocMarker(UserLocationManager.SELECTED_LOCATION_INFO.Latitude, UserLocationManager.SELECTED_LOCATION_INFO.Longitude, place.getName().toString(), true);
                    m_lat = String.valueOf(UserLocationManager.SELECTED_LOCATION_INFO.Latitude);
                    m_lng = String.valueOf(UserLocationManager.SELECTED_LOCATION_INFO.Longitude);
                    //  getOnline();
                    origin_name = (String) place.getAddress();
                    System.out.println("FIRSTPLACE " + m_lat);
                    System.out.println("FIRSTPLACE " + m_lng);
                    System.out.println("FIRSTPLACE " + origin_name);
                    setMapCabIcons();


                }
                else {
//                    rideButonConatiner.startAnimation(AnimationUtils.loadAnimation(MainActivity.this, android.R.anim.fade_in));
//                    rideButonConatiner.setVisibility(View.VISIBLE);
//                    initRideButtons(AppConstants.SELECTED_MENU);
                    searchDestinationName.setText(place.getName() + ",\n" + place.getAddress());
                    UserLocationManager.SELECTED_DESTINATION_LOCATION_INFO = new LocationInfo(place.getLatLng().latitude, place.getLatLng().longitude, place.getName() + ",\n" + place.getAddress());
                    IS_MARKER_DESTINATION = true;
                    setCurrentLocMarker(UserLocationManager.SELECTED_DESTINATION_LOCATION_INFO.Latitude, UserLocationManager.SELECTED_DESTINATION_LOCATION_INFO.Longitude, place.getName().toString(), true);
                    int moveto = DiamensionManager.getInstance(MainActivity.this).getHeight(MainActivity.this) / 2 - (int) DiamensionManager.getInstance(MainActivity.this).convertDpToPixel(140);
                    //  mWheretogoContainer.animate().translationY(moveto).setDuration(300).setInterpolator(new AccelerateInterpolator()).setListener(null).start();
                    a = String.valueOf(UserLocationManager.SELECTED_DESTINATION_LOCATION_INFO.Latitude);
                    b = String.valueOf(UserLocationManager.SELECTED_DESTINATION_LOCATION_INFO.Longitude);
                    //  dest_name = (String) place.getName();
                    dest_name = (String) place.getAddress();
                    System.out.println("AAAAAAAAAAAAAAAAAA " + a);
                    System.out.println("BBBBBBBBBBBBBBBBBB " + b);
                    System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^" + dest_name);
                    mMap.clear();
                    mLatlng1 = new LatLng(lat, lng);
                    mLatlng2 = new LatLng(Double.parseDouble(a), Double.parseDouble(b));
                    loadChangedEstimation(mLatlng1, mLatlng2);
                    drawRoutetoStop();
                }

            } /*else if (resultCode == Autocomplete.RESULT_ERROR) {
                Status status = PlaceAutocomplete.getStatus(this, data);
                // TODO: Handle the error.
                Log.e("Tag", status.getStatusMessage());

            } */else if (resultCode == RESULT_CANCELED) {
                // The user canceled the operation.
            }
            isSearchActive = false;
            loadingScreen.cancelLoading(null);
        } else if (requestCode == REQUEST_SELECT_PLACE) {


            if (resultCode == RESULT_OK) {
                Place place = Autocomplete.getPlaceFromIntent( data);

                //  etOrigin.setText(place.getName() + ",\n" + place.getAddress());
                //  etOrigin.setText((CharSequence) new LocationInfo(place.getLatLng().latitude, place.getLatLng().longitude, place.getName() + ",\n" + place.getAddress()));
                // UserLocationManager.SELECTED_LOCATION_INFO = new LocationInfo(place.getLatLng().latitude, place.getLatLng().longitude, place.getName() + ",\n" + place.getAddress());


                //     etOrigin.setText((CharSequence) new LocationInfo(place.getLatLng().latitude, place.getLatLng().longitude, "" + place.getName()));
                //      MODIFY_RESULT = false;

                //this.onPlaceSelected(place);


                if (MODIFY_RESULT_PICK) {

                    modify_pick_up_location.setText(place.getName() + ",\n" + place.getAddress());
                    UserLocationManager.MODIFY_PICK = new LocationInfo(place.getLatLng().latitude, place.getLatLng().longitude, place.getName() + ",\n" + place.getAddress());

                    // setCurrentLocMarker(UserLocationManager.DROP_LOCATION.Latitude, UserLocationManager.DROP_LOCATION.Longitude, place.getName().toString(), true);
                    // int moveto = DiamensionManager.getInstance(MainActivity.this).getHeight(MainActivity.this) / 2 - (int) DiamensionManager.getInstance(MainActivity.this).convertDpToPixel(140);
                    //  mWheretogoContainer.animate().translationY(moveto).setDuration(300).setInterpolator(new AccelerateInterpolator()).setListener(null).start();
                    pick_z = String.valueOf(UserLocationManager.MODIFY_PICK.Latitude);
                    pick_e = String.valueOf(UserLocationManager.MODIFY_PICK.Longitude);
                    modifyPick_drop = (String) place.getAddress();

//                    mLatlng1 = new LatLng(Double.parseDouble(z),Double.parseDouble(pick_e));
//                    mLatlng2 = new LatLng(Double.parseDouble(to_lat),Double.parseDouble(to_lng));
//                    loadChangedEstimation(mLatlng1,mLatlng2);


                    System.out.println("11111111 " + z);
                    System.out.println("22222222222 " + e);
                    System.out.println("3333333333 " + modifyPick);
                }

                if (MODIFY_RESULT == true) {


                    searchDropLocation.setText(place.getName() + ",\n" + place.getAddress());
                    UserLocationManager.DROP_LOCATION = new LocationInfo(place.getLatLng().latitude, place.getLatLng().longitude, place.getName() + ",\n" + place.getAddress());

                    // setCurrentLocMarker(UserLocationManager.DROP_LOCATION.Latitude, UserLocationManager.DROP_LOCATION.Longitude, place.getName().toString(), true);
                    // int moveto = DiamensionManager.getInstance(MainActivity.this).getHeight(MainActivity.this) / 2 - (int) DiamensionManager.getInstance(MainActivity.this).convertDpToPixel(140);
                    //  mWheretogoContainer.animate().translationY(moveto).setDuration(300).setInterpolator(new AccelerateInterpolator()).setListener(null).start();
                    g = String.valueOf(UserLocationManager.DROP_LOCATION.Latitude);
                    h = String.valueOf(UserLocationManager.DROP_LOCATION.Longitude);
                    drop = (String) place.getAddress();

                    mLatlng1 = new LatLng(Double.parseDouble(shift_lat), Double.parseDouble(shift_lng));
                    mLatlng2 = new LatLng(Double.parseDouble(g), Double.parseDouble(h));
                    loadChangedEstimation(mLatlng1, mLatlng2);

                    System.out.println("???????? " + g);
                    System.out.println("!!!!!!! " + h);
                    System.out.println("%%%%%%%%% " + drop);

                }

//                else   if (MODIFY_RESULT == false) {
//
//
//                    modify_pick_up_location.setText(place.getName() + ",\n" + place.getAddress());
//                    UserLocationManager.MODIFY_PICK = new LocationInfo(place.getLatLng().latitude, place.getLatLng().longitude, place.getName() + ",\n" + place.getAddress());
//
//                    // setCurrentLocMarker(UserLocationManager.DROP_LOCATION.Latitude, UserLocationManager.DROP_LOCATION.Longitude, place.getName().toString(), true);
//                    // int moveto = DiamensionManager.getInstance(MainActivity.this).getHeight(MainActivity.this) / 2 - (int) DiamensionManager.getInstance(MainActivity.this).convertDpToPixel(140);
//                    //  mWheretogoContainer.animate().translationY(moveto).setDuration(300).setInterpolator(new AccelerateInterpolator()).setListener(null).start();
//                    z = String.valueOf(UserLocationManager.MODIFY_PICK.Latitude);
//                    e = String.valueOf(UserLocationManager.MODIFY_PICK.Longitude);
//                    modifyPick = (String) place.getAddress();
//
//                    mLatlng1 = new LatLng(Double.parseDouble(z),Double.parseDouble(e));
//                    mLatlng2 = new LatLng(Double.parseDouble(to_lat),Double.parseDouble(to_lng));
//                    loadChangedEstimation(mLatlng1,mLatlng2);
//
//
//
//                    System.out.println("11111111 " + z);
//                    System.out.println("22222222222 " + e);
//                    System.out.println("3333333333 " + modifyPick);
//
//                }

//                if (DROP_RESULT) {
//
//                    modify_drop_off_location.setText(place.getName() + ",\n" + place.getAddress());
//                    UserLocationManager.MODIFY_DROP = new LocationInfo(place.getLatLng().latitude, place.getLatLng().longitude, place.getName() + ",\n" + place.getAddress());
//
//                    // setCurrentLocMarker(UserLocationManager.DROP_LOCATION.Latitude, UserLocationManager.DROP_LOCATION.Longitude, place.getName().toString(), true);
//                    // int moveto = DiamensionManager.getInstance(MainActivity.this).getHeight(MainActivity.this) / 2 - (int) DiamensionManager.getInstance(MainActivity.this).convertDpToPixel(140);
//                    //  mWheretogoContainer.animate().translationY(moveto).setDuration(300).setInterpolator(new AccelerateInterpolator()).setListener(null).start();
//                    f = String.valueOf(UserLocationManager.MODIFY_DROP.Latitude);
//                    i = String.valueOf(UserLocationManager.MODIFY_DROP.Longitude);
//                    modifyDrop = (String) place.getAddress();
//
//                    mLatlng1 = new LatLng(Double.parseDouble(from_lat),Double.parseDouble(from_lng));
//                    mLatlng2 = new LatLng(Double.parseDouble(f),Double.parseDouble(i));
//                    loadChangedEstimation(mLatlng1,mLatlng2);
//
//                    System.out.println("@@@@@@@@@@ " + f);
//                    System.out.println("@@@@@@@@@@ " + i);
//                    System.out.println("@@@@@@@@@@ " + modifyDrop);
//
//                } else {
//
//
//                }
                if (DROP_RESULT_DROP) {

                    modify_drop_off_location.setText(place.getName() + ",\n" + place.getAddress());
                    UserLocationManager.MODIFY_DROP = new LocationInfo(place.getLatLng().latitude, place.getLatLng().longitude, place.getName() + ",\n" + place.getAddress());

                    // setCurrentLocMarker(UserLocationManager.DROP_LOCATION.Latitude, UserLocationManager.DROP_LOCATION.Longitude, place.getName().toString(), true);
                    // int moveto = DiamensionManager.getInstance(MainActivity.this).getHeight(MainActivity.this) / 2 - (int) DiamensionManager.getInstance(MainActivity.this).convertDpToPixel(140);
                    //  mWheretogoContainer.animate().translationY(moveto).setDuration(300).setInterpolator(new AccelerateInterpolator()).setListener(null).start();
                    f = String.valueOf(UserLocationManager.MODIFY_DROP.Latitude);
                    i = String.valueOf(UserLocationManager.MODIFY_DROP.Longitude);
                    modifyDrop = (String) place.getAddress();

                    mLatlng1 = new LatLng(Double.parseDouble(from_lat), Double.parseDouble(from_lng));
                    mLatlng2 = new LatLng(Double.parseDouble(f), Double.parseDouble(i));
                    loadChangedEstimation(mLatlng1, mLatlng2);

                    System.out.println("@@@@@@@@@@ " + f);
                    System.out.println("@@@@@@@@@@ " + i);
                    System.out.println("@@@@@@@@@@ " + modifyDrop);

                }

                if (DROP_RESULT_PICK) {

                    modify_drop_off_location_pick.setText(place.getName() + ",\n" + place.getAddress());
                    UserLocationManager.MODIFY_DROP_PICK = new LocationInfo(place.getLatLng().latitude, place.getLatLng().longitude, place.getName() + ",\n" + place.getAddress());

                    // setCurrentLocMarker(UserLocationManager.DROP_LOCATION.Latitude, UserLocationManager.DROP_LOCATION.Longitude, place.getName().toString(), true);
                    // int moveto = DiamensionManager.getInstance(MainActivity.this).getHeight(MainActivity.this) / 2 - (int) DiamensionManager.getInstance(MainActivity.this).convertDpToPixel(140);
                    //  mWheretogoContainer.animate().translationY(moveto).setDuration(300).setInterpolator(new AccelerateInterpolator()).setListener(null).start();
                    f_pick = String.valueOf(UserLocationManager.MODIFY_DROP_PICK.Latitude);
                    i_pick = String.valueOf(UserLocationManager.MODIFY_DROP_PICK.Longitude);
                    modifyDrop_pick = (String) place.getAddress();

//                    mLatlng1 = new LatLng(Double.parseDouble(from_lat),Double.parseDouble(from_lng));
//                    mLatlng2 = new LatLng(Double.parseDouble(f),Double.parseDouble(i));
//                    loadChangedEstimation(mLatlng1,mLatlng2);

                    System.out.println("@@@@@@@@@@ " + f_pick);
                    System.out.println("@@@@@@@@@@ " + i_pick);
                    System.out.println("@@@@@@@@@@ " + modifyDrop_pick);

                }

                if (BOTH_RESULT == true) {
//                    if (selectedplace.equals("pick")) {

                    both_pick_location.setText(place.getName() + ",\n" + place.getAddress());
                    UserLocationManager.BOTH_PICK = new LocationInfo(place.getLatLng().latitude, place.getLatLng().longitude, place.getName() + ",\n" + place.getAddress());

                    // setCurrentLocMarker(UserLocationManager.DROP_LOCATION.Latitude, UserLocationManager.DROP_LOCATION.Longitude, place.getName().toString(), true);
                    // int moveto = DiamensionManager.getInstance(MainActivity.this).getHeight(MainActivity.this) / 2 - (int) DiamensionManager.getInstance(MainActivity.this).convertDpToPixel(140);
                    //  mWheretogoContainer.animate().translationY(moveto).setDuration(300).setInterpolator(new AccelerateInterpolator()).setListener(null).start();
                    t = String.valueOf(UserLocationManager.BOTH_PICK.Latitude);
                    n = String.valueOf(UserLocationManager.BOTH_PICK.Longitude);
                    bothPick = (String) place.getAddress();


                    System.out.println("$$$$$$$ " + t);
                    System.out.println("$$$$$$$ " + n);
                    System.out.println("$$$$$$$ " + bothPick);


                } else if (BOTH_RESULT == false) {

                    both_drop_location.setText(place.getName() + ",\n" + place.getAddress());
                    UserLocationManager.BOTH_DROP = new LocationInfo(place.getLatLng().latitude, place.getLatLng().longitude, place.getName() + ",\n" + place.getAddress());

                    // setCurrentLocMarker(UserLocationManager.DROP_LOCATION.Latitude, UserLocationManager.DROP_LOCATION.Longitude, place.getName().toString(), true);
                    // int moveto = DiamensionManager.getInstance(MainActivity.this).getHeight(MainActivity.this) / 2 - (int) DiamensionManager.getInstance(MainActivity.this).convertDpToPixel(140);
                    //  mWheretogoContainer.animate().translationY(moveto).setDuration(300).setInterpolator(new AccelerateInterpolator()).setListener(null).start();
                    w = String.valueOf(UserLocationManager.BOTH_DROP.Latitude);
                    q = String.valueOf(UserLocationManager.BOTH_DROP.Longitude);
                    bothDrop = (String) place.getAddress();

                    mLatlng1 = new LatLng(Double.parseDouble(t), Double.parseDouble(n));
                    mLatlng2 = new LatLng(Double.parseDouble(w), Double.parseDouble(q));
                    loadChangedEstimation(mLatlng1, mLatlng2);

                    System.out.println("!!!!!!!!!!!!!!!! " + w);
                    System.out.println("!!!!!!!!!!!!!!!! " + q);
                    System.out.println("!!!!!!!!!!!!!!!! " + bothDrop);


                }

                if (PICK_DROP_RESULT) {

                    modify_pick_up_location_drop.setText(place.getName() + ",\n" + place.getAddress());
                    UserLocationManager.MODIFY_PICK_DROP = new LocationInfo(place.getLatLng().latitude, place.getLatLng().longitude, place.getName() + ",\n" + place.getAddress());

                    // setCurrentLocMarker(UserLocationManager.DROP_LOCATION.Latitude, UserLocationManager.DROP_LOCATION.Longitude, place.getName().toString(), true);
                    // int moveto = DiamensionManager.getInstance(MainActivity.this).getHeight(MainActivity.this) / 2 - (int) DiamensionManager.getInstance(MainActivity.this).convertDpToPixel(140);
                    //  mWheretogoContainer.animate().translationY(moveto).setDuration(300).setInterpolator(new AccelerateInterpolator()).setListener(null).start();
                    z = String.valueOf(UserLocationManager.MODIFY_PICK_DROP.Latitude);
                    e = String.valueOf(UserLocationManager.MODIFY_PICK_DROP.Longitude);
                    modifyPick = (String) place.getAddress();

//                    mLatlng1 = new LatLng(Double.parseDouble(z),Double.parseDouble(e));
//                    mLatlng2 = new LatLng(Double.parseDouble(to_lat),Double.parseDouble(to_lng));
//                    loadChangedEstimation(mLatlng1,mLatlng2);


                    System.out.println("11111111 " + z);
                    System.out.println("22222222222 " + e);
                    System.out.println("3333333333 " + modifyPick);

                } else {


                }

            } /*else if (resultCode == PlaceAutocomplete.RESULT_ERROR) {
                Status status = PlaceAutocomplete.getStatus(this, data);
                // this.onError(status);
            }*/
            //  super.onActivityResult(requestCode, resultCode, data);
        }


    }


    // super.onActivityResult(requestCode, resultCode, data);


    private void setLocationMarkerOfRoute(LocationInfo start, LocationInfo stop) {
        LatLng mLatlng1 = new LatLng(start.Latitude, start.Longitude);
        LatLng mLatlng2 = new LatLng(stop.Latitude, stop.Longitude);
        Drawable circleDrawable1 = getResources().getDrawable(R.drawable.ic_user_pin_main);//ic_person_pin_black_24dp}
        Drawable circleDrawable2 = getResources().getDrawable(R.drawable.ic_user_pin_main);//ic_person_pin_black_24dp}
        // Drawable circleDrawable1 = getResources().getDrawable(R.drawable.ic_user_pin);//ic_person_pin_black_24dp}
        //Drawable circleDrawable2 = getResources().getDrawable(R.drawable.ic_user_pin_destination);//ic_person_pin_black_24dp}
        BitmapDescriptor markerIcon1 = getMarkerIconFromDrawable(circleDrawable1);
        BitmapDescriptor markerIcon2 = getMarkerIconFromDrawable(circleDrawable2);
        if (mMap != null) {
            //  mMap.clear(); remove only user loc
            MarkerOptions markerOptions1 = new MarkerOptions().position(mLatlng1)
                    .title("Ride from")
                    .snippet(UserLocationManager.SELECTED_LOCATION_INFO.Text)
                    .icon(markerIcon1);
            mMap.addMarker(markerOptions1);
            MarkerOptions markerOptions2 = new MarkerOptions().position(mLatlng2)
                    .title("Ride to")
                    .snippet(UserLocationManager.SELECTED_DESTINATION_LOCATION_INFO.Text)
                    .icon(markerIcon2);
            mMap.addMarker(markerOptions2);


        }

    }

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    public boolean onNavigationItemSelected(MenuItem item) {
        // Handle navigation view item clicks here.
        int id = item.getItemId();
        mtoolTitle.setText(item.getTitle());
        closeWhereToGo();


        switch (id) {
            case R.id.nav_home_id:
                nav_home();
                // startActivity(new Intent(MainActivity.this,HereMapTestActivity.class));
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

            case R.id.nav_homepick_drop:


                mMapContainer.setVisibility(View.GONE);
                mContainer.setVisibility(View.VISIBLE);
                HomePickDropList homePickDropList = new HomePickDropList();
                getFragmentManager().beginTransaction().replace(R.id.IDontainer, homePickDropList, "fragment").commit();

                break;


            case R.id.nav_sign_out_id:
                new VSTDialogs(MainActivity.this, (ViewGroup) getWindow().getDecorView().getRootView()).showConfirmation("LogOut", "Are you sure to logout ?", new LstnConfirmDialog() {
                    @Override
                    public void onProceed() {
                        SharedPrefHelper.getInstance(MainActivity.this).setIsLogin(false);
                        startActivity(new Intent(MainActivity.this, LoginACt.class));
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


    protected void setLocMarker(double latitude, double longitude, String name) {
        String mTitle = name;
        LatLng mLatlng = new LatLng(latitude, longitude);
        Drawable circleDrawable = getResources().getDrawable(R.drawable.ic_person_pin_black_24dp);
        BitmapDescriptor markerIcon = getMarkerIconFromDrawable(circleDrawable);
        if (mMap != null) {
            MarkerOptions markerOptions = new MarkerOptions().position(mLatlng)
                    .title(mTitle)
                    .snippet(mTitle)
                    .icon(markerIcon);
            mMap.addMarker(markerOptions);

        }
    }
////////////////////////////////////////////////

    @Override
    protected void onDestroy() {
        ALERT_INVALID_SHOWN = false;
        super.onDestroy();
    }

    private String getMapsApiDirectionsUrl(LocationInfo start, LocationInfo destination) {
        String waypoints = ""
                + "origin=" + start.Latitude + "," + start.Longitude
                + "&destination=" + destination.Latitude + ","
                + destination.Longitude;

        String sensor = "sensor=false";
        String params = waypoints + "&" + sensor;
        String output = "json";
        String url = "https://maps.googleapis.com/maps/api/directions/"
                + output + "?" + params + "&key=AIzaSyB0NZG-1R-Pi1T_A2KNsheXK6PwILYMhsY";
        return url;
    }


    private class ReadTask extends AsyncTask<String, Void, String> {
        @Override
        protected String doInBackground(String... url) {
            String data = "";
            try {
                HttpConnection http = new HttpConnection();
                data = http.readUrl(url[0]);
            } catch (Exception e) {
                Log.d("Background Task", e.toString());
            }
            return data;
        }

        @Override
        protected void onPostExecute(String result) {
            super.onPostExecute(result);
            new ParserTask().execute(result);
        }
    }

    private class ParserTask extends
            AsyncTask<String, Integer, List<List<HashMap<String, String>>>> {

        @Override
        protected List<List<HashMap<String, String>>> doInBackground(
                String... jsonData) {

            JSONObject jObject;
            List<List<HashMap<String, String>>> routes = null;

            try {
                jObject = new JSONObject(jsonData[0]);
                PathJSONParser parser = new PathJSONParser();
                routes = parser.parse(jObject);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return routes;
        }

        @Override
        protected void onPostExecute(final List<List<HashMap<String, String>>> routes) {

            if (PathJSONParser.distance != null) {
                long distance = PathJSONParser.distance.value;
                ROUTE_DISTANCE = distance;
            }
            initRideButtons("");
            traverseRoute(routes);

        }

    }

    private void traverseRoute(List<List<HashMap<String, String>>> routes) {
        ArrayList<LatLng> points = null;
        PolylineOptions polyLineOptions = null;
        // traversing through routes
        for (int i = 0; i < routes.size(); i++) {
            points = new ArrayList<LatLng>();
            polyLineOptions = new PolylineOptions();
            List<HashMap<String, String>> path = routes.get(i);

            for (int j = 0; j < path.size(); j++) {
                HashMap<String, String> point = path.get(j);

                double lat = Double.parseDouble(point.get("lat"));
                double lng = Double.parseDouble(point.get("lng"));
                LatLng position = new LatLng(lat, lng);

                points.add(position);
            }

            polyLineOptions.addAll(points);
            polyLineOptions.width(10);
            polyLineOptions.color(Color.parseColor("#EB416294"));
        }

        final PolylineOptions finalPolyLineOptions = polyLineOptions;

        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (finalPolyLineOptions != null) {
                    mMap.addPolyline(finalPolyLineOptions);
                    setMapMarkersBounds(finalPolyLineOptions);
                }

            }
        });
    }

    public void setMapMarkersBounds(PolylineOptions polyline) {
        LatLngBounds.Builder builder;
        float scale = getApplicationContext().getResources().getDisplayMetrics().density;
        int padding = (int) (100 * scale + 0.5f);
        builder = new LatLngBounds.Builder();


        for (int i = 0; i < polyline.getPoints().size(); i++) {
            builder.include(polyline.getPoints().get(i));
        }

        LatLngBounds bounds = builder.build();
        CameraUpdate cu = CameraUpdateFactory.newLatLngBounds(bounds, padding);
        mMap.animateCamera(cu, 400, null);
    }

    public void initRideButtons(String type) {
//        rideButonConatiner.startAnimation(AnimationUtils.loadAnimation(MainActivity.this, android.R.anim.fade_in));
//        rideButonConatiner.setVisibility(View.VISIBLE);

        //  rideNow = (Button) findViewById(R.id.ID_RideNowBt);
        rideNow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                if (rideLaterContainer.getVisibility() != View.VISIBLE) {
//                    mSelectedRideDate = "";
//                    mSelectedRideTime = "";
//                }
                // searchDestinationName.setText("");
                searchLocation.setVisibility(View.VISIBLE);
                main_drop.setVisibility(View.VISIBLE);

                radioGroup.clearCheck();
                if (one_two_ways.getVisibility() == View.VISIBLE) {
                    one_two_ways.setVisibility(View.GONE);

                } else {
                    one_two_ways.setVisibility(View.VISIBLE);
                }

                if (rideLaterContainer.getVisibility() == View.VISIBLE) {
                    rideLaterContainer.setVisibility(View.GONE);

                }
                if (home_pick.getVisibility() == View.VISIBLE) {
                    home_pick.setVisibility(View.GONE);

                }

                if (overnight.getVisibility() == View.VISIBLE) {
                    overnight.setVisibility(View.GONE);

                }

//                if (rideLaterContainer.getVisibility() != View.VISIBLE) {
//                    mSelectedRideDate = "";
//                    mSelectedRideTime = "";
//                }

                radioButton1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                        if (isChecked) {

                            selectedRadioButtonText = radioButton1.getText().toString();
                            System.out.println("BBBBBBBBBBBB = " + selectedRadioButtonText);

                        }
                    }
                });


                radioButton2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                        if (isChecked) {

                            selectedRadioButtonText = radioButton2.getText().toString();
                            System.out.println("BBBBBBBBBBBB = " + selectedRadioButtonText);


                        }
                    }
                });


                // requestBid();
            }
        });

        //  rideLater.setVisibility(View.VISIBLE);
        rideLater.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                refreshToMyLocation();
                searchLocation.setVisibility(View.VISIBLE);
                main_drop.setVisibility(View.VISIBLE);
                //searchDestinationName.setText("");
                // rideLaterContainer.setVisibility(View.VISIBLE);
                int moveto = DiamensionManager.getInstance(MainActivity.this).getHeight(MainActivity.this) / 2 - (int) DiamensionManager.getInstance(MainActivity.this).convertDpToPixel(140);
//                mWheretogoContainer.animate().translationY(moveto - 100).setDuration(300).setInterpolator(new AccelerateInterpolator()).setListener(null).start();
//                searchDestinationName.setText("");
//                mMap.clear();
                initRideLaterContainer();
            }
        });


    }

    private void requestBid() {


        Intent intent = new Intent(MainActivity.this, VenderListActivity.class);
        intent.putExtra("Distance", ROUTE_DISTANCE);
//        intent.putExtra("m_lat", x);
//        intent.putExtra("m_lng", y);
        //   intent.putExtra("origin_name", start_name);
        intent.putExtra("m_lat", m_lat);
        intent.putExtra("m_lng", m_lng);
        intent.putExtra("origin_name", origin_name);
        intent.putExtra("ID", ID);
        intent.putExtra("a", a);
        intent.putExtra("b", b);
        intent.putExtra("dest_name", dest_name);
        intent.putExtra("seat", seat);
        intent.putExtra("type", selectedRadioButtonText);

        startActivity(intent);
        closeWhereToGo();
//        else {
//            Toast.makeText(this, "NO Nearby Cabs Available", Toast.LENGTH_SHORT).show();
//        }
    }


    private void initRideLaterContainer() {

        if (rideLaterContainer.getVisibility() == View.VISIBLE) {
            rideLaterContainer.setVisibility(View.GONE);

        } else {
            rideLaterContainer.startAnimation(AnimationUtils.loadAnimation(MainActivity.this, android.R.anim.fade_in));
            rideLaterContainer.setVisibility(View.VISIBLE);
        }
        if (buttonOK.getVisibility() == View.VISIBLE) {
            buttonOK.setVisibility(View.GONE);
        }
        if (one_two_ways.getVisibility() == View.VISIBLE) {
            one_two_ways.setVisibility(View.GONE);

        }
        if (home_pick.getVisibility() == View.VISIBLE) {
            home_pick.setVisibility(View.GONE);

        }
        if (overnight.getVisibility() == View.VISIBLE) {
            overnight.setVisibility(View.GONE);

        }

        //  rideLater.setVisibility(View.GONE);
//        rideNow.setVisibility(View.VISIBLE);
//        rideNow.setText("Get Cab");
        Calendar mcurrentCalender = Calendar.getInstance();
        final int mYear = mcurrentCalender.get(Calendar.YEAR);
        final int mMonth = mcurrentCalender.get(Calendar.MONTH) + 1;
        final int mDay = mcurrentCalender.get(Calendar.DAY_OF_MONTH);
        final int hour = mcurrentCalender.getTime().getHours();
        final int mMinute = mcurrentCalender.getTime().getMinutes();

        final TextClock rideNowTC = (TextClock) findViewById(R.id.ID_req_rideNow_tc);
        final TextView rideNowTimeText = (TextView) findViewById(R.id.ID_req_rideNow_TextTime);
        final TextView rideNowDate = (TextView) findViewById(R.id.ID_ridenow_Date);

        //  mSelectedRideDate = "" + mYear + "-" + mMonth + "-" + mDay;
        mSelectedRideDate = "" + mDay + "-" + mMonth + "-" + mYear;
//        mSelectedRideDate = "" + mDay + "/" + mMonth + "/" + mYear;
//        mSelectedRideTime = rideNowTC.getFormat12Hour().toString();
        mSelectedRideTime = rideNowTC.getText().toString();
        rideNowDate.setText(mSelectedRideDate);
        System.out.println("QQQQQQQ " + mSelectedRideTime);
        System.out.println("QQQQQQQ " + mSelectedRideDate);
        rideNowTimeText.setVisibility(View.GONE);
        rideNowTC.setVisibility(View.VISIBLE);

        CustomLayoutTabMenu rideNowTimePicker = (CustomLayoutTabMenu) findViewById(R.id.ID_ridenow_timePicker);
        rideNowTimePicker.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Toast.makeText(RequestBidAct.this, "pick", Toast.LENGTH_SHORT).show();
                final NumberFormat formatter = new DecimalFormat("00");
                TimePickerDialog timePickerDialog = new TimePickerDialog(MainActivity.this, new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                        pickedTime = Integer.parseInt("" + hourOfDay + "" + minute);
                        currentTime = Integer.parseInt("" + hour + "" + mMinute);
                        if (IS_TODAY) {
                            if (pickedTime > currentTime) {
                                buttonOK.setVisibility(View.VISIBLE);
                                rideNowTC.setVisibility(View.GONE);
                                rideNowTimeText.setVisibility(View.VISIBLE);
                                String _24hr = "" + formatter.format(hourOfDay) + ":" + formatter.format(minute) + ":" + "00";
                                String time = DayTime.getInstance().getReadableTime(_24hr);
                                mSelectedRideTime = _24hr;
                                rideNowTimeText.setText(mSelectedRideTime);
                                System.out.println("WWWWWWWWWWWW " + _24hr);


                            } else if (pickedTime == currentTime) {
                                buttonOK.setVisibility(View.VISIBLE);
                                // Toast.makeText(MainActivity.this, "Please select a time one hour later than current time", Toast.LENGTH_SHORT).show();
                            } else {
                                buttonOK.setVisibility(View.VISIBLE);
                                //Toast.makeText(MainActivity.this, "Cannot select past time", Toast.LENGTH_SHORT).show();
                                //Display a toast or something to inform the user that he can't pick a past time.
                            }
                        } else {
                            buttonOK.setVisibility(View.VISIBLE);
                            rideNowTC.setVisibility(View.GONE);
                            rideNowTimeText.setVisibility(View.VISIBLE);
                            String _24hr = "" + formatter.format(hourOfDay) + ":" + formatter.format(minute) + ":" + "00";
                            String time = DayTime.getInstance().getReadableTime(_24hr);
                            mSelectedRideTime = _24hr;
                            rideNowTimeText.setText(mSelectedRideTime);
                            System.out.println("************************ " + _24hr);


                        }

                    }
                }, hour, mMinute, false);
                timePickerDialog.show();


            }
        });
        final long now = System.currentTimeMillis() - 1000;
        CustomLayoutTabMenu rideNowDatePicker = (CustomLayoutTabMenu) findViewById(R.id.ID_ridenow_DatePicker);
        rideNowDatePicker.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //  Toast.makeText(RequestBidAct.this, "DatePick", Toast.LENGTH_SHORT).show();
                final NumberFormat formatter = new DecimalFormat("00");
                DatePickerDialog datePickerDialog = new DatePickerDialog(MainActivity.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        month++;
                        if (month < mMonth) {
                            Toast.makeText(MainActivity.this, "Date not available", Toast.LENGTH_SHORT).show();
                            // mSelectedRideDate = "" + year + "-" + month + "-" + dayOfMonth;
                            mSelectedRideDate = "" + dayOfMonth + "-" + month + "-" + year;
                            rideNowDate.setText(mSelectedRideDate);

                            System.out.println("AAAAAAAAAAAAAA " + mSelectedRideDate);
                            String dateString = String.format("%d-%d-%d", year, month, dayOfMonth);
                            Date date = null;
                            try {
                                date = new SimpleDateFormat("yyyy-M-d").parse(dateString);
                            } catch (ParseException e1) {
                                e1.printStackTrace();
                            }


                            String dayOfWeek = new SimpleDateFormat("EEEE", Locale.ENGLISH).format(date);

                            System.out.println(dayOfWeek); // Friday

// Then get the day of week from the Date based on specific locale.
                            //   String dayOfWeek = new SimpleDateFormat("EEEE", Locale.ENGLISH).format(date);

                            System.out.println(dayOfWeek); // Friday


                            if (dayOfWeek.equals("Sunday")) {
                                //  Toast.makeText(MainActivity.this, "Cab service not available on Sunday..!", Toast.LENGTH_SHORT).show();
                                rideNowDate.setText(mSelectedRideDate);
                                String sDate = mSelectedRideDate;
                                SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
                                try {
                                    date = dateFormat.parse(sDate);
                                } catch (ParseException e1) {
                                    e1.printStackTrace();
                                }
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTime(date);
                                calendar.add(Calendar.DATE, -1);
                                yesterdayAsString = dateFormat.format(calendar.getTime());
                                System.out.println("PREVIOUSDATEEEE11" + yesterdayAsString);
                                schedule_string = "04:30 pm";

                                if (yesterdayAsString.compareTo(formattedDate) == 0) {
                                    //checktimings2(currentDateTimeString1,schedule_string);
                                } else if (calendar.getTime().compareTo(tomorrowdrop) >= 0) {
                                    // Toast.makeText(MainActivity.this, "haiiiiii", Toast.LENGTH_SHORT).show();
                                    buttonOK.setVisibility(View.VISIBLE);

                                } else {
//                                    getDrop();
//                                    home_pick.setVisibility(View.GONE);
                                    Toast.makeText(MainActivity.this, "Booking available only till 4:30 pm", Toast.LENGTH_SHORT).show();
                                }


                            } else {

                            }

                            view.init(mYear, mMonth - 1, mDay, null);
                            return;
                        } else if (month == mMonth) {
                            if (dayOfMonth < mDay) {
                                Toast.makeText(MainActivity.this, "Date not available", Toast.LENGTH_SHORT).show();
                                // mSelectedRideDate = "" + year + "-" + month + "-" + dayOfMonth;
                                mSelectedRideDate = "" + dayOfMonth + "-" + month + "-" + year;
                                rideNowDate.setText(mSelectedRideDate);
                                System.out.println("AAAAAAAAAAAAAA " + mSelectedRideDate);
                                String dateString = String.format("%d-%d-%d", year, month, dayOfMonth);
                                Date date = null;
                                try {
                                    date = new SimpleDateFormat("yyyy-M-d").parse(dateString);
                                } catch (ParseException e1) {
                                    e1.printStackTrace();
                                }


                                String dayOfWeek = new SimpleDateFormat("EEEE", Locale.ENGLISH).format(date);

                                System.out.println(dayOfWeek); // Friday

// Then get the day of week from the Date based on specific locale.
                                //   String dayOfWeek = new SimpleDateFormat("EEEE", Locale.ENGLISH).format(date);

                                System.out.println(dayOfWeek); // Friday


                                if (dayOfWeek.equals("Sunday")) {
                                    //  Toast.makeText(MainActivity.this, "Cab service not available on Sunday..!", Toast.LENGTH_SHORT).show();
                                    rideNowDate.setText(mSelectedRideDate);
                                    String sDate = mSelectedRideDate;
                                    SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
                                    try {
                                        date = dateFormat.parse(sDate);
                                    } catch (ParseException e1) {
                                        e1.printStackTrace();
                                    }
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTime(date);
                                    calendar.add(Calendar.DATE, -1);
                                    yesterdayAsString = dateFormat.format(calendar.getTime());
                                    System.out.println("PREVIOUSDATEEEE111" + yesterdayAsString);
                                    schedule_string = "04:30 pm";

                                    if (yesterdayAsString.compareTo(formattedDate) == 0) {
                                        // checktimings2(currentDateTimeString1,schedule_string);
                                    } else if (calendar.getTime().compareTo(tomorrowdrop) >= 0) {
                                        // Toast.makeText(MainActivity.this, "haiiiiii", Toast.LENGTH_SHORT).show();
                                        buttonOK.setVisibility(View.VISIBLE);
                                    } else {
//                                    getDrop();
//                                    home_pick.setVisibility(View.GONE);
                                        Toast.makeText(MainActivity.this, "Booking available only till 4:30 pm", Toast.LENGTH_SHORT).show();
                                    }

                                } else {

                                }
                                view.init(mYear, mMonth - 1, mDay, null);
                                return;
                            }
                        }
                        if (month == mMonth) {
                            if (dayOfMonth == mDay) {
                                IS_TODAY = true;
                            } else {
                                IS_TODAY = false;
                            }
                        } else {
                            IS_TODAY = false;

                        }
                        //  mSelectedRideDate = "" + year + "-" + month + "-" + dayOfMonth;
                        mSelectedRideDate = "" + dayOfMonth + "-" + month + "-" + year;
                        rideNowDate.setText(mSelectedRideDate);
                        System.out.println("AAAAAAAAAAAAAA " + mSelectedRideDate);
                        String dateString = String.format("%d-%d-%d", year, month, dayOfMonth);
                        Date date = null;
                        try {
                            date = new SimpleDateFormat("yyyy-M-d").parse(dateString);
                        } catch (ParseException e1) {
                            e1.printStackTrace();
                        }


                        String dayOfWeek = new SimpleDateFormat("EEEE", Locale.ENGLISH).format(date);

                        System.out.println(dayOfWeek); // Friday

// Then get the day of week from the Date based on specific locale.
                        //   String dayOfWeek = new SimpleDateFormat("EEEE", Locale.ENGLISH).format(date);

                        System.out.println(dayOfWeek); // Friday


                        if (dayOfWeek.equals("Sunday")) {
                            // Toast.makeText(MainActivity.this, "Cab service not available on Sunday..!", Toast.LENGTH_SHORT).show();
                            rideNowDate.setText(mSelectedRideDate);
                            String sDate = mSelectedRideDate;
                            SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
                            try {
                                date = dateFormat.parse(sDate);
                            } catch (ParseException e1) {
                                e1.printStackTrace();
                            }
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(date);
                            calendar.add(Calendar.DATE, -1);
                            yesterdayAsString = dateFormat.format(calendar.getTime());
                            System.out.println("PREVIOUSDATEEEE1111" + yesterdayAsString);
                            schedule_string = "04:30 pm";

                            if (yesterdayAsString.compareTo(formattedDate) == 0) {
                                // checktimings2(currentDateTimeString1,schedule_string);
                            } else if (calendar.getTime().compareTo(tomorrowdrop) >= 0) {
                                // Toast.makeText(MainActivity.this, "haiiiiii", Toast.LENGTH_SHORT).show();
                                buttonOK.setVisibility(View.VISIBLE);
                            } else {
//                                    getDrop();
//                                    home_pick.setVisibility(View.GONE);
                                Toast.makeText(MainActivity.this, "Booking available only till 4:30 pm", Toast.LENGTH_SHORT).show();
                            }

                        } else {

                        }
                        System.out.println("PPPPPPPPPPPPPPP " + mSelectedRideDate);
                    }
                }, mYear, mMonth - 1, mDay);
                datePickerDialog.show();
//                datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
                if (Build.VERSION.SDK_INT > Build.VERSION_CODES.KITKAT) {
                    datePickerDialog.getDatePicker().setMinDate(now - 1000);
                } else {
                    datePickerDialog.getDatePicker().setMinDate(now - (1000 * 60 * 60 * 24 * 7));
                }

                datePickerDialog.getDatePicker().setMaxDate(now + (1000 * 60 * 60 * 24 * 7));

            }
        });
        buttonOK.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (searchDestinationName.getText() == "") {
                    Toast.makeText(MainActivity.this, "Please enter Destination Name", Toast.LENGTH_SHORT).show();
//                    selectManualLocatio(false);
//                    START_LOC_RESULT = false;
//                    IS_MARKER_DESTINATION = true;
//                    mManulaIconField.setImageResource(R.drawable.ic_user_pin_main);
////                mManulaIconField.setImageResource(R.drawable.ic_user_pin_destination);
//                    findPlace(PlaceAutocomplete.MODE_FULLSCREEN);


                } else {
                    Calendar cal = Calendar.getInstance();
                    SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
                    cal.add(Calendar.HOUR, 1);
                    String test = sdf.format(cal.getTime());
                    Log.e("TEST", test);
                    Log.e("GGGGGGGGGGG", currentDateTimeString + " " + mSelectedRideTime);
                    string1 = "09:00";
                    string2 = "16:30";
                    result = mSelectedRideTime.compareTo(test);
                    result1 = currentDateTimeString.compareTo(test);
                    result2 = mSelectedRideTime.compareTo(currentDateTimeString);
                    result3 = currentDateTimeString.compareTo(string1);
                    result4 = currentDateTimeString.compareTo(string2);
                    int result5 = formattedDate.compareTo(mSelectedRideDate);


                    // mMap.clear();
                    // searchDestinationName.setText("");
                    // Toast.makeText(MainActivity.this, "Booked", Toast.LENGTH_SHORT).show();


                    if (formattedDate.equals(mSelectedRideDate)) {
                        ////
                        if (result3 < 0 || result4 > 0) {

                            Toast.makeText(MainActivity.this, "Booking is available only between 9 am to 4:30 pm", Toast.LENGTH_SHORT).show();

                        } else {
                            if (currentDateTimeString.equals(mSelectedRideTime)) {
                                //  Toast.makeText(MainActivity.this, "Please select a time one hour later than current time", Toast.LENGTH_SHORT).show();


                                final AlertDialog alertDialog = new AlertDialog.Builder(
                                        MainActivity.this).create();
                                alertDialog.setCanceledOnTouchOutside(false);
                                alertDialog.setCancelable(false);

                                // Setting Dialog Title
                                alertDialog.setTitle("Alert");

                                // Setting Dialog Message
                                alertDialog.setMessage("Please select a time one hour later than current time");

                                // Setting Icon to Dialog
                                alertDialog.setIcon(R.drawable.alert);

                                // Setting OK Button
                                alertDialog.setButton("OK", new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        alertDialog.dismiss();
                                        // Write your code here to execute after dialog closed
                                        // Toast.makeText(getApplicationContext(), "You clicked on OK", Toast.LENGTH_SHORT).show();

                                    }
                                });

                                // Showing Alert Message
                                alertDialog.show();
                                //rideLaterContainer.setVisibility(View.GONE);
                                //getScheduled();
                            } else if (mSelectedRideTime.equals(test)) {


                                // Toast.makeText(MainActivity.this, "Please select a time one hour later than current time", Toast.LENGTH_SHORT).show();
                                rideLaterContainer.setVisibility(View.GONE);
                                getScheduled();
                                mMap.clear();
                                searchDestinationName.setText("");


                            } else if (result > 0) {
                                rideLaterContainer.setVisibility(View.GONE);
                                getScheduled();
                                mMap.clear();
                                searchDestinationName.setText("");


                            } else if (result1 < 0) {
                                final AlertDialog alertDialog = new AlertDialog.Builder(
                                        MainActivity.this).create();
                                alertDialog.setCanceledOnTouchOutside(false);
                                alertDialog.setCancelable(false);

                                // Setting Dialog Title
                                alertDialog.setTitle("Alert");

                                // Setting Dialog Message
                                alertDialog.setMessage("Please select a time one hour later than current time");

                                // Setting Icon to Dialog
                                alertDialog.setIcon(R.drawable.alert);

                                // Setting OK Button
                                alertDialog.setButton("OK", new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        alertDialog.dismiss();
                                        // Write your code here to execute after dialog closed
                                        // Toast.makeText(getApplicationContext(), "You clicked on OK", Toast.LENGTH_SHORT).show();

                                    }
                                });

                                // Showing Alert Message
                                alertDialog.show();

                            } else if (result2 < 0) {
                                final AlertDialog alertDialog = new AlertDialog.Builder(
                                        MainActivity.this).create();
                                alertDialog.setCanceledOnTouchOutside(false);
                                alertDialog.setCancelable(false);

                                // Setting Dialog Title
                                alertDialog.setTitle("Alert");

                                // Setting Dialog Message
                                alertDialog.setMessage("Cannot select past time");

                                // Setting Icon to Dialog
                                alertDialog.setIcon(R.drawable.alert);

                                // Setting OK Button
                                alertDialog.setButton("OK", new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        alertDialog.dismiss();
                                        // Write your code here to execute after dialog closed
                                        // Toast.makeText(getApplicationContext(), "You clicked on OK", Toast.LENGTH_SHORT).show();

                                    }
                                });

                                // Showing Alert Message
                                alertDialog.show();

                            }
                        }
                    } else if (result5 < 0) {

                        // Toast.makeText(MainActivity.this, "Booking is available only between 9 am to 4:30 pm", Toast.LENGTH_SHORT).show();
                        rideLaterContainer.setVisibility(View.GONE);
                        getScheduled();
                        mMap.clear();
                        searchDestinationName.setText("");
                    } else {
                        rideLaterContainer.setVisibility(View.GONE);
                        getScheduled();
                        mMap.clear();
                        searchDestinationName.setText("");
                    }


                }
                System.out.println("JJJJJJJJJJ " + result);

            }
        });
    }

    public void printDifference(Date startDate, Date endDate) {
        //milliseconds
        long different = endDate.getTime() - startDate.getTime();

        System.out.println("startDate : " + startDate);
        System.out.println("endDate : " + endDate);
        System.out.println("different : " + different);

        long secondsInMilli = 1000;
        long minutesInMilli = secondsInMilli * 60;
        long hoursInMilli = minutesInMilli * 60;
        long daysInMilli = hoursInMilli * 24;

        long elapsedDays = different / daysInMilli;
        different = different % daysInMilli;

        long elapsedHours = different / hoursInMilli;
        different = different % hoursInMilli;

        long elapsedMinutes = different / minutesInMilli;
        different = different % minutesInMilli;

        long elapsedSeconds = different / secondsInMilli;

        System.out.printf(
                "%d days, %d hours, %d minutes, %d seconds%n",
                elapsedDays, elapsedHours, elapsedMinutes, elapsedSeconds);
    }

    private void getScheduled() {

        mLatlng1 = new LatLng(Double.parseDouble(m_lat), Double.parseDouble(m_lng));
        mLatlng2 = new LatLng(Double.parseDouble(a), Double.parseDouble(b));
        loadChangedEstimation(mLatlng1, mLatlng2);


        String time1 = newTime;
        String time2 = mSelectedRideTime;

        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
        timeFormat.setTimeZone(TimeZone.getTimeZone("UTC"));

        Date date1 = null;
        try {
            date1 = timeFormat.parse(time1);
        } catch (ParseException e1) {
            e1.printStackTrace();
        }
        Date date2 = null;
        try {
            date2 = timeFormat.parse(time2);
        } catch (ParseException e1) {
            e1.printStackTrace();
        }

        long sum = date1.getTime() + date2.getTime();

        String date3 = timeFormat.format(new Date(sum));
        System.out.println("SCHEDULED" + date3);


        pref = getApplicationContext().getSharedPreferences("Grse", MODE_PRIVATE);

        String user = pref.getString(AppConstants.USERF, "");
        UserModel userModel = gson.fromJson(user, UserModel.class);


        scheduledTrip scheduledTrip = new scheduledTrip();
        scheduledTrip.setUserid(userModel.getId());
        scheduledTrip.setType("scheduled");
        scheduledTrip.setTotaltime(date3);


        ScheduledModel scheduledModel = new ScheduledModel();
        scheduledModel.setDate(mSelectedRideDate);
        scheduledModel.setTime(mSelectedRideTime);

        TrackFromModel trackFromModel = new TrackFromModel();
        trackFromModel.setPlaceName(origin_name);
        trackFromModel.setLatitude(m_lat);
        trackFromModel.setLongitude(m_lng);
        scheduledModel.setLocationFrom(trackFromModel);

        TrackToModel trackToModel = new TrackToModel();
        trackToModel.setPlaceName(dest_name);
        trackToModel.setLatitude(a);
        trackToModel.setLongitude(b);
        scheduledModel.setLocationTo(trackToModel);

        scheduledTrip.setScheduledModel(scheduledModel);


        Log.v("SCHEDULED", new Gson().toJson(scheduledTrip));
        loadingScreen.showLoading();

        Call<ScheduleTripResponseModel> call = apiInterface.getScheduleTrip(scheduledTrip);
        call.enqueue(new Callback<ScheduleTripResponseModel>() {
            @Override
            public void onResponse(Call<ScheduleTripResponseModel> call, Response<ScheduleTripResponseModel> response) {

                if (response.body() != null) {
                    loadingScreen.cancelLoadingImediate();


                    if (response.body().getMessage().equals("Success")) {


                        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
                        LayoutInflater mInflater = LayoutInflater.from(MainActivity.this);
                        View dialogView = mInflater.inflate(R.layout.scheduled_message, null);
                        dialogBuilder.setView(dialogView);

//                        sh_source = (TextView) dialogView.findViewById(R.id.sh_source);
//                        sh_dest = (TextView) dialogView.findViewById(R.id.sh_dest);
//                        sh_date = (TextView) dialogView.findViewById(R.id.sh_date);
//                        sh_time = (TextView) dialogView.findViewById(R.id.sh_time);
//                        sh_success = (Button) dialogView.findViewById(R.id.sh_success);

                        got_it = (TextView) dialogView.findViewById(R.id.got_it);


                        final AlertDialog alertDialog = dialogBuilder.create();
                        alertDialog.setCanceledOnTouchOutside(false);
                        alertDialog.setCancelable(false);
                        alertDialog.show();

//                        sh_source.setText(origin_name);
//                        sh_dest.setText(dest_name);
//                        sh_date.setText(mSelectedRideDate);
//                        sh_time.setText(mSelectedRideTime);

                        got_it.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                alertDialog.cancel();

                            }
                        });


                    } else {
                        Toast.makeText(MainActivity.this, "Booking not Success", Toast.LENGTH_SHORT).show();
                    }
                } else {

                    //     showMessage(response.body().getMessage()+"");
                }
            }
            // }

            @Override
            public void onFailure(Call<ScheduleTripResponseModel> call, Throwable t) {
                loadingScreen.cancelLoadingImediate();
                // Log error here since request failed
                // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
//                Log.e(TAG, t.toString());
            }
        });
    }


    private boolean started = false;
    private Handler handler = new Handler();


//    @Override
//    public void onRequestPermissionsResult(int requestCode, String permissions[], int[] grantResults) {
//        Toast.makeText(this, "Res", Toast.LENGTH_SHORT).show();
//        if (AppConstants.PermissionFragment != null) {
//            AppConstants.PermissionFragment.onRequestPermissionsResult(requestCode, permissions, grantResults);
//        }
//    }


    @Override
    protected void onResume() {
        // LocalBroadcastManager.getInstance(this.getApplicationContext()).registerReceiver(mMessageReceiver, new IntentFilter("myFunction"));
        super.onResume();
        SetOneSignal.getInstance(MainActivity.this).setListner(new SetOneSignal.NotificationListner() {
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
                re_date = notificationModel.getTripDate();
                re_time = notificationModel.getTripTime();
                re_source = notificationModel.getLocationFrom();
                re_dest = notificationModel.getLocationTo();


//            editor = pref.edit();
//            gson = new Gson();
//            editor.putString(AppConstants.TRACKING_START,notificationModel.getStart_status());
//            editor.commit();


                String json = new Gson().toJson(notificationModel);


                if (type.equals("Official")) {
                    typename = "Official";

                } else if (type.equals("schedule")) {
                    typename = "schedule";

                }
                Log.v("SCGEDULEDDD", re_dest);
                //  VSTMainLayoutInstance.getOnline(Integer.parseInt(notificationModel.getTrackID()));


                Intent intent = new Intent("myFunction");
                // add data
                intent.putExtra("value1", startStatus);
                intent.putExtra("value2", stopStatus);
                intent.putExtra("value3", typename);
                intent.putExtra("value4", message);

                if (message.equals("Hi Your Overnight is cancelled for Reschedule")) {
                    MainActivity.this.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {

                            //    Toast.makeText(MainActivity.this, "rescheduleeee", Toast.LENGTH_SHORT).show();

                            AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
                            LayoutInflater inflater = MainActivity.this.getLayoutInflater();
                            View dialogView = inflater.inflate(R.layout.activity_reschedule, null);
                            dialogBuilder.setView(dialogView);


                            TextView type = (TextView) dialogView.findViewById(R.id.type);
                            TextView typeMessage = (TextView) dialogView.findViewById(R.id.typeMessage);
                            TextView up_date = (TextView) dialogView.findViewById(R.id.up_date);
                            TextView up_time = (TextView) dialogView.findViewById(R.id.up_time);
                            TextView up_source = (TextView) dialogView.findViewById(R.id.up_source);
                            TextView up_dest = (TextView) dialogView.findViewById(R.id.up_dest);

                            //  Button accept = (Button) dialogView.findViewById(R.id.accept);
                            cancel = (Button) dialogView.findViewById(R.id.cancel);

                            type.setText(typename + " : ");
                            typeMessage.setText(message);
                            up_date.setText(re_date);
                            up_time.setText(re_time);
                            up_source.setText(re_source);
                            up_dest.setText(re_dest);

                            alertDialog = dialogBuilder.create();
                            alertDialog.setCancelable(false);
                            alertDialog.show();
                            cancel.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {


                                    alertDialog.cancel();


                                }
                            });


                        }
                    });
                }


/////////////////////
                if (message.equals("Hi Your trip is started")) {
                    MainActivity.this.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {


                            AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);
                            LayoutInflater inflater = MainActivity.this.getLayoutInflater();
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
                }
                pref = getApplicationContext().getSharedPreferences("Grse", MODE_PRIVATE);
                type_local = pref.getString(AppConstants.TRIPTYPE, "");
                System.out.println("TTTTTTTTTTTTTTTTT" + type_local);
                if (message.equals("Hi Your trip is stopped.")) {


                    LATITUDE = 0;
                    LONGITUDE = 0;
                    FROMLAT = 0;
                    FROMLONG = 0;

                    if (type_local.equals("one_way")) {
                        stopService(new Intent(getApplicationContext(), MyService.class));
                        Intent intent1 = new Intent(MainActivity.this, ReviewAct.class);
                        intent1.putExtra("vendorID", vendor_id);
                        startActivity(intent1);
                    } else if (type_local.equals("two_way")) {
                        editor = pref.edit();
                        editor.putString(AppConstants.TRIPTYPE, "one_way");
                        editor.commit();
                        stopService(new Intent(getApplicationContext(), MyService.class));
                        Intent intent2 = getIntent();
                        finish();
                        startActivity(intent2);
                        // alertDialog.cancel();


                    }
                } else {

                    clearMap();

                    //getPolyLine();


                    LATITUDE = FROMLAT;
                    LONGITUDE = FROMLONG;
                    FROMLAT = TOLAT;
                    FROMLONG = TOLONG;
                    stopService(new Intent(getApplicationContext(), MyService.class));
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

        //  getServicesAvailable();

        // Resuming the periodic location updates
//        if (mGoogleApiClient.isConnected() && mRequestingLocationUpdates) {
//            startLocationUpdates();
//        }
    }

    private void addMarkersToMap() {
        mMap.clear();
        try {
            for (int i = 0; i < vendorList.size(); i++) {
                double or_lat = Double.parseDouble(vendorList.get(i).getLocation().getLatitude());
                double or_lng = Double.parseDouble(vendorList.get(i).getLocation().getLongitude());
                LatLng ll = new LatLng(or_lat, or_lng);

                MarkerOptions markerOptions = new MarkerOptions();
//                circleDrawable = getResources().getDrawable(R.drawable.icon_car_yellow);
//                markerIcon1 = getMarkerIconFromDrawable(circleDrawable);
//
//                mMap.addMarker(new MarkerOptions().position(ll));


                markerOptions.position(ll);
                markerOptions.icon(BitmapDescriptorFactory.fromResource(R.drawable.carmodel));
                markerOptions.getPosition();
                mMap.addMarker(markerOptions);

                //Log.i(TAG,"Car number "+i+"  was added " +mMarkers.get(mMarkers.size()-1).getId());
            }
        } catch (Exception e) {

        }
    }


    private void getServerDate() {

        Call<ServerDateResponseModel> call = apiInterface.getServerDate();
        call.enqueue(new Callback<ServerDateResponseModel>() {
            @Override
            public void onResponse(Call<ServerDateResponseModel> call, retrofit2.Response<ServerDateResponseModel> response) {

                try {
                    if (response.body() != null) {
                        Log.v("dayyyyy",response.toString());
                        if(response.body().getStatus().equals("success")) {

                           server_day = response.body().getDay();
                          //  server_day = "Sat";
                            server_date = response.body().getDate();
                            Log.v("dayyyyy",server_day);
                            Log.v("dayyyyy",server_date);


                            List<String> time_interval = new ArrayList<String>();


                            if (server_day != null && server_day.equals("Sat")) {


                                time_interval.add("13:00:00 - 13:30:00");
                                time_interval.add("13:30:00 - 14:00:00");
                                time_interval.add("14:00:00 - 14:30:00");
                                time_interval.add("14:30:00 - 15:00:00");
                                time_interval.add("15:00:00 - 15:30:00");
                                time_interval.add("15:30:00 - 16:00:00");
                                time_interval.add("16:00:00 - 16:30:00");
                                time_interval.add("16:30:00 - 17:00:00");
                                time_interval.add("17:00:00 - 17:30:00");
                                time_interval.add("17:30:00 - 18:00:00");
                                time_interval.add("18:00:00 - 18:30:00");
                                time_interval.add("18:30:00 - 19:00:00");
                                time_interval.add("19:00:00 - 19:30:00");
                                time_interval.add("19:30:00 - 20:00:00");
                                time_interval.add("20:00:00 - 20:30:00");
                                time_interval.add("20:30:00 - 21:00:00");
                                time_interval.add("21:00:00 - 21:30:00");
                                time_interval.add("21:30:00 - 22:00:00");
                                time_interval.add("22:00:00 - 22:30:00");

                            } else {
                                time_interval.add("18:00:00 - 18:30:00");
                                time_interval.add("18:30:00 - 19:00:00");
                                time_interval.add("19:00:00 - 19:30:00");
                                time_interval.add("19:30:00 - 20:00:00");
                                time_interval.add("20:00:00 - 20:30:00");
                                time_interval.add("20:30:00 - 21:00:00");
                                time_interval.add("21:00:00 - 21:30:00");
                                time_interval.add("21:30:00 - 22:00:00");
                                time_interval.add("22:00:00 - 22:30:00");
                                time_interval.add("22:30:00 - 23:00:00");
                                time_interval.add("23:00:00 - 23:30:00");
                                time_interval.add("23:30:00 - 24:00:00");
                            }


                            // Creating adapter for spinner
                            ArrayAdapter<String> dataAdapter2 = new ArrayAdapter<String>(MainActivity.this, android.R.layout.simple_spinner_item, time_interval);

                            // Drop down layout style - list view with radio button
                            dataAdapter2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

                            // attaching data adapter to spinner
                            spinner2.setAdapter(dataAdapter2);



                          //  Toast.makeText(MainActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();


                        } else if (response.body().getStatus().equals("failed")) {

                           // Toast.makeText(MainActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();

                        }


                    }
                } catch (Exception ex) {

                } finally {

                }


            }

            @Override
            public void onFailure(Call<ServerDateResponseModel> call, Throwable t) {

                t.printStackTrace();

                Toast.makeText(getApplicationContext(), "Poor Internet Connection", Toast.LENGTH_SHORT).show();


            }
        });

    }

    private void getCabList() {


        location location_from = new location();
        location_from.setLatitude(m_lat);
        location_from.setLongitude(m_lng);

        Log.v("CABLISTT", new Gson().toJson(location_from));


        // loadingScreen.showLoading();
        //mLatlng = new LatLng(lat,lng);

        Call<CabListResponseModel> call = apiInterface.getCabList(location_from);
        call.enqueue(new Callback<CabListResponseModel>() {
            @Override
            public void onResponse(Call<CabListResponseModel> call, Response<CabListResponseModel> response) {

                if (response.body() != null) {
                    vendorList = response.body().getVendorModel();
                    addMarkersToMap();


                } else {

                    //     showMessage(response.body().getMessage()+"");
                }
            }
            // }

            @Override
            public void onFailure(Call<CabListResponseModel> call, Throwable t) {
                // Log error here since request failed
                // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
//                Log.e(TAG, t.toString());
            }
        });
    }


}
