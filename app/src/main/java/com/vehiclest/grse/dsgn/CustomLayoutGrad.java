package com.vehiclest.grse.dsgn;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.LinearLayout;

public class CustomLayoutGrad extends LinearLayout {

    private GradientDrawable gdDefault;

    public CustomLayoutGrad(Context context) {
        super(context);
        initThemeColor();
    }

    public CustomLayoutGrad(Context context, AttributeSet attrs) {
        super(context, attrs);
        initThemeColor();
    }

    public CustomLayoutGrad(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initThemeColor();
    }

    private static int getThemePrimaryColorDark(Context context) {
        int colorAttr;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            colorAttr = android.R.attr.colorPrimaryDark;
        } else {
            //Get colorAccent defined for AppCompat
            colorAttr = context.getResources().getIdentifier("colorPrimaryDark", "attr", context.getPackageName());
        }
        TypedValue outValue = new TypedValue();
        context.getTheme().resolveAttribute(colorAttr, outValue, true);
        return outValue.data;
    }

    private static int getThemePrimaryColor(Context context) {
        int colorAttr;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            colorAttr = android.R.attr.colorPrimary;
        } else {
            //Get colorAccent defined for AppCompat
            colorAttr = context.getResources().getIdentifier("colorPrimary", "attr", context.getPackageName());
        }
        TypedValue outValue = new TypedValue();
        context.getTheme().resolveAttribute(colorAttr, outValue, true);
        return outValue.data;
    }

    void initThemeColor() {
        gdDefault = new GradientDrawable();
        int[] colors = new int[]{getThemePrimaryColorDark(getContext()), getThemePrimaryColor(getContext()), getThemePrimaryColor(getContext())};
        gdDefault.setColors(colors);
        gdDefault.setCornerRadius(0);
        gdDefault.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        gdDefault.setGradientType(GradientDrawable.LINEAR_GRADIENT);
    }

    @Override
    protected void onAttachedToWindow() {
        setBackground(gdDefault);
    }
}
