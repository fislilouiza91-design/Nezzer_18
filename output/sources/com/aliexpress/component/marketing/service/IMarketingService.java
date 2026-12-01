package com.aliexpress.component.marketing.service;

import android.content.Context;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.component.marketing.pojo.PromotionBaseResult;
import java.util.Queue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class IMarketingService extends c {

    public interface a {
        void handleResult(Queue<PromotionBaseResult> queue);

        void setLoadingStatus(int i12);
    }

    public abstract void getAllCoupons(Context context, JSONObject jSONObject, a aVar);

    public abstract void getSingleCoupon(Context context, JSONObject jSONObject, a aVar);
}
