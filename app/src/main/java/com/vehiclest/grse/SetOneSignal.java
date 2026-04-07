package com.vehiclest.grse;

import android.content.Context;
import android.util.Log;

import com.onesignal.OSNotification;
import com.onesignal.OneSignal;
import com.onesignal.OneSignal.NotificationReceivedHandler;

import org.json.JSONObject;

public class SetOneSignal {

    public static final int START = 0;
    public static final int STOP = 1;

    static SetOneSignal oneSignalInstance;
    Context mContext;
    NotificationListner notificationListner;

    public SetOneSignal(Context context) {
        mContext = context;

    }

    public static SetOneSignal getInstance(Context context) {

        if (oneSignalInstance == null) {
            oneSignalInstance = new SetOneSignal(context);
        }

        return oneSignalInstance;
    }

    public void setListner(NotificationListner notificationListner) {
//        if (this.notificationListner == null) {
            this.notificationListner = notificationListner;
//        }
    }

    public void removeListner() {
        if (this.notificationListner != null) {
            this.notificationListner = null;
        }
    }

    public synchronized void initOneSignal() {

        OneSignal.startInit(mContext)
                .setNotificationReceivedHandler(new NotificationReceivedHandler() {
                    @Override
                    public void notificationReceived(OSNotification notification) {

                        //   Toast.makeText(mContext, "Notification Recieved", Toast.LENGTH_SHORT).show();
//                        try {
//                            String count = SharedPrefHelper.getInstance(mContext).getData("UNREAD_BIDS");
//                            if (count == null || count == "") {
//                                count = "0";
//                            }
//                            SharedPrefHelper.getInstance(mContext).setData("UNREAD_BIDS", Integer.toString(Integer.parseInt(count.trim()) + 1));
//                        } catch (Exception ex) {
//                        }

                        JSONObject additionalData = notification.payload.additionalData;
                        if (additionalData.has("data") == true) {
                            try {
                                final String data = additionalData.getString("data");
                                final String msg = notification.payload.body;

                                if (data != null && data.trim().length() > 0) {
                                    Log.d("DATA****", "" + notification.payload.body);
                                    if (notificationListner != null) {
                                        notificationListner.onNotificationReceived(data);
                                    }
//                                    Toast.makeText(mContext, "Success", Toast.LENGTH_SHORT).show();
                                }

                            } catch (Exception e) {
                                e.printStackTrace();
                            }

                        }

                    }
                })
                .inFocusDisplaying(OneSignal.OSInFocusDisplayOption.None)
                .init();

    }



    public interface NotificationListner {
        void onNotificationReceived(String data);
    }


}
