package com.aliexpress.android.globalhouyiadapter.service.ahetool.presenter;

import aj1.j;
import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.GetCouponPhaseCallback;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.InnerTrackUtil;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.NSAssignBenefitSendFacade;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.RawApiCfg;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeDataSource;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeMsgMergeResult;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeRepository;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.PrivateCodeResult;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.PublicCodeResult;
import com.aliexpress.android.placeorder.types.popup.AePlatformCouponInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.marketing.pojo.PromotionBaseResult;
import com.aliexpress.framework.base.h;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.Pack;
import hc.f;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 S2\u00020\u0001:\u0001SBY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0016H\u0007¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$J'\u0010)\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*JE\u0010#\u001a\u00020\u00162\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0+2\u0016\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010+2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b#\u00100J\u0015\u00101\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u00020\u00162\b\u00103\u001a\u0004\u0018\u00010%H\u0014¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00107R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00107R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00108R\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00109R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010:R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010;R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00190<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010AR\"\u0010D\u001a\u00020C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010J\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0014\u0010Q\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006T"}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/service/ahetool/presenter/AHEPrivateCodePresenter;", "Lcom/aliexpress/framework/base/h;", "Lcom/alibaba/fastjson/JSONArray;", "codeList", InitSecurityBridge.BLANK_STRING, "walletStatus", "trackData", "Ljava/lang/ref/WeakReference;", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/GetCouponPhaseCallback;", "callback", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, "params", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;", "couponCodeResult", "<init>", "(Lcom/alibaba/fastjson/JSONArray;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/ref/WeakReference;Ljava/util/HashMap;Lcom/ahe/android/hybridengine/AHERuntimeContext;Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;)V", AHEWrapperView.DATA, "Lcom/alibaba/fastjson/JSONObject;", AePlatformCouponInfo.USE_COUPON, "Lkotlin/l;", "refreshCouponData", "(Ljava/lang/Object;Lcom/alibaba/fastjson/JSONObject;)V", "Lcom/aliexpress/component/marketing/pojo/PromotionBaseResult;", "map2BuffetResult", "(Lcom/aliexpress/component/marketing/pojo/PromotionBaseResult;)V", "toastMsg", "(Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;)V", "refreshAHEView", "(Lcom/alibaba/fastjson/JSONObject;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "getCodeList", "()V", "couponList", "sendRequest", "(Lcom/alibaba/fastjson/JSONArray;)V", "Lcom/aliexpress/service/task/task/BusinessResult;", "result", InitSecurityBridge.BLANK_STRING, "currentCount", "handleResult", "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/service/task/task/BusinessResult;I)V", InitSecurityBridge.BLANK_STRING, "requests", "extraParams", "Lb61/b;", "businessCallback", "(Ljava/util/Map;Ljava/util/Map;Lb61/b;)V", "sendGetCouponSuccessEvent", "(Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "businessResult", "onBusinessResultImpl", "(Lcom/aliexpress/service/task/task/BusinessResult;)V", "Lcom/alibaba/fastjson/JSONArray;", "Ljava/lang/Object;", "Ljava/lang/ref/WeakReference;", "Ljava/util/HashMap;", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;", "Ljava/util/Queue;", "results", "Ljava/util/Queue;", "Ljava/util/concurrent/atomic/AtomicInteger;", "answerCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "requestCount", InitSecurityBridge.BLANK_STRING, "mIsLoading", "Z", "getMIsLoading", "()Z", "setMIsLoading", "(Z)V", "expectedCount", "I", "getExpectedCount", "()I", "setExpectedCount", "(I)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "requested", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Companion", "global-houyi-adapter-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class AHEPrivateCodePresenter extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String GET_COUPON_SUCCESS_EVENT = "get_coupon_success_event";
    public static final int GET_COUPON_SUCCESS_EVENT_ID = 10085;

    @NotNull
    public static final String TAG = "get_coupon_flow";

    @NotNull
    public static final String WALLET_BIZ_TYPE = "HouyiPopLayerWalletActivate";

    @NotNull
    private final AtomicInteger answerCount;

    @Nullable
    private final WeakReference<GetCouponPhaseCallback> callback;

    @NotNull
    private final JSONArray codeList;

    @NotNull
    private final CouponCodeMsgMergeResult couponCodeResult;
    private int expectedCount;
    private boolean mIsLoading;

    @NotNull
    private final HashMap<String, String> params;

    @NotNull
    private final AtomicInteger requestCount;

    @NotNull
    private final AtomicBoolean requested;

    @NotNull
    private final Queue<PromotionBaseResult> results;

    @NotNull
    private final AHERuntimeContext runtimeContext;

    @Nullable
    private final Object trackData;

    @Nullable
    private final Object walletStatus;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AHEPrivateCodePresenter(@NotNull JSONArray jSONArray, @Nullable Object obj, @Nullable Object obj2, @Nullable WeakReference<GetCouponPhaseCallback> weakReference, @NotNull HashMap<String, String> map, @NotNull AHERuntimeContext aHERuntimeContext, @NotNull CouponCodeMsgMergeResult couponCodeMsgMergeResult) {
        super((cb0.b) null);
        i.f(jSONArray, "codeList");
        i.f(map, "params");
        i.f(aHERuntimeContext, "runtimeContext");
        i.f(couponCodeMsgMergeResult, "couponCodeResult");
        this.codeList = jSONArray;
        this.walletStatus = obj;
        this.trackData = obj2;
        this.callback = weakReference;
        this.params = map;
        this.runtimeContext = aHERuntimeContext;
        this.couponCodeResult = couponCodeMsgMergeResult;
        this.results = new ConcurrentLinkedQueue();
        this.answerCount = new AtomicInteger(0);
        this.requestCount = new AtomicInteger(0);
        this.requested = new AtomicBoolean(false);
    }

    private final void map2BuffetResult(PromotionBaseResult data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1988313429")) {
            iSurgeon.surgeon$dispatch("1988313429", new Object[]{this, data});
            return;
        }
        if (data instanceof PublicCodeResult) {
            PublicCodeResult publicCodeResult = (PublicCodeResult) data;
            boolean z = publicCodeResult.notSuccess;
            data.resultFlag = true ^ z;
            if (!z) {
                PublicCodeResult.PublicCouponModule publicCouponModule = publicCodeResult.module;
                data.resultMSG = publicCouponModule != null ? publicCouponModule.tips : null;
            } else {
                PublicCodeResult.PublicCouponError publicCouponError = publicCodeResult.errorCode;
                data.resultCode = publicCouponError == null ? null : publicCouponError.key;
                data.resultMSG = publicCouponError != null ? publicCouponError.displayMessage : null;
            }
        }
    }

    private final void refreshAHEView(JSONObject data, AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1329099059")) {
            iSurgeon.surgeon$dispatch("1329099059", new Object[]{this, data, runtimeContext});
            return;
        }
        JSONObject object = JSON.parseObject(JSON.toJSONString(data));
        if (CouponCodeDataSource.INSTANCE.isAllCouponCodeSuccess(this.results)) {
            i.e(object, "newData");
            object.put("assignType", "one_click_success");
            Object obj = object.get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
            JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
            Object obj2 = jSONObject == null ? null : jSONObject.get(AHEWrapperView.DATA);
            JSONObject jSONObject2 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
            if (jSONObject2 != null) {
                jSONObject2.put("assignType", "one_click_success");
            }
            sendGetCouponSuccessEvent(runtimeContext);
        }
        if (runtimeContext.v() == null || runtimeContext.v().e() == null) {
            return;
        }
        runtimeContext.v().e().Z(runtimeContext.T(), object);
    }

    private final void refreshCouponData(Object data, JSONObject coupon) {
        PrivateCodeResult.CouponExtraData couponExtraData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-190621722")) {
            iSurgeon.surgeon$dispatch("-190621722", new Object[]{this, data, coupon});
            return;
        }
        if (data instanceof PrivateCodeResult) {
            PrivateCodeResult.PrivateCouponModule privateCouponModule = ((PrivateCodeResult) data).module;
            String str = null;
            if (privateCouponModule != null && (couponExtraData = privateCouponModule.extraData) != null) {
                str = couponExtraData.couponCode;
            }
            coupon.put(CouponCodeRepository.VIEW_FIELDS_COUPON_CODE, str);
            coupon.put(CouponCodeRepository.VIEW_FIELDS_GET_COUPON_SUCCESS, Boolean.TRUE);
        }
        if (data instanceof PublicCodeResult) {
            coupon.put(CouponCodeRepository.VIEW_FIELDS_GET_COUPON_SUCCESS, Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: sendRequest$lambda-5$lambda-4$lambda-3, reason: not valid java name */
    public static final void m612sendRequest$lambda5$lambda4$lambda3(AHEPrivateCodePresenter aHEPrivateCodePresenter, Object obj, BusinessResult businessResult) {
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "736821172")) {
            iSurgeon.surgeon$dispatch("736821172", new Object[]{aHEPrivateCodePresenter, obj, businessResult});
            return;
        }
        i.f(aHEPrivateCodePresenter, "this$0");
        i.f(obj, "$coupon");
        if (businessResult == null) {
            return;
        }
        try {
            aHEPrivateCodePresenter.handleResult((JSONObject) obj, businessResult, aHEPrivateCodePresenter.answerCount.addAndGet(1));
            obj2 = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj2 = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj2);
        if (th2 != null) {
            j.e("PopGetCouponException", i0.k(new Pair[]{new Pair("msg", th2.getMessage()), new Pair("popTrackTag", "true")}));
        }
    }

    private final void toastMsg(CouponCodeMsgMergeResult couponCodeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-286171670")) {
            iSurgeon.surgeon$dispatch("-286171670", new Object[]{this, couponCodeResult});
        } else if (TextUtils.isEmpty(couponCodeResult.mergedErrorMsg)) {
            ToastUtil.b(com.aidc.immortal.a.a, 1, couponCodeResult.mergedSuccessMsg);
        } else {
            ToastUtil.b(com.aidc.immortal.a.a, 1, couponCodeResult.mergedErrorMsg);
        }
    }

    @SuppressLint({"CheckResult"})
    public final void getCodeList() {
        GetCouponPhaseCallback getCouponPhaseCallback;
        GetCouponPhaseCallback getCouponPhaseCallback2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-649413704")) {
            iSurgeon.surgeon$dispatch("-649413704", new Object[]{this});
            return;
        }
        JSONArray jSONArray = this.codeList;
        if (jSONArray == null || jSONArray.isEmpty()) {
            WeakReference<GetCouponPhaseCallback> weakReference = this.callback;
            if (weakReference == null || (getCouponPhaseCallback = weakReference.get()) == null) {
                return;
            }
            getCouponPhaseCallback.onNetRequestCompleted();
            return;
        }
        if (this.mIsLoading) {
            return;
        }
        WeakReference<GetCouponPhaseCallback> weakReference2 = this.callback;
        if (weakReference2 != null && (getCouponPhaseCallback2 = weakReference2.get()) != null) {
            getCouponPhaseCallback2.onNetRequestStarted();
        }
        this.expectedCount = this.codeList.size();
        sendRequest(this.codeList);
    }

    public final int getExpectedCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1489618755") ? ((Integer) iSurgeon.surgeon$dispatch("1489618755", new Object[]{this})).intValue() : this.expectedCount;
    }

    public final boolean getMIsLoading() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1702247582") ? ((Boolean) iSurgeon.surgeon$dispatch("-1702247582", new Object[]{this})).booleanValue() : this.mIsLoading;
    }

    public void handleResult(@NotNull JSONObject coupon, @NotNull BusinessResult result, int currentCount) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1145592532")) {
            iSurgeon.surgeon$dispatch("-1145592532", new Object[]{this, coupon, result, Integer.valueOf(currentCount)});
            return;
        }
        i.f(coupon, AePlatformCouponInfo.USE_COUPON);
        i.f(result, "result");
        if (result.isSuccessful()) {
            Object data = result.getData();
            if (data instanceof PromotionBaseResult) {
                PromotionBaseResult promotionBaseResult = (PromotionBaseResult) data;
                CouponCodeRepository.INSTANCE.setResultMsg(result, promotionBaseResult, this.couponCodeResult);
                Object obj = result.get(CouponCodeRepository.EXTRA_COUPON_INFO);
                JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject != null) {
                    jSONObject.put("requestResult", data);
                }
                if (promotionBaseResult.resultFlag) {
                    refreshCouponData(data, coupon);
                    HashMap<String, String> map = this.params;
                    WeakReference<GetCouponPhaseCallback> weakReference = this.callback;
                    InnerTrackUtil.trackRequestSuccess(coupon, map, promotionBaseResult, weakReference != null ? weakReference.get() : null);
                } else {
                    InnerTrackUtil.trackRequestFail(promotionBaseResult, this.trackData);
                }
                this.results.add((PromotionBaseResult) data);
            }
        } else {
            PromotionBaseResult promotionBaseResult2 = new PromotionBaseResult();
            Exception exception = result.getException();
            promotionBaseResult2.resultMSG = exception != null ? exception.getMessage() : null;
            promotionBaseResult2.resultCode = String.valueOf(result.mResultCode);
            promotionBaseResult2.resultFlag = false;
            this.results.add(promotionBaseResult2);
            CouponCodeRepository.INSTANCE.setExceptionMsg(result, this.couponCodeResult);
            InnerTrackUtil.trackRequestFail(promotionBaseResult2, this.trackData);
        }
        if (currentCount >= this.expectedCount) {
            this.mIsLoading = false;
            toastMsg(this.couponCodeResult);
            JSONObject jSONObjectT = this.runtimeContext.t();
            i.e(jSONObjectT, "runtimeContext.data");
            refreshAHEView(jSONObjectT, this.runtimeContext);
        }
    }

    public void onBusinessResultImpl(@Nullable BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2006763418")) {
            iSurgeon.surgeon$dispatch("-2006763418", new Object[]{this, businessResult});
        }
    }

    public final void sendGetCouponSuccessEvent(@NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1140223802")) {
            iSurgeon.surgeon$dispatch("1140223802", new Object[]{this, runtimeContext});
            return;
        }
        i.f(runtimeContext, "runtimeContext");
        AHERootView aHERootViewT = runtimeContext.T();
        if (aHERootViewT != null) {
            Object tag = aHERootViewT.getTag(2131365476);
            if (tag instanceof k) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uri", ((k) tag).y().uri);
                EventCenter.b().d(EventBean.build(EventType.build(GET_COUPON_SUCCESS_EVENT, GET_COUPON_SUCCESS_EVENT_ID), jSONObject));
            }
        }
    }

    public void sendRequest(@NotNull JSONArray couponList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1797734694")) {
            iSurgeon.surgeon$dispatch("-1797734694", new Object[]{this, couponList});
            return;
        }
        i.f(couponList, "couponList");
        this.mIsLoading = true;
        for (final Object obj : couponList) {
            if (obj != null) {
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.put("orderNum", Integer.valueOf(this.requestCount.addAndGet(1)));
                Pair<HashMap<String, String>, HashMap<String, Object>> pairAppendShopCouponParams = CouponCodeRepository.INSTANCE.appendShopCouponParams(jSONObject);
                sendRequest((HashMap) pairAppendShopCouponParams.component1(), (HashMap) pairAppendShopCouponParams.component2(), new b61.b() { // from class: com.aliexpress.android.globalhouyiadapter.service.ahetool.presenter.b
                    public final void onBusinessResult(BusinessResult businessResult) {
                        AHEPrivateCodePresenter.m612sendRequest$lambda5$lambda4$lambda3(this.a, obj, businessResult);
                    }
                });
            }
        }
    }

    public final void setExpectedCount(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1677352409")) {
            iSurgeon.surgeon$dispatch("-1677352409", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.expectedCount = i;
        }
    }

    public final void setMIsLoading(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2124792642")) {
            iSurgeon.surgeon$dispatch("2124792642", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.mIsLoading = z;
        }
    }

    public void sendRequest(@NotNull Map<String, String> requests, @Nullable Map<String, ? extends Object> extraParams, @NotNull b61.b businessCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1721834177")) {
            iSurgeon.surgeon$dispatch("1721834177", new Object[]{this, requests, extraParams, businessCallback});
            return;
        }
        i.f(requests, "requests");
        i.f(businessCallback, "businessCallback");
        String[] strArr = RawApiCfg.buffett_benefitSendFacade_assign;
        NSAssignBenefitSendFacade nSAssignBenefitSendFacade = new NSAssignBenefitSendFacade(strArr[0], strArr[1], strArr[2], strArr[3]);
        nSAssignBenefitSendFacade.putRequests(requests);
        f fVar = new f(9201);
        fVar.l(((h) this).taskManager).k(nSAssignBenefitSendFacade).g(businessCallback);
        if (extraParams != null && !extraParams.isEmpty()) {
            Pack pack = new Pack();
            for (Map.Entry<String, ? extends Object> entry : extraParams.entrySet()) {
                pack.put(entry.getKey(), entry.getValue());
            }
            fVar.i(pack);
        }
        execute(fVar.f());
    }
}
