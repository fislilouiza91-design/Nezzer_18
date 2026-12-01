package com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.presenter;

import aj1.j;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.widget.k;
import cb0.b;
import com.aidc.immortal.a;
import com.alibaba.aliexpress.gundam.ocean.h;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.IGetCouponBuffett;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.ReceiveCouponView;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeRepository;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitPoplayer;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.marketing.pojo.PromotionBaseResult;
import com.aliexpress.service.task.task.BusinessResult;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nonnull;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001f\u0010\u0018J\u000f\u0010 \u001a\u00020\u0012H\u0016¢\u0006\u0004\b \u0010\u001aJ\u000f\u0010!\u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\u001aR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\"R\u001e\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u0016\u0010\f\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010$R\u001c\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/presenter/GetCouponBuffettPresenter;", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/ReceiveCouponView;", "Lcb0/b;", "manager", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "mContext", InitSecurityBridge.BLANK_STRING, "Lcom/alibaba/fastjson/JSONObject;", "coupons", InitSecurityBridge.BLANK_STRING, "walletStatus", "trackData", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/IGetCouponBuffett;", "mCouponView", "<init>", "(Lcb0/b;Ljava/lang/ref/WeakReference;Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/ref/WeakReference;)V", "targetCouponList", "Lkotlin/l;", "sendRequest", "(Ljava/util/List;)V", "Lcom/aliexpress/service/task/task/BusinessResult;", "businessResult", "onBusinessResultImpl", "(Lcom/aliexpress/service/task/task/BusinessResult;)V", "getAllCoupons", "()V", "params", "acquireShoppingCoupon", "(Lcom/alibaba/fastjson/JSONObject;)V", "result", "handleResult", "setLoadingStatus", "recoverLoadingStatus", "Ljava/lang/ref/WeakReference;", "Ljava/util/List;", "Ljava/lang/Object;", "Ljava/util/Queue;", "Lcom/aliexpress/component/marketing/pojo/PromotionBaseResult;", "results", "Ljava/util/Queue;", "Ljava/util/concurrent/atomic/AtomicInteger;", "answerCount", "Ljava/util/concurrent/atomic/AtomicInteger;", InitSecurityBridge.BLANK_STRING, "expectedCount", "I", InitSecurityBridge.BLANK_STRING, "TAG", "Ljava/lang/String;", "global-houyi-adapter-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GetCouponBuffettPresenter implements ReceiveCouponView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final String TAG;

    @NotNull
    private final AtomicInteger answerCount;

    @Nullable
    private final List<JSONObject> coupons;
    private int expectedCount;

    @NotNull
    private final WeakReference<Context> mContext;

    @Nullable
    private final WeakReference<IGetCouponBuffett> mCouponView;

    @NotNull
    private final Queue<PromotionBaseResult> results;

    @Nullable
    private final Object trackData;

    @Nullable
    private final Object walletStatus;

    public GetCouponBuffettPresenter(@Nullable b bVar, @Nonnull @NotNull WeakReference<Context> weakReference, @Nullable List<? extends JSONObject> list, @Nullable Object obj, @Nullable Object obj2, @Nullable WeakReference<IGetCouponBuffett> weakReference2) {
        i.f(weakReference, "mContext");
        this.mContext = weakReference;
        this.coupons = list;
        this.walletStatus = obj;
        this.trackData = obj2;
        this.mCouponView = weakReference2;
        this.results = new ConcurrentLinkedQueue();
        this.answerCount = new AtomicInteger(0);
        this.TAG = "GetCouponBuffettPresenter";
    }

    private final void sendRequest(List<? extends JSONObject> targetCouponList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1562574125")) {
            iSurgeon.surgeon$dispatch("1562574125", new Object[]{this, targetCouponList});
            return;
        }
        for (JSONObject jSONObject : targetCouponList) {
            if (jSONObject != null && jSONObject.containsKey("couponType")) {
                Object obj = jSONObject.get("couponType");
                if (i.a(obj, 6)) {
                    acquireShoppingCoupon(jSONObject);
                } else if (i.a(obj, 7)) {
                    acquireShoppingCoupon(jSONObject);
                } else if (i.a(obj, 8)) {
                    acquireShoppingCoupon(jSONObject);
                } else if (i.a(obj, 9)) {
                    acquireShoppingCoupon(jSONObject);
                }
            }
        }
    }

    @SuppressLint({"CheckResult"})
    public final void acquireShoppingCoupon(@NotNull JSONObject params) {
        String string;
        IGetCouponBuffett iGetCouponBuffett;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1132039537")) {
            iSurgeon.surgeon$dispatch("1132039537", new Object[]{this, params});
            return;
        }
        i.f(params, "params");
        WeakReference<IGetCouponBuffett> weakReference = this.mCouponView;
        if (weakReference != null && (iGetCouponBuffett = weakReference.get()) != null) {
            iGetCouponBuffett.setLoadingStatus(1);
        }
        HashMap map = new HashMap();
        JSONObject jSONObject = params.getJSONObject("buffettParam");
        if (jSONObject != null && !jSONObject.isEmpty()) {
            for (Map.Entry entry : jSONObject.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (str != null) {
                    if ("extraData".equals(str) && (value instanceof JSONObject)) {
                        try {
                            if (jSONObject.containsKey("benefitType") && "bonus".equals(jSONObject.getString("benefitType"))) {
                                String apdidToken = APSecuritySdk.getInstance(a.a).getApdidToken();
                                i.e(apdidToken, "getInstance(ApplicationContext.getContext()).getApdidToken()");
                                if (!TextUtils.isEmpty(apdidToken)) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("apdidtoken", apdidToken);
                                    jSONObject2.put("platform", "android");
                                    jSONObject2.put("umidToken", h.f(a.a));
                                    jSONObject2.put("language", tg0.i.e().getAppLanguage());
                                    ((JSONObject) value).put("bizCustomRiskCtrlData", jSONObject2.toJSONString());
                                }
                            }
                        } catch (Exception e) {
                            HashMap mapB = k.b("popTrackTag", "true");
                            if (e.getMessage() != null) {
                                mapB.put("errorMsg", i.l(InitSecurityBridge.BLANK_STRING, e.getMessage()));
                            }
                            j.g("GetCouponBuffettPresenter_acquireShoppingCoupon", mapB);
                            LogUtil.e(this.TAG, e, new Object[0]);
                        }
                        map.put(str, ((JSONObject) value).toJSONString());
                    } else {
                        String str2 = "null";
                        if (value != null && (string = value.toString()) != null) {
                            str2 = string;
                        }
                        map.put(str, str2);
                    }
                }
            }
        }
        try {
            String strC = ne.a.c(a.a);
            i.e(strC, "getWdmDeviceId(ApplicationContext.getContext())");
            map.put("deviceId", strC);
            map.put("shipTo", e.q().g());
        } catch (Exception e2) {
            HashMap mapB2 = k.b("popTrackTag", "true");
            if (e2.getMessage() != null) {
                mapB2.put("errorMsg", i.l(InitSecurityBridge.BLANK_STRING, e2.getMessage()));
            }
            j.g("GetCouponBuffettPresenter_onBusinessResultImpl", mapB2);
            LogUtil.e(this.TAG, e2, new Object[0]);
        }
        HashMap map2 = new HashMap();
        map2.put(CouponCodeRepository.EXTRA_COUPON_INFO, params);
        new AssignBenefitPresenter(null, this).receiveShoppingCoupon(map, map2);
    }

    @SuppressLint({"CheckResult"})
    public final void getAllCoupons() {
        IGetCouponBuffett iGetCouponBuffett;
        IGetCouponBuffett iGetCouponBuffett2;
        IGetCouponBuffett iGetCouponBuffett3;
        IGetCouponBuffett iGetCouponBuffett4;
        IGetCouponBuffett iGetCouponBuffett5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-411056991")) {
            iSurgeon.surgeon$dispatch("-411056991", new Object[]{this});
            return;
        }
        WeakReference<IGetCouponBuffett> weakReference = this.mCouponView;
        if (weakReference != null && (iGetCouponBuffett5 = weakReference.get()) != null) {
            iGetCouponBuffett5.setLoadingStatus(1);
        }
        List<JSONObject> list = this.coupons;
        if (list == null || list.isEmpty()) {
            WeakReference<IGetCouponBuffett> weakReference2 = this.mCouponView;
            if (weakReference2 != null && (iGetCouponBuffett2 = weakReference2.get()) != null) {
                iGetCouponBuffett2.handleResult(this.results);
            }
            WeakReference<IGetCouponBuffett> weakReference3 = this.mCouponView;
            if (weakReference3 == null || (iGetCouponBuffett = weakReference3.get()) == null) {
                return;
            }
            iGetCouponBuffett.setLoadingStatus(3);
            return;
        }
        List<JSONObject> list2 = this.coupons;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            JSONObject jSONObject = (JSONObject) obj;
            Object obj2 = jSONObject == null ? null : jSONObject.get("couponType");
            if (i.a(obj2, 6) || i.a(obj2, 7) || i.a(obj2, 8) || i.a(obj2, 9)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            this.expectedCount = arrayList.size();
            sendRequest(arrayList);
            return;
        }
        WeakReference<IGetCouponBuffett> weakReference4 = this.mCouponView;
        if (weakReference4 != null && (iGetCouponBuffett4 = weakReference4.get()) != null) {
            iGetCouponBuffett4.handleResult(this.results);
        }
        WeakReference<IGetCouponBuffett> weakReference5 = this.mCouponView;
        if (weakReference5 == null || (iGetCouponBuffett3 = weakReference5.get()) == null) {
            return;
        }
        iGetCouponBuffett3.setLoadingStatus(3);
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.ReceiveCouponView
    public void handleResult(@Nullable BusinessResult result) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1866829401")) {
            iSurgeon.surgeon$dispatch("1866829401", new Object[]{this, result});
        } else {
            onBusinessResultImpl(result);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void onBusinessResultImpl(@Nullable BusinessResult businessResult) {
        IGetCouponBuffett iGetCouponBuffett;
        AEApp aEApp;
        AEApp aEApp2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2081598864")) {
            iSurgeon.surgeon$dispatch("-2081598864", new Object[]{this, businessResult});
            return;
        }
        int iAddAndGet = this.answerCount.addAndGet(1);
        if (businessResult != null && businessResult.id == 9201) {
            if (businessResult.isSuccessful()) {
                try {
                    Object data = businessResult.getData();
                    if (data instanceof PromotionBaseResult) {
                        if (!((PromotionBaseResult) data).resultFlag && !TextUtils.isEmpty(((PromotionBaseResult) data).resultMSG) && (aEApp = a.a) != 0) {
                            ToastUtil.b(aEApp, 1, ((PromotionBaseResult) data).resultMSG);
                        }
                        this.results.add((PromotionBaseResult) data);
                        Object obj = businessResult.get(CouponCodeRepository.EXTRA_COUPON_INFO);
                        if (obj == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                        }
                        ((JSONObject) obj).put("requestResult", data);
                    }
                } catch (Exception e) {
                    HashMap mapB = k.b("popTrackTag", "true");
                    if (e.getMessage() != null) {
                        mapB.put("errorMsg", i.l(InitSecurityBridge.BLANK_STRING, e.getMessage()));
                    }
                    j.g("GetCouponBuffettPresenter_onBusinessResultImpl", mapB);
                    LogUtil.e(this.TAG, "on handle result", new Object[0]);
                }
            }
            if (!businessResult.isSuccessful() && businessResult.getException() != null && !TextUtils.isEmpty(businessResult.getException().getMessage()) && (aEApp2 = a.a) != 0) {
                Object obj2 = this.trackData;
                Pair pair = new Pair(TrackConst.HOUYI_TRACK, obj2 == null ? null : obj2.toString());
                Pair pair2 = new Pair("resultCode", String.valueOf(businessResult.mResultCode));
                Exception exception = businessResult.getException();
                ke.i.F(InitPoplayer.TAG, TrackConst.EVENT_COUPON_GET_FAILED, i0.k(new Pair[]{pair, pair2, new Pair("resultMsg", exception != null ? exception.getMessage() : null)}));
                ToastUtil.b(aEApp2, 1, businessResult.getException().getMessage());
            }
        }
        if (iAddAndGet >= this.expectedCount) {
            try {
                WeakReference<IGetCouponBuffett> weakReference = this.mCouponView;
                if (weakReference != null && (iGetCouponBuffett = weakReference.get()) != null) {
                    iGetCouponBuffett.handleResult(this.results);
                }
            } catch (Exception e2) {
                HashMap mapB2 = k.b("popTrackTag", "true");
                if (e2.getMessage() != null) {
                    mapB2.put("errorMsg", i.l(InitSecurityBridge.BLANK_STRING, e2.getMessage()));
                }
                j.g("GetCouponBuffettPresenter_onBusinessResultImpl", mapB2);
                LogUtil.e(this.TAG, "onHandleResult", e2, new Object[0]);
            }
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.ReceiveCouponView
    public void recoverLoadingStatus() {
        IGetCouponBuffett iGetCouponBuffett;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1604317795")) {
            iSurgeon.surgeon$dispatch("-1604317795", new Object[]{this});
            return;
        }
        WeakReference<IGetCouponBuffett> weakReference = this.mCouponView;
        if (weakReference == null || (iGetCouponBuffett = weakReference.get()) == null) {
            return;
        }
        iGetCouponBuffett.setLoadingStatus(3);
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.ReceiveCouponView
    public void setLoadingStatus() {
        IGetCouponBuffett iGetCouponBuffett;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1765443995")) {
            iSurgeon.surgeon$dispatch("1765443995", new Object[]{this});
            return;
        }
        WeakReference<IGetCouponBuffett> weakReference = this.mCouponView;
        if (weakReference == null || (iGetCouponBuffett = weakReference.get()) == null) {
            return;
        }
        iGetCouponBuffett.setLoadingStatus(1);
    }
}
