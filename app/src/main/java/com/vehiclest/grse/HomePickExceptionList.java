package com.vehiclest.grse;

/**
 * Created by user1 on 25-07-2018.
 */

import android.app.Fragment;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.vehiclest.grse.adp.HomePickExceptionAdapter;
import com.vehiclest.grse.beans.models.HomePickExceptionModel;
import com.vehiclest.grse.beans.models.UserModel;
import com.vehiclest.grse.beans.requestmodel.HomePickExceptionRequestModel;
import com.vehiclest.grse.beans.responsemodel.HomePickExceptionResponseModel;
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

public class HomePickExceptionList extends Fragment {
    private View view;
    private RecyclerView recyclerView;
    SharedPreferences pref;
    Gson gson;
    private Context context;
    private LoadingScreen loadingScreen;
    ApiInterface apiInterface;
    List<HomePickExceptionModel> homePickupUpdates;
    TextView no_data_text;
    HomePickExceptionAdapter homePickExceptionAdapter;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.homepickexception_list, container, false);

        pref = getActivity().getSharedPreferences("Grse", MODE_PRIVATE);
        gson = new Gson();
        context = getActivity();
        recyclerView = (RecyclerView) view.findViewById(R.id.RecyclerView);
        homePickupUpdates = new ArrayList<>();
        apiInterface = ApiClient.getClient().create(ApiInterface.class);
        no_data_text = (TextView) view.findViewById(R.id.no_data_text);
        loadingScreen = new LoadingScreen(getActivity(), (ViewGroup) getActivity().getWindow().getDecorView().getRootView());
        getUpcomingList();
        return view;
    }
    private void getUpcomingList() {



        String user = pref.getString(AppConstants.USERF, "");
        UserModel userModel = gson.fromJson(user, UserModel.class);

        HomePickExceptionRequestModel homePickExceptionRequestModel = new HomePickExceptionRequestModel();
        homePickExceptionRequestModel.setUserid(userModel.getId());

        loadingScreen.showLoading();


        Call<HomePickExceptionResponseModel> call = apiInterface.getHomePickExceptions(homePickExceptionRequestModel);
        call.enqueue(new Callback<HomePickExceptionResponseModel>() {
            @Override
            public void onResponse(Call<HomePickExceptionResponseModel> call, Response<HomePickExceptionResponseModel> response) {

                if (response.body() != null) {
                    if(response.body().getStatus().equals("success")) {

                        loadingScreen.cancelLoadingImediate();

                        homePickupUpdates = response.body().getHomePickupUpdates();



                        homePickExceptionAdapter = new HomePickExceptionAdapter(homePickupUpdates, context);
                        RecyclerView.LayoutManager recylerViewLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
                        recyclerView.setLayoutManager(recylerViewLayoutManager);
                        recyclerView.setAdapter(homePickExceptionAdapter);
                    }else if(response.body().getStatus().equals("failed")){

                        loadingScreen.cancelLoadingImediate();

                        recyclerView.setVisibility(View.GONE);
                        no_data_text.setVisibility(View.VISIBLE);

//

                    }


                } else {


                }
            }

            @Override
            public void onFailure(Call<HomePickExceptionResponseModel> call, Throwable t) {


            }
        });


    }






}

