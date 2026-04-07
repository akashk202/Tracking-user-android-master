package com.vehiclest.grse;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.CountDownTimer;
import android.os.Vibrator;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.vehiclest.grse.beans.models.UserModel;
import com.vehiclest.grse.beans.requestmodel.EmergencyRequestModel;
import com.vehiclest.grse.beans.responsemodel.EmergencyResponseModel;
import com.vehiclest.grse.database.TinyDB;
import com.vehiclest.grse.network.ApiClient;
import com.vehiclest.grse.network.ApiInterface;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class PanicAct extends AppCompatActivity {

    private CountDownTimer countDownTimer;
    private long SEC_FROM = 10000;
    private TextView mCounttext;
    private Button mCancelPanic;
    private Vibrator v;
    private MediaPlayer mediaPlayer;
    private ImageButton mSendImediate;
    private RelativeLayout panic_success;
    SharedPreferences pref;
    Gson gson;
    String m_lat,m_lng;
    TinyDB tinyDB;
    ApiInterface apiInterface;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
      //  ThemeManager.setPanicTheme(this);
        setContentView(R.layout.activity_panic);
        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.KITKAT) {
            //  getSupportActionBar().hide();
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS,
                    WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
            (findViewById(R.id.ID_status_bar)).setVisibility(View.VISIBLE);
        }

        tinyDB = new TinyDB(getApplicationContext());
        apiInterface= ApiClient.getClient().create(ApiInterface.class);
        gson=new Gson();
        //Intent intent = getIntent();
        m_lat = tinyDB.getString("panic_lat");
        m_lng = tinyDB.getString("panic_lng");

        System.out.println("panic_details"+m_lat);
        System.out.println("panic_details"+m_lng);

        RelativeLayout imageConatiner = (RelativeLayout) findViewById(R.id.ID_Panic_Image_container);
        imageConatiner.startAnimation(AnimationUtils.loadAnimation(this, R.anim.pulse));

        panic_success = (RelativeLayout) findViewById(R.id.ID_panic_Success_Msg);
        panic_success.setVisibility(View.GONE);

        Typeface tf = Typeface.createFromAsset(getAssets(), "fonts/digital-7.ttf");
        mCounttext = (TextView) findViewById(R.id.ID_panic_count_text);
        mCounttext.setTypeface(tf);

        mSendImediate = (ImageButton) findViewById(R.id.ID_panic_send_imediate);
        mSendImediate.startAnimation(AnimationUtils.loadAnimation(this, R.anim.pulse));
        mCancelPanic = (Button) findViewById(R.id.ID_panic_cancel);

        int resID = getResources().getIdentifier("panic_tune", "raw", getPackageName());
        mediaPlayer = MediaPlayer.create(this, resID);
        mediaPlayer.start();

        mSendImediate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                panic_success.setVisibility(View.VISIBLE);
                alertEmergency();
                closeService();
            }
        });
        v = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
        // Vibrate for 500 milliseconds

        countDownTimer = new CountDownTimer(SEC_FROM, 1000) {
            public void onTick(long millisUntilFinished) {
                mCounttext.setText("" + (millisUntilFinished / 1000));
                v.vibrate(500);
            }

            public void onFinish() {
                mCounttext.setText("0");
                alertEmergency();
                panic_success.setVisibility(View.VISIBLE);

//                finish();
            }
        };
        countDownTimer.start();

        mCancelPanic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                countDownTimer.cancel();
                closeService();
                finish();
            }
        });

    }

    @Override
    public void onBackPressed() {
        closeService();
        super.onBackPressed();
    }

    private void closeService() {
        countDownTimer.cancel();
        try {
            mediaPlayer.stop();
            mediaPlayer.release();
        } catch (IllegalStateException e) {

        }
    }

    public void alertEmergency() {

        pref = getApplicationContext().getSharedPreferences("Grse", MODE_PRIVATE);

        String user = pref.getString(AppConstants.USERF, "");
        UserModel userModel=gson.fromJson(user,UserModel.class);


        EmergencyRequestModel emergencyRequestModel = new EmergencyRequestModel();


        //  acceptRequestModel.setId(userModel.getId());
        emergencyRequestModel.setType("USER");
        emergencyRequestModel.setTypeID(userModel.getId());
        emergencyRequestModel.setLatitude(m_lat);
        emergencyRequestModel.setLogitude(m_lng);

        Log.e("PANIC DETAILS",new Gson().toJson(emergencyRequestModel));


        Call<EmergencyResponseModel> call = apiInterface.alertEmergency(emergencyRequestModel);
        call.enqueue(new Callback<EmergencyResponseModel>() {
            @Override
            public void onResponse(Call<EmergencyResponseModel> call, Response<EmergencyResponseModel> response) {

                if (response.body() != null) {

                    // Toast.makeText(getApplicationContext(), response.body().getMessage(), Toast.LENGTH_LONG).show();


                    // VSTMainLayoutInstance.getOnline(acceptResponseModel.getTrackID());


                } else {

                    //     showMessage(response.body().getMessage()+"");
                }
            }
            // }



            @Override
            public void onFailure(Call<EmergencyResponseModel> call, Throwable t) {
                // Log error here since request failed
                // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
//                Log.e(TAG, t.toString());
            }
        });
    }


}



