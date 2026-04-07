package com.vehiclest.grse.adp;

/**
 * Created by user1 on 29-06-2018.
 */

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.vehiclest.grse.R;
import com.vehiclest.grse.beans.models.TripHistoryModel;

import java.util.List;


public class TripHistoryAdapter extends RecyclerView.Adapter<TripHistoryAdapter.MyViewHolder> {

    private List<TripHistoryModel> tripHistoryModelList;
    private Context mContext;



    public class MyViewHolder extends RecyclerView.ViewHolder {
        public TextView trip_date,trip_start_time,trip_stop_time,trip_type,trip_km,trip_time,trip_source,trip_dest,driver_name,driver_mobile;
        //   public FloatingActionButton fab;

        public MyViewHolder(View view) {
            super(view);
            trip_date = (TextView) view.findViewById(R.id.trip_date);
            trip_start_time = (TextView) view.findViewById(R.id.trip_start_time);
            trip_stop_time = (TextView) view.findViewById(R.id.trip_stop_time);
            trip_type = (TextView) view.findViewById(R.id.trip_type);
            trip_km = (TextView) view.findViewById(R.id.trip_km);
            trip_time = (TextView) view.findViewById(R.id.trip_time);
            trip_source = (TextView) view.findViewById(R.id.trip_source);
            trip_dest = (TextView) view.findViewById(R.id.trip_dest);
            driver_name = (TextView) view.findViewById(R.id.driver_name);
            driver_mobile = (TextView) view.findViewById(R.id.driver_mobile);
            //  fab = (FloatingActionButton) view.findViewById(R.id.fab);
        }
    }


    public TripHistoryAdapter(List<TripHistoryModel> tripHistoryModelList,Context mContext) {
        this.tripHistoryModelList = tripHistoryModelList;
        this.mContext = mContext;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.trip_history_layout, parent, false);

        return new MyViewHolder(itemView);
    }



    @Override
    public void onBindViewHolder(MyViewHolder holder, final int position) {
        TripHistoryModel tripHistoryModel = tripHistoryModelList.get(position);
        holder.trip_date.setText(tripHistoryModel.getDate());
        holder.trip_start_time.setText(tripHistoryModel.getPickup_Time());
        holder.trip_stop_time.setText(tripHistoryModel.getDrop_Time());
        holder.trip_type.setText(tripHistoryModel.getTrip_Type());
        holder.trip_km.setText(tripHistoryModel.getTotalKM()+" km");
        holder.trip_time.setText(tripHistoryModel.getTotalTime()+" min");
        holder.trip_source.setText(tripHistoryModel.getFromLocation());
        holder.trip_dest.setText(tripHistoryModel.getToLocation());
        holder.driver_name.setText(tripHistoryModel.getDriver());
        holder.driver_mobile.setText(tripHistoryModel.getMobile());







    }

    @Override
    public int getItemCount() {
        return tripHistoryModelList.size();
    }
}