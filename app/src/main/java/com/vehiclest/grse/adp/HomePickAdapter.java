package com.vehiclest.grse.adp;

/**
 * Created by user1 on 10-08-2018.
 */

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.location.Address;
import android.location.Geocoder;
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
import com.vehiclest.grse.HomeTrackDriverActivity;
import com.vehiclest.grse.R;
import com.vehiclest.grse.beans.models.HomePickDropUserModel;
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

public class HomePickAdapter extends RecyclerView.Adapter<HomePickAdapter.MyViewHolder> {

    private List<HomePickDropUserModel> homePickDropUserModelList;
    private Context mContext;
    ApiInterface apiInterface;
    String pickLocation,DropLocation,vendor_id,drivername,mobilenumber,type;
    String from_lat,from_lng,to_lat,to_lng;
    private GoogleMap mMap;



    public class MyViewHolder extends RecyclerView.ViewHolder {
        public TextView driver_name, driver_mobile, official_source,official_dest;
        public Button getTrack;


        public MyViewHolder(View view) {
            super(view);
            driver_name = (TextView) view.findViewById(R.id.driver_name);
            official_source = (TextView) view.findViewById(R.id.official_source);
            driver_mobile = (TextView) view.findViewById(R.id.driver_mobile);
            official_dest = (TextView) view.findViewById(R.id.official_dest);
            getTrack = (Button) view.findViewById(R.id.getTrack);

        }
    }


    public HomePickAdapter(List<HomePickDropUserModel> homePickDropUserModelList,Context mContext) {
        this.homePickDropUserModelList = homePickDropUserModelList;
        this.mContext = mContext;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.homepickdrop_layout, parent, false);

        return new MyViewHolder(itemView);
    }



    @Override
    public void onBindViewHolder(MyViewHolder holder, final int position) {
        final HomePickDropUserModel homePickDropUserModel = homePickDropUserModelList.get(position);
        holder.driver_name.setText(homePickDropUserModel.getDriverName());
        holder.driver_mobile.setText(homePickDropUserModel.getMobileNumber());
        holder.official_source.setText(homePickDropUserModel.getFromLocation());
        holder.official_dest.setText(homePickDropUserModel.getToLocation());
        pickLocation=homePickDropUserModel.getFromLocation();
        DropLocation=homePickDropUserModel.getToLocation();
        vendor_id=homePickDropUserModel.getVehicleID();
        drivername=homePickDropUserModel.getDriverName();
        mobilenumber=homePickDropUserModel.getMobileNumber();
        type=homePickDropUserModel.getType();
        holder.getTrack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                getTrack(homePickDropUserModelList.get(position).getVehicleID());


            }
        });



    }

    private void getTrack(String vehicleID) {

        getLocationFromAddress();
        getLocationToAddress();
        getMapRoute();
        Intent intent=new Intent(mContext, HomeTrackDriverActivity.class);
        intent.putExtra("fromlat",from_lat);
        intent.putExtra("fromlng",from_lng);
        intent.putExtra("tolat",to_lat);
        intent.putExtra("tolng",to_lng);
        intent.putExtra("vendorid",vehicleID);
        mContext.startActivity(intent);
        ((Activity)mContext).finish();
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
                System.out.println("SSSSSSSSSSSSSSSSSSS"+longitude);
                System.out.println("SSSSSSSSSSSSSSSSSSS"+latitude);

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
                System.out.println("SSSSSSSSSSSSSSSSSSS11"+longitude);
                System.out.println("SSSSSSSSSSSSSSSSSSS11"+latitude);

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }





    //////////////polyLine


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



    @Override
    public int getItemCount() {
        return homePickDropUserModelList.size();
    }
}