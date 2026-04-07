package com.vehiclest.grse;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AnticipateInterpolator;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.vehiclest.grse.adp.AdpListReviews;
import com.vehiclest.grse.beans.models.ReviewRequestModel;
import com.vehiclest.grse.beans.models.UserModel;
import com.vehiclest.grse.beans.responsemodel.ReviewResponseModel;
import com.vehiclest.grse.database.TinyDB;
import com.vehiclest.grse.network.ApiClient;
import com.vehiclest.grse.network.ApiInterface;
import com.vehiclest.grse.utils.LoadingScreen;
import com.vehiclest.grse.utils.SharedPrefHelper;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ReviewAct extends AppCompatActivity {

    private LoadingScreen loadingScreen;
    private ArrayList<ReviewInfo> dataReviewInfo;
    private AdpListReviews adapterReview;
    private String vendorID;
    SharedPreferences pref;
    Gson gson;
    private String bidID;
    private RelativeLayout reviewConatiner;
    private RelativeLayout sib_container;
    private ImageButton listClose;
    private boolean L_Menu_dowm = true;
    private TextView mtoolTitle;
    ApiInterface apiInterface;
    private RatingBar ratingBar;
    private EditText comments;
    TinyDB tinyDB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
       // ThemeManager.onActivityCreateSetTheme(this);
        setContentView(R.layout.activity_review);

        tinyDB= new TinyDB(getApplicationContext());
        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.KITKAT) {
            //  getSupportActionBar().hide();
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS,
                    WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
            (findViewById(R.id.ID_status_bar)).setVisibility(View.VISIBLE);
        }
        gson = new Gson();
        apiInterface = ApiClient.getClient().create(ApiInterface.class);
        mtoolTitle = (TextView) findViewById(R.id.ID_title_tool_bar);
        mtoolTitle.setText("Review");

        loadingScreen = new LoadingScreen(ReviewAct.this, (ViewGroup) getWindow().getDecorView().getRootView());
        Intent intent = getIntent();
        vendorID = intent.getStringExtra("vendorID");
        bidID = intent.getStringExtra("bidID");



        listClose = (ImageButton) findViewById(R.id.ID_Review_List_Close);

        reviewConatiner = (RelativeLayout) findViewById(R.id.ID_List_Review_Container);
        reviewConatiner.animate().translationY(600).setDuration(400).setInterpolator(new AnticipateInterpolator()).start();

        ratingBar = (RatingBar) findViewById(R.id.ID_Rating_Bar);
        comments = (EditText) findViewById(R.id.ID_Rating_Comments);
        final CustomButton submit = (CustomButton) findViewById(R.id.ID_Rating_Submit);
        listClose.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == MotionEvent.ACTION_DOWN) {
                    checkMenuSlide();
                    return true;
                }
                return true;
            }
        });

        RecyclerView rv_reviews = (RecyclerView) findViewById(R.id.ID_rv_List_reviews);

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (ratingBar.getRating() == 0) {
                    Toast.makeText(ReviewAct.this, "Please Set a rating", Toast.LENGTH_SHORT).show();
                    return;
                }

                submitUserReview();

            }
        });

        RecyclerView.LayoutManager layoutManager1 = new LinearLayoutManager(ReviewAct.this);
        rv_reviews.setLayoutManager(layoutManager1);
        rv_reviews.setItemAnimator(new DefaultItemAnimator());
        dataReviewInfo = new ArrayList<>();
        adapterReview = new AdpListReviews(getApplicationContext(), dataReviewInfo);
        rv_reviews.setAdapter(adapterReview);
      //  getReviews(vendorID);

    }

    private void checkMenuSlide() {
        if (L_Menu_dowm) {
            L_Menu_dowm = false;
            listClose.setImageResource(R.drawable.ic_down);
            reviewConatiner.animate().translationY(50).setDuration(300).setInterpolator(new AnticipateInterpolator()).start();

        } else {
            L_Menu_dowm = true;
            reviewConatiner.animate().translationY(600).setDuration(300).setInterpolator(new AnticipateInterpolator()).start();
            listClose.setImageResource(R.drawable.ic_up);
        }
    }




