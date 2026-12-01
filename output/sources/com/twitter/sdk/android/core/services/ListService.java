package com.twitter.sdk.android.core.services;

import com.taobao.message.ripple.constant.RippleMonitorConstants;
import com.twitter.sdk.android.core.models.f;
import java.util.List;
import retrofit2.b;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ListService {
    @GET("/1.1/lists/statuses.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    b<List<f>> statuses(@Query("list_id") Long l12, @Query("slug") String str, @Query("owner_screen_name") String str2, @Query("owner_id") Long l13, @Query("since_id") Long l14, @Query("max_id") Long l15, @Query(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT) Integer num, @Query("include_entities") Boolean bool, @Query("include_rts") Boolean bool2);
}
