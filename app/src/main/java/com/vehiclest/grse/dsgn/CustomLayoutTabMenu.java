package com.vehiclest.grse.dsgn;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.LinearLayout;

public class CustomLayoutTabMenu extends LinearLayout {

    private boolean isEnabled = true;
    private int gdDefault;
    private int gdClicked;

    public CustomLayoutTabMenu(Context context) {
        super(context);
        initThemeColor();
    }

    public CustomLayoutTabMenu(Context context, AttributeSet attrs) {
        super(context, attrs);
        initThemeColor();
    }

    public CustomLayoutTabMenu(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initThemeColor();
    }

    private int getThemePrimaryColorDark(Context context) {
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

    void initThemeColor() {
        super.setClickable(true);
        gdDefault = Color.TRANSPARENT;
        gdClicked = getThemePrimaryColorDark(getContext());
    }

    @Override
    protected void onAttachedToWindow() {

    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (isEnabled) {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    setBackgroundColor(gdClicked);
                    break;
                case MotionEvent.ACTION_UP:
                    setBackgroundColor(gdDefault);
                    break;
                case MotionEvent.ACTION_OUTSIDE:
                    setBackgroundColor(gdDefault);
                    break;
                case MotionEvent.ACTION_CANCEL:
                    setBackgroundColor(gdDefault);
                    break;
            }
        }
        return super.onTouchEvent(event);
    }

    @Override
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        if (enabled) {
            setAlpha(1F);
            isEnabled = true;
        } else {
            setAlpha(0.4F);
            isEnabled = false;
        }
    }
}
