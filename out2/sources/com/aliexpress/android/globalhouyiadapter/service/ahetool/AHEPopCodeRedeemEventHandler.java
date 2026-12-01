package com.aliexpress.android.globalhouyiadapter.service.ahetool;

import aj1.j;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.k;
import androidx.core.app.q;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.globalhouyiadapter.service.AsacHolder;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.GetCouponPhaseCallback;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeRepository;
import com.aliexpress.android.globalhouyiadapter.service.netscene.CouponRedeemScene;
import com.aliexpress.android.globalhouyiadapter.service.pojo.CouponRedeemResult;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.android.placeorder.types.popup.AePlatformCouponInfo;
import com.aliexpress.app.init.tasks.InitPoplayer;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEPopCodeRedeemEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_POPCODEREDEEM = 18087139576490281L;
    private GetCouponPhaseCallback mCallback;
    private boolean mIsLoading;

    @NonNull
    private Map<String, Object> mMemoryMap;
    private final String AHE_KEY_COUPON = AePlatformCouponInfo.USE_COUPON;
    private final String AHE_KEY_TRACK = TrackConst.TRACK;
    private final String AHE_KEY_ERROR_MSG = "errorMsg";

    public AHEPopCodeRedeemEventHandler(@NonNull Map<String, Object> map, GetCouponPhaseCallback getCouponPhaseCallback) {
        this.mMemoryMap = map;
        this.mCallback = getCouponPhaseCallback;
    }

    private static String buildLoginRefer(@NonNull JSONObject jSONObject, @NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1813856560")) {
            return (String) iSurgeon.surgeon$dispatch("-1813856560", new Object[]{jSONObject, str});
        }
        String string = jSONObject.getString(LoginRefererHolder.LOGIN_REFERER);
        return !TextUtils.isEmpty(string) ? android.taobao.windvane.jsbridge.api.d.b(string, str) : str;
    }

    @NonNull
    private String buildResultSpm() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1004732874")) {
            return (String) iSurgeon.surgeon$dispatch("1004732874", new Object[]{this});
        }
        return "a1z65." + getPageName().toLowerCase() + ".coupon.0";
    }

    private static JSONObject convertToNewJsonObject(@NonNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1396310834")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1396310834", new Object[]{jSONObject});
        }
        try {
            return JSON.parseObject(JSON.toJSONString(jSONObject));
        } catch (Exception e) {
            HashMap mapB = k.b("popTrackTag", "true");
            q.d(e, new StringBuilder(), InitSecurityBridge.BLANK_STRING, mapB, "errorMsg");
            j.g("AHEPopCodeRedeemEventHandler_convertToNewJsonObject", mapB);
            e.printStackTrace();
            return jSONObject;
        }
    }

    @Nullable
    private String getInputCouponCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1980831404")) {
            return (String) iSurgeon.surgeon$dispatch("1980831404", new Object[]{this});
        }
        Object obj = this.mMemoryMap.get(AHEEventConstants.MEMORY_KEY_REDEEM_CODE);
        if (obj instanceof String) {
            return ((String) obj).trim();
        }
        return null;
    }

    @NonNull
    private String getPageName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1413429313") ? (String) iSurgeon.surgeon$dispatch("1413429313", new Object[]{this}) : InitPoplayer.TAG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void handleNetWorkSuc(BusinessResult businessResult, JSONObject jSONObject, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "576710689")) {
            iSurgeon.surgeon$dispatch("576710689", new Object[]{this, businessResult, jSONObject, aHERuntimeContext});
            return;
        }
        if (businessResult.getData() instanceof CouponRedeemResult) {
            CouponRedeemResult couponRedeemResult = (CouponRedeemResult) businessResult.getData();
            if (!couponRedeemResult.success) {
                jSONObject.put("errorMsg", couponRedeemResult.message);
                updateErrorInfoVisibilityStatus(jSONObject, true, aHERuntimeContext);
                HashMap map = new HashMap();
                if (!TextUtils.isEmpty(couponRedeemResult.message)) {
                    map.put("resultCode", couponRedeemResult.errorCode);
                    map.put("resultMsg", couponRedeemResult.message);
                }
                trackGetCouponFailed(jSONObject, false, map);
                return;
            }
            jSONObject.put(INoCaptchaComponent.status, couponRedeemResult.status);
            CouponRedeemResult.Coupon coupon = couponRedeemResult.coupon;
            if (coupon != null) {
                try {
                    if (jSONObject.containsKey(AePlatformCouponInfo.USE_COUPON)) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject(AePlatformCouponInfo.USE_COUPON);
                        jSONObject2.put("denominationText", coupon.denominationText);
                        jSONObject2.put("orderAmountLimitText", coupon.orderAmountLimitText);
                        jSONObject.put(AePlatformCouponInfo.USE_COUPON, jSONObject2);
                    } else {
                        try {
                            jSONObject.put(AePlatformCouponInfo.USE_COUPON, JSON.toJSON(couponRedeemResult.coupon));
                        } catch (Exception e) {
                            e.printStackTrace();
                            trackGetCouponResultException("writeCouponObjectToData", e.toString());
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    trackGetCouponResultException("writeCouponFieldsToData", e2.toString());
                }
                trackGetCouponSuccess(jSONObject);
            }
            JSONObject jSONObjectConvertToNewJsonObject = convertToNewJsonObject(jSONObject);
            if (aHERuntimeContext.v() == null || aHERuntimeContext.v().e() == null) {
                return;
            }
            aHERuntimeContext.v().e().Z(aHERuntimeContext.T(), jSONObjectConvertToNewJsonObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackGetCouponFailed(@NonNull JSONObject jSONObject, boolean z, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1053512588")) {
            iSurgeon.surgeon$dispatch("-1053512588", new Object[]{this, jSONObject, Boolean.valueOf(z), map});
            return;
        }
        Object obj = jSONObject.get(TrackConst.TRACK);
        HashMap mapB = k.b("popTrackTag", "true");
        mapB.put(TrackConst.HOUYI_TRACK, obj != null ? obj.toString() : InitSecurityBridge.BLANK_STRING);
        mapB.put("errorType", z ? "emptyError" : "serverError");
        if (map != null) {
            mapB.putAll(map);
        }
        j.b(getPageName(), TrackConst.EVENT_COUPON_GET_FAILED, buildResultSpm(), mapB);
    }

    private void trackGetCouponResultException(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "268338434")) {
            iSurgeon.surgeon$dispatch("268338434", new Object[]{this, str, str2});
            return;
        }
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("popTrackTag", "true", "errorStage", str);
        mapA.put("errorMsg", str2);
        j.d(getPageName(), "popCodeRedeemResultException", mapA);
        j.f(getPageName(), "popCodeRedeemResultException", mapA);
    }

    private void trackGetCouponSuccess(@NonNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "775887251")) {
            iSurgeon.surgeon$dispatch("775887251", new Object[]{this, jSONObject});
            return;
        }
        Object obj = jSONObject.get(TrackConst.TRACK);
        HashMap mapB = k.b("popTrackTag", "true");
        mapB.put(TrackConst.HOUYI_TRACK, obj != null ? obj.toString() : InitSecurityBridge.BLANK_STRING);
        j.b(getPageName(), TrackConst.EVENT_COUPON_GET_SUCCESS, buildResultSpm(), mapB);
    }

    private void updateErrorInfoVisibilityStatus(JSONObject jSONObject, boolean z, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "346953582")) {
            iSurgeon.surgeon$dispatch("346953582", new Object[]{this, jSONObject, Boolean.valueOf(z), aHERuntimeContext});
            return;
        }
        jSONObject.put("errorVisible", Boolean.valueOf(z));
        JSONObject jSONObjectConvertToNewJsonObject = convertToNewJsonObject(jSONObject);
        if (aHERuntimeContext.v() == null || aHERuntimeContext.v().e() == null) {
            return;
        }
        aHERuntimeContext.v().e().Z(aHERuntimeContext.T(), jSONObjectConvertToNewJsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeErrorValueToAHE(AHERuntimeContext aHERuntimeContext, JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2002898510")) {
            iSurgeon.surgeon$dispatch("2002898510", new Object[]{this, aHERuntimeContext, jSONObject, str});
            return;
        }
        String string = jSONObject.getString(str);
        if (!TextUtils.isEmpty(string)) {
            jSONObject.put("errorMsg", string);
        }
        updateErrorInfoVisibilityStatus(jSONObject, true, aHERuntimeContext);
    }

    public void handleEvent(p4.c cVar, Object[] objArr, final AHERuntimeContext aHERuntimeContext) {
        final JSONObject jSONObjectT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1652203897")) {
            iSurgeon.surgeon$dispatch("-1652203897", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (this.mIsLoading || (jSONObjectT = aHERuntimeContext.t()) == null) {
            return;
        }
        String inputCouponCode = getInputCouponCode();
        jSONObjectT.put(CouponCodeRepository.VIEW_FIELDS_COUPON_CODE, inputCouponCode);
        if (TextUtils.isEmpty(inputCouponCode)) {
            writeErrorValueToAHE(aHERuntimeContext, jSONObjectT, "emptyErrorMsg");
            trackGetCouponFailed(jSONObjectT, true, null);
            return;
        }
        updateErrorInfoVisibilityStatus(jSONObjectT, false, aHERuntimeContext);
        if (j61.a.b().k()) {
            this.mIsLoading = true;
            CouponRedeemScene couponRedeemScene = new CouponRedeemScene();
            couponRedeemScene.setCouponCode(inputCouponCode);
            couponRedeemScene.setAsac(jSONObjectT.getString(AsacHolder.ASAC));
            couponRedeemScene.asyncRequest(new b61.b() { // from class: com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEPopCodeRedeemEventHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void onBusinessResult(BusinessResult businessResult) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-416980823")) {
                        iSurgeon2.surgeon$dispatch("-416980823", new Object[]{this, businessResult});
                        return;
                    }
                    if (businessResult.isSuccessful()) {
                        AHEPopCodeRedeemEventHandler.this.handleNetWorkSuc(businessResult, jSONObjectT, aHERuntimeContext);
                    } else {
                        AHEPopCodeRedeemEventHandler.this.writeErrorValueToAHE(aHERuntimeContext, jSONObjectT, "systemErrorMsg");
                        HashMap map = new HashMap();
                        map.put("resultCode", String.valueOf(businessResult.mResultCode));
                        if (businessResult.getException() != null && !TextUtils.isEmpty(businessResult.getException().getMessage())) {
                            map.put("resultMsg", businessResult.getException().getMessage());
                        }
                        AHEPopCodeRedeemEventHandler.this.trackGetCouponFailed(jSONObjectT, false, map);
                    }
                    AHEPopCodeRedeemEventHandler.this.mIsLoading = false;
                }
            });
            return;
        }
        IGlobalHouyiService iGlobalHouyiService = (IGlobalHouyiService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiService.class);
        if (iGlobalHouyiService == null) {
            return;
        }
        LoginRefererHolder.INSTANCE.updateLoginRefererAndPreloadExtParam(buildLoginRefer(jSONObjectT, inputCouponCode), jSONObjectT.getString(LoginRefererHolder.PRELOAD_EXT_PARAM));
        bg0.a.b(iGlobalHouyiService.getCurrentActivity(), new bg0.c() { // from class: com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEPopCodeRedeemEventHandler.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onLoginCancel() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1502174553")) {
                    iSurgeon2.surgeon$dispatch("1502174553", new Object[]{this});
                } else {
                    LoginRefererHolder.INSTANCE.updateLoginRefererAndPreloadExtParam(null, null);
                }
            }

            public void onLoginSuccess() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "996790708")) {
                    iSurgeon2.surgeon$dispatch("996790708", new Object[]{this});
                }
            }
        });
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "405508827")) {
            iSurgeon.surgeon$dispatch("405508827", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
