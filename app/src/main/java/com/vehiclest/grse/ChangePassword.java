package com.vehiclest.grse;

/**
 * Created by user1 on 19-05-2018.
 */

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.vehiclest.grse.beans.models.ChangePasswordModel;
import com.vehiclest.grse.beans.models.UserModel;
import com.vehiclest.grse.beans.requestmodel.ChangePasswordRequestModel;
import com.vehiclest.grse.beans.responsemodel.ChangePasswordResponseModel;
import com.vehiclest.grse.database.TinyDB;
import com.vehiclest.grse.dsgn.CustomButton;
import com.vehiclest.grse.network.ApiClient;
import com.vehiclest.grse.network.ApiInterface;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ChangePassword extends AppCompatActivity implements View.OnClickListener {
    TinyDB tinyDB;
    EditText new_password,confirm_password;
    CustomButton button_go;
    private String ID,NEW_PASSWORD;
    ApiInterface apiInterface;
    SharedPreferences pref;
    UserModel userModel;
    Gson gson;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.change_password);
        tinyDB=new TinyDB(getApplicationContext());
        apiInterface= ApiClient.getClient().create(ApiInterface.class);
        Typeface tf = Typeface.createFromAsset(getAssets(), "fonts/grse_font2.ttf");

gson=new Gson();
        TextView title = (TextView) findViewById(R.id.ID_logo_title);
        title.setTypeface(tf);
        TextView appName = (TextView) findViewById(R.id.ID_app_name);
        appName.setTypeface(tf);

        new_password = (EditText) findViewById(R.id.new_password);
        confirm_password = (EditText) findViewById(R.id.confirm_password);

        button_go = (CustomButton) findViewById(R.id.button_go);
        button_go.setOnClickListener(this);


       ID= getIntent().getStringExtra("id");



    }

    @Override
    public void onClick(View view) {
       getChangePassword();
    }




    private void getChangePassword() {
        pref = getApplicationContext().getSharedPreferences("Grse", MODE_PRIVATE);

        String user = pref.getString(AppConstants.USERF, "");
        userModel =gson.fromJson(user,UserModel.class);


       ChangePasswordModel changePasswordModel=new ChangePasswordModel();
        changePasswordModel.setId(userModel.getId());
        changePasswordModel.setNewPassword(new_password.getText().toString().trim());

        ChangePasswordRequestModel changePasswordRequestModel=new ChangePasswordRequestModel();


        changePasswordRequestModel.setChangePasswordModel(changePasswordModel);
        //mLatlng = new LatLng(lat,lng);

        Call<ChangePasswordResponseModel> call = apiInterface.getChangePassword(changePasswordRequestModel);
        call.enqueue(new Callback<ChangePasswordResponseModel>() {
            @Override
            public void onResponse(Call<ChangePasswordResponseModel> call, Response<ChangePasswordResponseModel> response) {

                if (response.body() != null) {
                    if(response.body().getStatus().equals("success")) {
                        Toast.makeText(ChangePassword.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();


                        Intent intent = new Intent(ChangePassword.this, MainActivity.class);
                        intent.putExtra("id", userModel.getId());
                        startActivity(intent);
                        finish();

                    }

                } else {


                }
            }
            // }

            @Override
            public void onFailure(Call<ChangePasswordResponseModel> call, Throwable t) {

            }
        });
    }
}
