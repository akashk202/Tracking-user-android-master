package com.vehiclest.grse;

import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.google.gson.Gson;
import com.vehiclest.grse.adp.UpcomingListAdapter;
import com.vehiclest.grse.beans.models.IdModel;
import com.vehiclest.grse.beans.models.UpcomingModel;
import com.vehiclest.grse.beans.models.UserModel;
import com.vehiclest.grse.beans.responsemodel.UpcomingResponseModel;
import com.vehiclest.grse.network.ApiClient;
import com.vehiclest.grse.network.ApiInterface;
import com.vehiclest.grse.utils.LoadingScreen;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.content.Context.MODE_PRIVATE;

/**
 * Created by user1 on 14-06-2018.
 */

public class UpcomingFragment extends Fragment {
    private View view;
    private RecyclerView recyclerView;
    SharedPreferences pref;
    Gson gson;
    private Context context;
    private LoadingScreen loadingScreen;
    ApiInterface apiInterface;
    List<UpcomingModel> upComing;
    TextView no_data_text;
    UpcomingListAdapter upcomingListAdapter;
    SwipeRefreshLayout mSwipeRefreshLayout;
    String  pickLocation,DropLocation;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.upcoming_list, container, false);

        pref = getActivity().getSharedPreferences("Grse", MODE_PRIVATE);
        gson = new Gson();
        context = getActivity();
        recyclerView = (RecyclerView) view.findViewById(R.id.RecyclerView);
        upComing = new ArrayList<>();
        apiInterface = ApiClient.getClient().create(ApiInterface.class);
        no_data_text = (TextView) view.findViewById(R.id.no_data_text);
        mSwipeRefreshLayout=(SwipeRefreshLayout)view.findViewById(R.id.swipeRefreshLayout);
        mSwipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                mSwipeRefreshLayout.setRefreshing(false);

                // Toast.makeText(context, "calling!!!!!!", Toast.LENGTH_SHORT).show();
                // Refresh items
                getUpcomingList();
            }
        });
        loadingScreen = new LoadingScreen(getActivity(), (ViewGroup) getActivity().getWindow().getDecorView().getRootView());
        getUpcomingList();
        return view;
    }
    private void getUpcomingList() {



        String user = pref.getString(AppConstants.USERF, "");
        UserModel userModel = gson.fromJson(user, UserModel.class);

        IdModel idModel = new IdModel();
        idModel.setUserid(userModel.getId());

        loadingScreen.showLoading();


        Call<UpcomingResponseModel> call = apiInterface.getUpcomingList(idModel);
        call.enqueue(new Callback<UpcomingResponseModel>() {
            @Override
            public void onResponse(Call<UpcomingResponseModel> call, Response<UpcomingResponseModel> response) {

                if (response.body() != null) {
                    if(response.body().getStatus().equals("success")) {


                        loadingScreen.cancelLoadingImediate();
//                    if(vendorModels.size() !=0) {
                        upComing = response.body().getUpComing();





                        RecyclerView.LayoutManager recylerViewLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
                        recyclerView.setLayoutManager(recylerViewLayoutManager);
                        // recyclerView.setAdapter(new VenderListAdapter( getApplicationContext(),vendorModels));
                        upcomingListAdapter = new UpcomingListAdapter(upComing, context,  new ViewClickListner() {
                            @Override
                            public void onItemClicked(View v, int position) {
                                Intent intent = new Intent(getActivity(),ScheduleTrackDriverActivity.class);
                                intent.putExtra("toLoc",upComing.get(position).getToLocation());
                                intent.putExtra("fromLoc",upComing.get(position).getFromLocation());
                                intent.putExtra("vendorid",upComing.get(position).getVendorid());
                                startActivity(intent);


                            }
                        });
                        recyclerView.setAdapter(upcomingListAdapter);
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

                    //     showMessage(response.body().getMessage()+"");
                }
            }
            // }

            @Override
            public void onFailure(Call<UpcomingResponseModel> call, Throwable t) {
                // Log error here since request failed
                // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
//                Log.e(TAG, t.toString());
            }
        });


    }






}
