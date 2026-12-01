package com.aliexpress.android.globalhouyiadapter.service.ahetool;

import aj1.j;
import androidx.appcompat.widget.k;
import androidx.core.app.q;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.GetCouponPhaseCallback;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.InnerTrackUtil;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.marketing.pojo.PromotionBaseResult;
import com.aliexpress.component.marketing.service.IMarketingService;
import com.aliexpress.service.utils.x;
import java.util.HashMap;
import java.util.Queue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEPopGetCouponEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_POPGETCOUPON = -6385410311266695441L;
    private static final String TAG = "AHEPopGetCouponEventHandler";
    private GetCouponPhaseCallback callback;

    public AHEPopGetCouponEventHandler(GetCouponPhaseCallback getCouponPhaseCallback) {
        this.callback = getCouponPhaseCallback;
    }

    public void getAllCoupons(final AHERuntimeContext aHERuntimeContext, final JSONObject jSONObject, IMarketingService iMarketingService, final HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1719859916")) {
            iSurgeon.surgeon$dispatch("-1719859916", new Object[]{this, aHERuntimeContext, jSONObject, iMarketingService, map});
        } else {
            iMarketingService.getAllCoupons(aHERuntimeContext.q(), jSONObject, new IMarketingService.a() { // from class: com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEPopGetCouponEventHandler.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.aliexpress.component.marketing.service.IMarketingService.a
                public void handleResult(Queue<PromotionBaseResult> queue) {
                    boolean z = false;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2086799461")) {
                        iSurgeon2.surgeon$dispatch("-2086799461", new Object[]{this, queue});
                        return;
                    }
                    String str = InitSecurityBridge.BLANK_STRING;
                    if (queue != null && queue.size() > 0) {
                        for (PromotionBaseResult promotionBaseResult : queue) {
                            if (promotionBaseResult.resultFlag) {
                                z = true;
                            } else {
                                str = promotionBaseResult.resultMSG;
                            }
                        }
                    }
                    if (z) {
                        jSONObject.put("assignType", "url_collect");
                    } else if (!x.c(str)) {
                        jSONObject.put("subTitle", str);
                    }
                    InnerTrackUtil.trackRequestResult(jSONObject, map, AHEPopGetCouponEventHandler.this.callback);
                    JSONObject object = JSON.parseObject(JSON.toJSONString(jSONObject));
                    if (aHERuntimeContext.v() != null && aHERuntimeContext.v().e() != null) {
                        aHERuntimeContext.v().e().Z(aHERuntimeContext.T(), object);
                    }
                    if (AHEPopGetCouponEventHandler.this.callback != null) {
                        AHEPopGetCouponEventHandler.this.callback.onNetRequestCompleted();
                    }
                }

                @Override // com.aliexpress.component.marketing.service.IMarketingService.a
                public void setLoadingStatus(int i) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-596041515")) {
                        iSurgeon2.surgeon$dispatch("-596041515", new Object[]{this, Integer.valueOf(i)});
                    }
                }
            });
        }
    }

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1877720660")) {
            iSurgeon.surgeon$dispatch("1877720660", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        JSONObject jSONObjectT = aHERuntimeContext.t();
        try {
            IMarketingService iMarketingService = (IMarketingService) com.alibaba.droid.ripper.c.getServiceInstance(IMarketingService.class);
            if (iMarketingService != null) {
                String string = jSONObjectT.getString("uuid");
                final HashMap<String, String> map = new HashMap<>();
                map.put("popTrackTag", "true");
                if (string != null) {
                    map.put("uuid", string);
                }
                InnerTrackUtil.putTrackParam(map, jSONObjectT);
                GetCouponPhaseCallback getCouponPhaseCallback = this.callback;
                if (getCouponPhaseCallback != null) {
                    getCouponPhaseCallback.onNetRequestStarted();
                }
                if (j61.a.b().k()) {
                    getAllCoupons(aHERuntimeContext, jSONObjectT, iMarketingService, map);
                    return;
                }
                j.e("DXCouponLoginTrigger", map);
                IGlobalHouyiService iGlobalHouyiService = (IGlobalHouyiService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiService.class);
                if (iGlobalHouyiService == null) {
                    return;
                }
                bg0.a.b(iGlobalHouyiService.getCurrentActivity(), new bg0.c() { // from class: com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEPopGetCouponEventHandler.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void onLoginCancel() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1073955435")) {
                            iSurgeon2.surgeon$dispatch("1073955435", new Object[]{this});
                        } else {
                            j.e("DXCouponLoginCancel", map);
                            LogUtil.d(AHEPopGetCouponEventHandler.TAG, "on Login Cancel", new Object[0]);
                        }
                    }

                    public void onLoginSuccess() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "606899938")) {
                            iSurgeon2.surgeon$dispatch("606899938", new Object[]{this});
                        } else {
                            j.e("DXCouponLoginSuccess", map);
                            LogUtil.d(AHEPopGetCouponEventHandler.TAG, "on Login Success", new Object[0]);
                        }
                    }
                });
            }
        } catch (Exception e) {
            HashMap mapB = k.b("popTrackTag", "true");
            q.d(e, new StringBuilder(), InitSecurityBridge.BLANK_STRING, mapB, "errorMsg");
            j.g("AHEPopGetCouponEventHandler_handleEvent", mapB);
            LogUtil.e(TAG, "onGetCoupon", e, new Object[0]);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1223090898")) {
            iSurgeon.surgeon$dispatch("-1223090898", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
