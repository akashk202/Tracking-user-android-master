package com.vehiclest.grse;

/**
 * Created by user1 on 10-08-2018.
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
import com.vehiclest.grse.adp.HomePickAdapter;
import com.vehiclest.grse.beans.models.HomePickDropUserModel;
import com.vehiclest.grse.beans.models.UserModel;
import com.vehiclest.grse.beans.requestmodel.HomePickExceptionRequestModel;
import com.vehiclest.grse.beans.responsemodel.HomePickDropResponseModel;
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

public class HomePickDropList extends Fragment {
    private View view;
    private RecyclerView recyclerView;
    SharedPreferences pref;
    Gson gson;
    private Context context;
    private LoadingScreen loadingScreen;
    ApiInterface apiInterface;
    List<HomePickDropUserModel> homePickDropUserModelList;
    TextView no_data_text;
    HomePickAdapter homePickAdapter;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.homepickdrop_list, container, false);

        pref = getActivity().getSharedPreferences("Grse", MODE_PRIVATE);
        gson = new Gson();
        context = getActivity();
        recyclerView = (RecyclerView) view.findViewById(R.id.RecyclerView);
        homePickDropUserModelList = new ArrayList<>();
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


        Call<HomePickDropResponseModel> call = apiInterface.getHomePickData(homePickExceptionRequestModel);
        call.enqueue(new Callback<HomePickDropResponseModel>() {
            @Override
            public void onResponse(Call<HomePickDropResponseModel> call, Response<HomePickDropResponseModel> response) {

                if (response.body() != null) {
                    if(response.body().getStatus().equals("success")) {

                        loadingScreen.cancelLoadingImediate();

                        homePickDropUserModelList = response.body().getData();


                        homePickAdapter = new HomePickAdapter(homePickDropUserModelList, context);
                        RecyclerView.LayoutManager recylerViewLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
                        recyclerView.setLayoutManager(recylerViewLayoutManager);
                        recyclerView.setAdapter(homePickAdapter);
                    }else if(response.body().getStatus().equals("failed")){

                        loadingScreen.cancelLoadingImediate();

                        recyclerView.setVisibility(View.GONE);
                        no_data_text.setVisibility(View.VISIBLE);


//

                    }


                } else {

                }
            }
            // }

            @Override
            public void onFailure(Call<HomePickDropResponseModel> call, Throwable t) {

            }
        });


    }






}
