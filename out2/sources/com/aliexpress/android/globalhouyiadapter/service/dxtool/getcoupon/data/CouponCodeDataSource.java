package com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.IGetCouponBuffett;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.marketing.pojo.PromotionBaseResult;
import java.util.Iterator;
import java.util.Queue;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\n\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0016\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eJ\u0010\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeDataSource;", InitSecurityBridge.BLANK_STRING, "()V", "getCouponSource", InitSecurityBridge.BLANK_STRING, "validCouponList", "Lcom/alibaba/fastjson/JSONArray;", "getValidCouponArray", "jsonObject", "Lcom/alibaba/fastjson/JSONObject;", "getValidOpenCouponArray", "isAllCouponCodeSuccess", InitSecurityBridge.BLANK_STRING, "results", "Ljava/util/Queue;", "Lcom/aliexpress/component/marketing/pojo/PromotionBaseResult;", "isNeedOpenWallet", "walletStatus", "global-houyi-adapter-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CouponCodeDataSource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final CouponCodeDataSource INSTANCE = new CouponCodeDataSource();

    private CouponCodeDataSource() {
    }

    @NotNull
    public final String getCouponSource(@NotNull JSONArray validCouponList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1309218236")) {
            return (String) iSurgeon.surgeon$dispatch("1309218236", new Object[]{this, validCouponList});
        }
        i.f(validCouponList, "validCouponList");
        if (validCouponList.isEmpty()) {
            return IGetCouponBuffett.AcquireCouponSource.SOURCE_AEUMP;
        }
        Object obj = validCouponList.get(0);
        if (obj != null) {
            return i.a(((JSONObject) obj).get("couponSource"), IGetCouponBuffett.AcquireCouponSource.SOURCE_BUFFET) ? IGetCouponBuffett.AcquireCouponSource.SOURCE_BUFFET : IGetCouponBuffett.AcquireCouponSource.SOURCE_AEUMP;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
    }

    @NotNull
    public final JSONArray getValidCouponArray(@Nullable JSONObject jsonObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-369962124")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("-369962124", new Object[]{this, jsonObject});
        }
        JSONArray jSONArray = new JSONArray();
        if (jsonObject != null && jsonObject.containsKey("couponList")) {
            Object obj = jsonObject.get("couponList");
            JSONArray jSONArray2 = obj instanceof JSONArray ? (JSONArray) obj : null;
            if (jSONArray2 != null) {
                for (Object obj2 : jSONArray2) {
                    JSONObject jSONObject = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                    if (!(jSONObject == null ? false : i.a(jSONObject.get(CouponCodeRepository.VIEW_FIELDS_GET_COUPON_SUCCESS), Boolean.TRUE))) {
                        jSONArray.add(obj2);
                    }
                }
            }
        }
        return jSONArray;
    }

    @NotNull
    public final JSONArray getValidOpenCouponArray(@Nullable JSONObject jsonObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1635146334")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("1635146334", new Object[]{this, jsonObject});
        }
        JSONArray jSONArray = new JSONArray();
        if (jsonObject != null && jsonObject.containsKey("openCodeList")) {
            Object obj = jsonObject.get("openCodeList");
            JSONArray jSONArray2 = obj instanceof JSONArray ? (JSONArray) obj : null;
            if (jSONArray2 != null) {
                for (Object obj2 : jSONArray2) {
                    JSONObject jSONObject = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                    if (!"true".equals(jSONObject == null ? null : jSONObject.get("isCouponGetSuccess"))) {
                        jSONArray.add(obj2);
                    }
                }
            }
        }
        return jSONArray;
    }

    public final boolean isAllCouponCodeSuccess(@Nullable Queue<PromotionBaseResult> results) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "36928662")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("36928662", new Object[]{this, results})).booleanValue();
        }
        if (results == null || results.size() <= 0) {
            return false;
        }
        Iterator<PromotionBaseResult> it = results.iterator();
        while (it.hasNext()) {
            if (!it.next().resultFlag) {
                return false;
            }
        }
        return true;
    }

    public final boolean isNeedOpenWallet(@Nullable Object walletStatus) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1031887572")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1031887572", new Object[]{this, walletStatus})).booleanValue();
        }
        return i.a(walletStatus == null ? null : walletStatus.toString(), "0");
    }
}