//    private void submitUserReview(String bidID, String vendorID, int rating, String comments) {
//
//        ReviewArgs args = new ReviewArgs();
//        args.UserID = ServiceReqHandler.UserID;
//        args.BidID = bidID;
//        args.VendorID = vendorID;
//        args.Rating = rating;
//        args.Text = comments;
//        try {
//            ServiceReqHandler.submitReview(ReviewAct.this, args, new Handler(new Handler.Callback() {
//                @Override
//                public boolean handleMessage(Message msg) {
//                    Log.d("ReviewSubmitResult", "" + msg);
//                    try {
//                        if (msg != null && msg.obj != null) {
//                            String jsonStr = (String) msg.obj;
//                            ObjectInfo result = new Gson().fromJson(jsonStr, ObjectInfo.class);
//                            if (result != null) {
//                                if (result.ID != null) {
//                                    new VSTDialogs(ReviewAct.this, (ViewGroup) getWindow().getDecorView().getRootView()).showInformation("Trip Rating", "Thank you for your feedback", new LstnInfoDialog() {
//                                        @Override
//                                        public void onProceed() {
//                                            finish();
//                                        }
//                                    });
//                                }
//                                return true;
//                            }
//                        }
//                    } catch (Exception ex) {
//                        Log.e("ReviewSubmitResult", "error " + ex);
//                    } finally {
//                        loadingScreen.cancelLoading(null);
//                    }
//                    //  Toast.makeText(ListVehiclesAct.this, "Error", Toast.LENGTH_SHORT).show();
//                    return false;
//                }
//            }));
//        } catch (Exception ex) {
//
//            loadingScreen.cancelLoading(null);
//        }
//
//    }



    private void submitUserReview() {

        pref = getApplicationContext().getSharedPreferences("Grse", MODE_PRIVATE);
        String user = pref.getString(AppConstants.USERF, "");
        final UserModel userModel = gson.fromJson(user, UserModel.class);

        ReviewRequestModel reviewRequestModel=new ReviewRequestModel();
        reviewRequestModel.setUserId(userModel.getId());
        reviewRequestModel.setVendorId(vendorID);
        reviewRequestModel.setRating((float) ratingBar.getRating());
        reviewRequestModel.setText(comments.getText().toString());

        Log.e("REVIEWWWW",new Gson().toJson(reviewRequestModel));



        Call<ReviewResponseModel> call = apiInterface.getReview(reviewRequestModel);
        call.enqueue(new Callback<ReviewResponseModel>() {
            @Override
            public void onResponse(Call<ReviewResponseModel> call, Response<ReviewResponseModel> response) {

                if (response.body() != null) {
                    SharedPrefHelper.getInstance(getApplicationContext()).setIsReviewed(true);

                        Intent intent1=new Intent(ReviewAct.this,MainActivity.class);
                        startActivity(intent1);
                        finish();

                    SharedPrefHelper.getInstance(getApplicationContext()).setIsNotified(false);

                    // Toast.makeText(ReviewAct.this,response.body().getMessage(), Toast.LENGTH_SHORT).show();
//                    }

                } else {

                    //     showMessage(response.body().getMessage()+"");
                }
            }
            // }

            @Override
            public void onFailure(Call<ReviewResponseModel> call, Throwable t) {
                // Log error here since request failed
                // Toast.makeText(getApplicationContext(), GlobalConstants.NO_INTERNET, Toast.LENGTH_LONG);
//                Log.e(TAG, t.toString());
            }
        });
    }

    @Override
    public void onBackPressed() {
//        if (!L_Menu_dowm) {
//            checkMenuSlide();
//        } else {
//            super.onBackPressed();
//        }



    }
}
