package com.vehiclest.grse.network;

import com.vehiclest.grse.beans.base.BaseResponseModel;
import com.vehiclest.grse.beans.models.CabBookModel;
import com.vehiclest.grse.beans.models.ForgetPasswordModel;
import com.vehiclest.grse.beans.models.HomeModel;
import com.vehiclest.grse.beans.models.HomePickDropModel;
import com.vehiclest.grse.beans.models.IdModel;
import com.vehiclest.grse.beans.models.LoginModel;
import com.vehiclest.grse.beans.models.PlayerIdArgs;
import com.vehiclest.grse.beans.models.ReviewRequestModel;
import com.vehiclest.grse.beans.models.ShowOnline;
import com.vehiclest.grse.beans.models.TrackRequestModel;
import com.vehiclest.grse.beans.models.TrackResponseModel;
import com.vehiclest.grse.beans.models.TripListRequestModel;
import com.vehiclest.grse.beans.models.UserListResponseModel;
import com.vehiclest.grse.beans.models.location;
import com.vehiclest.grse.beans.models.scheduledTrip;
import com.vehiclest.grse.beans.requestmodel.ChangePasswordRequestModel;
import com.vehiclest.grse.beans.requestmodel.EmergencyRequestModel;
import com.vehiclest.grse.beans.requestmodel.HomePickExceptionRequestModel;
import com.vehiclest.grse.beans.requestmodel.OfficialCancelRequestModel;
import com.vehiclest.grse.beans.requestmodel.ScheduleCancelRequestModel;
import com.vehiclest.grse.beans.requestmodel.TripHistoryRequestModel;
import com.vehiclest.grse.beans.responsemodel.CabBookResponseModel;
import com.vehiclest.grse.beans.responsemodel.CabListResponseModel;
import com.vehiclest.grse.beans.responsemodel.ChangePasswordResponseModel;
import com.vehiclest.grse.beans.responsemodel.EmergencyResponseModel;
import com.vehiclest.grse.beans.responsemodel.ForgetPasswordResponseModel;
import com.vehiclest.grse.beans.responsemodel.HomePickDropResponseModel;
import com.vehiclest.grse.beans.responsemodel.HomePickExceptionResponseModel;
import com.vehiclest.grse.beans.responsemodel.HomePickResponseModel;
import com.vehiclest.grse.beans.responsemodel.HomeResponseModel;
import com.vehiclest.grse.beans.responsemodel.LoginResponseModel;
import com.vehiclest.grse.beans.responsemodel.OfficialCancelResponseModel;
import com.vehiclest.grse.beans.responsemodel.OfficialResponseModel;
import com.vehiclest.grse.beans.responsemodel.ReviewResponseModel;
import com.vehiclest.grse.beans.responsemodel.ScheduleCancelResponseModel;
import com.vehiclest.grse.beans.responsemodel.ScheduleTripResponseModel;
import com.vehiclest.grse.beans.responsemodel.ServerDateResponseModel;
import com.vehiclest.grse.beans.responsemodel.ShowOnlineResponseModel;
import com.vehiclest.grse.beans.responsemodel.TripHistoryResponseModel;
import com.vehiclest.grse.beans.responsemodel.UpcomingResponseModel;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * Created by user1 on 21-05-2018.
 */

public interface ApiInterface {
    @POST("/api/UserAppData/onlineTaxi")
    Call<ShowOnlineResponseModel> getOnlineVehicles(@Body ShowOnline showOnline);
    @POST("/api/UserAppData/userFireBaseky")
    Call<BaseResponseModel> getPlayerID(@Body PlayerIdArgs playerIdArgs);
    @POST("/api/UserAppData/cabBook")
    Call<CabBookResponseModel> getCab(@Body CabBookModel cabBookModel);
    @POST("/api/LoginData/login")
    Call<LoginResponseModel> getLogin(@Body LoginModel loginModel);
    @POST("/api/LoginData/changePassword")
    Call<ChangePasswordResponseModel> getChangePassword(@Body ChangePasswordRequestModel changePasswordModel);
    @POST("/api/LoginData/forgotPassword")
    Call<ForgetPasswordResponseModel> getForgetPassword(@Body ForgetPasswordModel forgetPasswordModel);
    @POST("/api/UserAppScheduled/Booking")
    Call<ScheduleTripResponseModel> getScheduleTrip(@Body scheduledTrip scheduledTrip);
    @POST("/api/UserAppHomeData/userDataHomepick")
    Call<HomeResponseModel> getDataHome(@Body HomeModel homeModel);
    @POST("/api/UserAppHomeData/updateHomePickup")
    Call<HomePickResponseModel> getHome(@Body HomePickDropModel homePickDropModel);
    @POST("/api/UserAppData/listCab")
    Call<CabListResponseModel> getCabList(@Body location location_from);

    @POST("/api/LoginData/serverDate")
    Call<ServerDateResponseModel> getServerDate();

    @POST("/api/UserAppScheduled/upcoming")
    Call<UpcomingResponseModel> getUpcomingList(@Body IdModel idModel);

    @POST("/api/VendorData/tripUsers")
    Call<UserListResponseModel> getUserList(@Body TripListRequestModel tripListRequestModel);


    @POST("/api/UserAppData/tripHistory")
    Call<TripHistoryResponseModel> getTripHistory(@Body TripHistoryRequestModel tripHistoryRequestModel);

    @POST("/api/UserAppPanic/panic")
    Call<EmergencyResponseModel> alertEmergency(@Body EmergencyRequestModel emergencyRequestModel);

    @POST("/api/UserAppData/vendorTrack")
    Call<TrackResponseModel> getTrackTrip(@Body TrackRequestModel trackRequestModel);

    @POST("/api/UserAppData/upcomingOfficialTrip")
    Call<OfficialResponseModel> getOfficialTrip(@Body IdModel idModel);

    @POST("/api/UserAppData/userTripCancel")
    Call<OfficialCancelResponseModel> getOfficialTripCancel(@Body OfficialCancelRequestModel officialCancelRequestModel);


    @POST("/api/UserAppScheduled/cancelScheduleTrip")
    Call<ScheduleCancelResponseModel> getScheduleTripCancel(@Body ScheduleCancelRequestModel scheduleCancelRequestModel);



    @POST("/api/UserAppData/userRating")
    Call<ReviewResponseModel> getReview(@Body ReviewRequestModel reviewRequestModel);

    @POST("/api/UserAppData/homePickupExceptions")
    Call<HomePickExceptionResponseModel> getHomePickExceptions(@Body HomePickExceptionRequestModel homePickExceptionRequestModel);

    @POST("/api/UserAppHomeData/getUserHomePickupList")
    Call<HomePickDropResponseModel> getHomePickData(@Body HomePickExceptionRequestModel homePickExceptionRequestModel);


}

