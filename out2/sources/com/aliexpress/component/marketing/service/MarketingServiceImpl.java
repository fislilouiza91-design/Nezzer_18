package com.aliexpress.component.marketing.service;

import android.app.Application;
import android.content.Context;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.service.utils.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.TypeCastException;
import sc0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class MarketingServiceImpl extends IMarketingService {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Override // com.aliexpress.component.marketing.service.IMarketingService
    public void getAllCoupons(Context context, JSONObject jSONObject, IMarketingService.a aVar) throws TypeCastException {
        if (jSONObject != null) {
            try {
                if (jSONObject.containsKey("couponList")) {
                    JSONArray jSONArray = jSONObject.getJSONArray("couponList");
                    ArrayList arrayList = new ArrayList(jSONArray.size());
                    for (Object obj : jSONArray) {
                        if (obj instanceof JSONObject) {
                            arrayList.add((JSONObject) obj);
                        }
                    }
                    new d(new WeakReference(context), arrayList, new WeakReference(aVar)).b();
                }
            } catch (Exception e) {
                l.a("MarketingService", "on get all coupons", new Object[]{e});
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Override // com.aliexpress.component.marketing.service.IMarketingService
    public void getSingleCoupon(Context context, JSONObject jSONObject, IMarketingService.a aVar) throws TypeCastException {
        if (jSONObject != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(jSONObject);
            new d(new WeakReference(context), arrayList, new WeakReference(aVar)).b();
        }
    }

    public void init(Application application) {
    }
}
