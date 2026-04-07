package com.vehiclest.grse.adp;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.vehiclest.grse.AppConstants;
import com.vehiclest.grse.MainActivity;
import com.vehiclest.grse.R;
import com.vehiclest.grse.TrackDriverActivity;
import com.vehiclest.grse.beans.models.BookdataVendorModel;
import com.vehiclest.grse.beans.models.BookingModel;
import com.vehiclest.grse.beans.models.CabBookModel;
import com.vehiclest.grse.beans.models.TrackFromModel;
import com.vehiclest.grse.beans.models.TrackToModel;
import com.vehiclest.grse.beans.models.VendorModel;
import com.vehiclest.grse.beans.models.location;
import com.vehiclest.grse.beans.responsemodel.CabBookResponseModel;
import com.vehiclest.grse.database.TinyDB;
import com.vehiclest.grse.dsgn.CircleImageView;
import com.vehiclest.grse.dsgn.CustomButton;
import com.vehiclest.grse.network.ApiClient;
import com.vehiclest.grse.network.ApiInterface;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.content.Context.MODE_PRIVATE;

/**
 * Created by user1 on 21-05-2018.
 */

public class VenderListAdapter extends RecyclerView.Adapter<VenderListAdapter.MyViewHolder> {

    List<VendorModel> vendorModels;
    private String vendorid, name, cabno, rating, distance, total,mobileNo;
    private String trackID, availableSeat, seat, selectedRadioButtonText;
    private String placeName_to, latitude_to, longitude_to;
    private String placeName_from, latitude_from, longitude_from;
    String latitude, longitude;
    TextView sh_source,sh_dest,sh_date,sh_time,sh_success,sh_cancel;
    // List<TrackDataModel>trackDataModels;
    Context context;
    TinyDB tinyDB;
    String ID, TOKEN;
    ApiInterface apiInterface;
    String a, b, dest_name, origin_name,m_lat,m_lng;
    String grse_lat, grse_lng;
    int result;
    View view;
    String way;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    Gson gson;
    String homepick;
    int km = 1000;
    double dis;
    AlertDialog.Builder alertDialog;

    public VenderListAdapter(Context applicationContext, List<VendorModel> vendorModel, String a, String b, String dest_name, String origin_name, String seat, String selectedRadioButtonText,String m_lat,String m_lng) {
        this.context = applicationContext;
        this.vendorModels = vendorModel;
        this.a = a;
        this.b = b;
        this.dest_name = dest_name;
        this.origin_name = origin_name;
        this.seat = seat;
        this.selectedRadioButtonText = selectedRadioButtonText;
        this.m_lat = m_lat;
        this.m_lng = m_lng;


    }


