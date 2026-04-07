package com.vehiclest.grse.database;


import android.util.Log;

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.DefaultHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;

import cz.msebera.android.httpclient.client.methods.HttpPost;

public class JSONParser {
    static InputStream is = null;
    static JSONObject jObj = null;
    String jObj1=null;

    static JSONArray jObjt = null;
    static String json = "";
    JSONArray jsonArray;
    private static AsyncHttpClient client = new AsyncHttpClient();


    public JSONParser() {


    }
    public JSONObject getJSONFromUrl(final String url) {

        // Making HTTP request
        try {
            // Construct the client and the HTTP request.
            DefaultHttpClient httpClient = new DefaultHttpClient();
            HttpGet httpGet = new HttpGet(url);

            HttpResponse httpResponse = httpClient.execute(httpGet);
            HttpEntity httpEntity = httpResponse.getEntity();
            is = httpEntity.getContent();
//            HttpPost httpPost = new HttpPost(url);
//
//            // Execute the POST request and store the response locally.
//            HttpResponse httpResponse = httpClient.execute(httpPost);
//            // Extract data from the response.
//            HttpEntity httpEntity = httpResponse.getEntity();
//            // Open an inputStream with the data content.
//            is = httpEntity.getContent();

        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        } catch (ClientProtocolException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            // Create a BufferedReader to parse through the inputStream.
            BufferedReader reader = new BufferedReader(new InputStreamReader(
                    is, "iso-8859-1"), 8);
            // Declare a string builder to help with the parsing.
            StringBuilder sb = new StringBuilder();
            // Declare a string to store the JSON object data in string form.
            String line = null;

            // Build the string until null.
            while ((line = reader.readLine()) != null) {
                sb.append(line + "\n");
            }

            // Close the input stream.
            is.close();
            // Convert the string builder data to an actual string.
            json = sb.toString();
        } catch (Exception e) {
            Log.e("Buffer Error", "Error converting result " + e.toString());
        }

        // Try to parse the string to a JSON object
        try {
            Log.e("json1", json);
            //jObj = new JSONObject(json);
            jObj=new JSONObject(json);
        } catch (JSONException e) {
            Log.e("JSON Parser", "Error parsing data " + e.toString());
        }


        return jObj;

    }
    public JSONObject getJSONFromUrl1(final String url) {

        // Making HTTP request
        try {
            // Construct the client and the HTTP request.
            DefaultHttpClient httpClient = new DefaultHttpClient();
            HttpGet httpGet = new HttpGet(url);

            HttpResponse httpResponse = httpClient.execute(httpGet);
            HttpEntity httpEntity = httpResponse.getEntity();
            is = httpEntity.getContent();

        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        } catch (ClientProtocolException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            // Create a BufferedReader to parse through the inputStream.
            BufferedReader reader = new BufferedReader(new InputStreamReader(
                    is, "iso-8859-1"), 8);
            // Declare a string builder to help with the parsing.
            StringBuilder sb = new StringBuilder();
            // Declare a string to store the JSON object data in string form.
            String line = null;

            // Build the string until null.
            while ((line = reader.readLine()) != null) {
                sb.append(line + "\n");
            }

            // Close the input stream.
            is.close();
            // Convert the string builder data to an actual string.
            json = sb.toString();
        } catch (Exception e) {
            Log.e("Buffer Error", "Error converting result " + e.toString());
        }

        // Try to parse the string to a JSON object
        try {
            Log.e("json1", json);
            //jObj = new JSONObject(json);
            jObj=new JSONObject(json);
        } catch (JSONException e) {
            Log.e("JSON Parser", "Error parsing data " + e.toString());
        }


        return jObj;

    }

