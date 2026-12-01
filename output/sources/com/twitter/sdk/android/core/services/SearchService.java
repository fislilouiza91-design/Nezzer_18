package com.twitter.sdk.android.core.services;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import com.twitter.sdk.android.core.services.params.Geocode;
import retrofit2.b;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface SearchService {
    @GET("/1.1/search/tweets.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    b<Object> tweets(@Query("q") String str, @Query(encoded = true, value = "geocode") Geocode geocode, @Query(CommonConstant.ReqAccessTokenParam.LANGUAGE_LABEL) String str2, @Query("locale") String str3, @Query("result_type") String str4, @Query(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT) Integer num, @Query("until") String str5, @Query("since_id") Long l12, @Query("max_id") Long l13, @Query("include_entities") Boolean bool);
}
