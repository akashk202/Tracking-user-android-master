package com.vehiclest.grse.utils;

import android.util.Log;

import com.google.gson.Gson;
import com.onesignal.NotificationExtenderService;
import com.onesignal.OSNotificationReceivedResult;
import com.vehiclest.grse.beans.models.NotificationModel;

import org.json.JSONObject;

public class NotificationExtenderBareBonesExample extends NotificationExtenderService {
   NotificationModel notificationModel;

   @Override
   protected boolean onNotificationProcessing(OSNotificationReceivedResult receivedResult) {
       // Read properties from result.

      JSONObject additionalData = receivedResult.payload.additionalData;
      System.out.println("GGGGGGGGGGGGGGG");
      System.out.println("GGGGGGGGGGGGGGG" +additionalData);

      if (additionalData.has("data") == true) {
         try {
            final String data = additionalData.getString("data");
            final String msg = receivedResult.payload.body;

            Log.d("SignalPayLoad", "" + data);
            String notificationJasion = null;
            notificationJasion = data.toString();

            notificationModel = new Gson().fromJson(notificationJasion, NotificationModel.class);
            Log.v("SCGEDULEDDD", notificationJasion);
            if (notificationModel.getMessage().equals("Hi Your trip is stopped.")){
               SharedPrefHelper.getInstance(NotificationExtenderBareBonesExample.this).setIsNotified(true);
            }





            if (data != null && data.trim().length() > 0) {
               Log.d("DATA****", "" + receivedResult.payload.body);
               if (receivedResult != null) {

               }
//
            }

         } catch (Exception e) {
            e.printStackTrace();
         }

      }
      // Return true to stop the notification from displaying.
      return false;
   }
}