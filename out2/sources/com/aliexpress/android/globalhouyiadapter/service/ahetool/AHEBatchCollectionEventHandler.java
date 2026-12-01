package com.aliexpress.android.globalhouyiadapter.service.ahetool;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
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
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.GetCouponPhaseCallback;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.InnerTrackUtil;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.GetCouponBuffettFacade;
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
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 *2\u00020\u0001:\u0001*B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t`\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013JO\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\t2&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t`\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018JO\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\t2&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t`\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJO\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\t2&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t`\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ%\u0010\u001f\u001a\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010 J-\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010)¨\u0006+"}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/service/ahetool/AHEBatchCollectionEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/GetCouponPhaseCallback;", "cb", "<init>", "(Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/GetCouponPhaseCallback;)V", "Lcom/alibaba/fastjson/JSONObject;", AHEWrapperView.DATA, "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lkotlin/l;", "putTrackParams", "(Lcom/alibaba/fastjson/JSONObject;Ljava/util/HashMap;)V", "jsonObject", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;", "couponCodeResult", "getResultTipString", "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;)V", "bizExtension", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "loginAndGetCouponCode", "(Ljava/lang/String;Ljava/util/HashMap;Lcom/ahe/android/hybridengine/AHERuntimeContext;Lcom/alibaba/fastjson/JSONObject;)V", "checkAndGetCouponCode", "(Lcom/ahe/android/hybridengine/AHERuntimeContext;Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;Ljava/util/HashMap;)V", "getCouponCodeList", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "prepareBindEventWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Lp4/c;", "event", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "TAG", "Ljava/lang/String;", "callback", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/GetCouponPhaseCallback;", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;", "Companion", "global-houyi-adapter-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEBatchCollectionEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_BATCHCOLLECTION = -1509573529664626147L;

    @Nullable
    private GetCouponPhaseCallback callback;

    @NotNull
    private final String TAG = "AHEBatchCollectionEventHandler";

    @NotNull
    private CouponCodeMsgMergeResult couponCodeResult = new CouponCodeMsgMergeResult();

    public AHEBatchCollectionEventHandler(@Nullable GetCouponPhaseCallback getCouponPhaseCallback) {
        this.callback = getCouponPhaseCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkAndGetCouponCode(final AHERuntimeContext runtimeContext, final JSONObject data, final String bizExtension, final HashMap<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1062108520")) {
            iSurgeon.surgeon$dispatch("-1062108520", new Object[]{this, runtimeContext, data, bizExtension, params});
            return;
        }
        AHERootView aHERootViewT = runtimeContext.T();
        if (aHERootViewT != null) {
            Object tag = aHERootViewT.getTag(2131365476);
            if (tag instanceof k) {
                PopLayer.m().h().startPopCheckRequest((PopRequest) tag, new IUserCheckRequestListener() { // from class: com.aliexpress.android.globalhouyiadapter.service.ahetool.a
                    @Override // com.aliexpress.android.globalhouyi.norm.IUserCheckRequestListener
                    public final void onFinished(boolean z, String str, OnePopModule.OnePopLoseReasonCode onePopLoseReasonCode, String str2, String str3, Map map) {
                        AHEBatchCollectionEventHandler.m607checkAndGetCouponCode$lambda0(this.a, runtimeContext, data, bizExtension, params, z, str, onePopLoseReasonCode, str2, str3, map);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: checkAndGetCouponCode$lambda-0, reason: not valid java name */
    public static final void m607checkAndGetCouponCode$lambda0(AHEBatchCollectionEventHandler aHEBatchCollectionEventHandler, AHERuntimeContext aHERuntimeContext, JSONObject jSONObject, String str, HashMap map, boolean z, String str2, OnePopModule.OnePopLoseReasonCode onePopLoseReasonCode, String str3, String str4, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "235242588")) {
            iSurgeon.surgeon$dispatch("235242588", new Object[]{aHEBatchCollectionEventHandler, aHERuntimeContext, jSONObject, str, map, Boolean.valueOf(z), str2, onePopLoseReasonCode, str3, str4, map2});
            return;
        }
        i.f(aHEBatchCollectionEventHandler, "this$0");
        i.f(aHERuntimeContext, "$runtimeContext");
        i.f(jSONObject, "$data");
        i.f(str, "$bizExtension");
        i.f(map, "$params");
        if (z) {
            aHEBatchCollectionEventHandler.getCouponCodeList(aHERuntimeContext, jSONObject, str, map);
        } else {
            CouponCodeTrackUtils.INSTANCE.trackFlow("AHEMultiCouponAutoLoginPreCheckFail", map);
            ToastUtil.b(com.aidc.immortal.a.a, 1, str4);
        }
    }

    private final void getCouponCodeList(AHERuntimeContext runtimeContext, JSONObject data, String bizExtension, HashMap<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "159798155")) {
            iSurgeon.surgeon$dispatch("159798155", new Object[]{this, runtimeContext, data, bizExtension, params});
        } else {
            CouponCodeTrackUtils.INSTANCE.trackFlow("AHEMultiCouponGetRequestStart", params);
            GetCouponBuffettFacade.batchCollectionResult(data, bizExtension, params, runtimeContext, new WeakReference(this.callback), this.couponCodeResult);
        }
    }

    private final void getResultTipString(JSONObject jsonObject, CouponCodeMsgMergeResult couponCodeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1658410945")) {
            iSurgeon.surgeon$dispatch("-1658410945", new Object[]{this, jsonObject, couponCodeResult});
            return;
        }
        if (jsonObject == null) {
            return;
        }
        if (jsonObject.containsKey("successTip")) {
            couponCodeResult.mergedSuccessMsg = jsonObject.getString("successTip");
        }
        if (jsonObject.containsKey("failedTip")) {
            couponCodeResult.mergedErrorMsg = jsonObject.getString("failedTip");
        }
    }

    private final void loginAndGetCouponCode(final String bizExtension, final HashMap<String, String> params, final AHERuntimeContext runtimeContext, final JSONObject data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1662639981")) {
            iSurgeon.surgeon$dispatch("1662639981", new Object[]{this, bizExtension, params, runtimeContext, data});
            return;
        }
        if (j61.a.b().k()) {
            getCouponCodeList(runtimeContext, data, bizExtension, params);
            return;
        }
        CouponCodeTrackUtils.INSTANCE.trackFlow("AHEMultiCouponLoginTrigger", params);
        LoginRefererHolder.INSTANCE.updateLoginRefererAndPreloadExtParam(data.getString(LoginRefererHolder.LOGIN_REFERER), data.getString(LoginRefererHolder.PRELOAD_EXT_PARAM));
        IGlobalHouyiService iGlobalHouyiService = (IGlobalHouyiService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiService.class);
        if (iGlobalHouyiService == null) {
            return;
        }
        bg0.a.b(iGlobalHouyiService.getCurrentActivity(), new bg0.c() { // from class: com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEBatchCollectionEventHandler.loginAndGetCouponCode.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onLoginCancel() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1624758291")) {
                    iSurgeon2.surgeon$dispatch("-1624758291", new Object[]{this});
                } else {
                    CouponCodeTrackUtils.INSTANCE.trackFlow("AHEMultiCouponLoginCancel", params);
                    LogUtil.d(this.TAG, "on Login Cancel", new Object[0]);
                }
            }

            public void onLoginSuccess() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1448846944")) {
                    iSurgeon2.surgeon$dispatch("-1448846944", new Object[]{this});
                } else {
                    CouponCodeTrackUtils.INSTANCE.trackFlow("AHEMultiCouponLoginSuccess", params);
                    this.checkAndGetCouponCode(runtimeContext, data, bizExtension, params);
                }
            }
        });
    }

    private final void putTrackParams(JSONObject data, HashMap<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1395290946")) {
            iSurgeon.surgeon$dispatch("-1395290946", new Object[]{this, data, params});
            return;
        }
        String string = data.getString("uuid");
        if (string != null) {
            params.put("uuid", string);
        }
        InnerTrackUtil.putTrackParam(params, data);
    }

    public void handleEvent(@NotNull p4.c event, @NotNull Object[] args, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272404521")) {
            iSurgeon.surgeon$dispatch("1272404521", new Object[]{this, event, args, runtimeContext});
            return;
        }
        i.f(event, "event");
        i.f(args, "args");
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
            String string = InitSecurityBridge.BLANK_STRING;
            if (jSONObjectT.containsKey("encryptCollectInfo")) {
                string = jSONObjectT.getString("encryptCollectInfo");
                i.e(string, "data.getString(\"encryptCollectInfo\")");
            }
            getResultTipString(jSONObjectT, this.couponCodeResult);
            loginAndGetCouponCode(string, map, runtimeContext, jSONObjectT);
        } catch (Exception e) {
            CouponCodeTrackUtils couponCodeTrackUtils = CouponCodeTrackUtils.INSTANCE;
            i.e(jSONObjectT, AHEWrapperView.DATA);
            couponCodeTrackUtils.trackException(jSONObjectT, e);
            LogUtil.e(this.TAG, "onGetCoupon", e, new Object[0]);
        }
    }

    public void prepareBindEventWithArgs(@NotNull Object[] args, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1456504953")) {
            iSurgeon.surgeon$dispatch("1456504953", new Object[]{this, args, runtimeContext});
            return;
        }
        i.f(args, "args");
        i.f(runtimeContext, "runtimeContext");
        super.prepareBindEventWithArgs(args, runtimeContext);
    }
}
