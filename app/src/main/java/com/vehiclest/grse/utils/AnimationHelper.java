package com.vehiclest.grse.utils;

import android.animation.Animator;
import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.TranslateAnimation;

/**
 * Created by pc 1 on 03-Apr-17.
 */
public class AnimationHelper {
    private static AnimationHelper ourInstance;
    private Context mContext;

    private AnimationHelper(Context context) {
        mContext = context;
    }

    public static AnimationHelper getInstance(Context context) {
        if (ourInstance == null) {
            ourInstance = new AnimationHelper(context);
        }
        return ourInstance;
    }

    public static float pixelsToSp(Context context, float px) {
        float scaledDensity = context.getResources().getDisplayMetrics().scaledDensity;
        return px / scaledDensity;
    }

    public static void animateMapMarkerUp(View view) {
        view.animate().translationY(-250).setDuration(200).setInterpolator(new AccelerateInterpolator()).setListener(null).start();
    }

    public static void animateMapMarkerDown(View view, final AnimationCompleteListner completeListner) {

        view.animate().translationY(0).setDuration(400).setInterpolator(new AnticipateInterpolator()).setListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(Animator animation) {

            }

            @Override
            public void onAnimationEnd(Animator animation) {
                completeListner.onComplete();
            }

            @Override
            public void onAnimationCancel(Animator animation) {

            }

            @Override
            public void onAnimationRepeat(Animator animation) {

            }
        }).start();
    }

    public void animateMenu(View view) {
        view.measure(View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED);
        int width = view.getMeasuredWidth();
        float width1 = pxToDp(width);
        Log.e("Width: ", "" + width);
        Log.e("Width1: ", "" + width1);
        TranslateAnimation animation = new TranslateAnimation(0.0f, -width1, 0.0f, 0.0f);
        animation.setDuration(1700);
        animation.setInterpolator(new AnticipateInterpolator());
        animation.setRepeatCount(1);
        animation.setRepeatMode(Animation.REVERSE);
        view.startAnimation(animation);
    }

    public int pxToDp(int px) {
        DisplayMetrics displayMetrics = mContext.getResources().getDisplayMetrics();
        return Math.round(px / (displayMetrics.xdpi / DisplayMetrics.DENSITY_DEFAULT));
    }

    public interface AnimationCompleteListner {
        void onComplete();
    }
}
