package com.vehiclest.grse.cls;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.vehiclest.grse.CustomButton;
import com.vehiclest.grse.LstnConfirmDialog;
import com.vehiclest.grse.R;
import com.vehiclest.grse.database.TinyDB;


public class VSTDialogs extends RelativeLayout {
    public static int CONFIRMATION = 0;
    public static int INFORMATION = 1;
    public static int WARNING = 2;
    private final long SEC_FROM = 30000;
    private LayoutInflater mInflater;
    LstnConfirmDialog confirmDialogListner;
    public static View mChild;
    public static ViewGroup mRoot;
    private Context mContext;
    private CountDownTimer countDownTimer;
    private TextView countText;

    ImageView imageView;
    String booking_id ;
    Thread thread ;
    public final static int QRcodeWidth = 500 ;
    Bitmap bitmap ;
    TinyDB tinyDB;

    public VSTDialogs(Context context, ViewGroup root) {
        super(context);
        mContext = context;
        mRoot = root;
        mInflater = (LayoutInflater) mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        tinyDB=new TinyDB(mContext);

        LayoutParams lp = new LayoutParams(
                LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
        lp.addRule(RelativeLayout.CENTER_HORIZONTAL, RelativeLayout.CENTER_VERTICAL);

        countDownTimer = new CountDownTimer(SEC_FROM, 1000) {
            public void onTick(long millisUntilFinished) {
                if ((millisUntilFinished / 1000) <= 5) {

                }
            }

            public void onFinish() {
                hideDialog();
            }
        };
    }

    public void showConfirmation(String title, String message, final LstnConfirmDialog confirmDialogListner) {
        this.confirmDialogListner = confirmDialogListner;
        mChild = mInflater.inflate(R.layout.dialog_cus_alert, this, true);
        TextView mTitle = (TextView) mChild.findViewById(R.id.ID_cus_confirm_title);
        mTitle.setText(title);
        TextView mMessage = (TextView) mChild.findViewById(R.id.ID_cus_confirm_msg);
        mMessage.setText(message);
        CustomButton mProceed = (CustomButton) mChild.findViewById(R.id.ID_cus_confirm_yes);
        mProceed.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                hideDialog();
                confirmDialogListner.onProceed();
            }
        });
        Button mCancel = (Button) mChild.findViewById(R.id.ID_cus_confirm_no);
        mCancel.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                hideDialog();
                confirmDialogListner.onCanceled();
            }
        });
        showDialog();
    }


    private void showDialog() {
        try {
            mRoot.addView(mChild);
        } catch (Exception e) {
        }
    }

    private void hideDialog() {

        try {
            mRoot.removeView(mChild);
        } catch (Exception e) {

        }
    }

    public static void removeCurrentChild() {
        try {
            mRoot.removeView(mChild);
        } catch (Exception e) {

        }
    }


}
