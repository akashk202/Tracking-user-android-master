package com.vehiclest.grse;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.onesignal.OneSignal;
import com.vehiclest.grse.beans.base.BaseResponseModel;
import com.vehiclest.grse.beans.models.LoginModel;
import com.vehiclest.grse.beans.models.NotificationModel;
import com.vehiclest.grse.beans.models.PlayerIdArgs;
import com.vehiclest.grse.beans.models.UserModel;
import com.vehiclest.grse.beans.responsemodel.LoginResponseModel;
import com.vehiclest.grse.database.TinyDB;
import com.vehiclest.grse.dsgn.CustomButton;
import com.vehiclest.grse.dsgn.CustomTextLink;
import com.vehiclest.grse.network.ApiClient;
import com.vehiclest.grse.network.ApiInterface;
import com.vehiclest.grse.utils.LoadingScreen;
import com.vehiclest.grse.utils.SharedPrefHelper;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginACt extends AppCompatActivity implements View.OnClickListener {
    TinyDB tinyDB;
    EditText userName, password;
    CustomButton loginBt;
    CustomTextLink ID_Tv_forgotPassword;
    String mobile, pass;
    String id, Name, EmployerID, MobileNo, Email;
    String homepick,travel_allowance;
    LoginResponseModel loginResponseModel;
    LoadingScreen loadingScreen;
    String ID, TOKEN;
    ApiInterface apiInterface;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    Gson gson;
    String mob;
    String token;
    String startStatus,stopStatus,type,typename;
    NotificationModel notificationModel;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_act);
        pref = getApplicationContext().getSharedPreferences("Grse", MODE_PRIVATE);

        loadingScreen = new LoadingScreen(LoginACt.this, (ViewGroup) getWindow().getDecorView().getRootView());
        apiInterface = ApiClient.getClient().create(ApiInterface.class);
        tinyDB = new TinyDB(getApplicationContext());
        initOneSignal();
        getOneSignalID();


        Typeface tf = Typeface.createFromAsset(getAssets(), "fonts/grse_font2.ttf");

        TextView title = (TextView) findViewById(R.id.ID_logo_title);
        title.setTypeface(tf);
        TextView appName = (TextView) findViewById(R.id.ID_app_name);
        appName.setTypeface(tf);

        userName = (EditText) findViewById(R.id.ID_Login_mobile);
        password = (EditText) findViewById(R.id.ID_Login_Password);
        loginBt = (CustomButton) findViewById(R.id.ID_Bt_Login);
        ID_Tv_forgotPassword = (CustomTextLink) findViewById(R.id.ID_Tv_forgotPassword);
        userName.setText("");
        password.setText("");

        // ID= tinyDB.getString("id");
        TOKEN = tinyDB.getString("token");

        loginBt.setOnClickListener(this);
        ID_Tv_forgotPassword.setOnClickListener(this);

    }


    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.ID_Bt_Login) {

            mobile = userName.getText().toString();
            pass = password.getText().toString();

            getLogin();
            initOneSignal();
            getOneSignalID();

        } if (view.getId() == R.id.ID_Tv_forgotPassword) {
            Intent intent=new Intent(LoginACt.this,ForgetPassword.class);
            startActivity(intent);

        }
    }
    public void initOneSignal() {


        OneSignal.startInit(this)
                .autoPromptLocation(true)

                .inFocusDisplaying(OneSignal.OSInFocusDisplayOption.Notification)
                .unsubscribeWhenNotificationsAreDisabled(true)
                .init();

    }
    public void getOneSignalID() {
        OneSignal.idsAvailable(new OneSignal.IdsAvailableHandler() {
            @Override
            public void idsAvailable(String userId, String registrationId) {
                if (userId != null && userId.trim().length() > 0) {

                    token=userId;
                    System.out.println("PLAYER "+token);

                }
            }
        });
    }

    @Override
    protected void onResume() {

        super.onResume();
    }

    private void playerId(String tockenId) {

        String user = pref.getString(AppConstants.USERF, "");
        UserModel userModel = gson.fromJson(user, UserModel.class);

        PlayerIdArgs playerIdArgs = new PlayerIdArgs();
        playerIdArgs.setId(userModel.getId());
        playerIdArgs.setToken(tockenId);


        ApiInterface apiInterface = ApiClient.getClient().create(ApiInterface.class);


        Call<BaseResponseModel> call = apiInterface.getPlayerID(playerIdArgs);
        call.enqueue(new Callback<BaseResponseModel>() {
            @Override
            public void onResponse(Call<BaseResponseModel> call, Response<BaseResponseModel> response) {

                if (response.body() != null) {

                }
            }

            @Override
            public void onFailure(Call<BaseResponseModel> call, Throwable t) {


            }
        });

    }


    private void getLogin() {
        final LoginModel loginModel = new LoginModel();
        loginModel.setMobileNo(mobile);
        loginModel.setPassword(pass);

        loadingScreen.showLoading();
        //mLatlng = new LatLng(lat,lng);

        Call<LoginResponseModel> call = apiInterface.getLogin(loginModel);
        call.enqueue(new Callback<LoginResponseModel>() {
            @Override
            public void onResponse(Call<LoginResponseModel> call, Response<LoginResponseModel> response) {

                if (response.body() != null) {
                    loadingScreen.cancelLoadingImediate();
                    if (response.body().getStatus().equals("success")) {
                        loginResponseModel = response.body();
                        homepick=loginResponseModel.getHomePickup();
                        travel_allowance=loginResponseModel.getTravel_allowance();

                        if (response.body().getFirstLogin().equals("1")) {



                            SharedPrefHelper.getInstance(getApplicationContext()).setIsLogin(true);

                            System.out.println("QQQQQQQ "+homepick);
                            EmployerID = loginResponseModel.getUserModel().getEmployerID();
                            id = loginResponseModel.getUserModel().getId();
                            Email = loginResponseModel.getUserModel().getEmail();
                            MobileNo = loginResponseModel.getUserModel().getMobileNo();
                            Name = loginResponseModel.getUserModel().getName();
                            tinyDB.putString("id", id);
                            tinyDB.putString("MobileNo", MobileNo);
                            tinyDB.putString("HomePickup", homepick);

                            editor = pref.edit();

                            gson = new Gson();
                            String userDetails = gson.toJson(loginResponseModel.getUserModel());
                            editor.putString(AppConstants.USERF, userDetails);
                            editor.putString(AppConstants.HOMEPICK,response.body().getHomePickup());
                            editor.putString(AppConstants.TRAVEL_ALLOWANCE,response.body().getTravel_allowance());
                            editor.commit();

                            Intent intent = new Intent(LoginACt.this, MainActivity.class);
                            intent.putExtra("id", id);
                            intent.putExtra("HomePickup", homepick);
                            intent.putExtra("travel_allowance", travel_allowance);
                            startActivity(intent);
                            finish();
                            playerId(token);
                            //getNotification();
                        } else {
                            loginResponseModel = response.body();
                            EmployerID = loginResponseModel.getUserModel().getEmployerID();
                            id = loginResponseModel.getUserModel().getId();
                            Email = loginResponseModel.getUserModel().getEmail();
                            MobileNo = loginResponseModel.getUserModel().getMobileNo();
                            Name = loginResponseModel.getUserModel().getName();
                            tinyDB.putString("id", id);
                            tinyDB.putString("MobileNo", MobileNo);
                            tinyDB.putString("HomePickup", homepick);

                            editor = pref.edit();

                            gson = new Gson();
                            String userDetails = gson.toJson(loginResponseModel.getUserModel());
                            editor.putString(AppConstants.USERF, userDetails);
                            editor.putString(AppConstants.HOMEPICK,response.body().getHomePickup());
                            editor.commit();

                            Intent intent = new Intent(LoginACt.this, ChangePassword.class);
                            intent.putExtra("id", id);
                            intent.putExtra("HomePickup", homepick);
                            intent.putExtra("travel_allowance", travel_allowance);
                            startActivity(intent);
                            finish();

                            playerId(token);

                        }
                    } else {

                        Toast.makeText(getApplicationContext(), response.body().getMessage(), Toast.LENGTH_LONG).show();
                    }


                } else {


                }
            }

            @Override
            public void onFailure(Call<LoginResponseModel> call, Throwable t) {

            }
        });
    }

    @Override
    protected void onPause() {

        super.onPause();
    }





}
