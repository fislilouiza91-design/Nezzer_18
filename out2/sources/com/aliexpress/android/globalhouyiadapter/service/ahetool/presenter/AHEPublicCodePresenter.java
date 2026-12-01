package com.aliexpress.android.globalhouyiadapter.service.ahetool.presenter;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.GetCouponPhaseCallback;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeMsgMergeResult;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.PublicCodeApiConfig;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.PublicCodeRequest;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.h;
import com.aliexpress.service.utils.Pack;
import hc.f;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 !2\u00020\u0001:\u0001!BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012JE\u0010\u0019\u001a\u00020\u00182\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00132\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001eR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001fR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010 ¨\u0006\""}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/service/ahetool/presenter/AHEPublicCodePresenter;", "Lcom/aliexpress/android/globalhouyiadapter/service/ahetool/presenter/AHEPrivateCodePresenter;", "Lcom/alibaba/fastjson/JSONArray;", "codeList", InitSecurityBridge.BLANK_STRING, "walletStatus", "trackData", "Ljava/lang/ref/WeakReference;", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/GetCouponPhaseCallback;", "callback", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, "params", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;", "couponCodeResult", "<init>", "(Lcom/alibaba/fastjson/JSONArray;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/ref/WeakReference;Ljava/util/HashMap;Lcom/ahe/android/hybridengine/AHERuntimeContext;Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;)V", InitSecurityBridge.BLANK_STRING, "requests", "extraParams", "Lb61/b;", "businessCallback", "Lkotlin/l;", "sendRequest", "(Ljava/util/Map;Ljava/util/Map;Lb61/b;)V", "Lcom/alibaba/fastjson/JSONArray;", "Ljava/lang/Object;", "Ljava/lang/ref/WeakReference;", "Ljava/util/HashMap;", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;", "Companion", "global-houyi-adapter-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class AHEPublicCodePresenter extends AHEPrivateCodePresenter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "get_coupon_flow";

    @Nullable
    private final WeakReference<GetCouponPhaseCallback> callback;

    @NotNull
    private final JSONArray codeList;

    @NotNull
    private final CouponCodeMsgMergeResult couponCodeResult;

    @NotNull
    private final HashMap<String, String> params;

    @NotNull
    private final AHERuntimeContext runtimeContext;

    @Nullable
    private final Object trackData;

    @Nullable
    private final Object walletStatus;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AHEPublicCodePresenter(@NotNull JSONArray jSONArray, @Nullable Object obj, @Nullable Object obj2, @Nullable WeakReference<GetCouponPhaseCallback> weakReference, @NotNull HashMap<String, String> map, @NotNull AHERuntimeContext aHERuntimeContext, @NotNull CouponCodeMsgMergeResult couponCodeMsgMergeResult) {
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
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.ahetool.presenter.AHEPrivateCodePresenter
    public void sendRequest(@NotNull Map<String, String> requests, @Nullable Map<String, ? extends Object> extraParams, @NotNull b61.b businessCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-89246723")) {
            iSurgeon.surgeon$dispatch("-89246723", new Object[]{this, requests, extraParams, businessCallback});
            return;
        }
        i.f(requests, "requests");
        i.f(businessCallback, "businessCallback");
        String[] strArr = PublicCodeApiConfig.public_code_benefitSendFacade_assign;
        PublicCodeRequest publicCodeRequest = new PublicCodeRequest(strArr[0], strArr[1], strArr[2], strArr[3]);
        publicCodeRequest.putRequests(requests);
        f fVar = new f(PublicCodeApiConfig.ID_PUHLIC_CODE_SEND_FACADE);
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
}
