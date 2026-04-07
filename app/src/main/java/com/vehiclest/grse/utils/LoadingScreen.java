package com.vehiclest.grse.utils;

import android.content.Context;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;

import com.vehiclest.grse.R;


public class LoadingScreen extends RelativeLayout {

    private final int INITIAL_DUR = 300;//500
    private final int FINAL_DUR = 150;
    private final int TRANS_DUR = 500;
    private final ImageView imageViewPin;
    private final CardView pickLocation;
    private final TextView loadingTitle;
    private final TextView loadingMessage;
    private final RelativeLayout loadingContainer;
    private LoadingListner loadingListner;
    private LoadingLocationListner loadingLocationListner;

    private Context mContext;
    private ViewGroup mRoot;
    private View mChild;
    private int count;
    private boolean stopAnimation = false;
    private RotateAnimation rotate;
    private boolean forceCancel = true;
    private CountDownTimer countDownTimer;
    private boolean canTouch = true;
    private long ENABLE_MANUAL_PICK_DURATION = 3000;

    public LoadingScreen(Context context, ViewGroup root) {
        super(context);
        mContext = context;
        mRoot = root;
        LayoutInflater mInflater = (LayoutInflater) mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        mChild = mInflater.inflate(R.layout.cus_loading_screen, this, true);


        loadingContainer = (RelativeLayout) mChild.findViewById(R.id.Loading_Container);
        loadingTitle = (TextView) mChild.findViewById(R.id.ID_Loading_Title);
        loadingMessage = (TextView) mChild.findViewById(R.id.ID_Loading_Message);
        imageViewPin = (ImageView) mChild.findViewById(R.id.ID_Loading_iv_pin);
        pickLocation = (CardView) mChild.findViewById(R.id.ID_Loading_cv_PickLocation);

        LayoutParams lp = new LayoutParams(
                LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
        lp.addRule(RelativeLayout.ALIGN_PARENT_TOP);


        loadingContainer.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                if (canTouch) {
                    mRoot.removeView(mChild);
                }
            }
        });

    }

    private void showLoading1() {

        try {
            canTouch = false;
            mRoot.addView(mChild);

        } catch (Exception e) {
            // Toast.makeText(mContext, "Already has", Toast.LENGTH_SHORT).show();
        }


    }

    private void showLocationLoading1(LoadingLocationListner loadingListner) {
        canTouch = false;
        if (loadingLocationListner == null) {
            this.loadingLocationListner = loadingListner;
        }
        initTimerFroLocation();
        try {
            mRoot.addView(mChild);
            loadingListner.onLoadingStarted();
            countDownTimer.start();

        } catch (Exception e) {
            // Toast.makeText(mContext, "Already has", Toast.LENGTH_SHORT).show();
        }


    }

    private void initTimerFroLocation() {

        loadingTitle.setVisibility(VISIBLE);
        loadingTitle.setText("Waiting for location...");

        if (countDownTimer == null) {
            countDownTimer = new CountDownTimer(ENABLE_MANUAL_PICK_DURATION, 1000) {
                @Override
                public void onTick(long millisUntilFinished) {
                    long sec = millisUntilFinished / 1000;
                    if (sec == 1) {
                        displayManualPick();
                    }
                }

                @Override
                public void onFinish() {
                    selectedPickManualy();
                }
            };
        }
    }

    private void selectedPickManualy() {

        loadingLocationListner.onManualPickLocation(true);
        loadingTitle.setText("");
        loadingTitle.setVisibility(INVISIBLE);
        loadingMessage.setText("");
        loadingMessage.setVisibility(INVISIBLE);
        pickLocation.setVisibility(INVISIBLE);
        imageViewPin.clearAnimation();
    }

    private void displayManualPick() {
        loadingMessage.setVisibility(VISIBLE);
        loadingMessage.setText("Also you can manually pick a location from map");
        pickLocation.setVisibility(VISIBLE);
        imageViewPin.startAnimation(AnimationUtils.loadAnimation(mContext, R.anim.pulse));
        pickLocation.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedPickManualy();
            }
        });
    }

    private void cancelLocationLoading1() {
        // mRoot.removeView(mChild);


        loadingLocationListner.onManualPickLocation(false);
        loadingTitle.setText("");
        loadingMessage.setText("");
        loadingMessage.setVisibility(INVISIBLE);
        loadingTitle.setVisibility(INVISIBLE);
        pickLocation.setVisibility(INVISIBLE);
        imageViewPin.clearAnimation();
        canTouch = true;
    }

    private void cancelLoading1(LoadingListner loadingListner) {

        if (this.loadingListner == null) {
            this.loadingListner = loadingListner;
        }
        // mRoot.removeView(mChild);


    }




    public void cancelLoadingImediate() {
        canTouch = true;
        try {
            mRoot.removeView(mChild);

        } catch (Exception e) {

        }
    }

    ///////////////////////////////////////////////////////////////////
    public void showLoading() {
        try {
            canTouch = false;
            mRoot.addView(mChild);

        } catch (Exception e) {
            // Toast.makeText(mContext, "Already has", Toast.LENGTH_SHORT).show();
        }
    }



    public void showLocationLoading(LoadingLocationListner loadingListner) {
        canTouch = false;
        if (loadingLocationListner == null) {
            this.loadingLocationListner = loadingListner;
        }
        initTimerFroLocation();
        try {
            mRoot.addView(mChild);
            loadingListner.onLoadingStarted();
            countDownTimer.start();

        } catch (Exception e) {
            // Toast.makeText(mContext, "Already has", Toast.LENGTH_SHORT).show();
        }


    }

    public void cancelLocationLoading() {
        mRoot.removeView(mChild);
        loadingLocationListner.onManualPickLocation(false);
        loadingTitle.setText("");
        loadingMessage.setText("");
        loadingMessage.setVisibility(INVISIBLE);
        loadingTitle.setVisibility(INVISIBLE);
        pickLocation.setVisibility(INVISIBLE);
        imageViewPin.clearAnimation();
        canTouch = true;

    }

    public void cancelLoading(LoadingListner loadingListner) {

        if (loadingListner != null) {
            loadingListner.loadingComplete();
        }
        mRoot.removeView(mChild);
        //  stopAnim();

    }

    public interface LoadingListner {
        void loadingComplete();
    }

    public interface LoadingLocationListner {
        void onLoadingStarted();

        void onManualPickLocation(boolean isManual);

    }
}