    public JSONObject makeHttpRequest_register(final String url1, final String param1, final String value1, final String param2, final String value2, final String param3, final String value3, final String param4, final String value4, final String param5, final String value5, final String param6, final String value6) {

       /* new Thread(new Runnable() {
            @Override
            public void run() {*/

//                marjuhanaViewDelgates.activityStarted();
                String result = "";
                BufferedReader reader=null;
                try
                {

                    String data = URLEncoder.encode(param1, "UTF-8")
                            + "=" + URLEncoder.encode(value1,  "UTF-8");
                    data += "&" + URLEncoder.encode(param2, "UTF-8")
                            + "=" + URLEncoder.encode(value2,  "UTF-8");
                    data += "&" + URLEncoder.encode(param3, "UTF-8")
                            + "=" + URLEncoder.encode(value3,  "UTF-8");
                    data += "&" + URLEncoder.encode(param4, "UTF-8")
                            + "=" + URLEncoder.encode(value4,  "UTF-8");
                    data += "&" + URLEncoder.encode(param5, "UTF-8")
                            + "=" + URLEncoder.encode(value5,  "UTF-8");
                    data += "&" + URLEncoder.encode(param6, "UTF-8")
                            + "=" + URLEncoder.encode(value6,  "UTF-8");


                    // Defined URL  where to send data
                    URL url = new URL(url1);
                    // Send POST data request
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("POST");
//                    URLConnection conn = url.openConnection();
                    conn.setDoOutput(true);
                    OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
                    wr.write(data);
                    wr.flush();
                    // Get the server response
                    int responseCode = conn.getResponseCode();
                    reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    StringBuilder sb = new StringBuilder();
                    String line = null;

                    // Read Server Response
                    while((line = reader.readLine()) != null)
                    {
                        // Append server response in string
                        sb.append(line + "\n");
                    }
                    json = sb.toString();
                    // User user = UserParser.parseLoginDetails(result);;
//                    if(user.getUserStatus() != null && user.getUserStatus().equalsIgnoreCase("1")){
//
//
//                    }else {
//
//                    }
 Log.e("json1@@@!!!###", json);
                    jObj = new JSONObject(json);
                }
                catch(Exception ex)
                {

                    ex.printStackTrace();
                    Log.e("Buffer Error", "Error converting result " + ex.toString());
                }
                finally
                {
                    try
                    {
                        reader.close();
                    }
                    catch(Exception ex) {

                    }
                }
         //   }
       /* }).start();*/
        // TODO Auto-generated method stub
//        try {
//
//            // check for request method
//            if(method.equalsIgnoreCase("POST")){
//                // request method is POST
//                // defaultHttpClient
//                DefaultHttpClient httpClient = new DefaultHttpClient();
//                HttpPost httpPost = new HttpPost(url);
//                httpPost.setEntity(new UrlEncodedFormEntity(params,"UTF-8"));
//
//                HttpResponse httpResponse = httpClient.execute(httpPost);
//                HttpEntity httpEntity = httpResponse.getEntity();
//                is = httpEntity.getContent();
//
//            }else if(method.equalsIgnoreCase("GET")){
//                // request method is GET
//                DefaultHttpClient httpClient = new DefaultHttpClient();
//                String paramString = URLEncodedUtils.format(params, "utf-8");
//                url += "?" + paramString;
//                HttpGet httpGet = new HttpGet(url);
//
//                HttpResponse httpResponse = httpClient.execute(httpGet);
//                HttpEntity httpEntity = httpResponse.getEntity();
//                is = httpEntity.getContent();
//            }
//
//        } catch (UnsupportedEncodingException e) {
//            e.printStackTrace();
//        } catch (ClientProtocolException e) {
//            e.printStackTrace();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//
//        try {
//            BufferedReader reader = new BufferedReader(new InputStreamReader(
//                    is,"iso-8859-1"), 8);
//            StringBuilder sb = new StringBuilder();
//            String line = null;
//            while ((line = reader.readLine()) != null) {
//                sb.append(line + "\n");
//            }
//            is.close();
//            json = sb.toString();
//        } catch (Exception e) {
//            Log.e("Buffer Error", "Error converting result " + e.toString());
//        }

        // try parse the string to a JSON object


        // return JSON String
        Log.d("jsonobj", String.valueOf(jObj));
        return jObj;
    }
    public JSONObject makeHttpRequest_login(final String url1, final String param1, final String value1, final String param2, final String value2, final String param3, final String value3) {

       /* new Thread(new Runnable() {
            @Override
            public void run() {*/

//                marjuhanaViewDelgates.activityStarted();
        String result = "";
        BufferedReader reader=null;
        try
        {

            String data = URLEncoder.encode(param1, "UTF-8")
                    + "=" + URLEncoder.encode(value1,  "UTF-8");
            data += "&" + URLEncoder.encode(param2, "UTF-8")
                    + "=" + URLEncoder.encode(value2,  "UTF-8");
            data += "&" + URLEncoder.encode(param3, "UTF-8")
                    + "=" + URLEncoder.encode(value3,  "UTF-8");


            // Defined URL  where to send data
            URL url = new URL(url1);
            // Send POST data request
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
//                    URLConnection conn = url.openConnection();
            conn.setDoOutput(true);
            OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
            wr.write(data);
            wr.flush();
            // Get the server response
            int responseCode = conn.getResponseCode();
            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line = null;

            // Read Server Response
            while((line = reader.readLine()) != null)
            {
                // Append server response in string
                sb.append(line + "\n");
            }
            json = sb.toString();
            // User user = UserParser.parseLoginDetails(result);;
//                    if(user.getUserStatus() != null && user.getUserStatus().equalsIgnoreCase("1")){
//
//
//                    }else {
//
//                    }
            Log.e("json1@@@!!!###", json);
            jObj = new JSONObject(json);
        }
        catch(Exception ex)
        {

            ex.printStackTrace();
            Log.e("Buffer Error", "Error converting result " + ex.toString());
        }
        finally
        {
            try
            {
                reader.close();
            }
            catch(Exception ex) {

            }
        }
        //   }
       /* }).start();*/
        // TODO Auto-generated method stub
//        try {
//
//            // check for request method
//            if(method.equalsIgnoreCase("POST")){
//                // request method is POST
//                // defaultHttpClient
//                DefaultHttpClient httpClient = new DefaultHttpClient();
//                HttpPost httpPost = new HttpPost(url);
//                httpPost.setEntity(new UrlEncodedFormEntity(params,"UTF-8"));
//
//                HttpResponse httpResponse = httpClient.execute(httpPost);
//                HttpEntity httpEntity = httpResponse.getEntity();
//                is = httpEntity.getContent();
//
//            }else if(method.equalsIgnoreCase("GET")){
//                // request method is GET
//                DefaultHttpClient httpClient = new DefaultHttpClient();
//                String paramString = URLEncodedUtils.format(params, "utf-8");
//                url += "?" + paramString;
//                HttpGet httpGet = new HttpGet(url);
//
//                HttpResponse httpResponse = httpClient.execute(httpGet);
//                HttpEntity httpEntity = httpResponse.getEntity();
//                is = httpEntity.getContent();
//            }
//
//        } catch (UnsupportedEncodingException e) {
//            e.printStackTrace();
//        } catch (ClientProtocolException e) {
//            e.printStackTrace();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//
//        try {
//            BufferedReader reader = new BufferedReader(new InputStreamReader(
//                    is,"iso-8859-1"), 8);
//            StringBuilder sb = new StringBuilder();
//            String line = null;
//            while ((line = reader.readLine()) != null) {
//                sb.append(line + "\n");
//            }
//            is.close();
//            json = sb.toString();
//        } catch (Exception e) {
//            Log.e("Buffer Error", "Error converting result " + e.toString());
//        }

        // try parse the string to a JSON object


        // return JSON String
        Log.d("jsonobj", String.valueOf(jObj));
        return jObj;
    }

