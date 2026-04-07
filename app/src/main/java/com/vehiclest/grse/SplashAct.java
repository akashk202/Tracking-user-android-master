package com.vehiclest.grse;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;

import com.vehiclest.grse.utils.CheckPermission;
import com.vehiclest.grse.utils.SharedPrefHelper;


public class SplashAct extends Activity {

    private final int MY_PERMISSIONS_REQUEST = 001;
    private boolean IS_MANDATORY;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        Typeface tf = Typeface.createFromAsset(getAssets(), "fonts/grse_font2.ttf");
        ((TextView)findViewById(R.id.ID_splash_title)).setTypeface(tf);
        ((TextView)findViewById(R.id.textView2)).setTypeface(tf);

        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);



        try {
            if (CheckPermission.selfPermissionCheck(SplashAct.this)) {
                continueService(2000);//thiss and uncomment version
            }
        } catch (Exception e) {

        }

    }


    @Override
    public void onRequestPermissionsResult(int requestCode, String permissions[], int[] grantResults) {
        switch (requestCode) {
            case MY_PERMISSIONS_REQUEST: {
                try {
                    boolean permissiongranted = true;
                    // If request is cancelled, the result arrays are empty.
                    if (grantResults.length > 0) {
                        for (int result : grantResults) {
                            if (result != PackageManager.PERMISSION_GRANTED) {
                                permissiongranted = false;
                            }
                        }
                        if (permissiongranted) {
                            continueService(2000);
                        } else {
                            finish();
                        }
                    } else {
                        finish();
                        //  continueService();
                    }
                    return;
                } catch (Exception e) {
                    Toast.makeText(this, "Please check your app permission in settings", Toast.LENGTH_SHORT).show();
                }
            }
        }
    }


    private void continueService(int delay) {

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {

                if (SharedPrefHelper.getInstance(SplashAct.this).getIsLogin()) {
                    try {

                        startActivity(new Intent(SplashAct.this, MainActivity.class));

                    } catch (Exception e) {

                    }
                } else {
                    startActivity(new Intent(SplashAct.this, LoginACt.class));
                }


                finish();

            }
        }, delay);

    }


}
