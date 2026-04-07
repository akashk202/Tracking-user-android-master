package com.vehiclest.grse;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.vehiclest.grse.beans.models.ForgetPasswordModel;
import com.vehiclest.grse.beans.responsemodel.ForgetPasswordResponseModel;
import com.vehiclest.grse.dsgn.CustomButton;
import com.vehiclest.grse.network.ApiClient;
import com.vehiclest.grse.network.ApiInterface;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by user1 on 25-05-2018.
 */

public class ForgetPassword extends AppCompatActivity {

    EditText mobile;
    CustomButton submit;
    SharedPreferences pref;
    Gson gson;
    ApiInterface apiInterface;
    String MOBILE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forget);
        mobile=(EditText)findViewById(R.id.mobile);
        submit=(CustomButton)findViewById(R.id.submit);
        apiInterface= ApiClient.getClient().create(ApiInterface.class);

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                MOBILE=mobile.getText().toString();
                if(mobile.getText().length() == 0){
                    Toast.makeText(ForgetPassword.this, "Please enter mobile number ", Toast.LENGTH_SHORT).show();
                }else{

                    getForgetPassword();

                }


            }
        });

    }

    private void getForgetPassword() {

//        Toast.makeText(getApplicationContext(), "Passsword sent as SMS",
//                Toast.LENGTH_LONG).show();


        ForgetPasswordModel forgetPasswordModel  = new ForgetPasswordModel();
        forgetPasswordModel.setMobileNo(MOBILE);



        //mLatlng = new LatLng(lat,lng);

        Call<ForgetPasswordResponseModel> call = apiInterface.getForgetPassword(forgetPasswordModel);
        call.enqueue(new Callback<ForgetPasswordResponseModel>() {
            @Override
            public void onResponse(Call<ForgetPasswordResponseModel> call, Response<ForgetPasswordResponseModel> response) {

                if (response.body() != null) {
                    if (response.body().getStatus().equals("success")) {
                        Intent intent=new Intent(ForgetPassword.this, LoginACt.class);
                        startActivity(intent);
                        finish();

                    } else {

                         Toast.makeText(getApplicationContext(), response.body().getMessage(), Toast.LENGTH_LONG).show();
                    }


                } else {

                }
            }
            // }

            @Override
            public void onFailure(Call<ForgetPasswordResponseModel> call, Throwable t) {

            }
        });
    }
}
