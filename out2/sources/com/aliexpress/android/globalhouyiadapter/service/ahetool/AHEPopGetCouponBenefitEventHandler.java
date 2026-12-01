package com.aliexpress.android.globalhouyiadapter.service.ahetool;

import aj1.j;
import android.text.TextUtils;
import androidx.appcompat.widget.k;
import androidx.core.app.q;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.norm.IUserCheckRequestListener;
import com.aliexpress.android.globalhouyi.track.module.OnePopModule;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.GetCouponPhaseCallback;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.InnerTrackUtil;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.GetCouponBuffettFacade;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.IGetCouponBuffett;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeRepository;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.PrivateCodeResult;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.marketing.pojo.PromotionBaseResult;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEPopGetCouponBenefitEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_POPGETCOUPONBENEFIT = 1014203283312986291L;
    private static final String TAG = "AHEPopGetCouponBenefitEventHandler";
    private GetCouponPhaseCallback callback;

    public AHEPopGetCouponBenefitEventHandler(GetCouponPhaseCallback getCouponPhaseCallback) {
        this.callback = getCouponPhaseCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getCouponCode(Queue<PromotionBaseResult> queue) {
        PrivateCodeResult.PrivateCouponModule privateCouponModule;
        PrivateCodeResult.CouponExtraData couponExtraData;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-809320248")) {
            return (String) iSurgeon.surgeon$dispatch("-809320248", new Object[]{this, queue});
        }
        if (queue == null || queue.isEmpty()) {
            return null;
        }
        PromotionBaseResult promotionBaseResultPeek = queue.peek();
        if (!(promotionBaseResultPeek instanceof PrivateCodeResult) || (privateCouponModule = ((PrivateCodeResult) promotionBaseResultPeek).module) == null || (couponExtraData = privateCouponModule.extraData) == null || (str = couponExtraData.couponCode) == null) {
            return null;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackFlow(String str, HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "317419777")) {
            iSurgeon.surgeon$dispatch("317419777", new Object[]{this, str, map});
            return;
        }
        try {
            j.e(str, map);
        } catch (Exception e) {
            HashMap mapB = k.b("popTrackTag", "true");
            q.d(e, new StringBuilder(), InitSecurityBridge.BLANK_STRING, mapB, "errorMsg");
            j.g("AHEPopGetCouponBenefitEventHandler_trackFlow", mapB);
        }
    }

    public void getAllCoupons(final AHERuntimeContext aHERuntimeContext, final JSONObject jSONObject, final HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1306807630")) {
            iSurgeon.surgeon$dispatch("1306807630", new Object[]{this, aHERuntimeContext, jSONObject, map});
        } else {
            trackFlow("DXCouponGetRequestStart", map);
            GetCouponBuffettFacade.getAllCoupons(aHERuntimeContext.q(), jSONObject, new IGetCouponBuffett() { // from class: com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEPopGetCouponBenefitEventHandler.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.IGetCouponBuffett
                public void handleResult(Queue<PromotionBaseResult> queue) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "365712058")) {
                        iSurgeon2.surgeon$dispatch("365712058", new Object[]{this, queue});
                        return;
                    }
                    if (queue != null) {
                        try {
                            if (queue.size() > 0) {
                                Iterator<PromotionBaseResult> it = queue.iterator();
                                do {
                                    if (!it.hasNext()) {
                                        jSONObject.put("assignType", "url_collect");
                                        jSONObject.put(CouponCodeRepository.VIEW_FIELDS_GET_COUPON_SUCCESS, "success");
                                        jSONObject.put(CouponCodeRepository.VIEW_FIELDS_COUPON_CODE, AHEPopGetCouponBenefitEventHandler.this.getCouponCode(queue));
                                        break;
                                    }
                                } while (it.next().resultFlag);
                            }
                        } catch (Exception e) {
                            LogUtil.e(AHEPopGetCouponBenefitEventHandler.TAG, "onGetCoupon", e, new Object[0]);
                            HashMap map2 = new HashMap();
                            map2.put("popTrackTag", "true");
                            q.d(e, new StringBuilder(), InitSecurityBridge.BLANK_STRING, map2, "errorMsg");
                            j.g("AHEPopGetCouponBenefitEventHandler_onGetCoupon", map2);
                            return;
                        }
                    }
                    InnerTrackUtil.trackRequestResult(jSONObject, map, AHEPopGetCouponBenefitEventHandler.this.callback);
                    JSONObject object = JSON.parseObject(JSON.toJSONString(jSONObject));
                    if (aHERuntimeContext.v() != null && aHERuntimeContext.v().e() != null) {
                        aHERuntimeContext.v().e().Z(aHERuntimeContext.T(), object);
                    }
                    if (queue != null && queue.size() > 0) {
                        PromotionBaseResult promotionBaseResultPeek = queue.peek();
                        if (promotionBaseResultPeek.resultFlag && !TextUtils.isEmpty(promotionBaseResultPeek.resultMSG)) {
                            ToastUtil.b(com.aidc.immortal.a.a, 1, promotionBaseResultPeek.resultMSG);
                        }
                    }
                    if (AHEPopGetCouponBenefitEventHandler.this.callback != null) {
                        AHEPopGetCouponBenefitEventHandler.this.callback.onNetRequestCompleted();
                    }
                }

                @Override // com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.IGetCouponBuffett
                public void setLoadingStatus(int i) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1611140492")) {
                        iSurgeon2.surgeon$dispatch("-1611140492", new Object[]{this, Integer.valueOf(i)});
                    }
                }
            });
        }
    }

    public void handleEvent(p4.c cVar, Object[] objArr, final AHERuntimeContext aHERuntimeContext) {
        final String str;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "561817173")) {
            iSurgeon.surgeon$dispatch("561817173", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        final JSONObject jSONObjectT = aHERuntimeContext.t();
        try {
            String string = jSONObjectT.getString("uuid");
            final HashMap<String, String> map = new HashMap<>();
            map.put("popTrackTag", "true");
            if (string != null) {
                map.put("uuid", string);
            }
            if (objArr == null || objArr.length < 1 || (obj = objArr[0]) == null) {
                str = InitSecurityBridge.BLANK_STRING;
            } else {
                String string2 = obj.toString();
                map.put("isAutoGetCoupon", string2);
                str = string2;
            }
            InnerTrackUtil.putTrackParam(map, jSONObjectT);
            GetCouponPhaseCallback getCouponPhaseCallback = this.callback;
            if (getCouponPhaseCallback != null) {
                getCouponPhaseCallback.onNetRequestStarted();
            }
            trackFlow("DXCouponGetStart", map);
            if (j61.a.b().k()) {
                getAllCoupons(aHERuntimeContext, jSONObjectT, map);
                return;
            }
            j.e("DXCouponLoginTrigger", map);
            IGlobalHouyiService iGlobalHouyiService = (IGlobalHouyiService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiService.class);
            if (iGlobalHouyiService == null) {
                return;
            }
            LoginRefererHolder.INSTANCE.updateLoginRefererAndPreloadExtParam(jSONObjectT.getString(LoginRefererHolder.LOGIN_REFERER), jSONObjectT.getString(LoginRefererHolder.PRELOAD_EXT_PARAM));
            bg0.a.b(iGlobalHouyiService.getCurrentActivity(), new bg0.c() { // from class: com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEPopGetCouponBenefitEventHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void onLoginCancel() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-542000246")) {
                        iSurgeon2.surgeon$dispatch("-542000246", new Object[]{this});
                        return;
                    }
                    LoginRefererHolder.INSTANCE.updateLoginRefererAndPreloadExtParam(null, null);
                    j.e("DXCouponLoginCancel", map);
                    LogUtil.d(AHEPopGetCouponBenefitEventHandler.TAG, "on Login Cancel", new Object[0]);
                }

                public void onLoginSuccess() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2051881379")) {
                        iSurgeon2.surgeon$dispatch("2051881379", new Object[]{this});
                        return;
                    }
                    try {
                        j.e("DXCouponLoginSuccess", map);
                        LogUtil.d(AHEPopGetCouponBenefitEventHandler.TAG, "on Login Success", new Object[0]);
                        if ("true".equals(str)) {
                            Object tag = aHERuntimeContext.T().getTag(2131365477);
                            if (tag instanceof com.aliexpress.android.globalhouyi.trigger.k) {
                                PopLayer.m().h().startPopCheckRequest((com.aliexpress.android.globalhouyi.trigger.k) tag, new IUserCheckRequestListener() { // from class: com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEPopGetCouponBenefitEventHandler.1.1
                                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                    @Override // com.aliexpress.android.globalhouyi.norm.IUserCheckRequestListener
                                    public void onFinished(boolean z, String str2, OnePopModule.OnePopLoseReasonCode onePopLoseReasonCode, String str3, String str4, Map<String, Object> map2) {
                                        ISurgeon iSurgeon3 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon3, "742902450")) {
                                            iSurgeon3.surgeon$dispatch("742902450", new Object[]{this, Boolean.valueOf(z), str2, onePopLoseReasonCode, str3, str4, map2});
                                            return;
                                        }
                                        if (z) {
                                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                            AHEPopGetCouponBenefitEventHandler.this.getAllCoupons(aHERuntimeContext, jSONObjectT, map);
                                        } else {
                                            AnonymousClass1 anonymousClass2 = AnonymousClass1.this;
                                            AHEPopGetCouponBenefitEventHandler.this.trackFlow("DXCouponAutoLoginPreCheckFail", map);
                                            ToastUtil.b(com.aidc.immortal.a.a, 0, str4);
                                        }
                                    }
                                });
                            }
                        }
                    } catch (Exception e) {
                        HashMap mapB = k.b("popTrackTag", "true");
                        q.d(e, new StringBuilder(), InitSecurityBridge.BLANK_STRING, mapB, "errorMsg");
                        j.g("AHEPopGetCouponBenefitEventHandler_handleEvent", mapB);
                        LogUtil.e(AHEPopGetCouponBenefitEventHandler.TAG, "onGetCoupon", e, new Object[0]);
                    }
                }
            });
        } catch (Exception e) {
            HashMap<String, String> mapB = k.b("popTrackTag", "true");
            mapB.put("errorMsg", e.getMessage());
            InnerTrackUtil.putTrackParam(mapB, jSONObjectT);
            trackFlow("DXCouponGetException", mapB);
            LogUtil.e(TAG, "onGetCoupon", e, new Object[0]);
            HashMap map2 = new HashMap();
            map2.put("popTrackTag", "true");
            q.d(e, new StringBuilder(), InitSecurityBridge.BLANK_STRING, map2, "errorMsg");
            j.g("AHEPopGetCouponBenefitEventHandler_DXCouponGetException", map2);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2070714419")) {
            iSurgeon.surgeon$dispatch("-2070714419", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