    public JSONObject makeHttpRequestForgot(final String url1, final String param, final String value) {

       /* new Thread(new Runnable() {
            @Override
            public void run() {*/

//                marjuhanaViewDelgates.activityStarted();
        String result = "";
        BufferedReader reader=null;
        try
        {

            String data = URLEncoder.encode(param, "UTF-8")
                    + "=" + URLEncoder.encode(value,  "UTF-8");

            // Defined URL  where to send data
            URL url = new URL(url1);
            // Send POST data request
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
//                    URLConnection conn = url.openConnection();
            conn.setDoOutput(true);
            OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
            wr.write(data);
            wr.flush();
            // Get the server response
            int responseCode = conn.getResponseCode();
            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line = null;

            // Read Server Response
            while((line = reader.readLine()) != null)
            {
                // Append server response in string
                sb.append(line + "\n");
            }
            json = sb.toString();
            // User user = UserParser.parseLoginDetails(result);;
//                    if(user.getUserStatus() != null && user.getUserStatus().equalsIgnoreCase("1")){
//
//
//                    }else {
//
//                    }
            Log.e("json1@@@!!!###", json);
            jObj = new JSONObject(json);
        }
        catch(Exception ex)
        {

            ex.printStackTrace();
            Log.e("Buffer Error", "Error converting result " + ex.toString());
        }
        finally
        {
            try
            {
                reader.close();
            }
            catch(Exception ex) {

            }
        }
        //   }
       /* }).start();*/
        // TODO Auto-generated method stub
//        try {
//
//            // check for request method
//            if(method.equalsIgnoreCase("POST")){
//                // request method is POST
//                // defaultHttpClient
//                DefaultHttpClient httpClient = new DefaultHttpClient();
//                HttpPost httpPost = new HttpPost(url);
//                httpPost.setEntity(new UrlEncodedFormEntity(params,"UTF-8"));
//
//                HttpResponse httpResponse = httpClient.execute(httpPost);
//                HttpEntity httpEntity = httpResponse.getEntity();
//                is = httpEntity.getContent();
//
//            }else if(method.equalsIgnoreCase("GET")){
//                // request method is GET
//                DefaultHttpClient httpClient = new DefaultHttpClient();
//                String paramString = URLEncodedUtils.format(params, "utf-8");
//                url += "?" + paramString;
//                HttpGet httpGet = new HttpGet(url);
//
//                HttpResponse httpResponse = httpClient.execute(httpGet);
//                HttpEntity httpEntity = httpResponse.getEntity();
//                is = httpEntity.getContent();
//            }
//
//        } catch (UnsupportedEncodingException e) {
//            e.printStackTrace();
//        } catch (ClientProtocolException e) {
//            e.printStackTrace();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//
//        try {
//            BufferedReader reader = new BufferedReader(new InputStreamReader(
//                    is,"iso-8859-1"), 8);
//            StringBuilder sb = new StringBuilder();
//            String line = null;
//            while ((line = reader.readLine()) != null) {
//                sb.append(line + "\n");
//            }
//            is.close();
//            json = sb.toString();
//        } catch (Exception e) {
//            Log.e("Buffer Error", "Error converting result " + e.toString());
//        }

        // try parse the string to a JSON object


        // return JSON String
        Log.d("jsonobj", String.valueOf(jObj));
        return jObj;
    }
    public JSONObject makeHttpRequestSetNew(final String url1, final String param1, final String value1, final String param2, final String value2, final String param3, final String value3) {

       /* new Thread(new Runnable() {
            @Override
            public void run() {*/

//                marjuhanaViewDelgates.activityStarted();
        String result = "";
        BufferedReader reader=null;
        try
        {

            String data = URLEncoder.encode(param1, "UTF-8")
                    + "=" + URLEncoder.encode(value1,  "UTF-8");
            data += "&" + URLEncoder.encode(param2, "UTF-8")
                    + "=" + URLEncoder.encode(value2,  "UTF-8");
            data += "&" + URLEncoder.encode(param3, "UTF-8")
                    + "=" + URLEncoder.encode(value3,  "UTF-8");

            // Defined URL  where to send data
            URL url = new URL(url1);
            // Send POST data request
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
//                    URLConnection conn = url.openConnection();
            conn.setDoOutput(true);
            OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
            wr.write(data);
            wr.flush();
            // Get the server response
            int responseCode = conn.getResponseCode();
            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line = null;

            // Read Server Response
            while((line = reader.readLine()) != null)
            {
                // Append server response in string
                sb.append(line + "\n");
            }
            json = sb.toString();
            // User user = UserParser.parseLoginDetails(result);;
//                    if(user.getUserStatus() != null && user.getUserStatus().equalsIgnoreCase("1")){
//
//
//                    }else {
//
//                    }
            Log.e("json1@@@!!!###", json);
            jObj = new JSONObject(json);
        }
        catch(Exception ex)
        {

            ex.printStackTrace();
            Log.e("Buffer Error", "Error converting result " + ex.toString());
        }
        finally
        {
            try
            {
                reader.close();
            }
            catch(Exception ex) {

            }
        }
        //   }
       /* }).start();*/
        // TODO Auto-generated method stub
//        try {
//
//            // check for request method
//            if(method.equalsIgnoreCase("POST")){
//                // request method is POST
//                // defaultHttpClient
//                DefaultHttpClient httpClient = new DefaultHttpClient();
//                HttpPost httpPost = new HttpPost(url);
//                httpPost.setEntity(new UrlEncodedFormEntity(params,"UTF-8"));
//
//                HttpResponse httpResponse = httpClient.execute(httpPost);
//                HttpEntity httpEntity = httpResponse.getEntity();
//                is = httpEntity.getContent();
//
//            }else if(method.equalsIgnoreCase("GET")){
//                // request method is GET
//                DefaultHttpClient httpClient = new DefaultHttpClient();
//                String paramString = URLEncodedUtils.format(params, "utf-8");
//                url += "?" + paramString;
//                HttpGet httpGet = new HttpGet(url);
//
//                HttpResponse httpResponse = httpClient.execute(httpGet);
//                HttpEntity httpEntity = httpResponse.getEntity();
//                is = httpEntity.getContent();
//            }
//
//        } catch (UnsupportedEncodingException e) {
//            e.printStackTrace();
//        } catch (ClientProtocolException e) {
//            e.printStackTrace();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//
//        try {
//            BufferedReader reader = new BufferedReader(new InputStreamReader(
//                    is,"iso-8859-1"), 8);
//            StringBuilder sb = new StringBuilder();
//            String line = null;
//            while ((line = reader.readLine()) != null) {
//                sb.append(line + "\n");
//            }
//            is.close();
//            json = sb.toString();
//        } catch (Exception e) {
//            Log.e("Buffer Error", "Error converting result " + e.toString());
//        }

        // try parse the string to a JSON object


        // return JSON String
        Log.d("jsonobj", String.valueOf(jObj));
        return jObj;
    }
    public JSONObject makeHttpRequest1(final String url1, final String value, final String value1, final String value2, final String value3, final String value4, final String value5, final String value6) {

       /* new Thread(new Runnable() {
            @Override
            public void run() {*/

//                marjuhanaViewDelgates.activityStarted();
        String result = "";
        BufferedReader reader=null;
        try
        {

            String data = URLEncoder.encode("visitor_name", "UTF-8")
                    + "=" + URLEncoder.encode(value,  "UTF-8");
            data +="&" + URLEncoder.encode("visitor_email", "UTF-8") + "="
                    + URLEncoder.encode(value1, "UTF-8");
            data +="&" + URLEncoder.encode("visitor_phone", "UTF-8") + "="
                    + URLEncoder.encode(value2, "UTF-8");
            data +="&" + URLEncoder.encode("visitor_address", "UTF-8") + "="
                    + URLEncoder.encode(value3, "UTF-8");
            data +="&" + URLEncoder.encode("password", "UTF-8") + "="
                    + URLEncoder.encode(value4, "UTF-8");
            data +="&" + URLEncoder.encode("identity_proof", "UTF-8") + "="
                    + URLEncoder.encode(value5, "UTF-8");
            data +="&" + URLEncoder.encode("signature", "UTF-8") + "="
                    + URLEncoder.encode(value6, "UTF-8");


            // Defined URL  where to send data
            URL url = new URL(url1);
            // Send POST data request
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
//                    URLConnection conn = url.openConnection();
            conn.setDoOutput(true);
            OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
            wr.write(data);
            wr.flush();
            // Get the server response
            int responseCode = conn.getResponseCode();
            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line = null;

            // Read Server Response
            while((line = reader.readLine()) != null)
            {
                // Append server response in string
                sb.append(line + "\n");
            }
            json = sb.toString();
            // User user = UserParser.parseLoginDetails(result);;
//                    if(user.getUserStatus() != null && user.getUserStatus().equalsIgnoreCase("1")){
//
//
//                    }else {
//
//                    }
            Log.e("json1@@@!!!###", json);
            jObj = new JSONObject(json);
        }
        catch(Exception ex)
        {

            ex.printStackTrace();
            Log.e("Buffer Error", "Error converting result " + ex.toString());
        }
        finally
        {
            try
            {
                reader.close();
            }
            catch(Exception ex) {

            }
        }
        //   }
       /* }).start();*/
        // TODO Auto-generated method stub
//        try {
//
//            // check for request method
//            if(method.equalsIgnoreCase("POST")){
//                // request method is POST
//                // defaultHttpClient
//                DefaultHttpClient httpClient = new DefaultHttpClient();
//                HttpPost httpPost = new HttpPost(url);
//                httpPost.setEntity(new UrlEncodedFormEntity(params,"UTF-8"));
//
//                HttpResponse httpResponse = httpClient.execute(httpPost);
//                HttpEntity httpEntity = httpResponse.getEntity();
//                is = httpEntity.getContent();
//
//            }else if(method.equalsIgnoreCase("GET")){
//                // request method is GET
//                DefaultHttpClient httpClient = new DefaultHttpClient();
//                String paramString = URLEncodedUtils.format(params, "utf-8");
//                url += "?" + paramString;
//                HttpGet httpGet = new HttpGet(url);
//
//                HttpResponse httpResponse = httpClient.execute(httpGet);
//                HttpEntity httpEntity = httpResponse.getEntity();
//                is = httpEntity.getContent();
//            }
//
//        } catch (UnsupportedEncodingException e) {
//            e.printStackTrace();
//        } catch (ClientProtocolException e) {
//            e.printStackTrace();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//
//        try {
//            BufferedReader reader = new BufferedReader(new InputStreamReader(
//                    is,"iso-8859-1"), 8);
//            StringBuilder sb = new StringBuilder();
//            String line = null;
//            while ((line = reader.readLine()) != null) {
//                sb.append(line + "\n");
//            }
//            is.close();
//            json = sb.toString();
//        } catch (Exception e) {
//            Log.e("Buffer Error", "Error converting result " + e.toString());
//        }

        // try parse the string to a JSON object


        // return JSON String
        Log.d("jsonobj", String.valueOf(jObj));
        return jObj;
    }

