package com.vehiclest.grse;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.vehiclest.grse.adp.VenderListAdapter;
import com.vehiclest.grse.beans.models.ShowOnline;
import com.vehiclest.grse.beans.models.TrackDataModel;
import com.vehiclest.grse.beans.models.UserModel;
import com.vehiclest.grse.beans.models.VendorModel;
import com.vehiclest.grse.beans.models.location;
import com.vehiclest.grse.beans.responsemodel.ShowOnlineResponseModel;
import com.vehiclest.grse.database.TinyDB;
import com.vehiclest.grse.network.ApiClient;
import com.vehiclest.grse.network.ApiInterface;
import com.vehiclest.grse.utils.LoadingScreen;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by user1 on 22-05-2018.
 */

public class VenderListActivity extends AppCompatActivity {
    private static final String TAG = MainActivity.class.getSimpleName();
    String ID;
    ApiInterface apiInterface;
    String m_lat,m_lng;
    SharedPreferences pref;
    Gson gson;
    TextView no_data_text;
    List<VendorModel> vendorModels;
    List<TrackDataModel>trackDataModels;
    LoadingScreen loadingScreen;
    Context context;
    String vendor_id;
    // TODO - insert your themoviedb.org API KEY here


    private RecyclerView recyclerView;
    VenderListAdapter venderListAdapter;
    TinyDB tinyDB;
    String  a,b,dest_name,origin_name,seat,selectedRadioButtonText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_vender_recycler);
        loadingScreen = new LoadingScreen(VenderListActivity.this, (ViewGroup) this.getWindow().getDecorView().getRootView());

        Intent intent = getIntent();
        context=this;
        tinyDB=new TinyDB(getApplicationContext());
        m_lat = intent.getStringExtra("m_lat");
        m_lng = intent.getStringExtra("m_lng");
        ID = intent.getStringExtra("ID");
        a = intent.getStringExtra("a");
        b = intent.getStringExtra("b");
        dest_name = intent.getStringExtra("dest_name");
        origin_name = intent.getStringExtra("origin_name");
        seat = intent.getStringExtra("seat");
        selectedRadioButtonText = intent.getStringExtra("type");

      //  tinyDB.putString("id",ID);



        gson=new Gson();

        apiInterface= ApiClient.getClient().create(ApiInterface.class);
        vendorModels=new ArrayList<>();
        trackDataModels=new ArrayList<>();
         no_data_text = (TextView) findViewById(R.id.no_data_text);
         recyclerView = (RecyclerView) findViewById(R.id.venders_recycler_view);
       // recyclerView.setLayoutManager(new LinearLayoutManager(this));
       getOnline();


}
    private void getOnline() {
        pref = getApplicationContext().getSharedPreferences("Grse", MODE_PRIVATE);

        String user = pref.getString(AppConstants.USERF, "");
        UserModel userModel=gson.fromJson(user,UserModel.class);

//        location location=new location();
//        location.setLatitude(m_lat);
//        location.setLongitude(m_lng);
        ShowOnline showOnline=new ShowOnline();
        showOnline.setUserid(userModel.getId());
        showOnline.setSeat(seat);
        showOnline.setType(selectedRadioButtonText);

        location location_from=new location();
        location_from.setLatitude(m_lat);
        location_from.setLongitude(m_lng);
        showOnline.setLocation_from(location_from);

        location  location_to=new location();
        location_to.setLatitude(a);
        location_to.setLongitude(b);
        showOnline.setLocation_to(location_to);

        Log.v("ONLINEEEEE",new Gson().toJson(showOnline));

        loadingScreen.showLoading();
        //mLatlng = new LatLng(lat,lng);

        Call<ShowOnlineResponseModel> call = apiInterface.getOnlineVehicles(showOnline);
        call.enqueue(new Callback<ShowOnlineResponseModel>() {
            @Override
            public void onResponse(Call<ShowOnlineResponseModel> call, Response<ShowOnlineResponseModel> response) {

                if (response.body() != null) {
                    if(response.body().getStatus().equals("success")) {

                        loadingScreen.cancelLoadingImediate();
//                    if(vendorModels.size() !=0) {
                        vendorModels = response.body().getVendorModel();

                        // recyclerView.setAdapter(new VenderListAdapter( getApplicationContext(),vendorModels));
                        venderListAdapter = new VenderListAdapter(context, vendorModels, a, b, dest_name, origin_name, seat, selectedRadioButtonText,m_lat,m_lng);
                        RecyclerView.LayoutManager recylerViewLayoutManager = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false);
                        recyclerView.setLayoutManager(recylerViewLayoutManager);
                        recyclerView.setAdapter(venderListAdapter);
                    }else if(response.body().getStatus().equals("failed")){

                        loadingScreen.cancelLoadingImediate();


//                    if(vendorModels.size() !=0) {
                        recyclerView.setVisibility(View.GONE);
                        no_data_text.setVisibility(View.VISIBLE);

//

                    }
//                    }else{
//                        Toast.makeText(VenderListActivity.this, "No cabs available", Toast.LENGTH_SHORT).show();
//                    }

                } else {


                }
            }
            // }

            @Override
            public void onFailure(Call<ShowOnlineResponseModel> call, Throwable t) {
                loadingScreen.cancelLoadingImediate();


//                    if(vendorModels.size() !=0) {
                recyclerView.setVisibility(View.GONE);
                no_data_text.setVisibility(View.VISIBLE);
            }
        });
    }
}
