package com.vehiclest.grse.adp;

/**
 * Created by user1 on 25-07-2018.
 */

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.vehiclest.grse.R;
import com.vehiclest.grse.beans.models.HomePickExceptionModel;
import com.vehiclest.grse.network.ApiInterface;

import java.util.List;

public class HomePickExceptionAdapter extends RecyclerView.Adapter<HomePickExceptionAdapter.MyViewHolder> {

    private List<HomePickExceptionModel> homePickExceptionModelList;
    private Context mContext;
    ApiInterface apiInterface;




    public class MyViewHolder extends RecyclerView.ViewHolder {
        public TextView exception_date, exception_picktime, exception_source,exception_dest,exception_droptime,type,Cancel_Status;


        public MyViewHolder(View view) {
            super(view);
            exception_date = (TextView) view.findViewById(R.id.exception_date);
            exception_picktime = (TextView) view.findViewById(R.id.exception_picktime);
            exception_source = (TextView) view.findViewById(R.id.exception_source);
            exception_dest = (TextView) view.findViewById(R.id.exception_dest);
            exception_droptime = (TextView) view.findViewById(R.id.exception_droptime);
            type = (TextView) view.findViewById(R.id.type);
            Cancel_Status = (TextView) view.findViewById(R.id.Cancel_Status);

        }
    }


    public HomePickExceptionAdapter(List<HomePickExceptionModel> homePickExceptionModelList,Context mContext) {
        this.homePickExceptionModelList = homePickExceptionModelList;
        this.mContext = mContext;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.homepickexception_layout, parent, false);

        return new MyViewHolder(itemView);
    }



    @Override
    public void onBindViewHolder(MyViewHolder holder, final int position) {
        HomePickExceptionModel homePickExceptionModel = homePickExceptionModelList.get(position);
        holder.exception_date.setText(homePickExceptionModel.getDate());
        holder.exception_picktime.setText(homePickExceptionModel.getPickupTime());
        holder.exception_source.setText(homePickExceptionModel.getFromLocation());
        holder.exception_dest.setText(homePickExceptionModel.getToLocation());
        holder.exception_droptime.setText(homePickExceptionModel.getDropTime());
        holder.type.setText(homePickExceptionModel.getType());
        if(homePickExceptionModel.getCancel_Status().equals("1")){
            holder.Cancel_Status.setText("Cancelled");
        }else{
            holder.Cancel_Status.setText("Not Cancelled");
        }





;





    }

    @Override
    public int getItemCount() {
        return homePickExceptionModelList.size();
    }
}