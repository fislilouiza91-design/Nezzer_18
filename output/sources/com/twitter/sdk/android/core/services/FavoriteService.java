package com.twitter.sdk.android.core.services;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import com.twitter.sdk.android.core.models.f;
import java.util.List;
import retrofit2.b;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface FavoriteService {
    @FormUrlEncoded
    @POST("/1.1/favorites/create.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    b<f> create(@Field("id") Long l12, @Field("include_entities") Boolean bool);

    @FormUrlEncoded
    @POST("/1.1/favorites/destroy.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    b<f> destroy(@Field("id") Long l12, @Field("include_entities") Boolean bool);

    @GET("/1.1/favorites/list.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    b<List<f>> list(@Query("user_id") Long l12, @Query(FirebaseAnalytics.Param.SCREEN_NAME) String str, @Query(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT) Integer num, @Query("since_id") String str2, @Query("max_id") String str3, @Query("include_entities") Boolean bool);
}
