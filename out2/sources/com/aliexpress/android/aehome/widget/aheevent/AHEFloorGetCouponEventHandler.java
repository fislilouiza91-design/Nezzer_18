package com.aliexpress.android.aehome.widget.aheevent;

import bg0.c;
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
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.GetCouponBuffettFacade;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.IGetCouponBuffett;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.marketing.pojo.PromotionBaseResult;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Queue;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEFloorGetCouponEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_AE_HOME_GETCOUPON = -1719573734877833966L;
    private static final String TAG = "AHEPopGetCouponBenefitEventHandler";
    private GetCouponPhaseCallback callback;

    public class a implements c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ HashMap a;

        public a(HashMap map) {
            this.a = map;
        }

        public final void onLoginCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "651347240")) {
                iSurgeon.surgeon$dispatch("651347240", new Object[]{this});
            } else {
                i.u("AHECouponLoginCancel", this.a);
                LogUtil.d(AHEFloorGetCouponEventHandler.TAG, "on Login Cancel", new Object[0]);
            }
        }

        public final void onLoginSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "390947781")) {
                iSurgeon.surgeon$dispatch("390947781", new Object[]{this});
            } else {
                i.u("AHECouponLoginSuccess", this.a);
                LogUtil.d(AHEFloorGetCouponEventHandler.TAG, "on Login Success", new Object[0]);
            }
        }
    }

    public class b implements IGetCouponBuffett {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ JSONObject a;
        public final /* synthetic */ AHERuntimeContext b;
        public final /* synthetic */ JSONObject c;
        public final /* synthetic */ HashMap d;

        public b(JSONObject jSONObject, AHERuntimeContext aHERuntimeContext, JSONObject jSONObject2, HashMap map) {
            this.a = jSONObject;
            this.b = aHERuntimeContext;
            this.c = jSONObject2;
            this.d = map;
        }

        @Override // com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.IGetCouponBuffett
        public final void handleResult(Queue<PromotionBaseResult> queue) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1131257768")) {
                iSurgeon.surgeon$dispatch("-1131257768", new Object[]{this, queue});
                return;
            }
            if (queue != null && queue.size() > 0) {
                Iterator<PromotionBaseResult> it = queue.iterator();
                do {
                    if (!it.hasNext()) {
                        JSONObject object = JSON.parseObject(JSON.toJSONString(this.a));
                        ((JSONObject) ((JSONObject) object.get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS)).get(AHEWrapperView.DATA)).put("assignType", "one_click_success");
                        AHERuntimeContext aHERuntimeContext = this.b;
                        if (aHERuntimeContext.v() != null && aHERuntimeContext.v().e() != null) {
                            aHERuntimeContext.v().e().c0();
                            aHERuntimeContext.v().e().Z(aHERuntimeContext.T(), object);
                            break;
                        } else {
                            break;
                            break;
                        }
                    }
                } while (it.next().resultFlag);
            }
            if (queue != null && queue.size() > 0) {
                ToastUtil.b(com.aidc.immortal.a.a, 1, queue.peek().resultMSG);
            }
            AHEFloorGetCouponEventHandler aHEFloorGetCouponEventHandler = AHEFloorGetCouponEventHandler.this;
            InnerTrackUtil.trackRequestResult(this.c, this.d, aHEFloorGetCouponEventHandler.callback);
            if (aHEFloorGetCouponEventHandler.callback != null) {
                aHEFloorGetCouponEventHandler.callback.onNetRequestCompleted();
            }
        }

        @Override // com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.IGetCouponBuffett
        public final void setLoadingStatus(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-165741294")) {
                iSurgeon.surgeon$dispatch("-165741294", new Object[]{this, Integer.valueOf(i)});
            }
        }
    }

    public AHEFloorGetCouponEventHandler(GetCouponPhaseCallback getCouponPhaseCallback) {
        this.callback = getCouponPhaseCallback;
    }

    public void getAllCoupons(AHERuntimeContext aHERuntimeContext, JSONObject jSONObject, HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2018934932")) {
            iSurgeon.surgeon$dispatch("-2018934932", new Object[]{this, aHERuntimeContext, jSONObject, map});
        } else {
            JSONObject jSONObject2 = (JSONObject) ((JSONObject) aHERuntimeContext.t().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS)).get(AHEWrapperView.DATA);
            GetCouponBuffettFacade.getAllCoupons(aHERuntimeContext.q(), jSONObject2, new b(jSONObject, aHERuntimeContext, jSONObject2, map));
        }
    }

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "116822775")) {
            iSurgeon.surgeon$dispatch("116822775", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (aHERuntimeContext.t() == null || aHERuntimeContext.t().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) == null || !(aHERuntimeContext.t().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) instanceof JSONObject)) {
            return;
        }
        JSONObject jSONObjectT = aHERuntimeContext.t();
        try {
            HashMap<String, String> map = new HashMap<>();
            InnerTrackUtil.putTrackParam(map, (JSONObject) aHERuntimeContext.t().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS));
            GetCouponPhaseCallback getCouponPhaseCallback = this.callback;
            if (getCouponPhaseCallback != null) {
                getCouponPhaseCallback.onNetRequestStarted();
            }
            if (j61.a.b().k()) {
                getAllCoupons(aHERuntimeContext, jSONObjectT, map);
                return;
            }
            i.u("AHECouponLoginTrigger", map);
            IGlobalHouyiService iGlobalHouyiService = (IGlobalHouyiService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiService.class);
            if (iGlobalHouyiService == null) {
                return;
            }
            bg0.a.b(iGlobalHouyiService.getCurrentActivity(), new a(map));
        } catch (Exception e) {
            LogUtil.e(TAG, "onGetCoupon", e, new Object[0]);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1545143403")) {
            iSurgeon.surgeon$dispatch("1545143403", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
