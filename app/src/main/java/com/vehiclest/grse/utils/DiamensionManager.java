package com.vehiclest.grse.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;

/**
 * Created by pc 1 on 08-Apr-17.
 */
public class DiamensionManager {
    private static DiamensionManager ourInstance;
    Context mContext;

    private DiamensionManager(Context context) {
        mContext = context;
    }

    public static DiamensionManager getInstance(Context context) {
        if (ourInstance == null) {
            ourInstance = new DiamensionManager(context);
        }
        return ourInstance;
    }

    public float convertDpToPixel(float dp) {
        Resources resources = mContext.getResources();
        DisplayMetrics metrics = resources.getDisplayMetrics();
        float px = dp * ((float) metrics.densityDpi / DisplayMetrics.DENSITY_DEFAULT);
        return px;
    }

    public int getHeight(Activity context) {
        Display display = context.getWindowManager().getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        int width = size.x;
        int height = size.y;
        return height;
    }

    public int getWidth(Activity context) {
        Display display = context.getWindowManager().getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        int width = size.x;
        int height = size.y;
        return width;
    }
}
