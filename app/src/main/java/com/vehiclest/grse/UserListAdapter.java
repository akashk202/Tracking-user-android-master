package com.vehiclest.grse;

/**
 * Created by user1 on 21-06-2018.
 */


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.vehiclest.grse.beans.models.UserListModel;

import java.util.List;


public class UserListAdapter extends RecyclerView.Adapter<UserListAdapter.MyViewHolder> {

    private List<UserListModel> userLists;

    public class MyViewHolder extends RecyclerView.ViewHolder {
        public TextView user_name, user_source, user_dest;
        public CustomButton user_start,user_stop;

        public MyViewHolder(View view) {
            super(view);
            user_name = (TextView) view.findViewById(R.id.user_name);
            user_source = (TextView) view.findViewById(R.id.user_source);
            user_dest = (TextView) view.findViewById(R.id.user_dest);
            user_start = (CustomButton) view.findViewById(R.id.user_start);
            user_stop = (CustomButton) view.findViewById(R.id.user_stop);
        }
    }


    public UserListAdapter(List<UserListModel> userLists) {
        this.userLists = userLists;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.user_item, parent, false);

        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        UserListModel userList = userLists.get(position);
        holder.user_name.setText(userList.getName());
        holder.user_source.setText(userList.getLocationFrom().getPlaceName());
        holder.user_dest.setText(userList.getLocationTo().getPlaceName());
    }

    @Override
    public int getItemCount() {
        return userLists.size();
    }
}
