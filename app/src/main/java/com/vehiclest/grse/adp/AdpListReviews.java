package com.vehiclest.grse.adp;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.vehiclest.grse.R;
import com.vehiclest.grse.ReviewInfo;

import java.util.List;


public class AdpListReviews extends RecyclerView.Adapter<AdpListReviews.MyViewHolder> {

    private final Context mContext;
    private List<ReviewInfo> dataSet;

    public AdpListReviews(Context context, List<ReviewInfo> data) {
        mContext = context;
        this.dataSet = data;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.cus_review_item, parent, false);
        MyViewHolder myViewHolder = new MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int listPosition) {

        holder.Name.setText("" + dataSet.get(listPosition).Name);
        holder.Text.setText("" + dataSet.get(listPosition).Text);
        holder.Date.setText("" + dataSet.get(listPosition).Date);
        holder.Rating.setText("" + dataSet.get(listPosition).Rating);

    }

    @Override
    public int getItemCount() {
        return dataSet.size();
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        TextView Name, Text, Date;
        TextView Rating;

        public MyViewHolder(View itemView) {
            super(itemView);

            this.Name = (TextView) itemView.findViewById(R.id.ID_Reviews_Name);
            this.Text = (TextView) itemView.findViewById(R.id.ID_Reviews_Text);
            this.Date = (TextView) itemView.findViewById(R.id.ID_Reviews_Date);

            this.Rating = (TextView) itemView.findViewById(R.id.ID_Reviews_Rating_Text);

        }

    }
}