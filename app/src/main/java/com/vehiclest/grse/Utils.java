package com.vehiclest.grse;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;

import java.util.ArrayList;

/**
 * Created by user1 on 23-07-2018.
 */

public class Utils {
    public static int DialogCount = 0;

    /*----- Hide the system status bar -----*/
    public static void hideStatusBar(final Window window) {
        try {
            if (Build.VERSION.SDK_INT < 16) {
                window.setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                        WindowManager.LayoutParams.FLAG_FULLSCREEN);
            } else {
                View decorView = window.getDecorView();
                int uiOptions = View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION // hide nav bar
                        | View.SYSTEM_UI_FLAG_FULLSCREEN // hide status bar
                        | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY;
                decorView.setSystemUiVisibility(uiOptions);
                decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() {
                    @Override
                    public void onSystemUiVisibilityChange(int visibility) {
                        hideStatusBar(window);
                    }
                });
            }
        } catch (Exception ex) {
        }
    }

    /*----- Create Popup Window -----*/
    public static Dialog createPopupDialog(final Context context, final int layout, boolean alignTop) {
        final Dialog dialog = new Dialog(context);
        try {
            /*----- Aligning the dialog in top -----*/
            if (alignTop) {
                Window window = dialog.getWindow();
                WindowManager.LayoutParams wlp = window.getAttributes();
                wlp.y = 25;
                wlp.gravity = Gravity.TOP;
                window.setAttributes(wlp);
            }

            /*----- Setting dialog width and height based content view -----*/
            ViewGroup.LayoutParams params = new ActionBar.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            View view = ((LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE)).inflate(layout, null, false);

            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setContentView(view, params);
            dialog.setCancelable(false);
            dialog.setCanceledOnTouchOutside(false);
            dialog.show();
            Utils.hideStatusBar(dialog.getWindow());

            Utils.DialogCount++;
            Log.v("DialogCount",""+Utils.DialogCount);
            dialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
                @Override
                public void onDismiss(DialogInterface dialog) {
                    try {
                        Utils.DialogCount--;
                        Log.v("DialogCount",""+Utils.DialogCount);
                        Utils.hideStatusBar((TrackDriverActivity) context);
                    } catch (Exception ex) {
                    }
                }
            });
        } catch (Exception ex) {
        }
        return dialog;
    }

    /*----- Hide the system status bar -----*/
    public static void hideStatusBar(Activity activity) {
        try {
            hideStatusBar(activity.getWindow());
        } catch (Exception ex) {
        }
    }

    /*----- Find all child views -----*/
    public static ArrayList<View> findViews(Context context, View view) {
        ArrayList<View> views = new ArrayList<View>();
        try {
            if (view instanceof ViewGroup) {
                ViewGroup viewgroup = (ViewGroup) view;
                for (int i = 0; i < viewgroup.getChildCount(); i++) {
                    View child = viewgroup.getChildAt(i);
                    views.addAll(findViews(context, child));
                }
            } else {
                views.add(view);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return views;
    }
}
