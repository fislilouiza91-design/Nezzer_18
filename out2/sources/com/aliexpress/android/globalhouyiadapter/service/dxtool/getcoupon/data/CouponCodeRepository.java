package com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data;

import aj1.j;
import android.text.TextUtils;
import com.aidc.immortal.a;
import com.alibaba.aliexpress.gundam.ocean.h;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.marketing.pojo.PromotionBaseResult;
import com.aliexpress.service.task.task.BusinessResult;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ]\u0010\u000f\u001aJ\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r`\u000e\u0012$\u0012\"\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fj\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u000e0\u000b2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u0014\u0010 \u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0014\u0010!\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001c¨\u0006\""}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeRepository;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", CouponCodeRepository.REQUEST_PARAM_BUFFET, "value", "Lkotlin/l;", "addExtraParam", "(Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;)V", "params", "Lkotlin/Pair;", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "appendShopCouponParams", "(Lcom/alibaba/fastjson/JSONObject;)Lkotlin/Pair;", "Lcom/aliexpress/service/task/task/BusinessResult;", "result", "Lcom/aliexpress/component/marketing/pojo/PromotionBaseResult;", AHEWrapperView.DATA, "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;", "couponCodeResult", "setResultMsg", "(Lcom/aliexpress/service/task/task/BusinessResult;Lcom/aliexpress/component/marketing/pojo/PromotionBaseResult;Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;)V", "setExceptionMsg", "(Lcom/aliexpress/service/task/task/BusinessResult;Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/data/CouponCodeMsgMergeResult;)V", "EXTRA_COUPON_INFO", "Ljava/lang/String;", "VIEW_FIELDS_COUPON_CODE", "VIEW_FIELDS_GET_COUPON_SUCCESS", "REQUEST_PARAM_EXTRA_DATA", "REQUEST_PARAM_BUFFET", "CONS_BENEFIT_TYPE", "global-houyi-adapter-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CouponCodeRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String CONS_BENEFIT_TYPE = "benefitType";

    @NotNull
    public static final String EXTRA_COUPON_INFO = "couponInfo";

    @NotNull
    public static final CouponCodeRepository INSTANCE = new CouponCodeRepository();

    @NotNull
    private static final String REQUEST_PARAM_BUFFET = "buffettParam";

    @NotNull
    private static final String REQUEST_PARAM_EXTRA_DATA = "extraData";

    @NotNull
    public static final String VIEW_FIELDS_COUPON_CODE = "couponCode";

    @NotNull
    public static final String VIEW_FIELDS_GET_COUPON_SUCCESS = "getCouponStatus";

    private CouponCodeRepository() {
    }

    private final void addExtraParam(JSONObject buffettParam, JSONObject value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-864623622")) {
            iSurgeon.surgeon$dispatch("-864623622", new Object[]{this, buffettParam, value});
            return;
        }
        try {
            if (buffettParam.containsKey(CONS_BENEFIT_TYPE) && "bonus".equals(buffettParam.getString(CONS_BENEFIT_TYPE))) {
                String apdidToken = APSecuritySdk.getInstance(a.a).getApdidToken();
                i.e(apdidToken, "getInstance(ApplicationContext.getContext()).apdidToken");
                if (TextUtils.isEmpty(apdidToken)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("apdidtoken", apdidToken);
                jSONObject.put("platform", "android");
                jSONObject.put("umidToken", h.f(a.a));
                jSONObject.put("language", tg0.i.e().getAppLanguage());
                value.put("bizCustomRiskCtrlData", jSONObject.toJSONString());
            }
        } catch (Exception e) {
            LogUtil.e("get_coupon_flow", e, new Object[0]);
            HashMap map = new HashMap();
            map.put("popTrackTag", "true");
            if (e.getMessage() != null) {
                map.put("errorMsg", i.l(InitSecurityBridge.BLANK_STRING, e.getMessage()));
            }
            j.g("CouponCodeRepository_addExtraParam", map);
        }
    }

    @NotNull
    public final Pair<HashMap<String, String>, HashMap<String, Object>> appendShopCouponParams(@NotNull JSONObject params) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-230577021")) {
            return (Pair) iSurgeon.surgeon$dispatch("-230577021", new Object[]{this, params});
        }
        i.f(params, "params");
        HashMap map = new HashMap();
        JSONObject jSONObject = params.getJSONObject(REQUEST_PARAM_BUFFET);
        if (jSONObject != null && !jSONObject.isEmpty()) {
            for (Map.Entry entry : jSONObject.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (str != null) {
                    if (REQUEST_PARAM_EXTRA_DATA.equals(str) && (value instanceof JSONObject)) {
                        JSONObject jSONObject2 = (JSONObject) value;
                        addExtraParam(jSONObject, jSONObject2);
                        String jSONString = jSONObject2.toJSONString();
                        i.e(jSONString, "value.toJSONString()");
                        map.put(str, jSONString);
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
        JSONObject jSONObject3 = params.getJSONObject("bizExtension");
        if (jSONObject3 != null) {
            String string2 = jSONObject3.toString();
            i.e(string2, "bizExtension.toString()");
            map.put("bizExtension", string2);
        }
        String strC = ne.a.c(a.a);
        i.e(strC, "getWdmDeviceId(ApplicationContext.getContext())");
        map.put("deviceId", strC);
        String strG = e.q().g();
        i.e(strG, "getInstance().countryCode");
        map.put("shipTo", strG);
        HashMap map2 = new HashMap();
        map2.put(EXTRA_COUPON_INFO, params);
        return new Pair<>(map, map2);
    }

    public final void setExceptionMsg(@NotNull BusinessResult result, @NotNull CouponCodeMsgMergeResult couponCodeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137588438")) {
            iSurgeon.surgeon$dispatch("-137588438", new Object[]{this, result, couponCodeResult});
            return;
        }
        i.f(result, "result");
        i.f(couponCodeResult, "couponCodeResult");
        if (result.isSuccessful() || result.getException() == null || TextUtils.isEmpty(result.getException().getMessage())) {
            return;
        }
        couponCodeResult.setErrorMsg(result.getException().getMessage());
    }

    public final void setResultMsg(@NotNull BusinessResult result, @NotNull PromotionBaseResult data, @NotNull CouponCodeMsgMergeResult couponCodeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-461942535")) {
            iSurgeon.surgeon$dispatch("-461942535", new Object[]{this, result, data, couponCodeResult});
            return;
        }
        i.f(result, "result");
        i.f(data, AHEWrapperView.DATA);
        i.f(couponCodeResult, "couponCodeResult");
        if (result.isSuccessful() && !data.resultFlag && !TextUtils.isEmpty(data.resultMSG)) {
            couponCodeResult.setErrorMsg(data.resultMSG);
        }
        if (result.isSuccessful() && data.resultFlag && !TextUtils.isEmpty(data.resultMSG)) {
            couponCodeResult.setSuccessMsg(data.resultMSG);
        }
    }
}
