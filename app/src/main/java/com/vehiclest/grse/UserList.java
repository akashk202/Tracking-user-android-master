package com.vehiclest.grse;

import android.app.Fragment;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.vehiclest.grse.beans.models.TripListRequestModel;
import com.vehiclest.grse.beans.models.UserListModel;
import com.vehiclest.grse.beans.models.UserListResponseModel;
import com.vehiclest.grse.database.TinyDB;
import com.vehiclest.grse.network.ApiClient;
import com.vehiclest.grse.network.ApiInterface;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


/**
 * Created by user1 on 21-06-2018.
 */

public class UserList extends Fragment {

    ApiInterface apiInterface;
    TinyDB tinyDB;

    List<UserListModel> userListModelList;
    private RecyclerView recyclerView;
    private UserListAdapter userListAdapter;
    private String vendor_id,track_id;
    private View view;



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.user_list, container, false);


        apiInterface= ApiClient.getClient().create(ApiInterface.class);
        tinyDB = new TinyDB(getActivity());


        recyclerView = (RecyclerView) view.findViewById(R.id.venders_recycler_view);
        userListModelList = new ArrayList<>();
       // vendor_id=tinyDB.getString("vid");
       // track_id=tinyDB.getString("trackid");
        // recyclerView.setLayoutManager(new LinearLayoutManager(this));
        getOnline();


        return view;
    }
    private void getOnline() {
//        pref = getApplicationContext().getSharedPreferences("Grse", MODE_PRIVATE);
//
//        String user = pref.getString(AppConstants.USERF, "");
//        UserModel userModel=gson.fromJson(user,UserModel.class);
//
//
//        ShowOnline showOnline=new ShowOnline();
//        showOnline.setUserid(userModel.getId());

        TripListRequestModel tripListRequestModel=new TripListRequestModel();
        tripListRequestModel.setTrackID("1");
        tripListRequestModel.setVendorID("5");


        Call<UserListResponseModel> call = apiInterface.getUserList(tripListRequestModel);
        call.enqueue(new Callback<UserListResponseModel>() {
            @Override
            public void onResponse(Call<UserListResponseModel> call, Response<UserListResponseModel> response) {

                if (response.body() != null) {


                    userListModelList = response.body().getUserList();

                    Log.d("STATIONS ", new Gson().toJson(userListModelList));



                    userListAdapter = new UserListAdapter(userListModelList);
                    RecyclerView.LayoutManager recylerViewLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
                    recyclerView.setLayoutManager(recylerViewLayoutManager);
                    recyclerView.setAdapter(userListAdapter);
//                    }else{
//                        Toast.makeText(VenderListActivity.this, "No cabs available", Toast.LENGTH_SHORT).show();
//                    }

                } else {

                    //     showMessage(response.body().getMessage()+"");
                }
            }
            // }

            @Override
            public void onFailure(Call<UserListResponseModel> call, Throwable t) {
                // Log error here since request failed
                // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
//                Log.e(TAG, t.toString());
            }
        });
    }
}

