package com.vehiclest.grse.adp;

/**
 * Created by user1 on 14-06-2018.
 */

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.vehiclest.grse.R;
import com.vehiclest.grse.ScheduleTrackDriverActivity;
import com.vehiclest.grse.ViewClickListner;
import com.vehiclest.grse.beans.models.UpcomingModel;
import com.vehiclest.grse.beans.requestmodel.ScheduleCancelRequestModel;
import com.vehiclest.grse.beans.responsemodel.ScheduleCancelResponseModel;
import com.vehiclest.grse.network.ApiClient;
import com.vehiclest.grse.network.ApiInterface;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.TimeZone;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UpcomingListAdapter extends RecyclerView.Adapter<UpcomingListAdapter.MyViewHolder> {

    private List<UpcomingModel> upcomingModelList;
    private Context mContext;
    ApiInterface apiInterface;
    Button OK_DONE;
    private String pickLocation,DropLocation,vendorid,upcomingTime;
    private int start_staus;
    String from_lat,from_lng,to_lat,to_lng;

    public ViewClickListner clickListener;


    public class MyViewHolder extends RecyclerView.ViewHolder {
        public TextView up_date, up_time, up_source,up_dest,driver_name,driver_mobile,book_type,book_code;
        public Button cancelScheduled,trackScheduled;
     //   public FloatingActionButton fab;

        public MyViewHolder(View view) {
            super(view);
            up_date = (TextView) view.findViewById(R.id.up_date);
            book_code = (TextView) view.findViewById(R.id.book_code);
            up_time = (TextView) view.findViewById(R.id.up_time);
            up_source = (TextView) view.findViewById(R.id.up_source);
            up_dest = (TextView) view.findViewById(R.id.up_dest);
            driver_name = (TextView) view.findViewById(R.id.driver_name);
            driver_mobile = (TextView) view.findViewById(R.id.driver_mobile);
            book_type = (TextView) view.findViewById(R.id.book_type);
            cancelScheduled = (Button) view.findViewById(R.id.cancelScheduled);
            trackScheduled = (Button) view.findViewById(R.id.trackScheduled);
            apiInterface= ApiClient.getClient().create(ApiInterface.class);

            trackScheduled.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    clickListener.onItemClicked(view, getAdapterPosition());
                }
            });
        }
    }


    public UpcomingListAdapter(List<UpcomingModel> upcomingModelList, Context mContext,ViewClickListner listner) {
        this.upcomingModelList = upcomingModelList;
        this.mContext = mContext;
        clickListener = listner;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.upcoming_layout, parent, false);

        return new MyViewHolder(itemView);
    }



    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int position) {
        final UpcomingModel upcomingModel = upcomingModelList.get(position);
        holder.up_date.setText("Date : "+upcomingModel.getDate());
        if(upcomingModel.getBook_code().equals("")){
            holder.book_code.setText("Vehicle not assigned");
        }else{
            holder.book_code.setText(upcomingModel.getBook_code());
        }

        holder.up_time.setText("Time : "+upcomingModel.getTime());
        holder.up_source.setText(upcomingModel.getFromLocation());
        holder.up_dest.setText(upcomingModel.getToLocation());
        holder.driver_name.setText(upcomingModel.getDriver());
        holder.driver_mobile.setText(upcomingModel.getMobile());
        holder.book_type.setText(upcomingModel.getType());


        pickLocation=upcomingModel.getFromLocation();
        DropLocation=upcomingModel.getToLocation();
        vendorid=upcomingModel.getVendorid();
        upcomingTime=upcomingModel.getTime();
        start_staus=upcomingModel.getStart_staus();

        System.out.println("SCHEDULEDDDD"+start_staus);
        if(start_staus == 1){
            holder.cancelScheduled.setVisibility(View.GONE);
        }else{
            holder.cancelScheduled.setVisibility(View.VISIBLE);
        }



        SimpleDateFormat format = new SimpleDateFormat("HH:mm");
        try {
            Calendar now = Calendar.getInstance();
            String a=now.get(Calendar.HOUR_OF_DAY) + ":"
                    + now.get(Calendar.MINUTE);
            System.out.println("Current time : " + a);

            // Get calendar set to current date and time with Singapore time zone
            Calendar calendar = new GregorianCalendar(TimeZone.getDefault());
            calendar.setTime(format.parse(upcomingTime));

            //Set calendar before 10 minutes
            calendar.add(Calendar.MINUTE, -10);

            String b=calendar.get(Calendar.HOUR_OF_DAY)
                    + ":"
                    + calendar.get(Calendar.MINUTE);
            System.out.println("Time before 10 minutes : "  + b);



            if (a.compareTo(b)>=0){

                holder.trackScheduled.setVisibility(View.VISIBLE);

            }else {
                holder.trackScheduled.setVisibility(View.GONE);
            }




        } catch (ParseException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        holder.cancelScheduled.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(view.getRootView().getContext());


                alertDialog.setCancelable(false);

                // Setting Dialog Title
                alertDialog.setTitle("Confirm Cancel");

                // Setting Dialog Message
                alertDialog.setMessage("Are you sure you want cancel this trip?");

                // Setting Icon to Dialog
                alertDialog.setIcon(R.drawable.delete);

                // Setting Positive "Yes" Button
                alertDialog.setPositiveButton("YES", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,int which) {


                        getScheduleCancel(upcomingModelList.get(position).getScheduledID(),position);



                    }
                });

                // Setting Negative "NO" Button
                alertDialog.setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {

                        dialog.cancel();
                    }
                });

                // Showing Alert Message
                alertDialog.show();
                ////////////
               // getScheduleCancel(upcomingModelList.get(position).getScheduledID(),position);



            }
        });








    }

    private void getTrack(String a) {

        getLocationFromAddress();
        getLocationToAddress();
       // getMapRoute();
        Intent intent=new Intent(mContext, ScheduleTrackDriverActivity.class);
        intent.putExtra("fromlat",from_lat);
        intent.putExtra("fromlng",from_lng);
        intent.putExtra("tolat",to_lat);
        intent.putExtra("tolng",to_lng);
        intent.putExtra("vendorid",vendorid);
        mContext.startActivity(intent);


    }

    public void getLocationFromAddress(){

        Geocoder coder = new Geocoder(mContext);
        try {
            ArrayList<Address> adresses = (ArrayList<Address>) coder.getFromLocationName(pickLocation, 50);
            for(Address add : adresses){
                double longitude = add.getLongitude();
                double latitude = add.getLatitude();
                from_lat=String.valueOf(latitude);
                from_lng=String.valueOf(longitude);
                System.out.println("FROMM"+latitude);
                System.out.println("FROMM"+longitude);

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void getLocationToAddress(){

        Geocoder coder = new Geocoder(mContext);
        try {
            ArrayList<Address> adresses = (ArrayList<Address>) coder.getFromLocationName(DropLocation, 50);
            for(Address add : adresses){
                double longitude = add.getLongitude();
                double latitude = add.getLatitude();
                to_lat=String.valueOf(latitude);
                to_lng=String.valueOf(longitude);
                System.out.println("FROMM11"+latitude);
                System.out.println("FROMM11"+longitude);

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void getScheduleCancel(String SCHEDULEID,final int position) {


        final ScheduleCancelRequestModel scheduleCancelRequestModel=new ScheduleCancelRequestModel();

        scheduleCancelRequestModel.setScheduledID(SCHEDULEID);




        Call<ScheduleCancelResponseModel> call = apiInterface.getScheduleTripCancel(scheduleCancelRequestModel);
        call.enqueue(new Callback<ScheduleCancelResponseModel>() {
            @Override
            public void onResponse(Call<ScheduleCancelResponseModel> call, Response<ScheduleCancelResponseModel> response) {

                if (response.body() != null) {

                  //  Toast.makeText(mContext,response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(mContext);
                    LayoutInflater mInflater = LayoutInflater.from(mContext);
                    View dialogView = mInflater.inflate(R.layout.list_cancel, null);
                    dialogBuilder.setView(dialogView);
                    OK_DONE = (Button) dialogView.findViewById(R.id.OK_DONE);

                    final AlertDialog alertDialog = dialogBuilder.create();
                    alertDialog.setCanceledOnTouchOutside(false);
                    alertDialog.setCancelable(false);
                    alertDialog.show();

                    OK_DONE.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            alertDialog.cancel();

                        }
                    });
//                    }

                    upcomingModelList.remove(position);
                    notifyDataSetChanged();

                } else {

                    //     showMessage(response.body().getMessage()+"");
                }
            }
            // }

            @Override
            public void onFailure(Call<ScheduleCancelResponseModel> call, Throwable t) {
                // Log error here since request failed
                // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
//                Log.e(TAG, t.toString());
            }
        });
    }

    @Override
    public int getItemCount() {
        return upcomingModelList.size();
    }


}