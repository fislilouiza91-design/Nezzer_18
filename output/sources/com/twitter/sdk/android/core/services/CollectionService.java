package com.twitter.sdk.android.core.services;

import com.taobao.message.ripple.constant.RippleMonitorConstants;
import retrofit2.b;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface CollectionService {
    @GET("/1.1/collections/entries.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    b<Object> collection(@Query("id") String str, @Query(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT) Integer num, @Query("max_position") Long l12, @Query("min_position") Long l13);
}