    public JSONObject makeHttpRequestPost(final String url1, final String param1, final String value1, final String param2, final String value2) {

//        new Thread(new Runnable() {
//            @Override
//            public void run() {

//                marjuhanaViewDelgates.activityStarted();
        String result = "";
        BufferedReader reader=null;
        try
        {
            String data = URLEncoder.encode(param1, "UTF-8")
                    + "=" + URLEncoder.encode(value1,  "UTF-8");
            data += "&" + URLEncoder.encode(param2, "UTF-8")
                    + "=" + URLEncoder.encode(value2,  "UTF-8");
            // Defined URL  where to send data
            URL url = new URL(url1);
            // Send POST data request
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
//                    URLConnection conn = url.openConnection();
            conn.setDoOutput(true);
            OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
            wr.write(data);
            wr.flush();
            // Get the server response
            int responseCode = conn.getResponseCode();
            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line = null;

            // Read Server Response
            while((line = reader.readLine()) != null)
            {
                // Append server response in string
                sb.append(line + "\n");
            }
            json = sb.toString();
            System.out.println("@@@@JSON@@#####"+json);
            // User user = UserParser.parseLoginDetails(result);;
//                    if(user.getUserStatus() != null && user.getUserStatus().equalsIgnoreCase("1")){
//
//
//                    }else {
//
//                    }
            jObj = new JSONObject(json);
        }
        catch(Exception ex)
        {

            ex.printStackTrace();
            Log.e("Buffer Error", "Error converting result " + ex.toString());
        }
        finally
        {
            try
            {
                reader.close();
            }
            catch(Exception ex) {

            }
        }

        // return JSON String
        return jObj;
    }
    public String makeHttpRequestPost_seat(String url1) {

//        new Thread(new Runnable() {
//            @Override
//            public void run() {

//                marjuhanaViewDelgates.activityStarted();
        String result = "";
        BufferedReader reader=null;
        try
        {
            /*String data = URLEncoder.encode(param1, "UTF-8")
                    + "=" + URLEncoder.encode(value1,  "UTF-8");
            data += "&" + URLEncoder.encode(param2, "UTF-8")
                    + "=" + URLEncoder.encode(value2,  "UTF-8");*/
            // Defined URL  where to send data
            URL url = new URL(url1);
            // Send POST data request
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");

//                    URLConnection conn = url.openConnection();
            conn.setDoOutput(true);
            OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
            // wr.write(data);
            wr.flush();
            // Get the server response
            int responseCode = conn.getResponseCode();
            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line = null;

            //.addHeader("content-type","application/x-www-form-urlencoded");
            // Read Server Response
            while((line = reader.readLine()) != null)
            {
                // Append server response in string
                sb.append(line + "\n");
            }
            json = sb.toString();
            System.out.println("@@@@JSON@@#####"+json);
            // User user = UserParser.parseLoginDetails(result);;
//                    if(user.getUserStatus() != null && user.getUserStatus().equalsIgnoreCase("1")){
//
//
//                    }else {
//
//                    }
            jObj = new JSONObject(json);
        }
        catch(Exception ex)
        {

            ex.printStackTrace();
            Log.e("Buffer Error", "Error converting result " + ex.toString());
        }
        finally
        {
            try
            {
                reader.close();
            }
            catch(Exception ex) {

            }
        }

        // return JSON String
        return jObj1;
    }
    public JSONObject makeHttpRequestPost_station(String url1) {

//        new Thread(new Runnable() {
//            @Override
//            public void run() {

//                marjuhanaViewDelgates.activityStarted();
        String result = "";
        BufferedReader reader=null;
        try
        {
            /*String data = URLEncoder.encode(param1, "UTF-8")
                    + "=" + URLEncoder.encode(value1,  "UTF-8");
            data += "&" + URLEncoder.encode(param2, "UTF-8")
                    + "=" + URLEncoder.encode(value2,  "UTF-8");*/
            // Defined URL  where to send data
            URL url = new URL(url1);
            // Send POST data request
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");

//                    URLConnection conn = url.openConnection();
            conn.setDoOutput(true);
            OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
            // wr.write(data);
            wr.flush();
            // Get the server response
            int responseCode = conn.getResponseCode();
            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line = null;

            //.addHeader("content-type","application/x-www-form-urlencoded");
            // Read Server Response
            while((line = reader.readLine()) != null)
            {
                // Append server response in string
                sb.append(line + "\n");
            }
            json = sb.toString();
            System.out.println("@@@@JSON@@#####"+json);
            // User user = UserParser.parseLoginDetails(result);;
//                    if(user.getUserStatus() != null && user.getUserStatus().equalsIgnoreCase("1")){
//
//
//                    }else {
//
//                    }
            jObj = new JSONObject(json);
        }
        catch(Exception ex)
        {

            ex.printStackTrace();
            Log.e("Buffer Error", "Error converting result " + ex.toString());
        }
        finally
        {
            try
            {
                reader.close();
            }
            catch(Exception ex) {

            }
        }

        // return JSON String
        return jObj;
    }

