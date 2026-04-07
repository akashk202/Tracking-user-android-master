package com.vehiclest.grse.cls;

import android.app.Activity;
import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Message;
import android.widget.Toast;

import com.vehiclest.grse.MainActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Locale;


public class GetGeoAddress extends Thread {
    LocationInfo mLocationInfo;
    private Activity mainAct;
    String locationAdress = "";
    private boolean NO_NETWORK;

    public GetGeoAddress(Activity activity, LocationInfo locationInfo) {
        mainAct = activity;
        mLocationInfo = locationInfo;
    }
    public static boolean isNetworkConnected(Context context) {
        boolean connected = false;
        try {
            ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
            NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
            connected = activeNetwork != null && activeNetwork.isConnectedOrConnecting();
        } catch (Exception ex) {
        }
        return connected;
    }

    @Override
    public void run() {
        setAddressofLocation(mLocationInfo);
    }

    private String setAddressofLocation(final LocationInfo locationInfo) {

        mainAct.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (!isNetworkConnected(mainAct.getApplicationContext())) {
                    Toast.makeText(mainAct.getApplicationContext(), "No Internet Connection", Toast.LENGTH_SHORT).show();
                    NO_NETWORK = true;
                }
            }
        });

        if (NO_NETWORK) {
            return "";
        }
        Geocoder geocoder = new Geocoder(mainAct.getApplicationContext(), Locale.getDefault());
        try {
            List<Address> listAddresses = geocoder.getFromLocation(locationInfo.Latitude, locationInfo.Longitude, 1);
            if (null != listAddresses && listAddresses.size() > 0) {
                Address address = listAddresses.get(0);
                StringBuilder sb = new StringBuilder();

                //     String locality = address.getLocality();
                //     if (locality == null || locality.isEmpty() || locality.contains("null")) {
                if (address.getMaxAddressLineIndex() > 0) {
                    for (int i = 0; i < address.getMaxAddressLineIndex(); i++) {
                        if (i == address.getMaxAddressLineIndex() - 1) {
                            sb.append(address.getAddressLine(i));
                        } else {
                            sb.append(address.getAddressLine(i)).append(", ");
                        }
                    }
                } else {
                    sb.append(address.getAddressLine(0));
                }
//                } else {
//                    sb.append(address.getSubLocality()).append(", ");
//                    sb.append(locality).append(", ");
//                    sb.append(address.getSubAdminArea()).append(", ");
//                    sb.append(address.getAdminArea()).append(", ");
//                    sb.append(address.getCountryName());
//                }
                locationAdress = sb.toString().replaceAll("null,", "");
                UserLocationManager.SELECTED_LOCATION_INFO.Text = locationAdress;
                mainAct.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (MainActivity.IS_MARKER_DESTINATION) {
                            MainActivity.searchDestinationName.setText(locationAdress);
                        } else {
                            MainActivity.searchLocationName.setText(locationAdress);
                        }
                    }

                });


            } else {
                getAddressFromNetwork(locationInfo);
            }
        } catch (IOException e) {
            e.printStackTrace();
            getAddressFromNetwork(locationInfo);
        }
        return locationAdress;
    }

    private void getAddressFromNetwork(final LocationInfo locationInfo) {
        try {
            mainAct.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    getAdressHandlerGeo(mainAct.getApplicationContext(), "" + locationInfo.Latitude + "," + locationInfo.Longitude, new Handler(new Handler.Callback() {
                        @Override
                        public boolean handleMessage(Message msg) {
                            if (msg != null && msg.obj != null) {
                                final String addr = (String) msg.obj;
                                UserLocationManager.SELECTED_LOCATION_INFO.Text = addr;
                                mainAct.runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        if (MainActivity.IS_MARKER_DESTINATION) {
                                            MainActivity.searchDestinationName.setText(addr);

                                        } else {
                                            System.out.println("AAAAAAA "+locationInfo.Latitude );
                                            System.out.println("DDDDDDDDDD "+locationInfo.Longitude );
                                            MainActivity.searchLocationName.setText(addr);

                                        }
                                    }

                                });
                            }
                            return false;
                        }
                    }));
                }
            });

        } catch (Exception e1) {
            e1.printStackTrace();
        }
    }

    protected static String getCityAddress(JSONObject result) {
        if (result.has("results")) {
            try {
                JSONArray array = result.getJSONArray("results");
                if (array.length() > 0) {
                    JSONObject place = array.getJSONObject(0);
//                    JSONArray components = place.getJSONArray("address_components");
//                    for (int i = 0; i < components.length(); i++) {
//                        JSONObject component = components.getJSONObject(i);
//                        JSONArray types = component.getJSONArray("types");
//                        for (int j = 0; j < types.length(); j++) {
//                            if (types.getString(j).equals("locality")) {
//                                return component.getString("long_name");
//                            }
//                        }
//                    }

                    return place.getString("formatted_address");

                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        return null;
    }

    private void getAdressHandlerGeo(final Context context, final String placesName, final Handler callback) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                String json = "";
                try {
                    if (isNetworkConnected(context)) {
                        String apiRequest = "https://maps.googleapis.com/maps/api/geocode/json?latlng=" + placesName; //+ "&ka&sensor=false"
                        URL url = new URL(apiRequest);
                        if (url != null) {
                            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                            if (connection != null) {
                                connection.setReadTimeout(20 * 1000);
                                connection.setConnectTimeout(20 * 1000);
                                connection.setDoOutput(false);
                                connection.setRequestMethod("GET");

                                connection.connect();


                                /*----- READ OUTPUT FROM SERVER -----*/
                                InputStream in = connection.getInputStream();
                                ByteArrayOutputStream out = new ByteArrayOutputStream();
                                try {
                                    byte[] buffer = new byte[1024];
                                    int read = in.read(buffer);
                                    while (read != -1) {
                                        out.write(buffer, 0, read);
                                        read = in.read(buffer);
                                    }
                                    json = out.toString();
                                } catch (Exception ex) {
                                } finally {
                                    try {
                                        if (in != null) {
                                            in.close();
                                        }
                                    } catch (Exception ex) {
                                    }
                                    try {
                                        if (out != null) {
                                            out.close();
                                        }
                                    } catch (Exception ex) {
                                    }
                                }
                            }
                        }
                    } else {
                    }
                } catch (Exception ex) {
                } finally {
//                   json  result
                    if (callback != null) {
                        JSONObject jsonObject;
                        String address = "PICK UP LOCATION";
                        try {
                            jsonObject = new JSONObject(json);
                            address = getCityAddress(jsonObject);
                        } catch (JSONException e) {

                            e.printStackTrace();
                        }
                        callback.sendMessage(callback.obtainMessage(0, address));

                    }
                }
            }
        }).start();

    }
}
