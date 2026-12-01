package com.aliexpress.android.globalhouyiadapter.service.ahetool;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;
import com.aliexpress.android.globalhouyi.norm.IUserCheckRequestListener;
import com.aliexpress.android.globalhouyi.track.module.OnePopModule;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.GetCouponPhaseCallback;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.InnerTrackUtil;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.GetCouponBuffettFacade;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.IGetCouponBuffett;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeDataSource;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeMsgMergeResult;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.utils.CouponCodeTrackUtils;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 )2\u00020\u0001:\u0001)B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005JO\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t`\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t`\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014JW\u0010\u0016\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t`\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u001d\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0010\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u001a2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010 JW\u0010!\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t`\nH\u0016¢\u0006\u0004\b!\u0010\u0017R\u0014\u0010\"\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010$\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/service/ahetool/AHECouponCodeEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/GetCouponPhaseCallback;", "cb", "<init>", "(Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/GetCouponPhaseCallback;)V", "Lcom/alibaba/fastjson/JSONArray;", "couponList", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lcom/alibaba/fastjson/JSONObject;", AHEWrapperView.DATA, "Lkotlin/l;", "loginAndGetCouponCode", "(Lcom/alibaba/fastjson/JSONArray;Ljava/util/HashMap;Lcom/ahe/android/hybridengine/AHERuntimeContext;Lcom/alibaba/fastjson/JSONObject;)V", "putTrackParams", "(Lcom/alibaba/fastjson/JSONObject;Ljava/util/HashMap;)V", "couponSource", "checkAndGetCouponCode", "(Lcom/ahe/android/hybridengine/AHERuntimeContext;Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;Lcom/alibaba/fastjson/JSONArray;Ljava/util/HashMap;)V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "getValidCouponArray", "(Lcom/ahe/android/hybridengine/AHERuntimeContext;)Lcom/alibaba/fastjson/JSONArray;", "getCouponCodeList", "TAG", "Ljava/lang/String;", "callback", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/GetCouponPhaseCallback;", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;", "couponCodeResult", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;", "Companion", "global-houyi-adapter-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class AHECouponCodeEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_POPGETUNIONCOUPONCODE = -3610740556767936900L;

    @NotNull
    private final String TAG = "AHEUnionCodeEventHandler";

    @Nullable
    private GetCouponPhaseCallback callback;

    @Nullable
    private CouponCodeMsgMergeResult couponCodeResult;

    public AHECouponCodeEventHandler(@Nullable GetCouponPhaseCallback getCouponPhaseCallback) {
        this.callback = getCouponPhaseCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkAndGetCouponCode(final AHERuntimeContext runtimeContext, final JSONObject data, final String couponSource, final JSONArray couponList, final HashMap<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1071958733")) {
            iSurgeon.surgeon$dispatch("1071958733", new Object[]{this, runtimeContext, data, couponSource, couponList, params});
            return;
        }
        AHERootView aHERootViewT = runtimeContext.T();
        if (aHERootViewT != null) {
            Object tag = aHERootViewT.getTag(2131365476);
            if (tag instanceof k) {
                PopLayer.m().h().startPopCheckRequest((PopRequest) tag, new IUserCheckRequestListener() { // from class: com.aliexpress.android.globalhouyiadapter.service.ahetool.b
                    @Override // com.aliexpress.android.globalhouyi.norm.IUserCheckRequestListener
                    public final void onFinished(boolean z, String str, OnePopModule.OnePopLoseReasonCode onePopLoseReasonCode, String str2, String str3, Map map) {
                        AHECouponCodeEventHandler.m608checkAndGetCouponCode$lambda0(this.a, runtimeContext, data, couponSource, couponList, params, z, str, onePopLoseReasonCode, str2, str3, map);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: checkAndGetCouponCode$lambda-0, reason: not valid java name */
    public static final void m608checkAndGetCouponCode$lambda0(AHECouponCodeEventHandler aHECouponCodeEventHandler, AHERuntimeContext aHERuntimeContext, JSONObject jSONObject, String str, JSONArray jSONArray, HashMap map, boolean z, String str2, OnePopModule.OnePopLoseReasonCode onePopLoseReasonCode, String str3, String str4, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "979091520")) {
            iSurgeon.surgeon$dispatch("979091520", new Object[]{aHECouponCodeEventHandler, aHERuntimeContext, jSONObject, str, jSONArray, map, Boolean.valueOf(z), str2, onePopLoseReasonCode, str3, str4, map2});
            return;
        }
        i.f(aHECouponCodeEventHandler, "this$0");
        i.f(aHERuntimeContext, "$runtimeContext");
        i.f(jSONObject, "$data");
        i.f(str, "$couponSource");
        i.f(jSONArray, "$couponList");
        i.f(map, "$params");
        if (z) {
            aHECouponCodeEventHandler.getCouponCodeList(aHERuntimeContext, jSONObject, str, jSONArray, map);
        } else {
            CouponCodeTrackUtils.INSTANCE.trackFlow("AHECouponAutoLoginPreCheckFail", map);
            ToastUtil.b(com.aidc.immortal.a.a, 0, str4);
        }
    }

    private final void loginAndGetCouponCode(final JSONArray couponList, final HashMap<String, String> params, final AHERuntimeContext runtimeContext, final JSONObject data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-792984600")) {
            iSurgeon.surgeon$dispatch("-792984600", new Object[]{this, couponList, params, runtimeContext, data});
            return;
        }
        final String couponSource = CouponCodeDataSource.INSTANCE.getCouponSource(couponList);
        if (j61.a.b().k()) {
            getCouponCodeList(runtimeContext, data, couponSource, couponList, params);
            return;
        }
        CouponCodeTrackUtils.INSTANCE.trackFlow("AHECouponLoginTrigger", params);
        IGlobalHouyiService iGlobalHouyiService = (IGlobalHouyiService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiService.class);
        if (iGlobalHouyiService == null) {
            return;
        }
        bg0.a.b(iGlobalHouyiService.getCurrentActivity(), new bg0.c() { // from class: com.aliexpress.android.globalhouyiadapter.service.ahetool.AHECouponCodeEventHandler.loginAndGetCouponCode.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onLoginCancel() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "881809418")) {
                    iSurgeon2.surgeon$dispatch("881809418", new Object[]{this});
                } else {
                    CouponCodeTrackUtils.INSTANCE.trackFlow("AHECouponLoginCancel", params);
                    LogUtil.d(this.TAG, "on Login Cancel", new Object[0]);
                }
            }

            public void onLoginSuccess() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1054659293")) {
                    iSurgeon2.surgeon$dispatch("-1054659293", new Object[]{this});
                } else {
                    CouponCodeTrackUtils.INSTANCE.trackFlow("AHECouponLoginSuccess", params);
                    this.checkAndGetCouponCode(runtimeContext, data, couponSource, couponList, params);
                }
            }
        });
    }

    private final void putTrackParams(JSONObject data, HashMap<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1198797375")) {
            iSurgeon.surgeon$dispatch("-1198797375", new Object[]{this, data, params});
            return;
        }
        String string = data.getString("uuid");
        if (string != null) {
            params.put("uuid", string);
        }
        InnerTrackUtil.putTrackParam(params, data);
    }

    public void getCouponCodeList(@NotNull AHERuntimeContext runtimeContext, @NotNull JSONObject data, @NotNull String couponSource, @NotNull JSONArray couponList, @NotNull HashMap<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1717356096")) {
            iSurgeon.surgeon$dispatch("1717356096", new Object[]{this, runtimeContext, data, couponSource, couponList, params});
            return;
        }
        i.f(runtimeContext, "runtimeContext");
        i.f(data, AHEWrapperView.DATA);
        i.f(couponSource, "couponSource");
        i.f(couponList, "couponList");
        i.f(params, "params");
        CouponCodeTrackUtils.INSTANCE.trackFlow("AHECouponGetRequestStart", params);
        if (couponSource.equals(IGetCouponBuffett.AcquireCouponSource.SOURCE_BUFFET)) {
            GetCouponBuffettFacade.getPrivateCode(data, couponList, params, runtimeContext, new WeakReference(this.callback), this.couponCodeResult);
        } else {
            GetCouponBuffettFacade.getPublicCode(data, couponList, params, runtimeContext, new WeakReference(this.callback), this.couponCodeResult);
        }
    }

    @NotNull
    public JSONArray getValidCouponArray(@NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "18062197")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("18062197", new Object[]{this, runtimeContext});
        }
        i.f(runtimeContext, "runtimeContext");
        return CouponCodeDataSource.INSTANCE.getValidCouponArray(runtimeContext.t());
    }

    public void handleEvent(@Nullable p4.c event, @Nullable Object[] args, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1710344620")) {
            iSurgeon.surgeon$dispatch("1710344620", new Object[]{this, event, args, runtimeContext});
            return;
        }
        i.f(runtimeContext, "runtimeContext");
        JSONObject jSONObjectT = runtimeContext.t();
        try {
            GetCouponPhaseCallback getCouponPhaseCallback = this.callback;
            if (getCouponPhaseCallback != null) {
                getCouponPhaseCallback.onNetRequestStarted();
            }
            HashMap<String, String> map = new HashMap<>();
            i.e(jSONObjectT, AHEWrapperView.DATA);
            putTrackParams(jSONObjectT, map);
            JSONArray validCouponArray = getValidCouponArray(runtimeContext);
            CouponCodeTrackUtils.INSTANCE.trackFlow("AHECouponGetStart", map);
            if (validCouponArray != null && !validCouponArray.isEmpty()) {
                this.couponCodeResult = new CouponCodeMsgMergeResult();
                loginAndGetCouponCode(validCouponArray, map, runtimeContext, jSONObjectT);
            }
        } catch (Exception e) {
            CouponCodeTrackUtils couponCodeTrackUtils = CouponCodeTrackUtils.INSTANCE;
            i.e(jSONObjectT, AHEWrapperView.DATA);
            couponCodeTrackUtils.trackException(jSONObjectT, e);
            LogUtil.e(this.TAG, "onGetCoupon", e, new Object[0]);
        }
    }
}