    public JSONObject makeHttpRequestPost_raw(String url1, String data) {

//        new Thread(new Runnable() {
//            @Override
//            public void run() {

//                marjuhanaViewDelgates.activityStarted();
        String result = "";
        BufferedReader reader=null;
        try
        {
            /*String data = URLEncoder.encode(param1, "UTF-8")
                    + "=" + URLEncoder.encode(value1,  "UTF-8");
            data += "&" + URLEncoder.encode(param2, "UTF-8")
                    + "=" + URLEncoder.encode(value2,  "UTF-8");*/
            // Defined URL  where to send data
            URL url = new URL(url1);
            // Send POST data request
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
           conn.setRequestProperty("Content-Type", "raw");
            conn.setRequestProperty("charset", "utf-8");
            String params =  URLEncoder.encode(data, "UTF-8");
           // OutputStreamWriter out_sw = new OutputStreamWriter(conn.getOutputStream());
//            out_sw.write(params);
//            out_sw.flush();
//            out_sw.close();


//                    URLConnection conn = url.openConnection();
            conn.setDoOutput(true);
            OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
            wr.write(params);
//            out_sw.flush();
//            out_sw.close();
           // wr.write(data);
            wr.flush();
            // Get the server response
            int responseCode = conn.getResponseCode();
            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line = null;

            // Read Server Response
            while((line = reader.readLine()) != null)
            {
                // Append server response in string
                sb.append(line + "\n");
            }
            json = sb.toString();
            System.out.println("@@@@JSON@@#####"+json);
            // User user = UserParser.parseLoginDetails(result);;
//                    if(user.getUserStatus() != null && user.getUserStatus().equalsIgnoreCase("1")){
//
//
//                    }else {
//
//                    }
            jObj = new JSONObject(json);
        }
        catch(Exception ex)
        {

            ex.printStackTrace();
            Log.e("Buffer Error", "Error converting result " + ex.toString());
        }
        finally
        {
            try
            {
                reader.close();
            }
            catch(Exception ex) {

            }
        }

        // return JSON String
        return jObj;
    }


