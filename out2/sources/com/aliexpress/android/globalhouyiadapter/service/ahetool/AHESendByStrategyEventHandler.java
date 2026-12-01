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
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.GetCouponPhaseCallback;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.InnerTrackUtil;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.GetCouponBuffettFacade;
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
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 -2\u00020\u0001:\u0001-B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t`\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018JO\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00112&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t`\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJO\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00112&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t`\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJO\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00112&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t`\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ%\u0010\"\u001a\u00020\f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\"\u0010#J-\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020$2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010,¨\u0006."}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/service/ahetool/AHESendByStrategyEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/GetCouponPhaseCallback;", "cb", "<init>", "(Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/GetCouponPhaseCallback;)V", "Lcom/alibaba/fastjson/JSONObject;", AHEWrapperView.DATA, "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lkotlin/l;", "putTrackParams", "(Lcom/alibaba/fastjson/JSONObject;Ljava/util/HashMap;)V", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lcom/alibaba/fastjson/JSONArray;", "getValidCouponArray", "(Lcom/ahe/android/hybridengine/AHERuntimeContext;)Lcom/alibaba/fastjson/JSONArray;", "jsonObject", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;", "couponCodeResult", "getResultTipString", "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;)V", "couponList", "loginAndGetCouponCode", "(Lcom/alibaba/fastjson/JSONArray;Ljava/util/HashMap;Lcom/ahe/android/hybridengine/AHERuntimeContext;Lcom/alibaba/fastjson/JSONObject;)V", "checkAndGetCouponCode", "(Lcom/ahe/android/hybridengine/AHERuntimeContext;Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONArray;Ljava/util/HashMap;)V", "getCouponCodeList", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "prepareBindEventWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Lp4/c;", "event", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "TAG", "Ljava/lang/String;", "callback", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/GetCouponPhaseCallback;", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;", "Companion", "global-houyi-adapter-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHESendByStrategyEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_SENDBYSTRATEGY = 1682863351659815110L;

    @Nullable
    private GetCouponPhaseCallback callback;

    @NotNull
    private final String TAG = "AHESendByStrategyEventHandler";

    @NotNull
    private CouponCodeMsgMergeResult couponCodeResult = new CouponCodeMsgMergeResult();

    public AHESendByStrategyEventHandler(@Nullable GetCouponPhaseCallback getCouponPhaseCallback) {
        this.callback = getCouponPhaseCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkAndGetCouponCode(final AHERuntimeContext runtimeContext, final JSONObject data, final JSONArray couponList, final HashMap<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "472344566")) {
            iSurgeon.surgeon$dispatch("472344566", new Object[]{this, runtimeContext, data, couponList, params});
            return;
        }
        AHERootView aHERootViewT = runtimeContext.T();
        if (aHERootViewT != null) {
            Object tag = aHERootViewT.getTag(2131365477);
            if (tag instanceof k) {
                PopLayer.m().h().startPopCheckRequest((PopRequest) tag, new IUserCheckRequestListener() { // from class: com.aliexpress.android.globalhouyiadapter.service.ahetool.d
                    @Override // com.aliexpress.android.globalhouyi.norm.IUserCheckRequestListener
                    public final void onFinished(boolean z, String str, OnePopModule.OnePopLoseReasonCode onePopLoseReasonCode, String str2, String str3, Map map) {
                        AHESendByStrategyEventHandler.m610checkAndGetCouponCode$lambda0(this.a, runtimeContext, data, couponList, params, z, str, onePopLoseReasonCode, str2, str3, map);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: checkAndGetCouponCode$lambda-0, reason: not valid java name */
    public static final void m610checkAndGetCouponCode$lambda0(AHESendByStrategyEventHandler aHESendByStrategyEventHandler, AHERuntimeContext aHERuntimeContext, JSONObject jSONObject, JSONArray jSONArray, HashMap map, boolean z, String str, OnePopModule.OnePopLoseReasonCode onePopLoseReasonCode, String str2, String str3, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1035275242")) {
            iSurgeon.surgeon$dispatch("-1035275242", new Object[]{aHESendByStrategyEventHandler, aHERuntimeContext, jSONObject, jSONArray, map, Boolean.valueOf(z), str, onePopLoseReasonCode, str2, str3, map2});
            return;
        }
        i.f(aHESendByStrategyEventHandler, "this$0");
        i.f(aHERuntimeContext, "$runtimeContext");
        i.f(jSONObject, "$data");
        i.f(jSONArray, "$couponList");
        i.f(map, "$params");
        if (z) {
            aHESendByStrategyEventHandler.getCouponCodeList(aHERuntimeContext, jSONObject, jSONArray, map);
        } else {
            CouponCodeTrackUtils.INSTANCE.trackFlow("DXMultiCouponAutoLoginPreCheckFail", map);
            ToastUtil.b(com.aidc.immortal.a.a, 1, str3);
        }
    }

    private final void getCouponCodeList(AHERuntimeContext runtimeContext, JSONObject data, JSONArray couponList, HashMap<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1422479785")) {
            iSurgeon.surgeon$dispatch("1422479785", new Object[]{this, runtimeContext, data, couponList, params});
        } else {
            CouponCodeTrackUtils.INSTANCE.trackFlow("DXMultiCouponGetRequestStart", params);
            GetCouponBuffettFacade.getPublicCodeSendByStrategyNeedReorderingResult(data, couponList, params, runtimeContext, new WeakReference(this.callback), this.couponCodeResult);
        }
    }

    private final void getResultTipString(JSONObject jsonObject, CouponCodeMsgMergeResult couponCodeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "782201339")) {
            iSurgeon.surgeon$dispatch("782201339", new Object[]{this, jsonObject, couponCodeResult});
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

    private final JSONArray getValidCouponArray(AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1913639370") ? (JSONArray) iSurgeon.surgeon$dispatch("-1913639370", new Object[]{this, runtimeContext}) : CouponCodeDataSource.INSTANCE.getValidCouponArray(runtimeContext.t());
    }

    private final void loginAndGetCouponCode(final JSONArray couponList, final HashMap<String, String> params, final AHERuntimeContext runtimeContext, final JSONObject data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-510153721")) {
            iSurgeon.surgeon$dispatch("-510153721", new Object[]{this, couponList, params, runtimeContext, data});
            return;
        }
        if (j61.a.b().k()) {
            getCouponCodeList(runtimeContext, data, couponList, params);
            return;
        }
        CouponCodeTrackUtils.INSTANCE.trackFlow("DXMultiCouponLoginTrigger", params);
        LoginRefererHolder.INSTANCE.updateLoginRefererAndPreloadExtParam(data.getString(LoginRefererHolder.LOGIN_REFERER), data.getString(LoginRefererHolder.PRELOAD_EXT_PARAM));
        IGlobalHouyiService iGlobalHouyiService = (IGlobalHouyiService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiService.class);
        if (iGlobalHouyiService == null) {
            return;
        }
        bg0.a.b(iGlobalHouyiService.getCurrentActivity(), new bg0.c() { // from class: com.aliexpress.android.globalhouyiadapter.service.ahetool.AHESendByStrategyEventHandler.loginAndGetCouponCode.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onLoginCancel() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1183168937")) {
                    iSurgeon2.surgeon$dispatch("1183168937", new Object[]{this});
                } else {
                    CouponCodeTrackUtils.INSTANCE.trackFlow("DXMultiCouponLoginCancel", params);
                    LogUtil.d(this.TAG, "on Login Cancel", new Object[0]);
                }
            }

            public void onLoginSuccess() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-302448796")) {
                    iSurgeon2.surgeon$dispatch("-302448796", new Object[]{this});
                } else {
                    CouponCodeTrackUtils.INSTANCE.trackFlow("DXMultiCouponLoginSuccess", params);
                    this.checkAndGetCouponCode(runtimeContext, data, couponList, params);
                }
            }
        });
    }

    private final void putTrackParams(JSONObject data, HashMap<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "177972354")) {
            iSurgeon.surgeon$dispatch("177972354", new Object[]{this, data, params});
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
        if (InstrumentAPI.support(iSurgeon, "1022611437")) {
            iSurgeon.surgeon$dispatch("1022611437", new Object[]{this, event, args, runtimeContext});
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
            JSONArray validCouponArray = getValidCouponArray(runtimeContext);
            CouponCodeTrackUtils.INSTANCE.trackFlow("DXMultiCouponGetStart", map);
            if (validCouponArray != null && !validCouponArray.isEmpty()) {
                getResultTipString(jSONObjectT, this.couponCodeResult);
                loginAndGetCouponCode(validCouponArray, map, runtimeContext, jSONObjectT);
            }
        } catch (Exception e) {
            CouponCodeTrackUtils couponCodeTrackUtils = CouponCodeTrackUtils.INSTANCE;
            i.e(jSONObjectT, AHEWrapperView.DATA);
            couponCodeTrackUtils.trackException(jSONObjectT, e);
            LogUtil.e(this.TAG, "onGetCoupon", e, new Object[0]);
        }
    }

    public void prepareBindEventWithArgs(@NotNull Object[] args, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-727323339")) {
            iSurgeon.surgeon$dispatch("-727323339", new Object[]{this, args, runtimeContext});
            return;
        }
        i.f(args, "args");
        i.f(runtimeContext, "runtimeContext");
        super.prepareBindEventWithArgs(args, runtimeContext);
    }
}
