package com.aliexpress.android.globalhouyiadapter.service.ahetool.presenter;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.GetCouponPhaseCallback;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.InnerTrackUtil;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeMsgMergeResult;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeRepository;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.PublicCodeRequest;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.PublicCodeSendByStrategyApiConfig;
import com.aliexpress.android.placeorder.types.popup.AePlatformCouponInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.marketing.pojo.PromotionBaseResult;
import com.aliexpress.framework.base.h;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.Pack;
import hc.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.v;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\u0018\u0000 ;2\u00020\u0001:\u0001;Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012&\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nj\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b`\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJE\u0010%\u001a\u00020\u00182\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0 2\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010 2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J'\u0010+\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u001d\u0010/\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u000b¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00102R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00103R4\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nj\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b`\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00104R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00105R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00106R\u0016\u00107\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00101R\u0016\u0010:\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00101¨\u0006<"}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/service/ahetool/presenter/AHEPublicCodeSendByStrategyReorderingPresenter;", "Lcom/aliexpress/android/globalhouyiadapter/service/ahetool/presenter/AHEPublicCodePresenter;", "Lcom/alibaba/fastjson/JSONArray;", "codeList", InitSecurityBridge.BLANK_STRING, "walletStatus", "trackData", "Ljava/lang/ref/WeakReference;", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/GetCouponPhaseCallback;", "callback", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;", "couponCodeResult", "<init>", "(Lcom/alibaba/fastjson/JSONArray;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/ref/WeakReference;Ljava/util/HashMap;Lcom/ahe/android/hybridengine/AHERuntimeContext;Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;)V", "Lcom/alibaba/fastjson/JSONObject;", AePlatformCouponInfo.USE_COUPON, InitSecurityBridge.BLANK_STRING, "resultFlag", "Lkotlin/l;", "refreshCouponData", "(Lcom/alibaba/fastjson/JSONObject;Z)V", "toastMsg", "(Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;)V", AHEWrapperView.DATA, "refreshAHEView", "(Lcom/alibaba/fastjson/JSONObject;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", InitSecurityBridge.BLANK_STRING, "requests", "extraParams", "Lb61/b;", "businessCallback", "sendRequest", "(Ljava/util/Map;Ljava/util/Map;Lb61/b;)V", "Lcom/aliexpress/service/task/task/BusinessResult;", "result", InitSecurityBridge.BLANK_STRING, "currentCount", "handleResult", "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/service/task/task/BusinessResult;I)V", "jsonArray", "fieldName", "sortJSONArray", "(Lcom/alibaba/fastjson/JSONArray;Ljava/lang/String;)Lcom/alibaba/fastjson/JSONArray;", "Lcom/alibaba/fastjson/JSONArray;", "Ljava/lang/Object;", "Ljava/lang/ref/WeakReference;", "Ljava/util/HashMap;", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;", "requestResult", "Z", "finalSuccessCouponArray", "finalFailCouponArray", "Companion", "global-houyi-adapter-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEPublicCodeSendByStrategyReorderingPresenter extends AHEPublicCodePresenter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String COUPON_STATUS = "couponStatus";

    @NotNull
    public static final String IS_COUPON_GET_SUCCESS = "isCouponGetSuccess";

    @NotNull
    public static final String OPEN_CODE_LIST = "openCodeList";

    @NotNull
    public static final String TAG = "get_multi_coupon_flow";

    @Nullable
    private final WeakReference<GetCouponPhaseCallback> callback;

    @NotNull
    private final JSONArray codeList;

    @NotNull
    private final CouponCodeMsgMergeResult couponCodeResult;

    @NotNull
    private JSONArray finalFailCouponArray;

    @NotNull
    private JSONArray finalSuccessCouponArray;

    @NotNull
    private final HashMap<String, String> params;
    private boolean requestResult;

    @NotNull
    private final AHERuntimeContext runtimeContext;

    @Nullable
    private final Object trackData;

    @Nullable
    private final Object walletStatus;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AHEPublicCodeSendByStrategyReorderingPresenter(@NotNull JSONArray jSONArray, @Nullable Object obj, @Nullable Object obj2, @Nullable WeakReference<GetCouponPhaseCallback> weakReference, @NotNull HashMap<String, String> map, @NotNull AHERuntimeContext aHERuntimeContext, @NotNull CouponCodeMsgMergeResult couponCodeMsgMergeResult) {
        super(jSONArray, obj, obj2, weakReference, map, aHERuntimeContext, couponCodeMsgMergeResult);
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
        this.finalSuccessCouponArray = new JSONArray();
        this.finalFailCouponArray = new JSONArray();
    }

    private final void refreshAHEView(JSONObject data, AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-538315586")) {
            iSurgeon.surgeon$dispatch("-538315586", new Object[]{this, data, runtimeContext});
            return;
        }
        JSONObject object = JSON.parseObject(JSON.toJSONString(data));
        JSONArray jSONArray = new JSONArray();
        if (this.finalSuccessCouponArray.size() > 0) {
            jSONArray.addAll(sortJSONArray(this.finalSuccessCouponArray, "orderNum"));
        }
        if (this.finalFailCouponArray.size() > 0) {
            jSONArray.addAll(sortJSONArray(this.finalFailCouponArray, "orderNum"));
        }
        if (jSONArray.size() > 0) {
            i.e(object, "newData");
            object.put("openCodeList", jSONArray);
        }
        i.e(object, "newData");
        object.put("couponStatus", ManifestProperty.FetchType.DEFAULT);
        if (this.requestResult) {
            object.put("couponStatus", "success");
            sendGetCouponSuccessEvent(runtimeContext);
        } else {
            object.put("couponStatus", "fail");
        }
        if (runtimeContext.v() == null || runtimeContext.v().e() == null) {
            return;
        }
        runtimeContext.v().e().Z(runtimeContext.T(), object);
    }

    private final void refreshCouponData(JSONObject coupon, boolean resultFlag) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "284984925")) {
            iSurgeon.surgeon$dispatch("284984925", new Object[]{this, coupon, Boolean.valueOf(resultFlag)});
        } else if (!resultFlag) {
            coupon.put("isCouponGetSuccess", "false");
        } else {
            this.requestResult = true;
            coupon.put("isCouponGetSuccess", "true");
        }
    }

    private final void toastMsg(CouponCodeMsgMergeResult couponCodeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-894122625")) {
            iSurgeon.surgeon$dispatch("-894122625", new Object[]{this, couponCodeResult});
        } else if (this.requestResult) {
            ToastUtil.b(com.aidc.immortal.a.a, 1, couponCodeResult.mergedSuccessMsg);
        } else {
            ToastUtil.b(com.aidc.immortal.a.a, 1, couponCodeResult.mergedErrorMsg);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.ahetool.presenter.AHEPrivateCodePresenter
    public void handleResult(@NotNull JSONObject coupon, @NotNull BusinessResult result, int currentCount) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1281960119")) {
            iSurgeon.surgeon$dispatch("1281960119", new Object[]{this, coupon, result, Integer.valueOf(currentCount)});
            return;
        }
        i.f(coupon, AePlatformCouponInfo.USE_COUPON);
        i.f(result, "result");
        if (result.isSuccessful()) {
            Object data = result.getData();
            if (data instanceof PromotionBaseResult) {
                Object obj = result.get(CouponCodeRepository.EXTRA_COUPON_INFO);
                JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject != null) {
                    jSONObject.put("requestResult", data);
                }
                PromotionBaseResult promotionBaseResult = (PromotionBaseResult) data;
                refreshCouponData(coupon, promotionBaseResult.resultFlag);
                if (promotionBaseResult.resultFlag) {
                    this.finalSuccessCouponArray.add(coupon);
                    HashMap<String, String> map = this.params;
                    WeakReference<GetCouponPhaseCallback> weakReference = this.callback;
                    InnerTrackUtil.trackRequestSuccess(coupon, map, promotionBaseResult, weakReference != null ? weakReference.get() : null);
                } else {
                    this.finalFailCouponArray.add(coupon);
                    InnerTrackUtil.trackRequestFail(promotionBaseResult, this.trackData);
                }
            }
        } else {
            PromotionBaseResult promotionBaseResult2 = new PromotionBaseResult();
            Exception exception = result.getException();
            promotionBaseResult2.resultMSG = exception != null ? exception.getMessage() : null;
            promotionBaseResult2.resultCode = String.valueOf(result.mResultCode);
            promotionBaseResult2.resultFlag = false;
            refreshCouponData(coupon, false);
            this.finalFailCouponArray.add(coupon);
            InnerTrackUtil.trackRequestFail(promotionBaseResult2, this.trackData);
        }
        if (currentCount >= getExpectedCount()) {
            setMIsLoading(false);
            toastMsg(this.couponCodeResult);
            JSONObject jSONObjectT = this.runtimeContext.t();
            i.e(jSONObjectT, "runtimeContext.data");
            refreshAHEView(jSONObjectT, this.runtimeContext);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.ahetool.presenter.AHEPublicCodePresenter, com.aliexpress.android.globalhouyiadapter.service.ahetool.presenter.AHEPrivateCodePresenter
    public void sendRequest(@NotNull Map<String, String> requests, @Nullable Map<String, ? extends Object> extraParams, @NotNull b61.b businessCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1023556374")) {
            iSurgeon.surgeon$dispatch("1023556374", new Object[]{this, requests, extraParams, businessCallback});
            return;
        }
        i.f(requests, "requests");
        i.f(businessCallback, "businessCallback");
        String[] strArr = PublicCodeSendByStrategyApiConfig.public_code_strategy_assign;
        PublicCodeRequest publicCodeRequest = new PublicCodeRequest(strArr[0], strArr[1], strArr[2], strArr[3]);
        publicCodeRequest.putRequests(requests);
        f fVar = new f(PublicCodeSendByStrategyApiConfig.ID_PUBLIC_CODE_SEND_FACADE);
        fVar.l(((h) this).taskManager).k(publicCodeRequest).g(businessCallback);
        if (extraParams != null && !extraParams.isEmpty()) {
            Pack pack = new Pack();
            for (Map.Entry<String, ? extends Object> entry : extraParams.entrySet()) {
                pack.put(entry.getKey(), entry.getValue());
            }
            fVar.i(pack);
        }
        execute(fVar.f());
    }

    @NotNull
    public final JSONArray sortJSONArray(@NotNull JSONArray jsonArray, @NotNull final String fieldName) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2133482043")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("2133482043", new Object[]{this, jsonArray, fieldName});
        }
        i.f(jsonArray, "jsonArray");
        i.f(fieldName, "fieldName");
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList = new ArrayList();
        int size = jsonArray.size();
        if (size > 0) {
            while (true) {
                int i2 = i + 1;
                JSONObject jSONObject = jsonArray.getJSONObject(i);
                i.e(jSONObject, "jsonArray.getJSONObject(i)");
                arrayList.add(jSONObject);
                if (i2 >= size) {
                    break;
                }
                i = i2;
            }
        }
        if (arrayList.size() > 1) {
            v.x(arrayList, new Comparator<T>() { // from class: com.aliexpress.android.globalhouyiadapter.service.ahetool.presenter.AHEPublicCodeSendByStrategyReorderingPresenter$sortJSONArray$$inlined$sortBy$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon2, "-2068464972") ? ((Integer) iSurgeon2.surgeon$dispatch("-2068464972", new Object[]{this, t, t2})).intValue() : fv1.a.a(Integer.valueOf(((JSONObject) t).getIntValue(fieldName)), Integer.valueOf(((JSONObject) t2).getIntValue(fieldName)));
                }
            });
        }
        jSONArray.addAll(arrayList);
        return jSONArray;
    }
}