    public JSONObject makeHttpRequestPostRegister(final String url1, final String param1, final String value1, final String param2, final String value2, final String param3, final String value3, final String param4, final String value4, final String param5, final String value5) {

//        new Thread(new Runnable() {
//            @Override
//            public void run() {

//                marjuhanaViewDelgates.activityStarted();
        String result = "";
        BufferedReader reader=null;
        try
        {
            String data = URLEncoder.encode(param1, "UTF-8")
                    + "=" + URLEncoder.encode(value1,  "UTF-8");
            data += "&" + URLEncoder.encode(param2, "UTF-8")
                    + "=" + URLEncoder.encode(value2,  "UTF-8");
            data += "&" + URLEncoder.encode(param3, "UTF-8")
                    + "=" + URLEncoder.encode(value3,  "UTF-8");
            data += "&" + URLEncoder.encode(param4, "UTF-8")
                    + "=" + URLEncoder.encode(value4,  "UTF-8");
            data += "&" + URLEncoder.encode(param5, "UTF-8")
                    + "=" + URLEncoder.encode(value5,  "UTF-8");
            // Defined URL  where to send data
            URL url = new URL(url1);
            // Send POST data request
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
//                    URLConnection conn = url.openConnection();
            conn.setDoOutput(true);
            OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
            wr.write(data);
            wr.flush();
            // Get the server response
            int responseCode = conn.getResponseCode();
            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line = null;

            // Read Server Response
            while((line = reader.readLine()) != null)
            {
                // Append server response in string
                sb.append(line + "\n");
            }
            json = sb.toString();
            System.out.println("@@@@JSON@@#####"+json);
            // User user = UserParser.parseLoginDetails(result);;
//                    if(user.getUserStatus() != null && user.getUserStatus().equalsIgnoreCase("1")){
//
//
//                    }else {
//
//                    }
            jObj = new JSONObject(json);
        }
        catch(Exception ex)
        {

            ex.printStackTrace();
            Log.e("Buffer Error", "Error converting result " + ex.toString());
        }
        finally
        {
            try
            {
                reader.close();
            }
            catch(Exception ex) {

            }
        }

        // return JSON String
        return jObj;
    }
    public String makeHttpRequestPost1(final String url1, final String param1, final String value1, final String param2, final String value2) {

//        new Thread(new Runnable() {
//            @Override
//            public void run() {

//                marjuhanaViewDelgates.activityStarted();
        String result = "";
        BufferedReader reader=null;
        try
        {
            String data = URLEncoder.encode(param1, "UTF-8")
                    + "=" + URLEncoder.encode(value1,  "UTF-8");
            data += "&" + URLEncoder.encode(param2, "UTF-8")
                    + "=" + URLEncoder.encode(value2,  "UTF-8");
            // Defined URL  where to send data
            URL url = new URL(url1);
            // Send POST data request
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
//                    URLConnection conn = url.openConnection();
            conn.setDoOutput(true);
            OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
            wr.write(data);
            wr.flush();
            // Get the server response
            int responseCode = conn.getResponseCode();
            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line = null;

            // Read Server Response
            while((line = reader.readLine()) != null)
            {
                // Append server response in string
                sb.append(line + "\n");
            }
            json = sb.toString();
            System.out.println("@@@@JSON@@#####"+json);
            // User user = UserParser.parseLoginDetails(result);;
//                    if(user.getUserStatus() != null && user.getUserStatus().equalsIgnoreCase("1")){
//
//
//                    }else {
//
//                    }
            jObj = new JSONObject(json);
        }
        catch(Exception ex)
        {

            ex.printStackTrace();
            Log.e("Buffer Error", "Error converting result " + ex.toString());
        }
        finally
        {
            try
            {
                reader.close();
            }
            catch(Exception ex) {

            }
        }

        // return JSON String
        return json;
    }


