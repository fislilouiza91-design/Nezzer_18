package com.aliexpress.android.globalhouyiadapter.service.ahetool.presenter;

import aj1.j;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.GetCouponPhaseCallback;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.InnerTrackUtil;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.BatchCollectionConfig;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeMsgMergeResult;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeRepository;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.PublicCodeRequest;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.marketing.pojo.PromotionBaseResult;
import com.aliexpress.framework.base.h;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.x;
import hc.f;
import java.lang.ref.WeakReference;
import java.util.HashMap;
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
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012&\u0010\f\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\nj\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002`\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b\u0014\u0010$J\u0019\u0010&\u001a\u00020\u00132\b\u0010%\u001a\u0004\u0018\u00010\u001eH\u0014¢\u0006\u0004\b&\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010(R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010)R4\u0010\f\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\nj\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010*R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010+R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00104\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010/¨\u00065"}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/service/ahetool/presenter/AHEBatchCollectionPresenter;", "Lcom/aliexpress/framework/base/h;", InitSecurityBridge.BLANK_STRING, "bizExtension", InitSecurityBridge.BLANK_STRING, "walletStatus", "trackData", "Ljava/lang/ref/WeakReference;", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/GetCouponPhaseCallback;", "callback", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "params", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;", "couponCodeResult", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/ref/WeakReference;Ljava/util/HashMap;Lcom/ahe/android/hybridengine/AHERuntimeContext;Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;)V", "Lkotlin/l;", "sendRequest", "(Ljava/lang/String;)V", "Lcom/alibaba/fastjson/JSONObject;", AHEWrapperView.DATA, "refreshAHEView", "(Lcom/alibaba/fastjson/JSONObject;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "toastMsg", "(Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;)V", "getResult", "()V", "Lcom/aliexpress/service/task/task/BusinessResult;", "result", "handleResult", "(Lcom/aliexpress/service/task/task/BusinessResult;)V", "Lb61/b;", "businessCallback", "(Ljava/lang/String;Lb61/b;)V", "p0", "onBusinessResultImpl", "Ljava/lang/String;", "Ljava/lang/Object;", "Ljava/lang/ref/WeakReference;", "Ljava/util/HashMap;", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;", InitSecurityBridge.BLANK_STRING, "mIsLoading", "Z", "getMIsLoading", "()Z", "setMIsLoading", "(Z)V", "requestResult", "global-houyi-adapter-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEBatchCollectionPresenter extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final String bizExtension;

    @Nullable
    private final WeakReference<GetCouponPhaseCallback> callback;

    @NotNull
    private final CouponCodeMsgMergeResult couponCodeResult;
    private boolean mIsLoading;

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
    public AHEBatchCollectionPresenter(@NotNull String str, @Nullable Object obj, @Nullable Object obj2, @Nullable WeakReference<GetCouponPhaseCallback> weakReference, @NotNull HashMap<String, String> map, @NotNull AHERuntimeContext aHERuntimeContext, @NotNull CouponCodeMsgMergeResult couponCodeMsgMergeResult) {
        super((cb0.b) null);
        i.f(str, "bizExtension");
        i.f(map, "params");
        i.f(aHERuntimeContext, "runtimeContext");
        i.f(couponCodeMsgMergeResult, "couponCodeResult");
        this.bizExtension = str;
        this.walletStatus = obj;
        this.trackData = obj2;
        this.callback = weakReference;
        this.params = map;
        this.runtimeContext = aHERuntimeContext;
        this.couponCodeResult = couponCodeMsgMergeResult;
    }

    private final void refreshAHEView(JSONObject data, AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1400798901")) {
            iSurgeon.surgeon$dispatch("-1400798901", new Object[]{this, data, runtimeContext});
            return;
        }
        JSONObject object = JSON.parseObject(JSON.toJSONString(data));
        i.e(object, "newData");
        object.put("couponStatus", ManifestProperty.FetchType.DEFAULT);
        if (this.requestResult) {
            object.put("couponStatus", "success");
        }
        if (runtimeContext.v() == null || runtimeContext.v().e() == null) {
            return;
        }
        runtimeContext.v().e().Z(runtimeContext.T(), object);
    }

    private final void sendRequest(String bizExtension) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2026568428")) {
            iSurgeon.surgeon$dispatch("-2026568428", new Object[]{this, bizExtension});
        } else {
            this.mIsLoading = true;
            sendRequest(bizExtension, new b61.b() { // from class: com.aliexpress.android.globalhouyiadapter.service.ahetool.presenter.a
                public final void onBusinessResult(BusinessResult businessResult) {
                    AHEBatchCollectionPresenter.m611sendRequest$lambda3(this.a, businessResult);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: sendRequest$lambda-3, reason: not valid java name */
    public static final void m611sendRequest$lambda3(AHEBatchCollectionPresenter aHEBatchCollectionPresenter, BusinessResult businessResult) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1155203855")) {
            iSurgeon.surgeon$dispatch("-1155203855", new Object[]{aHEBatchCollectionPresenter, businessResult});
            return;
        }
        i.f(aHEBatchCollectionPresenter, "this$0");
        if (businessResult == null) {
            return;
        }
        try {
            aHEBatchCollectionPresenter.handleResult(businessResult);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            aHEBatchCollectionPresenter.setMIsLoading(false);
            ke.i.u("PopGetCouponException", i0.k(new Pair[]{new Pair("msg", th2.getMessage())}));
        }
    }

    private final void toastMsg(CouponCodeMsgMergeResult couponCodeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1829097170")) {
            iSurgeon.surgeon$dispatch("1829097170", new Object[]{this, couponCodeResult});
        } else if (this.requestResult) {
            ToastUtil.b(com.aidc.immortal.a.a, 1, couponCodeResult.mergedSuccessMsg);
        } else {
            ToastUtil.b(com.aidc.immortal.a.a, 1, couponCodeResult.mergedErrorMsg);
        }
    }

    public final boolean getMIsLoading() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1268520582") ? ((Boolean) iSurgeon.surgeon$dispatch("-1268520582", new Object[]{this})).booleanValue() : this.mIsLoading;
    }

    public final void getResult() {
        GetCouponPhaseCallback getCouponPhaseCallback;
        GetCouponPhaseCallback getCouponPhaseCallback2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1528506338")) {
            iSurgeon.surgeon$dispatch("-1528506338", new Object[]{this});
            return;
        }
        if (x.c(this.bizExtension)) {
            WeakReference<GetCouponPhaseCallback> weakReference = this.callback;
            if (weakReference == null || (getCouponPhaseCallback2 = weakReference.get()) == null) {
                return;
            }
            getCouponPhaseCallback2.onNetRequestCompleted();
            return;
        }
        if (this.mIsLoading) {
            return;
        }
        WeakReference<GetCouponPhaseCallback> weakReference2 = this.callback;
        if (weakReference2 != null && (getCouponPhaseCallback = weakReference2.get()) != null) {
            getCouponPhaseCallback.onNetRequestStarted();
        }
        sendRequest(this.bizExtension);
    }

    public final void handleResult(@NotNull BusinessResult result) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-771727257")) {
            iSurgeon.surgeon$dispatch("-771727257", new Object[]{this, result});
            return;
        }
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
                    this.requestResult = true;
                    try {
                        HashMap map = new HashMap();
                        map.put("popTrackTag", "true");
                        Object obj2 = this.trackData;
                        if (obj2 != null) {
                            map.put(TrackConst.HOUYI_TRACK, obj2.toString());
                        }
                        j.b("Page_poplayer", TrackConst.EVENT_COUPON_GET_SUCCESS, "a1z65.spmb.coupon", map);
                    } catch (Throwable th) {
                        HashMap map2 = new HashMap();
                        map2.put("popTrackTag", "true");
                        String message = th.getMessage();
                        if (message == null) {
                            message = InitSecurityBridge.BLANK_STRING;
                        }
                        map2.put("errorMsg", message);
                        j.g("Event_Coupon_GetSuccess_Track_Error", map2);
                    }
                }
            }
        } else {
            PromotionBaseResult promotionBaseResult2 = new PromotionBaseResult();
            Exception exception = result.getException();
            promotionBaseResult2.resultMSG = exception != null ? exception.getMessage() : null;
            promotionBaseResult2.resultCode = String.valueOf(result.mResultCode);
            promotionBaseResult2.resultFlag = false;
            CouponCodeRepository.INSTANCE.setExceptionMsg(result, this.couponCodeResult);
            InnerTrackUtil.trackRequestFail(promotionBaseResult2, this.trackData);
        }
        this.mIsLoading = false;
        toastMsg(this.couponCodeResult);
        JSONObject jSONObjectT = this.runtimeContext.t();
        i.e(jSONObjectT, "runtimeContext.data");
        refreshAHEView(jSONObjectT, this.runtimeContext);
    }

    public void onBusinessResultImpl(@Nullable BusinessResult p0) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-881576322")) {
            iSurgeon.surgeon$dispatch("-881576322", new Object[]{this, p0});
        }
    }

    public final void setMIsLoading(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1609539542")) {
            iSurgeon.surgeon$dispatch("-1609539542", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.mIsLoading = z;
        }
    }

    public final void sendRequest(@NotNull String bizExtension, @NotNull b61.b businessCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1038871039")) {
            iSurgeon.surgeon$dispatch("1038871039", new Object[]{this, bizExtension, businessCallback});
            return;
        }
        i.f(bizExtension, "bizExtension");
        i.f(businessCallback, "businessCallback");
        String[] strArr = BatchCollectionConfig.public_code_batch_assign;
        PublicCodeRequest publicCodeRequest = new PublicCodeRequest(strArr[0], strArr[1], strArr[2], strArr[3]);
        publicCodeRequest.putRequest("bizExtension", bizExtension);
        f fVar = new f(BatchCollectionConfig.ID_PUBLIC_CODE_SEND_FACADE);
        fVar.l(((h) this).taskManager).k(publicCodeRequest).g(businessCallback);
        execute(fVar.f());
    }
}
