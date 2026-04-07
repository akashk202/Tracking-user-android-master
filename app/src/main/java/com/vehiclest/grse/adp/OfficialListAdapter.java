package com.vehiclest.grse.adp;

/**
 * Created by user1 on 11-07-2018.
 */

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.vehiclest.grse.DirectionsJSONParser;
import com.vehiclest.grse.R;
import com.vehiclest.grse.TrackDriverActivity;
import com.vehiclest.grse.beans.models.OfficialModel;
import com.vehiclest.grse.beans.requestmodel.OfficialCancelRequestModel;
import com.vehiclest.grse.beans.responsemodel.OfficialCancelResponseModel;
import com.vehiclest.grse.database.TinyDB;
import com.vehiclest.grse.network.ApiClient;
import com.vehiclest.grse.network.ApiInterface;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class OfficialListAdapter extends RecyclerView.Adapter<OfficialListAdapter.MyViewHolder> {

    private List<OfficialModel> officialModelList;
    private Context mContext;
    String tripID,trackID,trckUserID,pickLocation,DropLocation;
      Button      OK_DONE;
    ApiInterface apiInterface;
    String from_lat,from_lng,to_lat,to_lng,drivername,tripStatus;
    private String vendor_id,ratingvendor,cabvendor,mobilevendor,vendor_lat,vendor_lng;
    TinyDB tinyDB;
    private GoogleMap mMap;



    public class MyViewHolder extends RecyclerView.ViewHolder {
        public TextView official_source, official_dest,driver_name,driver_mobile;
        public Button cancelOfficial,callOfficial;
        public Button getTrack;
        //   public FloatingActionButton fab;

        public MyViewHolder(View view) {
            super(view);
            official_source = (TextView) view.findViewById(R.id.official_source);
            official_dest = (TextView) view.findViewById(R.id.official_dest);
            driver_name = (TextView) view.findViewById(R.id.driver_name);
            driver_mobile = (TextView) view.findViewById(R.id.driver_mobile);
            cancelOfficial = (Button) view.findViewById(R.id.cancelOfficial);
            callOfficial = (Button) view.findViewById(R.id.callOfficial);
            getTrack = (Button) view.findViewById(R.id.getTrack);
            apiInterface= ApiClient.getClient().create(ApiInterface.class);
        }
    }


    public OfficialListAdapter(List<OfficialModel> officialModelList,Context mContext) {
        this.officialModelList = officialModelList;
        this.mContext = mContext;
        tinyDB = new TinyDB(mContext);
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.official_layout, parent, false);

        return new MyViewHolder(itemView);
    }



    @Override
    public void onBindViewHolder(MyViewHolder holder, final int position) {
        OfficialModel officialModel = officialModelList.get(position);
        holder.official_source.setText(officialModel.getPickupLocation());
        holder.official_dest.setText(officialModel.getDestination());
        holder.driver_name.setText(officialModel.getDriver());
        holder.driver_mobile.setText(officialModel.getDriverNumber());


        tripStatus=officialModel.getTripStatus();
        if(tripStatus.equals("1")){
            holder.cancelOfficial.setVisibility(View.VISIBLE);
        }else{
            holder.cancelOfficial.setVisibility(View.GONE);
        }



        drivername=officialModel.getDriver();
        pickLocation=officialModel.getPickupLocation();
        DropLocation=officialModel.getDestination();
         tripID=officialModel.getTripID();
         trackID=officialModel.getTrackID();
         trckUserID=officialModel.getTrckUserID();
         vendor_id = tinyDB.getString("vendorid");
        ratingvendor=tinyDB.getString("rating");
        cabvendor=tinyDB.getString("cabno");
        mobilevendor=tinyDB.getString("mobileNo");
        vendor_lat=tinyDB.getString("latitude");
        vendor_lng=tinyDB.getString("longitude");
//        from_lat=tinyDB.getString("latitude");
//        from_lng=tinyDB.getString("longitude");
        System.out.println("SSSSSSSSSSSSSSSSSSS11"+vendor_id);
        System.out.println("xxxFFFF"+from_lat);
        System.out.println("xxxFFFF"+from_lng);
        System.out.println("xxxVVV"+vendor_lat);
        System.out.println("xxxVVV"+vendor_lng);
        System.out.println("xxxTTTT"+to_lat);
        System.out.println("xxxTTTT"+to_lng);

         holder.getTrack.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View view) {
                 getLocationFromAddress();
                 getLocationToAddress();
                 getMapRoute();
                 Intent intent=new Intent(mContext, TrackDriverActivity.class);
                 intent.putExtra("latitude",vendor_lat);
                 intent.putExtra("longitude",vendor_lng);
                 intent.putExtra("fromlat",from_lat);
                 intent.putExtra("fromlng",from_lng);
                 intent.putExtra("tolat",to_lat);
                 intent.putExtra("tolng",to_lng);
                 intent.putExtra("vendorid",vendor_id);
                 intent.putExtra("name",drivername);
                 intent.putExtra("rating",ratingvendor);
                 intent.putExtra("cabno",cabvendor);
                 intent.putExtra("mobileNo",mobilevendor);
                 mContext.startActivity(intent);
                 ((Activity)mContext).finish();


             }
         });
         holder.cancelOfficial.setOnClickListener(new View.OnClickListener() {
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


                         getOfficialCancel(officialModelList.get(position).getTripID(),officialModelList.get(position).getTrackID(),officialModelList.get(position).getTrckUserID(), position);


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

                 //////////////////
                // getOfficialCancel(officialModelList.get(position).getTripID(),officialModelList.get(position).getTrackID(),officialModelList.get(position).getTrckUserID(), position);



             }
         });
         holder.callOfficial.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View view) {
                 getCall(officialModelList.get(position).getDriverNumber());
             }
         });






    }

    public void getMapRoute() {



        LatLng orgin = new LatLng(Double.valueOf(from_lat),Double.valueOf(from_lng));
        LatLng destination = new LatLng(Double.valueOf(to_lat),Double.valueOf(to_lng));



        System.out.println("POLYLINEEE"+orgin);
        System.out.println("POLYLINEEE"+destination);

        String url = getDirectionsUrl(orgin, destination);

        DownloadTask downloadTask = new DownloadTask();

        // Start downloading json data from Google Directions API
        downloadTask.execute(url);


    }


    private class DownloadTask extends AsyncTask<String, Void, String> {

        @Override
        protected String doInBackground(String... url) {

            String data = "";

            try {
                data = downloadUrl(url[0]);
            } catch (Exception e) {
                Log.d("Background Task", e.toString());
            }
            return data;
        }

        @Override
        protected void onPostExecute(String result) {
            super.onPostExecute(result);

            ParserTask parserTask = new ParserTask();


            parserTask.execute(result);

        }
    }


    /**
     * A class to parse the Google Places in JSON format
     */
    private class ParserTask extends AsyncTask<String, Integer, List<List<HashMap<String, String>>>> {

        // Parsing the data in non-ui thread
        @Override
        protected List<List<HashMap<String, String>>> doInBackground(String... jsonData) {

            JSONObject jObject;
            List<List<HashMap<String, String>>> routes = null;

            try {
                jObject = new JSONObject(jsonData[0]);
                DirectionsJSONParser parser = new DirectionsJSONParser();

                routes = parser.parse(jObject);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return routes;
        }

        @Override
        protected void onPostExecute(List<List<HashMap<String, String>>> result) {
            ArrayList points = null;
            PolylineOptions lineOptions = null;
            MarkerOptions markerOptions = new MarkerOptions();

            for (int i = 0; i < result.size(); i++) {
                points = new ArrayList();
                lineOptions = new PolylineOptions();

                List<HashMap<String, String>> path = result.get(i);

                for (int j = 0; j < path.size(); j++) {
                    HashMap<String, String> point = path.get(j);

                    double lat = Double.parseDouble(point.get("lat"));
                    double lng = Double.parseDouble(point.get("lng"));
                    LatLng position = new LatLng(lat, lng);

                    points.add(position);
                }

                lineOptions.addAll(points);
                lineOptions.width(12);
                lineOptions.color(Color.BLACK);
                lineOptions.geodesic(true);

            }

// Drawing polyline in the Google Map for the i-th route
            try {
                mMap.addPolyline(lineOptions);
            } catch (Exception e) {

            }

        }
    }

    private String getDirectionsUrl(LatLng origin, LatLng dest) {

        // Origin of route
        String str_origin = "origin=" + origin.latitude + "," + origin.longitude;

        // Destination of route
        String str_dest = "destination=" + dest.latitude + "," + dest.longitude;

        // Sensor enabled
        String sensor = "sensor=false";
        String mode = "mode=driving";
        // Building the parameters to the web service
        String parameters = str_origin + "&" + str_dest + "&" + sensor + "&" + mode;

        // Output format
        String output = "json";

        // Building the url to the web service
        String url = "https://maps.googleapis.com/maps/api/directions/" + output + "?" + parameters+"&key=AIzaSyB0NZG-1R-Pi1T_A2KNsheXK6PwILYMhsY";


        return url;
    }

    /**
     * A method to download json data from url
     */
    private String downloadUrl(String strUrl) throws IOException {
        String data = "";
        InputStream iStream = null;
        HttpURLConnection urlConnection = null;
        try {
            URL url = new URL(strUrl);

            urlConnection = (HttpURLConnection) url.openConnection();

            urlConnection.connect();

            iStream = urlConnection.getInputStream();

            BufferedReader br = new BufferedReader(new InputStreamReader(iStream));

            StringBuffer sb = new StringBuffer();

            String line = "";
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }

            data = sb.toString();

            br.close();

        } catch (Exception e) {
            Log.d("Exception", e.toString());
        } finally {
            iStream.close();
            urlConnection.disconnect();
        }
        return data;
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
                System.out.println("SSSSSSSSSSSSSSSSSSS"+from_lat);
                System.out.println("SSSSSSSSSSSSSSSSSSS"+from_lng);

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
                System.out.println("SSSSSSSSSSSSSSSSSSS11"+to_lat);
                System.out.println("SSSSSSSSSSSSSSSSSSS11"+to_lng);

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void getCall(String driverNumber) {
        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.fromParts("tel", driverNumber, null));
        mContext.startActivity(intent);
    }


    private void getOfficialCancel(String TRIPID,String TRACKID,String TRACKUSERID,final int position) {


        final OfficialCancelRequestModel officialCancelRequestModel=new OfficialCancelRequestModel();

        officialCancelRequestModel.setTrackID(TRACKID);
        officialCancelRequestModel.setTrckUserID(TRACKUSERID);
        officialCancelRequestModel.setTripID(TRIPID);



        Call<OfficialCancelResponseModel> call = apiInterface.getOfficialTripCancel(officialCancelRequestModel);
        call.enqueue(new Callback<OfficialCancelResponseModel>() {
            @Override
            public void onResponse(Call<OfficialCancelResponseModel> call, Response<OfficialCancelResponseModel> response) {

                if (response.body() != null) {

                     //Toast.makeText(mContext,response.body().getMessage(), Toast.LENGTH_SHORT).show();
//                    }


                    AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(mContext);
                    LayoutInflater mInflater = LayoutInflater.from(mContext);
                    View dialogView = mInflater.inflate(R.layout.list_cancel, null);
                    dialogBuilder.setView(dialogView);
                    OK_DONE = (Button) dialogView.findViewById(R.id.OK_DONE);

                    final AlertDialog alertDialog = dialogBuilder.create();
                    alertDialog.setCancelable(false);
                    alertDialog.show();

                    OK_DONE.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            alertDialog.cancel();

                        }
                    });

                    officialModelList.remove(position);
                    notifyDataSetChanged();

                } else {

                    //     showMessage(response.body().getMessage()+"");
                }
            }
            // }

            @Override
            public void onFailure(Call<OfficialCancelResponseModel> call, Throwable t) {
                // Log error here since request failed
                // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
//                Log.e(TAG, t.toString());
            }
        });
    }
    @Override
    public int getItemCount() {
        return officialModelList.size();
    }
}