    public JSONObject makeHttpRequestPost1(final String url1, final String param1, final String value1, final String param2, final String value2, final String param3, final String value3) {

//        new Thread(new Runnable() {
//            @Override
//            public void run() {

//                marjuhanaViewDelgates.activityStarted();
        String result = "";
        BufferedReader reader=null;
        try
        {
            String data = URLEncoder.encode(param1, "UTF-8")
                    + "=" + URLEncoder.encode(value1,  "UTF-8");
            data += "&" + URLEncoder.encode(param2, "UTF-8")
                    + "=" + URLEncoder.encode(value2,  "UTF-8");
            data += "&" + URLEncoder.encode(param3, "UTF-8")
                    + "=" + URLEncoder.encode(value3,  "UTF-8");
            // Defined URL  where to send data
            URL url = new URL(url1);
            // Send POST data request
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
//                    URLConnection conn = url.openConnection();
            conn.setDoOutput(true);
            OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
            wr.write(data);
            wr.flush();
            // Get the server response
            int responseCode = conn.getResponseCode();
            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line = null;

            // Read Server Response
            while((line = reader.readLine()) != null)
            {
                // Append server response in string
                sb.append(line + "\n");
            }
            json = sb.toString();
            System.out.println("@@@@JSON@@#####"+json);
            // User user = UserParser.parseLoginDetails(result);;
//                    if(user.getUserStatus() != null && user.getUserStatus().equalsIgnoreCase("1")){
//
//
//                    }else {
//
//                    }
            jObj = new JSONObject(json);
        }
        catch(Exception ex)
        {

            ex.printStackTrace();
            Log.e("Buffer Error", "Error converting result " + ex.toString());
        }
        finally
        {
            try
            {
                reader.close();
            }
            catch(Exception ex) {

            }
        }

        // return JSON String
        return jObj;
    }