    @Override
    public VenderListAdapter.MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.layout_venderlist, parent, false);

        VenderListAdapter.MyViewHolder myViewHolder = new VenderListAdapter.MyViewHolder(view);
        pref = context.getSharedPreferences("Grse", MODE_PRIVATE);

        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(VenderListAdapter.MyViewHolder holder, int position) {


        try {







            vendorid = vendorModels.get(position).getVendorid();
            name = vendorModels.get(position).getName();
            cabno = vendorModels.get(position).getCabno();
            mobileNo = vendorModels.get(position).getMobileNo();
            rating = vendorModels.get(position).getRating();
            total = vendorModels.get(position).getTotalSeat();
            distance = vendorModels.get(position).getDistance();


            trackID = vendorModels.get(position).getTrackData().getTrackID();
            System.out.println("999999999999 "+mobileNo);




            if (vendorModels.get(position).getTrackData().getAvailableSeat().equals("")) {
                availableSeat = vendorModels.get(position).getTotalSeat();
            } else {
                availableSeat = vendorModels.get(position).getTrackData().getAvailableSeat();
            }


            placeName_from = vendorModels.get(position).getTrackData().getTrackFrom().getPlaceName();
            latitude_from = vendorModels.get(position).getTrackData().getTrackFrom().getLatitude();
            longitude_from = vendorModels.get(position).getTrackData().getTrackFrom().getLongitude();


            latitude = vendorModels.get(position).getLocation().getLatitude();
            longitude = vendorModels.get(position).getLocation().getLongitude();
            holder.distance.setText(vendorModels.get(position).getDistance() + " km away");
            holder.vehicleNumber.setText(vendorModels.get(position).getCabno());
            holder.driverName.setText(vendorModels.get(position).getName());
            holder.progressText.setText(vendorModels.get(position).getRating());
            holder.seats.setText("SEATS " + availableSeat + "/" + total);
        } catch (Exception e) {

        }


    }

    @Override
    public int getItemCount() {
        return vendorModels.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        CircleImageView photo;
        Button selectVehicle;
        ProgressBar ratingBar;
        TextView progressText, distance, seats, vehicleName, driverName, vehicleNumber, vehicleSpec;

        CardView mAddReview, mCallDriver;
        CardView mShareTrip, mTrackDriver;
        LinearLayout subOptionContainer;
        LinearLayout subListOptionContainer;
        LinearLayout subBookCancelContainer;
        LinearLayout otpMsgContainer;
        TextView otpMsgText;

        CustomButton bidBook;
        Button bidCancel;
        ImageView imageRatingStarBg;
        TextView bidAdditionalchrgMsg;
        TextView bookTotalDistance;


        public MyViewHolder(View itemView) {
            super(itemView);
            this.photo = (CircleImageView) itemView.findViewById(R.id.ID_BidList_Photo);
            this.ratingBar = (ProgressBar) itemView.findViewById(R.id.ID_BidList_ProgressBar);
            this.progressText = (TextView) itemView.findViewById(R.id.ID_BidList_ProgressText);
            this.distance = (TextView) itemView.findViewById(R.id.ID_BidList_DistanceText);
            this.seats = (TextView) itemView.findViewById(R.id.ID_BidList_seats);
            this.vehicleName = (TextView) itemView.findViewById(R.id.ID_BidList_VehicleName);
            this.driverName = (TextView) itemView.findViewById(R.id.ID_BidList_DriverName);
            this.vehicleNumber = (TextView) itemView.findViewById(R.id.ID_BidList_VehicleNumber);
            this.vehicleSpec = (TextView) itemView.findViewById(R.id.ID_BidList_VehicleSpec);

            this.subListOptionContainer = (LinearLayout) itemView.findViewById(R.id.ID_Addition_List_Option);
            this.subOptionContainer = (LinearLayout) itemView.findViewById(R.id.ID_History_Sub_Option);
            this.subBookCancelContainer = (LinearLayout) itemView.findViewById(R.id.ID_History_Sub_book_Container);
            this.otpMsgContainer = (LinearLayout) itemView.findViewById(R.id.ID_OTP_Msg_Container);
            this.otpMsgText = (TextView) itemView.findViewById(R.id.ID_OTP_Msg_Text);

            this.mShareTrip = (CardView) itemView.findViewById(R.id.ID_BidList_Share);
            this.mAddReview = (CardView) itemView.findViewById(R.id.ID_BidList_Review);
            this.mCallDriver = (CardView) itemView.findViewById(R.id.ID_BidList_Call);
            this.mTrackDriver = (CardView) itemView.findViewById(R.id.ID_BidList_Track);
            this.selectVehicle = (Button) itemView.findViewById(R.id.ID_Bid_Select_Vehicle);
            this.bidBook = (CustomButton) itemView.findViewById(R.id.ID_Bid_Book);
            this.bidCancel = (Button) itemView.findViewById(R.id.ID_Bid_Cancel);

            this.imageRatingStarBg = (ImageView) itemView.findViewById(R.id.ID_rating_star_bg);
            this.bidAdditionalchrgMsg = (TextView) itemView.findViewById(R.id.ID_Bid_Additional_charge_msg);

            this.bookTotalDistance = (TextView) itemView.findViewById(R.id.ID_BidList_TotalDistance);

            tinyDB = new TinyDB(context);
            apiInterface = ApiClient.getClient().create(ApiInterface.class);
            ID = tinyDB.getString("id");
            TOKEN = tinyDB.getString("token");




            selectVehicle.setOnClickListener(this);

            bidBook.setOnClickListener(this);


        }

        @Override
        public void onClick(View view) {

            switch (view.getId()) {

                case R.id.ID_Bid_Book:


                    book();
                    break;
                case R.id.ID_Bid_Select_Vehicle:
                    callTonumber(vendorModels.get(getAdapterPosition()).getMobileNo());
                    break;




            }
        }


        private void book(){

            result = seat.compareTo(availableSeat);
            System.out.println("SEATTTTT = " + seat);
            System.out.println("AVAILABLE = " + availableSeat);


            if (result == 0) {
                alertDialog = new AlertDialog.Builder(view.getRootView().getContext());

                alertDialog.setCancelable(false);

                // Setting Dialog Title
                alertDialog.setTitle("Confirm Trip...");

                // Setting Dialog Message
                alertDialog.setMessage("Are you sure you want book this trip?");

                // Setting Icon to Dialog
                alertDialog.setIcon(R.drawable.confirm_icon);

                // Setting Positive "Yes" Button
                alertDialog.setPositiveButton("YES", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {

                        getCab(getAdapterPosition());


                        // Write your code here to invoke YES event
                        // Toast.makeText(getApplicationContext(), "You clicked on YES", Toast.LENGTH_SHORT).show();
                    }
                });

                // Setting Negative "NO" Button
                alertDialog.setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        // Write your code here to invoke NO event
                        //  Toast.makeText(getApplicationContext(), "You clicked on NO", Toast.LENGTH_SHORT).show();
                        dialog.cancel();
                    }
                });

                // Showing Alert Message
                alertDialog.show();


            }else if (result < 0) {
                alertDialog = new AlertDialog.Builder(view.getRootView().getContext());

                alertDialog.setCancelable(false);
                // Setting Dialog Title
                alertDialog.setTitle("Confirm Trip...");

                // Setting Dialog Message
                alertDialog.setMessage("Are you sure you want book this trip?");

                // Setting Icon to Dialog
                alertDialog.setIcon(R.drawable.confirm_icon);

                // Setting Positive "Yes" Button
                alertDialog.setPositiveButton("YES", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {

                        getCab(getAdapterPosition());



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
            }else{
                AlertDialog.Builder alert = new AlertDialog.Builder(view.getRootView().getContext());
                alert.setTitle("Message");
                alert.setMessage("Selected seat is greater than available seats.Please try again!")
                        .setCancelable(false)
                        .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                Intent i = new Intent(context, MainActivity.class);
                                context.startActivity(i);
                            }
                        });
                AlertDialog alertDialog = alert.create();
                alert.show();

            }

        }

        private void callTonumber(String number) {
            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.fromParts("tel", number, null));
            context.startActivity(intent);
        }
    }


    private void getCab(final int i) {


        // DecimalFormat df2 = new DecimalFormat(".##");
        final Calendar c = Calendar.getInstance();

        Date d = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
        final String currentDateTimeString = sdf.format(d);
        System.out.println("Current time =&gt; " + currentDateTimeString);
        SimpleDateFormat df = new SimpleDateFormat("dd-MM-yyyy");
        final String formattedDate = df.format(c.getTime());
        System.out.println("Current date =&gt; " + formattedDate);

// Now formattedDate have current date/time





        if(selectedRadioButtonText.equals("One Way")){
             way="one_way";
        }else
        {
            way="two_way";
        }

        editor = pref.edit();
        gson = new Gson();
      //  String typeName = gson.toJson(way);
        editor.putString(AppConstants.TRIPTYPE, way);
        editor.commit();



        BookingModel bookingModel = new BookingModel();
        bookingModel.setDate(formattedDate);
        bookingModel.setTime(currentDateTimeString);
        bookingModel.setTrackID(vendorModels.get(i).getTrackData().getTrackID());
        String f=vendorModels.get(i).getTrackData().getTrackID();
        bookingModel.setSeat(seat);
        bookingModel.setType(way);


        TrackFromModel trackFromModel = new TrackFromModel();
        trackFromModel.setLatitude(m_lat);
        trackFromModel.setLongitude(m_lng);
        trackFromModel.setPlaceName(origin_name);
        bookingModel.setLocationFrom(trackFromModel);




        TrackToModel trackToModel = new TrackToModel();
        trackToModel.setLatitude(a);
        trackToModel.setLongitude(b);
        trackToModel.setPlaceName(dest_name);
        bookingModel.setLocationTo(trackToModel);

        BookdataVendorModel bookdataVendorModel = new BookdataVendorModel();
        bookdataVendorModel.setVendorid(vendorModels.get(i).getVendorid());
        final String v_id =vendorModels.get(i).getVendorid();
        bookdataVendorModel.setName(vendorModels.get(i).getName());
        final String v_name =vendorModels.get(i).getName();
        bookdataVendorModel.setCabno(vendorModels.get(i).getCabno());
        final String e =vendorModels.get(i).getCabno();
        bookdataVendorModel.setMobileNo(vendorModels.get(i).getMobileNo());
        final String g =vendorModels.get(i).getMobileNo();
        bookdataVendorModel.setRating(vendorModels.get(i).getRating());
        final String h =vendorModels.get(i).getRating();
        bookdataVendorModel.setDistance(vendorModels.get(i).getDistance());
        final String j =vendorModels.get(i).getDistance();


        bookdataVendorModel.setAvailableseats(availableSeat);

        location location = new location();


        location.setLongitude(longitude);
        location.setLatitude(latitude);
        bookdataVendorModel.setLocation(location);


        CabBookModel cabBookModel = new CabBookModel();
        cabBookModel.setUserid(ID);
        cabBookModel.setBookingModel(bookingModel);
        cabBookModel.setVendorModel(bookdataVendorModel);

        tinyDB.putString("rating",h);
        tinyDB.putString("cabno",e);
        tinyDB.putString("mobileNo",g);
        tinyDB.putString("latitude",latitude);
        tinyDB.putString("longitude",longitude);


        Log.v("CABBOOK",new Gson().toJson(cabBookModel));

        Call<CabBookResponseModel> call = apiInterface.getCab(cabBookModel);
        call.enqueue(new Callback<CabBookResponseModel>() {
            @Override
            public void onResponse(Call<CabBookResponseModel> call, Response<CabBookResponseModel> response) {

                if (response.body() != null) {

                    if (response.body().getMessage().equals("Success")) {



                                Intent intent = new Intent(context, TrackDriverActivity.class);
                                intent.putExtra("vendorid", v_id);
                                intent.putExtra("name", v_name);
                                intent.putExtra("cabno", e);
                                intent.putExtra("rating", h);
                                intent.putExtra("distance", j);
                                intent.putExtra("latitude", latitude);
                                intent.putExtra("longitude", longitude);
                                intent.putExtra("mobileNo", mobileNo);
                                intent.putExtra("tolat", a);
                                intent.putExtra("tolng", b);
                                intent.putExtra("fromlat", m_lat);
                                intent.putExtra("fromlng", m_lng);

                        context.startActivity(intent);

                        ((Activity)context).finish();




                    }


                    else {

                        AlertDialog.Builder alert = new AlertDialog.Builder(view.getRootView().getContext());
                        alert.setTitle("Alert");
                        alert.setMessage(response.body().getMessage())
                                .setCancelable(false)
                                .setIcon(R.drawable.alert)
                                .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                    Intent i = new Intent(context, MainActivity.class);
                                    context.startActivity(i);

                                    }
                                });
                        AlertDialog alertDialog = alert.create();
                        alert.show();


                    }
                }
            }
            // }

            @Override
            public void onFailure(Call<CabBookResponseModel> call, Throwable t) {

            }
        });


    }

    private void alert(View view) {
        AlertDialog alertDialog = new AlertDialog.Builder(
                view.getRootView().getContext()).create();
        alertDialog.setCanceledOnTouchOutside(false);
        alertDialog.setCancelable(false);
        // Setting Dialog Title
        alertDialog.setTitle("Alert Dialog");

        // Setting Dialog Message
        alertDialog.setMessage("Welcome to AndroidHive.info");

        // Setting Icon to Dialog
        alertDialog.setIcon(R.drawable.ic_emg_drop_icon);

        // Setting OK Button
        alertDialog.setButton("OK", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {

            }
        });

        // Showing Alert Message
        alertDialog.show();
    }

}
