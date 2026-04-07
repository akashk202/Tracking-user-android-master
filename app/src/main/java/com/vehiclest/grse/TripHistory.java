package com.vehiclest.grse;

import android.app.DatePickerDialog;
import android.app.Fragment;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;
import com.vehiclest.grse.adp.TripHistoryAdapter;
import com.vehiclest.grse.beans.models.TripHistoryModel;
import com.vehiclest.grse.beans.models.UserModel;
import com.vehiclest.grse.beans.requestmodel.TripHistoryRequestModel;
import com.vehiclest.grse.beans.responsemodel.TripHistoryResponseModel;
import com.vehiclest.grse.database.TinyDB;
import com.vehiclest.grse.network.ApiClient;
import com.vehiclest.grse.network.ApiInterface;
import com.vehiclest.grse.utils.LoadingScreen;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.content.Context.MODE_PRIVATE;

/**
 * Created by user1 on 29-06-2018.
 */

public class TripHistory extends Fragment {

    private View view;
    private RecyclerView recyclerView;
    SharedPreferences pref;
    Gson gson;
    private Context context;
    private LoadingScreen loadingScreen;
    ApiInterface apiInterface;
    TextView no_data_text;
    List<TripHistoryModel> tripHistoryModels;
    TinyDB tinyDB;
    private String vendor_id;
    TripHistoryAdapter tripHistoryAdapter;
    TextView btnDatePicker1,btnDatePicker2;
    TextView txtDate1,txtDate2;
    String modify_date,modify_date1;
    FloatingActionButton searchtrip;
    private int mYear, mMonth, mDay, mHour, mMinute;
    LinearLayout ID_search;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.trip_list, container, false);

        pref = getActivity().getSharedPreferences("Grse", MODE_PRIVATE);
        gson = new Gson();
        loadingScreen = new LoadingScreen(getActivity(), (ViewGroup) getActivity().getWindow().getDecorView().getRootView());
        context = getActivity();
        recyclerView = (RecyclerView) view.findViewById(R.id.RecyclerView);
        searchtrip = (FloatingActionButton) view.findViewById(R.id.searchtrip);
        tripHistoryModels = new ArrayList<>();
        apiInterface = ApiClient.getClient().create(ApiInterface.class);
        tinyDB = new TinyDB(getActivity());
        vendor_id = tinyDB.getString("vid");
        btnDatePicker1 = (TextView) view.findViewById(R.id.btn_date1);
        btnDatePicker2 = (TextView) view.findViewById(R.id.btn_date2);
        no_data_text = (TextView) view.findViewById(R.id.no_data_text);
        ID_search = (LinearLayout) view.findViewById(R.id.ID_search);
        //txtDate1 = (TextView) view.findViewById(R.id.in_date1);
        //txtDate2 = (TextView) view.findViewById(R.id.in_date2);
        btnDatePicker1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                final Calendar c = Calendar.getInstance();
                mYear = c.get(Calendar.YEAR);
                mMonth = c.get(Calendar.MONTH);
                mDay = c.get(Calendar.DAY_OF_MONTH);


                DatePickerDialog datePickerDialog = new DatePickerDialog(getActivity(),
                        new DatePickerDialog.OnDateSetListener() {

                            @Override
                            public void onDateSet(DatePicker view, int year,
                                                  int monthOfYear, int dayOfMonth) {

                                modify_date = dayOfMonth + "-" + (monthOfYear + 1) + "-" + year;

                                btnDatePicker1.setText(modify_date);
                                System.out.println("yyyyy " + modify_date);
                            }
                        }, mYear, mMonth, mDay);
                //datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
                datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
                datePickerDialog.show();

            }
        });

        btnDatePicker2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                final Calendar c = Calendar.getInstance();
                mYear = c.get(Calendar.YEAR);
                mMonth = c.get(Calendar.MONTH);
                mDay = c.get(Calendar.DAY_OF_MONTH);


                DatePickerDialog datePickerDialog = new DatePickerDialog(getActivity(),
                        new DatePickerDialog.OnDateSetListener() {

                            @Override
                            public void onDateSet(DatePicker view, int year,
                                                  int monthOfYear, int dayOfMonth) {

                                modify_date1 = dayOfMonth + "-" + (monthOfYear + 1) + "-" + year;

                                btnDatePicker2.setText(modify_date1);
                                System.out.println("yyyyy " + modify_date1);
                            }
                        }, mYear, mMonth, mDay);
                //datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
                datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
                datePickerDialog.show();

            }
        });
        searchtrip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(btnDatePicker1.getText().equals("")){
                    Toast.makeText(getActivity(), "Please enter Start Date", Toast.LENGTH_SHORT).show();
                }else if(btnDatePicker2.getText().equals("")){
                    Toast.makeText(getActivity(), "Please enter End Date", Toast.LENGTH_SHORT).show();
                }else{
                    recyclerView.setVisibility(View.VISIBLE);
                    ID_search.setVisibility(View.GONE);
                    getTripList();
                }


            }
        });
        // loadingScreen = new LoadingScreen(getActivity(), (ViewGroup) getActivity().getWindow().getDecorView().getRootView());

        return view;
    }
    private void getTripList() {

        pref = getActivity().getSharedPreferences("Grse", MODE_PRIVATE);

        String user = pref.getString(AppConstants.USERF, "");
        UserModel userModel = gson.fromJson(user, UserModel.class);


//        String user = pref.getString(AppConstants.USERF, "");
//        UserModel userModel = gson.fromJson(user, UserModel.class);

        TripHistoryRequestModel tripHistoryRequestModel = new TripHistoryRequestModel();
        tripHistoryRequestModel.setUserid(userModel.getId());
        tripHistoryRequestModel.setDateFrom(modify_date);
        tripHistoryRequestModel.setDateTo(modify_date1);


        // loadingScreen.showLoading();
        loadingScreen.showLoading();


        Call<TripHistoryResponseModel> call = apiInterface.getTripHistory(tripHistoryRequestModel);
        call.enqueue(new Callback<TripHistoryResponseModel>() {
            @Override
            public void onResponse(Call<TripHistoryResponseModel> call, Response<TripHistoryResponseModel> response) {

                if (response.body() != null) {
                    if(response.body().getStatus().equals("success")) {
                        loadingScreen.cancelLoadingImediate();
                        no_data_text.setVisibility(View.GONE);

                        //  loadingScreen.cancelLoadingImediate();
//                    if(vendorModels.size() !=0) {
                        tripHistoryModels = response.body().getTrip_history();


                        // recyclerView.setAdapter(new VenderListAdapter( getApplicationContext(),vendorModels));
                        tripHistoryAdapter = new TripHistoryAdapter(tripHistoryModels, context);
                        RecyclerView.LayoutManager recylerViewLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
                        recyclerView.setLayoutManager(recylerViewLayoutManager);
                        recyclerView.setAdapter(tripHistoryAdapter);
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
            public void onFailure(Call<TripHistoryResponseModel> call, Throwable t) {
                // Log error here since request failed
                // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
//                Log.e(TAG, t.toString());
            }
        });


    }
}