    public JSONObject registermakeHttpRequestPost(String s, final String valuefirst, final String valuelast, final String valuedate, final String valueemail, final String valuepassword, final String valuephone, final String valuenation, final String valuestate, String password, String passwd, String phone, String mobile, String nationality, String nationality1, String state, String states) {

//        new Thread(new Runnable() {
//            @Override
//            public void run() {

//                marjuhanaViewDelgates.activityStarted();
        String result = "";
        BufferedReader reader=null;
        try
        {
            String data = URLEncoder.encode("first_name", "UTF-8")
                    + "=" + URLEncoder.encode(valuefirst,  "UTF-8");
            data += "&" + URLEncoder.encode("last_name", "UTF-8")
                    + "=" + URLEncoder.encode(valuelast,  "UTF-8");
            data += "&" + URLEncoder.encode("date_of_birth", "UTF-8")
                    + "=" + URLEncoder.encode(valuedate,  "UTF-8");
            data += "&" + URLEncoder.encode("email_id", "UTF-8")
                    + "=" + URLEncoder.encode(valueemail,  "UTF-8");
            data += "&" + URLEncoder.encode("password", "UTF-8")
                    + "=" + URLEncoder.encode(valuepassword,  "UTF-8");
            data += "&" + URLEncoder.encode("phone", "UTF-8")
                    + "=" + URLEncoder.encode(valuephone,  "UTF-8");
            data += "&" + URLEncoder.encode("nationality", "UTF-8")
                    + "=" + URLEncoder.encode(valuenation,  "UTF-8");
            data += "&" + URLEncoder.encode("state", "UTF-8")
                    + "=" + URLEncoder.encode(valuestate,  "UTF-8");
            // Defined URL  where to send data
            URL url = new URL("http://tecriti.com/soccer-jumbo/webservice/register-user");
            // Send POST data request
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
//                    URLConnection conn = url.openConnection();
            conn.setDoOutput(true);
            OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
            wr.write(data);
            wr.flush();
            // Get the server response
            int responseCode = conn.getResponseCode();
            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line = null;

            // Read Server Response
            while((line = reader.readLine()) != null)
            {
                // Append server response in string
                sb.append(line + "\n");
            }
            json = sb.toString();
            System.out.println("@@@@JSON@@#####"+json);
            // User user = UserParser.parseLoginDetails(result);;
//                    if(user.getUserStatus() != null && user.getUserStatus().equalsIgnoreCase("1")){
//
//
//                    }else {
//
//                    }
            jObj = new JSONObject(json);
        }
        catch(Exception ex)
        {

            ex.printStackTrace();
            Log.e("Buffer Error", "Error converting result " + ex.toString());
        }
        finally
        {
            try
            {
                reader.close();
            }
            catch(Exception ex) {

            }
        }

        // return JSON String
        return jObj;
    }

    public void postDataWithImage(HashMap<String, String> parameters, String methodName, File imageFile) throws IOException {

        final StringBuilder apiUrl = new StringBuilder();
        apiUrl.append("http://tecriti.com/CriticalMind/webservice/visitor-send-image");
        apiUrl.append(methodName);


        RequestParams params = new RequestParams(parameters);
        params.put("mail_img ",imageFile,"image/png");
       // params.put("profile_pic",imageFile,"image/jpg");

        client.post(apiUrl.toString(), params, new AsyncHttpResponseHandler()
        {
            @Override
            public void onSuccess(int statusCode, cz.msebera.android.httpclient.Header[] headers, byte[] responseBody) {
                String serverResponse = new String(responseBody);
                Log.i("!!!!!!!!", serverResponse);
                System.out.println("SUCCESS2222222 "+serverResponse);
            }

            @Override
            public void onFailure(int statusCode, cz.msebera.android.httpclient.Header[] headers, byte[] responseBody, Throwable error) {
                Log.d("##########","@@@@@@@@@");

            }

           /* @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {

                String serverResponse = new String(responseBody);
                Log.i(TAG, serverResponse);
               // bluRaDelegate.serverResponseData(serverResponse);

            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {

            }*/


        });

    }

    public JSONArray postJSONFromUrl(final String url) {

        // Making HTTP request
        try {
            // Construct the client and the HTTP request.
          DefaultHttpClient httpClient = new DefaultHttpClient();
//            HttpGet httpGet = new HttpGet(url);
//
//            HttpResponse httpResponse = httpClient.execute(httpGet);
//            HttpEntity httpEntity = httpResponse.getEntity();
//            is = httpEntity.getContent();
            HttpPost httpPost = new HttpPost(url);

            // Execute the POST request and store the response locally.
            HttpResponse httpResponse = httpClient.execute((HttpUriRequest) httpPost);
            // Extract data from the response.
            HttpEntity httpEntity = httpResponse.getEntity();
            // Open an inputStream with the data content.
            is = httpEntity.getContent();

        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        } catch (ClientProtocolException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            // Create a BufferedReader to parse through the inputStream.
            BufferedReader reader = new BufferedReader(new InputStreamReader(
                    is, "UTF-8"), 8);
            // Declare a string builder to help with the parsing.
            StringBuilder sb = new StringBuilder();
            // Declare a string to store the JSON object data in string form.
            String line = null;

            // Build the string until null.
            while ((line = reader.readLine()) != null) {
                sb.append(line + "\n");
            }

            // Close the input stream.
            is.close();
            // Convert the string builder data to an actual string.
            json = sb.toString();
        } catch (Exception e) {
            Log.e("Buffer Error", "Error converting result " + e.toString());
        }

        // Try to parse the string to a JSON object
        try {
            Log.e("json1", json);
            //jObj = new JSONObject(json);
            jsonArray=new JSONArray(json);
        } catch (JSONException e) {
            Log.e("JSON Parser", "Error parsing data " + e.toString());
        }


        return jsonArray;

    }


}

