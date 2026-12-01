package com.aliexpress.android.globalhouyiadapter;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.android.globalhouyi.info.pageControll.PopPageControlManager;
import com.aliexpress.android.globalhouyi.info.pageControll.PopPageControlManagerNew;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;
import com.aliexpress.android.globalhouyi.layermanager.config.ConfigItem;
import com.aliexpress.android.globalhouyi.norm.IConfigUpdateAdapter;
import com.aliexpress.android.globalhouyi.norm.IModuleSwitchAdapter;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.Event;
import com.aliexpress.android.globalhouyi.trigger.InternalTriggerController;
import com.aliexpress.android.globalhouyi.trigger.config.model.HouyiTriggerInfo;
import com.aliexpress.android.globalhouyiadapter.provider.AEPLRefreshSubscriber;
import com.aliexpress.android.globalhouyiadapter.service.AsacHolder;
import com.aliexpress.android.globalhouyiadapter.service.HouyiEventConstants;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.android.globalhouyiadapter.service.PopxListExtraParamHolder;
import com.aliexpress.android.globalhouyiadapter.service.PopxListExtraParamHolder2;
import com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEBatchCollectionEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.ahetool.AHECouponCodeEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEGHAPopGetCouponByCodeEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEPopCodeOnTextChangeEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEPopCodeRedeemEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEPopGetCouponBenefitEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEPopGetCouponEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.ahetool.AHESendByStrategyEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.GetCouponPhaseCallback;
import com.aliexpress.android.globalhouyiadapter.service.pojo.ActionBean;
import com.aliexpress.android.globalhouyiadapter.service.pojo.ActivityBean;
import com.aliexpress.android.globalhouyiadapter.service.pojo.PopxListResult;
import com.aliexpress.android.globalhouyiadapter.service.pojo.ShipToParam;
import com.aliexpress.android.globalhouyiadapter.service.res.AEPopLayerPureViewCallback;
import com.aliexpress.android.globalhouyiadapter.service.res.IFetchResourceCallback;
import com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView;
import com.aliexpress.android.globalhouyiadapter.view.PopLayerAHEView;
import com.aliexpress.android.globalhouyiadapter.view.ahetool.AHEAeGetAHEViewNotificationEventHandler;
import com.aliexpress.android.globalhouyiadapter.view.ahetool.AHEGotoSystemPushPermissionPageEventHandler;
import com.aliexpress.android.globalhouyiadapter.view.ahetool.AHEPopCloseEventHandler;
import com.aliexpress.android.globalhouyiadapter.view.ahetool.AHEPopNoticeCloseEventHandler;
import com.aliexpress.android.globalhouyiadapter.view.ahetool.AHEReportEventEventHandler;
import com.aliexpress.android.globalhouyiadapter.view.ahetool.AHERiseShipToPanelEventHandler;
import com.aliexpress.android.globalhouyiadapter.view.ahetool.AHETryFatigueConsumeEventHandler;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitPoplayer;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.event.AHEHTapEventHandler;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.home.service.IHomeService;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.navigation.service.INavigationService;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.x;
import com.taobao.orange.OrangeConfig;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AEHouyiProcessor implements IConfigUpdateAdapter, BaseApplication.c, com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public AHEngine c;
    public ArrayList<GetCouponPhaseCallback> d;
    public ArrayList<u30.a> e;
    public ArrayList<d40.a> f;
    public ArrayList<d40.c> g;
    public volatile ConcurrentHashMap<String, String> j;
    public volatile PopxListResult k;
    public volatile Map<String, String> l;
    public volatile Map<String, String> m;
    public final Handler a = new Handler(Looper.getMainLooper());
    public long h = 0;
    public long i = 0;
    public volatile String n = InitSecurityBridge.BLANK_STRING;
    public volatile String o = InitSecurityBridge.BLANK_STRING;
    public volatile String p = InitSecurityBridge.BLANK_STRING;
    public volatile String q = InitSecurityBridge.BLANK_STRING;
    public final ArrayList r = new ArrayList();
    public final AEPopLayer b = new AEPopLayer(new com.aliexpress.android.globalhouyiadapter.e(), new com.aliexpress.android.globalhouyiadapter.b(), t.d());

    public class a implements d5.g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onNotificationListener(d5.c cVar) {
            ArrayList arrayList;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1731022598")) {
                iSurgeon.surgeon$dispatch("1731022598", new Object[]{this, cVar});
                return;
            }
            AEHouyiProcessor aEHouyiProcessor = AEHouyiProcessor.this;
            ArrayList<d40.c> arrayList2 = aEHouyiProcessor.g;
            if (arrayList2 == null || arrayList2.isEmpty() || (arrayList = cVar.a) == null) {
                return;
            }
            ArrayList arrayList3 = new ArrayList(aEHouyiProcessor.g);
            int size = arrayList3.size();
            for (int i = 0; i < size; i++) {
                ((d40.c) arrayList3.get(i)).a(arrayList);
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Application a;

        public b(Application application) {
            this.a = application;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-976132051")) {
                iSurgeon.surgeon$dispatch("-976132051", new Object[]{this});
            } else {
                Process.setThreadPriority(-8);
                AEHouyiProcessor.this.E(this.a);
            }
        }
    }

    public class c implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void onBusinessResult(BusinessResult businessResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1751720441")) {
                iSurgeon.surgeon$dispatch("-1751720441", new Object[]{this, businessResult});
                return;
            }
            if (businessResult != null && businessResult.isSuccessful() && (businessResult.getData() instanceof String)) {
                AEHouyiProcessor.d(AEHouyiProcessor.this, (String) businessResult.getData());
                return;
            }
            HashMap mapA = android.taobao.windvane.jsbridge.c.a("popTrackTag", "true", "reason", "error");
            mapA.put("launchTID", AEHouyiProcessor.t());
            if (businessResult != null) {
                mapA.put("resultCode", String.valueOf(businessResult.mResultCode));
            }
            aj1.j.e("Pop_RuntimePull_Failed", mapA);
        }
    }

    public class d implements d61.f.a<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Activity a;
        public final /* synthetic */ HashMap b;
        public final /* synthetic */ String c;
        public final /* synthetic */ IFetchResourceCallback d;

        public d(Activity activity, HashMap map, String str, IFetchResourceCallback iFetchResourceCallback) {
            this.a = activity;
            this.b = map;
            this.c = str;
            this.d = iFetchResourceCallback;
        }

        public final Object run(d61.f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1313786658")) {
                return iSurgeon.surgeon$dispatch("-1313786658", new Object[]{this, bVar});
            }
            AEHouyiProcessor.e(AEHouyiProcessor.this, this.a, this.b, this.c, this.d);
            return null;
        }
    }

    public class e implements d61.f.a<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ b61.b a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ String c;

        public e(b61.b bVar, boolean z, String str) {
            this.a = bVar;
            this.b = z;
            this.c = str;
        }

        public final Object run(d61.f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-105868483")) {
                return iSurgeon.surgeon$dispatch("-105868483", new Object[]{this, bVar});
            }
            AEHouyiProcessor.f(AEHouyiProcessor.this, this.a, this.b, this.c);
            return null;
        }
    }

    public class f implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ArrayList a;

        public f(ArrayList arrayList) {
            this.a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1064043059")) {
                iSurgeon.surgeon$dispatch("1064043059", new Object[]{this});
            } else {
                com.aliexpress.android.globalhouyi.layermanager.d.f().m(this.a);
            }
        }
    }

    public class g implements GetCouponPhaseCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public g() {
        }

        @Override // com.aliexpress.android.globalhouyiadapter.service.dxtool.GetCouponPhaseCallback
        public final String getPage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "806102630") ? (String) iSurgeon.surgeon$dispatch("806102630", new Object[]{this}) : b40.f.d();
        }

        @Override // com.aliexpress.android.globalhouyiadapter.service.dxtool.GetCouponPhaseCallback
        public final void onNetRequestCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1286864645")) {
                iSurgeon.surgeon$dispatch("1286864645", new Object[]{this});
                return;
            }
            ArrayList<GetCouponPhaseCallback> arrayList = AEHouyiProcessor.this.d;
            if (arrayList == null || arrayList.size() <= 0) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                ((GetCouponPhaseCallback) arrayList2.get(i)).onNetRequestCompleted();
            }
        }

        @Override // com.aliexpress.android.globalhouyiadapter.service.dxtool.GetCouponPhaseCallback
        public final void onNetRequestStarted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1226912719")) {
                iSurgeon.surgeon$dispatch("1226912719", new Object[]{this});
                return;
            }
            ArrayList<GetCouponPhaseCallback> arrayList = AEHouyiProcessor.this.d;
            if (arrayList == null || arrayList.size() <= 0) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                ((GetCouponPhaseCallback) arrayList2.get(i)).onNetRequestStarted();
            }
        }
    }

    public static class h {
        public static final AEHouyiProcessor a = new AEHouyiProcessor();
    }

    public AEHouyiProcessor() {
        EventCenter.b().e(this, new EventType[]{EventType.build("AccountEventNew", 100)});
        EventCenter.b().e(this, new EventType[]{EventType.build("create_passkey_page_close", 100)});
    }

    public static boolean H() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1049268571")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1049268571", new Object[0])).booleanValue();
        }
        try {
            return y51.c.b().a().isDebug();
        } catch (Exception e2) {
            c40.l.a("AEHouyiProcessor_isDebug", e2);
            return false;
        }
    }

    public static String I(PopxListResult popxListResult) {
        ActivityBean activityBean;
        JSONObject object;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "214589312")) {
            return (String) iSurgeon.surgeon$dispatch("214589312", new Object[]{popxListResult});
        }
        if (popxListResult != null) {
            try {
                List<ActivityBean> list = popxListResult.activities;
                if (list == null || list.size() != 1 || (activityBean = popxListResult.activities.get(0)) == null || TextUtils.isEmpty(activityBean.data) || (object = JSON.parseObject(activityBean.data)) == null) {
                    return null;
                }
                String string = object.getString("positionSign");
                if (x.f(string)) {
                    return string;
                }
            } catch (Throwable th) {
                c40.l.b("AEHouyiProcessor_parsePositionSignFromActivities", th);
            }
        }
        return null;
    }

    public static void a(AEHouyiProcessor aEHouyiProcessor, String str) {
        aEHouyiProcessor.getClass();
        c40.h.i();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1548375042")) {
            iSurgeon.surgeon$dispatch("-1548375042", new Object[]{aEHouyiProcessor, str});
            return;
        }
        if (x.c(str)) {
            HashMap map = new HashMap();
            map.put("popTrackTag", "true");
            map.put("reason", "data_invalid");
            aj1.j.e("Pop_RuntimePull_Failed", map);
            return;
        }
        IGlobalHouyiService iGlobalHouyiService = (IGlobalHouyiService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiService.class);
        if (iGlobalHouyiService == null) {
            aj1.j.d("RuntimePull", "RuntimePull_OpenPop_failed", android.taobao.windvane.jsbridge.c.a("popTrackTag", "true", "reason", "other_error_popService_null"));
            return;
        }
        try {
            Nav.d(iGlobalHouyiService.getCurrentActivity()).z("aecmd://app/showwebpop?url=" + Uri.encode(str));
            HashMap map2 = new HashMap();
            map2.put("popTrackTag", "true");
            map2.put(DialogData.ActionBtn.ACTION_URL, str);
            aj1.j.e("Pop_RuntimePull_ShowPop_Success", map2);
        } catch (Exception e2) {
            c40.l.a("openTargetPop", e2);
        }
    }

    public static void b(AEHouyiProcessor aEHouyiProcessor, z30.d dVar, String str, boolean z, b61.b bVar, BusinessResult businessResult) {
        List<ActionBean> list;
        long jElapsedRealtime;
        aEHouyiProcessor.getClass();
        t30.f.a("syncPopxList asyncRequest costTime: %sms", Long.valueOf(dVar.b()));
        if (!businessResult.isSuccessful()) {
            t30.f.c("syncPopxList asyncRequest result not successful, Exception: %s", businessResult.getException());
        } else if (businessResult.getData() instanceof PopxListResult) {
            try {
                PopxListResult popxListResult = (PopxListResult) businessResult.getData();
                b40.f.j(popxListResult);
                aEHouyiProcessor.B(popxListResult);
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1356447298")) {
                    iSurgeon.surgeon$dispatch("-1356447298", new Object[]{aEHouyiProcessor, popxListResult});
                } else {
                    aEHouyiProcessor.m = popxListResult.channelMutex;
                }
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "423123173")) {
                    iSurgeon2.surgeon$dispatch("423123173", new Object[]{aEHouyiProcessor, popxListResult});
                } else if (popxListResult != null && (list = popxListResult.actions) != null) {
                    v30.b.a.b(list);
                }
                aEHouyiProcessor.C(popxListResult);
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "198357707")) {
                    iSurgeon3.surgeon$dispatch("198357707", new Object[]{aEHouyiProcessor, popxListResult});
                } else {
                    x30.e.a.e(popxListResult.getEvent());
                }
                PopxListResult popxListResultU = u(popxListResult, "syncPopxList", str);
                if (PopxListResult.isInvalid(popxListResultU)) {
                    LogUtil.e("AEHouyiProcessor", "syncPopxList, isNeedUpdatePopLayer: " + z + ", data invalid, return", new Object[0]);
                    if (bVar != null) {
                        bVar.onBusinessResult(businessResult);
                        return;
                    }
                    return;
                }
                ArrayList arrayList = new ArrayList();
                List<HouyiTriggerInfo> list2 = popxListResultU.triggers;
                if (list2 != null && !list2.isEmpty()) {
                    for (HouyiTriggerInfo houyiTriggerInfo : popxListResultU.triggers) {
                        String str2 = popxListResultU.popxMap.get(houyiTriggerInfo.getActivityUuid());
                        if (str2 != null) {
                            houyiTriggerInfo.setData(r30.a.a().b(str2));
                            arrayList.add(houyiTriggerInfo);
                        }
                    }
                }
                i40.c.a.h(arrayList);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                s().K(popxListResultU.popxMap);
                long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                s().d0(popxListResultU.configSet, popxListResultU.popxMap, z);
                long jElapsedRealtime5 = SystemClock.elapsedRealtime() - jElapsedRealtime4;
                if (popxListResultU.pageControl != null) {
                    SystemClock.elapsedRealtime();
                    IModuleSwitchAdapter iModuleSwitchAdapterC = x20.a.f().c();
                    if (iModuleSwitchAdapterC == null || !iModuleSwitchAdapterC.isFileHelperFixEnable()) {
                        PopPageControlManager.m().e(new CopyOnWriteArrayList<>(popxListResultU.pageControl));
                    } else {
                        PopPageControlManagerNew.f().e(new CopyOnWriteArrayList<>(popxListResultU.pageControl));
                    }
                    jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime4;
                } else {
                    jElapsedRealtime = 0;
                }
                LogUtil.d("AEHouyiProcessor", "syncPopxList asyncRequest, configSet: %s, t1: %sms, t2: %sms, t3: %sms", popxListResultU.configSet, Long.valueOf(jElapsedRealtime3), Long.valueOf(jElapsedRealtime5), Long.valueOf(jElapsedRealtime));
            } catch (Exception e2) {
                c40.l.a("AEHouyiProcessor_syncPopxList", e2);
                e2.printStackTrace();
            }
        }
        if (bVar != null) {
            bVar.onBusinessResult(businessResult);
        }
    }

    public static void c(AEHouyiProcessor aEHouyiProcessor) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1143002369")) {
            iSurgeon.surgeon$dispatch("1143002369", new Object[]{aEHouyiProcessor});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2063648042")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("2063648042", new Object[]{aEHouyiProcessor})).booleanValue();
        } else if (x.e(aEHouyiProcessor.n) || x.e(aEHouyiProcessor.p) || x.e(aEHouyiProcessor.o) || x.e(aEHouyiProcessor.q)) {
            zBooleanValue = false;
        } else {
            String strG = InternalTriggerController.g();
            boolean zContains = !TextUtils.isEmpty(strG) ? aEHouyiProcessor.r.contains(strG) : false;
            if (!zContains) {
                HashMap mapA = android.taobao.windvane.jsbridge.c.a("popTrackTag", "true", "reason", "URI_does_not_match");
                mapA.put("currentURI", strG);
                mapA.put("launchTID", t());
                aj1.j.e("Pop_RuntimePull_ShowPop_Failed", mapA);
            }
            zBooleanValue = zContains;
        }
        if (zBooleanValue) {
            z30.c cVar = new z30.c();
            cVar.f(aEHouyiProcessor.p);
            cVar.b(aEHouyiProcessor.n);
            cVar.e(aEHouyiProcessor.o);
            cVar.d(aEHouyiProcessor.q);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "175221546")) {
                iSurgeon3.surgeon$dispatch("175221546", new Object[]{aEHouyiProcessor});
            } else {
                aEHouyiProcessor.n = InitSecurityBridge.BLANK_STRING;
                aEHouyiProcessor.o = InitSecurityBridge.BLANK_STRING;
                aEHouyiProcessor.p = InitSecurityBridge.BLANK_STRING;
                aEHouyiProcessor.q = InitSecurityBridge.BLANK_STRING;
                aEHouyiProcessor.r.clear();
            }
            hc.f.d().k(cVar).h(new m(aEHouyiProcessor), true).j(false).f().u();
            s().c0(null, true, null);
        }
    }

    public static void d(AEHouyiProcessor aEHouyiProcessor, String str) {
        aEHouyiProcessor.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1941574255")) {
            iSurgeon.surgeon$dispatch("1941574255", new Object[]{aEHouyiProcessor, str});
            return;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                aEHouyiProcessor.a.post(new j(0, aEHouyiProcessor.x(str), aEHouyiProcessor));
                return;
            }
            HashMap map = new HashMap();
            map.put("popTrackTag", "true");
            map.put("reason", "data_invalid");
            aj1.j.e("Pop_RuntimePull_Failed", map);
        } catch (Exception e2) {
            c40.l.a("parseHouyiResourcePullResult", e2);
        }
    }

    public static void e(AEHouyiProcessor aEHouyiProcessor, final Activity activity, HashMap map, String str, final IFetchResourceCallback iFetchResourceCallback) {
        aEHouyiProcessor.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2078007243")) {
            iSurgeon.surgeon$dispatch("-2078007243", new Object[]{aEHouyiProcessor, activity, map, str, iFetchResourceCallback});
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - aEHouyiProcessor.i;
        if (j <= 5000) {
            t30.f.k("requestPopxListData2 invoke too close, drop it: ", new Throwable("invoke-trace"));
            return;
        }
        aEHouyiProcessor.i = jElapsedRealtime;
        if (H()) {
            t30.f.k("requestPopxListData2", new Throwable("invoke-trace"));
        }
        b40.f.f(null, "AEPopLayerUUIDFetchStarted", z(j));
        final z30.d dVar = new z30.d();
        PopxListExtraParamHolder2 popxListExtraParamHolder2 = PopxListExtraParamHolder2.INSTANCE;
        popxListExtraParamHolder2.updateExtParams(map);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "417259354")) {
            iSurgeon2.surgeon$dispatch("417259354", new Object[]{aEHouyiProcessor, dVar});
        } else {
            LoginRefererHolder loginRefererHolder = LoginRefererHolder.INSTANCE;
            String loginReferer = loginRefererHolder.getLoginReferer();
            if (!TextUtils.isEmpty(loginReferer) && j61.a.b().k()) {
                dVar.putRequest(LoginRefererHolder.LOGIN_REFERER, loginReferer);
            }
            Map<String, Object> extParam = popxListExtraParamHolder2.getExtParam();
            String extKeyName = popxListExtraParamHolder2.getExtKeyName();
            String positionSign = popxListExtraParamHolder2.getPositionSign();
            String preloadExtParam = loginRefererHolder.getPreloadExtParam();
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject object = JSON.parseObject(preloadExtParam);
                if (object != null && !object.isEmpty()) {
                    jSONObject.putAll(object);
                }
                if (x.f(extKeyName)) {
                    jSONObject.put(extKeyName, extParam);
                }
                ShipToParam shipToParam = PopxListExtraParamHolder.INSTANCE.getShipToParam();
                if (shipToParam != null) {
                    jSONObject.put("shipToParam", shipToParam);
                }
                if (!jSONObject.isEmpty()) {
                    dVar.putRequest(LoginRefererHolder.EXT_PARAM, jSONObject.toJSONString());
                }
                dVar.putRequest("positionSign", positionSign);
            } catch (Exception e2) {
                c40.l.a("AEHouyiProcessor_mergeParamMap", e2);
                if (!TextUtils.isEmpty(preloadExtParam)) {
                    dVar.putRequest(LoginRefererHolder.EXT_PARAM, preloadExtParam);
                } else if (extParam != null && !extParam.isEmpty()) {
                    dVar.putRequest("positionSign", positionSign);
                    dVar.putRequest(LoginRefererHolder.EXT_PARAM, JSON.toJSONString(extParam));
                }
            }
            LoginRefererHolder.INSTANCE.updateLoginRefererAndPreloadExtParam(null, null);
            PopxListExtraParamHolder2.INSTANCE.clearPopxListExt();
        }
        aEHouyiProcessor.G(dVar);
        hc.f.d().k(dVar).j(true).h(new b61.b() { // from class: com.aliexpress.android.globalhouyiadapter.k
            public final void onBusinessResult(BusinessResult businessResult) {
                List<ActivityBean> list;
                Activity activity2 = activity;
                t30.f.a("requestPopxListData2 asyncRequest costTime: %sms", Long.valueOf(dVar.b()));
                boolean zIsSuccessful = businessResult.isSuccessful();
                IFetchResourceCallback iFetchResourceCallback2 = iFetchResourceCallback;
                if (!zIsSuccessful) {
                    t30.f.c("requestPopxListData2 asyncRequest result not successful, Exception: %s", businessResult.getException());
                    if (iFetchResourceCallback2 != null) {
                        iFetchResourceCallback2.fetchFail();
                        return;
                    }
                    return;
                }
                if (!(businessResult.getData() instanceof PopxListResult)) {
                    if (iFetchResourceCallback2 != null) {
                        iFetchResourceCallback2.fetchFail();
                    }
                    com.aliexpress.service.utils.l.c("AEHouyiProcessor", "createSnackBarByData failed result is null", new Object[0]);
                    return;
                }
                try {
                    com.aliexpress.service.utils.l.a("AEHouyiProcessor", "requestPopxListData2 response: " + businessResult.getData(), new Object[0]);
                    PopxListResult popxListResult = (PopxListResult) businessResult.getData();
                    b40.f.j(popxListResult);
                    if (popxListResult == null || (list = popxListResult.activities) == null || list.isEmpty()) {
                        if (iFetchResourceCallback2 != null) {
                            iFetchResourceCallback2.fetchFail();
                        }
                        com.aliexpress.service.utils.l.c("AEHouyiProcessor", "createAheViewByData failed activities is empty", new Object[0]);
                        return;
                    }
                    ActivityBean activityBean = popxListResult.activities.get(0);
                    com.aliexpress.service.utils.l.a("AEHouyiProcessor", "requestPopxListData2 activityBean: ", new Object[]{activityBean});
                    if (iFetchResourceCallback2 != null) {
                        View viewA = y30.g.a(activity2, activityBean);
                        if (viewA == null) {
                            iFetchResourceCallback2.fetchFail();
                            com.aliexpress.service.utils.l.c("AEHouyiProcessor", "createAheViewByData failed", new Object[0]);
                            return;
                        }
                        FrameLayout frameLayout = new FrameLayout(com.aidc.immortal.a.a);
                        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
                        ViewGroup viewGroup = (ViewGroup) viewA;
                        if (viewGroup.getChildCount() > 0) {
                            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(0);
                            if (viewGroup2.getChildCount() > 0) {
                                View childAt = viewGroup2.getChildAt(0);
                                viewGroup2.removeAllViews();
                                frameLayout.addView(childAt);
                                iFetchResourceCallback2.fetchSuccess(frameLayout);
                            } else {
                                iFetchResourceCallback2.fetchFail();
                            }
                        } else {
                            iFetchResourceCallback2.fetchFail();
                        }
                        com.aliexpress.service.utils.l.a("AEHouyiProcessor", "createAheViewByData success", new Object[0]);
                    }
                } catch (Throwable th) {
                    c40.l.b("AEHouyiProcessor_requestPopxListData2", th);
                    th.printStackTrace();
                    com.aliexpress.service.utils.l.c("AEHouyiProcessor", i.a.a(th, new StringBuilder("createAheViewByData error:")), new Object[0]);
                }
            }
        }, true).f().u();
    }

    public static void f(final AEHouyiProcessor aEHouyiProcessor, final b61.b bVar, final boolean z, String str) {
        String str2;
        aEHouyiProcessor.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "870670199")) {
            iSurgeon.surgeon$dispatch("870670199", new Object[]{aEHouyiProcessor, bVar, Boolean.valueOf(z), str});
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - aEHouyiProcessor.h;
        if (j <= 5000) {
            t30.f.k(androidx.work.impl.utils.d.a("syncPopxList invoke too close, drop it, isNeedUpdatePopLayer: ", z), new Throwable("invoke-trace"));
            return;
        }
        aEHouyiProcessor.h = jElapsedRealtime;
        if (H()) {
            t30.f.k(androidx.work.impl.utils.d.a("syncPopxList, isNeedUpdatePopLayer: ", z), new Throwable("invoke-trace"));
        }
        b40.f.f(null, "AEPopLayerUUIDFetchStarted", z(j));
        final z30.d dVar = new z30.d();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "415488360")) {
            str2 = (String) iSurgeon2.surgeon$dispatch("415488360", new Object[]{aEHouyiProcessor, dVar});
        } else {
            LoginRefererHolder loginRefererHolder = LoginRefererHolder.INSTANCE;
            String loginReferer = loginRefererHolder.getLoginReferer();
            if (!TextUtils.isEmpty(loginReferer) && j61.a.b().k()) {
                dVar.putRequest(LoginRefererHolder.LOGIN_REFERER, loginReferer);
            }
            PopxListExtraParamHolder popxListExtraParamHolder = PopxListExtraParamHolder.INSTANCE;
            Map<String, String> extParam = popxListExtraParamHolder.getExtParam();
            String extKeyName = popxListExtraParamHolder.getExtKeyName();
            String positionSign = popxListExtraParamHolder.getPositionSign();
            String preloadExtParam = loginRefererHolder.getPreloadExtParam();
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject object = JSON.parseObject(preloadExtParam);
                if (object != null && !object.isEmpty()) {
                    jSONObject.putAll(object);
                }
                if (x.f(extKeyName)) {
                    jSONObject.put(extKeyName, extParam);
                }
                ShipToParam shipToParam = popxListExtraParamHolder.getShipToParam();
                if (shipToParam != null) {
                    jSONObject.put("shipToParam", shipToParam);
                }
                jSONObject.put("openDarkParam", aEHouyiProcessor.k());
                if (!jSONObject.isEmpty()) {
                    dVar.putRequest(LoginRefererHolder.EXT_PARAM, jSONObject.toJSONString());
                }
                dVar.putRequest("positionSign", positionSign);
            } catch (Exception e2) {
                c40.l.a("AEHouyiProcessor_mergeParamMap", e2);
                if (!TextUtils.isEmpty(preloadExtParam)) {
                    dVar.putRequest(LoginRefererHolder.EXT_PARAM, preloadExtParam);
                } else if (extParam != null && !extParam.isEmpty()) {
                    dVar.putRequest("positionSign", positionSign);
                    dVar.putRequest(LoginRefererHolder.EXT_PARAM, JSON.toJSONString(extParam));
                }
            }
            LoginRefererHolder.INSTANCE.updateLoginRefererAndPreloadExtParam(null, null);
            PopxListExtraParamHolder.INSTANCE.clearPopxListExt();
            str2 = positionSign;
        }
        final String str3 = TextUtils.isEmpty(str) ? str2 : str;
        aEHouyiProcessor.G(dVar);
        hc.f.d().k(dVar).j(false).h(new b61.b() { // from class: com.aliexpress.android.globalhouyiadapter.h
            public final void onBusinessResult(BusinessResult businessResult) {
                AEHouyiProcessor.b(this.a, dVar, str3, z, bVar, businessResult);
            }
        }, true).f().u();
    }

    public static AEHouyiProcessor s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-188755998") ? (AEHouyiProcessor) iSurgeon.surgeon$dispatch("-188755998", new Object[0]) : h.a;
    }

    public static String t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "319499590")) {
            return (String) iSurgeon.surgeon$dispatch("319499590", new Object[0]);
        }
        INavigationService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(INavigationService.class);
        return serviceInstance != null ? serviceInstance.getLastLaunchTID() : InitSecurityBridge.BLANK_STRING;
    }

    public static PopxListResult u(PopxListResult popxListResult, String str, String str2) {
        List<ActivityBean> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2068145985")) {
            return (PopxListResult) iSurgeon.surgeon$dispatch("-2068145985", new Object[]{popxListResult, str, str2});
        }
        if (popxListResult == null || (list = popxListResult.activities) == null || list.isEmpty()) {
            LogUtil.e("AEHouyiProcessor", "getParsedData, data invalid, return null", new Object[0]);
            b40.f.f(null, "AEPopLayerUUIDFetchedFailed", null);
            return null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        PopxListResult popxListResult2 = new PopxListResult();
        StringBuilder sb = new StringBuilder();
        Map<String, String> map = popxListResult2.popxMap;
        if (map == null) {
            popxListResult2.popxMap = new HashMap();
        } else {
            map.clear();
        }
        for (int i = 0; i < popxListResult.activities.size(); i++) {
            ActivityBean activityBean = popxListResult.activities.get(i);
            if (activityBean != null && !TextUtils.isEmpty(activityBean.uuid) && !TextUtils.isEmpty(activityBean.data)) {
                if (sb.length() == 0) {
                    sb.append(activityBean.uuid);
                } else {
                    sb.append(",");
                    sb.append(activityBean.uuid);
                }
                popxListResult2.popxMap.put(activityBean.uuid, activityBean.data);
            }
        }
        String str3 = popxListResult.globalFreqs;
        if (str3 != null) {
            popxListResult2.popxMap.put("globalFreqs", str3.toString());
        }
        List<PopPageControlManager.PageControlInfo> list2 = popxListResult.pageControl;
        if (list2 != null) {
            popxListResult2.pageControl = list2;
        }
        popxListResult2.configSet = sb.toString();
        t30.f.a("getParsedData, costTime: %sms, configSet: %s, source: %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), popxListResult2.configSet, str);
        if (PopxListResult.isValid(popxListResult2)) {
            HashMap map2 = new HashMap();
            map2.put("uuids", popxListResult2.configSet);
            map2.put("uuid", x.f(popxListResult.activities.get(0).uuid) ? popxListResult.activities.get(0).uuid : InitSecurityBridge.BLANK_STRING);
            map2.put("pageNativeName", PopLayer.m().s());
            if (x.f(str2)) {
                map2.put("positionSign", str2);
                map2.put("launchTID", t());
            }
            b40.f.f(null, "AEPopLayerUUIDFetched", map2);
        } else {
            HashMap map3 = new HashMap();
            if (x.f(str2)) {
                map3.put("positionSign", str2);
                map3.put("launchTID", t());
            }
            b40.f.f(null, "AEPopLayerUUIDFetchedFailed", map3);
        }
        popxListResult2.triggers = popxListResult.triggers;
        return popxListResult2;
    }

    public static Map z(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "671276035")) {
            return (Map) iSurgeon.surgeon$dispatch("671276035", new Object[]{Long.valueOf(j)});
        }
        HashMap map = new HashMap();
        try {
            BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
            String packageName = baseInitApplication.getPackageName();
            String strC = com.aliexpress.service.utils.u.c(baseInitApplication);
            String str = baseInitApplication.getApplicationInfo().processName;
            map.put("isForeground", String.valueOf(LogUtil.isForeground(baseInitApplication)));
            map.put("packageName", packageName);
            map.put("appInfoProcessName", str);
            map.put("myProcessName", strC);
            map.put("internalTime", String.valueOf(j));
            return map;
        } catch (Throwable th) {
            c40.l.b("AEHouyiProcessor_getProcessParam", th);
            t30.f.c("getProcessParam Exception: %s", th.getMessage());
            return map;
        }
    }

    public final Map<String, String> A() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-888297086") ? (Map) iSurgeon.surgeon$dispatch("-888297086", new Object[]{this}) : this.l;
    }

    public final void B(PopxListResult popxListResult) {
        List<ActivityBean> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-712834705")) {
            iSurgeon.surgeon$dispatch("-712834705", new Object[]{this, popxListResult});
            return;
        }
        try {
            if (this.j == null) {
                this.j = new ConcurrentHashMap<>();
            }
            if (popxListResult == null || (list = popxListResult.activities) == null || list.isEmpty()) {
                return;
            }
            for (ActivityBean activityBean : popxListResult.activities) {
                this.j.put(activityBean.uuid, activityBean.data);
            }
        } catch (Throwable th) {
            HashMap mapB = androidx.appcompat.widget.k.b("popTrackTag", "true");
            androidx.appcompat.view.menu.c.c(th, new StringBuilder(), InitSecurityBridge.BLANK_STRING, mapB, "errorMsg");
            aj1.j.g("handleActivities_Error", mapB);
            LogUtil.e("AEHouyiProcessor", i.a.a(th, new StringBuilder("handleActivities_Error:")), new Object[0]);
        }
    }

    public final void C(PopxListResult popxListResult) {
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "920465640")) {
            iSurgeon.surgeon$dispatch("920465640", new Object[]{this, popxListResult});
            return;
        }
        if (popxListResult != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "53662667")) {
                map = (Map) iSurgeon2.surgeon$dispatch("53662667", new Object[]{popxListResult});
            } else {
                List<ActivityBean> list = popxListResult.manualActs;
                if (list == null || list.isEmpty()) {
                    map = null;
                } else {
                    HashMap map2 = new HashMap();
                    for (int i = 0; i < popxListResult.manualActs.size(); i++) {
                        ActivityBean activityBean = popxListResult.manualActs.get(i);
                        if (activityBean != null && !TextUtils.isEmpty(activityBean.uuid) && !TextUtils.isEmpty(activityBean.data)) {
                            map2.put(activityBean.uuid, activityBean.data);
                        }
                    }
                    map = map2;
                }
            }
            this.l = map;
            s().K(this.l);
        }
    }

    public final AHEngine D() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "333828925")) {
            return (AHEngine) iSurgeon.surgeon$dispatch("333828925", new Object[]{this});
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        x0 x0Var = new x0(com.lazada.msg.ui.component.translationpanel.i.a("AEPoplayer", true));
        x0Var.n(AHEPopNoticeCloseEventHandler.AHE_EVENT_POPNOTICECLOSE, new AHEPopNoticeCloseEventHandler(new d40.a() { // from class: com.aliexpress.android.globalhouyiadapter.l
            @Override // d40.a
            public final void onClose() {
                ArrayList<d40.a> arrayList = this.a.f;
                if (arrayList == null || arrayList.size() <= 0) {
                    return;
                }
                ArrayList arrayList2 = (ArrayList) arrayList.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((d40.a) arrayList2.get(i)).onClose();
                }
            }
        }));
        x0Var.n(AHERiseShipToPanelEventHandler.AHE_EVENT_RISESHIPTOPANEL, new AHERiseShipToPanelEventHandler());
        x0Var.n(AHEPopCloseEventHandler.AHE_EVENT_POPLAYERCLOSE, new AHEPopCloseEventHandler());
        x0Var.n(AHETryFatigueConsumeEventHandler.AHE_EVENT_TRYFATIGUECONSUME, new AHETryFatigueConsumeEventHandler());
        x0Var.n(AHEReportEventEventHandler.AHE_EVENT_REPORTEVENT, new AHEReportEventEventHandler());
        x0Var.n(AHEAeGetAHEViewNotificationEventHandler.AHE_EVENT_AEGETAHEVIEWNOTIFICATION, new AHEAeGetAHEViewNotificationEventHandler());
        x0Var.n(AHEGotoSystemPushPermissionPageEventHandler.AHE_EVENT_GOTOSYSTEMPUSHPERMISSIONPAGE, new AHEGotoSystemPushPermissionPageEventHandler());
        g gVar = new g();
        x0Var.n(AHEPopGetCouponEventHandler.AHE_EVENT_POPGETCOUPON, new AHEPopGetCouponEventHandler(gVar));
        x0Var.n(AHESendByStrategyEventHandler.AHE_EVENT_SENDBYSTRATEGY, new AHESendByStrategyEventHandler(gVar));
        x0Var.n(AHEBatchCollectionEventHandler.AHE_EVENT_BATCHCOLLECTION, new AHEBatchCollectionEventHandler(gVar));
        x0Var.n(AHEPopGetCouponBenefitEventHandler.AHE_EVENT_POPGETCOUPONBENEFIT, new AHEPopGetCouponBenefitEventHandler(gVar));
        x0Var.n(AHECouponCodeEventHandler.AHE_EVENT_POPGETUNIONCOUPONCODE, new AHECouponCodeEventHandler(gVar));
        x0Var.n(AHEGHAPopGetCouponByCodeEventHandler.AHE_EVENT_GHAPOPGETCOUPONBYCODE, new AHEGHAPopGetCouponByCodeEventHandler(gVar));
        x0Var.n(AHEHTapEventHandler.getDX_EVENT_HTAP(), new AHEHTapEventHandler());
        HashMap map = new HashMap();
        x0Var.n(AHEPopCodeRedeemEventHandler.AHE_EVENT_POPCODEREDEEM, new AHEPopCodeRedeemEventHandler(map, gVar));
        x0Var.n(AHEPopCodeOnTextChangeEventHandler.AHE_EVENT_POPCODEONTEXTCHANGE, new AHEPopCodeOnTextChangeEventHandler(map));
        x0Var.o(new a());
        t30.f.a("initAHEEngine, costTime: %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return x0Var.h();
    }

    public final void E(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1491606543")) {
            iSurgeon.surgeon$dispatch("1491606543", new Object[]{this, application});
            return;
        }
        AEPopLayer aEPopLayer = this.b;
        aEPopLayer.b0(application);
        aEPopLayer.T(this);
        AEPLRefreshSubscriber.INSTANCE.subscribe();
        x30.a.h().i();
        c40.g.b();
        c40.g.c();
        OrangeConfig.getInstance().getConfig("ae_android_pop_orange_config", "needShowNativeCloseUUID", InitSecurityBridge.BLANK_STRING);
        OrangeConfig.getInstance().getConfig("ae_android_pop_orange_config", "preRender", "true");
        OrangeConfig.getInstance().getConfig("ae_android_pop_orange_config", "target_url_regex", ".*gcp\\/300000544\\/.*");
        h40.b.a.k();
        com.aliexpress.android.globalhouyiadapter.preloader.h hVar = com.aliexpress.android.globalhouyiadapter.preloader.h.a;
        hVar.j();
        if (hVar.h()) {
            hVar.i();
        }
    }

    public final void F(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1437584849")) {
            iSurgeon.surgeon$dispatch("-1437584849", new Object[]{this, application});
            return;
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                Thread thread = new Thread(new b(application));
                thread.setName("thread_pop");
                thread.setPriority(10);
                thread.start();
            } else {
                E(application);
            }
        } catch (Exception e2) {
            c40.l.a("AEHouyiProcessor_initialize", e2);
            LogUtil.e("AEHouyiProcessor", e2, new Object[0]);
            yg0.b.a("ALIEXPRESS_POPLAYER", "initializeException", e2);
        }
        if (application instanceof BaseApplication) {
            BaseApplication baseApplication = (BaseApplication) application;
            baseApplication.registerApplicationCallbacks(this);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1228186659")) {
                iSurgeon2.surgeon$dispatch("-1228186659", new Object[]{this, baseApplication});
            } else if (com.aliexpress.service.utils.t.a) {
                baseApplication.registerActivityLifecycleCallbacks(new o(this, baseApplication));
            }
        }
    }

    public final void G(z30.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659692568")) {
            iSurgeon.surgeon$dispatch("-659692568", new Object[]{this, dVar});
            return;
        }
        AsacHolder asacHolder = AsacHolder.INSTANCE;
        String asac = asacHolder.getAsac();
        if (!TextUtils.isEmpty(asac)) {
            ec.g.a aVar = new ec.g.a();
            aVar.a(AsacHolder.ASAC, asac);
            dVar.b = aVar.c();
        }
        asacHolder.updateAsac(null);
    }

    public final void J(Activity activity, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-546375318")) {
            iSurgeon.surgeon$dispatch("-546375318", new Object[]{this, activity, map});
            return;
        }
        if (map == null) {
            return;
        }
        String str = map.get(PhotoPickerActivity.BIZ_CODE);
        String str2 = map.get("positionSign");
        if (x.c(str)) {
            HashMap mapA = android.taobao.windvane.jsbridge.c.a("popTrackTag", "true", PhotoPickerActivity.BIZ_CODE, "POP");
            mapA.put("sceneCode", "timeLimitedStoreBenefits");
            mapA.put("message", "lackOfParam");
            mapA.put("params", JSON.toJSONString(map));
            mapA.put("launchTID", t());
            aj1.j.e("AEUGBizParamsErrorEvent", mapA);
            return;
        }
        if (x.c(str2)) {
            HashMap mapA2 = android.taobao.windvane.jsbridge.c.a("popTrackTag", "true", PhotoPickerActivity.BIZ_CODE, "POP");
            mapA2.put("sceneCode", "timeLimitedStoreBenefits");
            mapA2.put("message", "lackOfParam");
            mapA2.put("params", JSON.toJSONString(map));
            mapA2.put("launchTID", t());
            aj1.j.e("AEUGBizParamsErrorEvent", mapA2);
            return;
        }
        String config = OrangeConfig.getInstance().getConfig("ae_android_pop_orange_config", "positionSignBlackList", InitSecurityBridge.BLANK_STRING);
        if (x.c(config) || !config.contains(str2)) {
            map.put("launchTID", t());
            aj1.j.e("popxListUpdateParamChecked", map);
            PopxListExtraParamHolder.INSTANCE.updateExtParams(map);
            s().c0(null, true, str2);
        }
    }

    public final void K(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1985071063")) {
            iSurgeon.surgeon$dispatch("1985071063", new Object[]{this, map});
            return;
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : map.keySet()) {
            if (!x.e(str) && !"globalFreqs".equals(str)) {
                try {
                    String str2 = map.get(str);
                    int i = ie.a.a;
                    BaseConfigItem baseConfigItem = (BaseConfigItem) JSON.parseObject(str2, BaseConfigItem.class);
                    if (IGlobalHouyiService.Constant.TYPE_AHE.equalsIgnoreCase(baseConfigItem.type)) {
                        JSONObject object = JSON.parseObject(baseConfigItem.params);
                        String string = object.getString("name");
                        Long l = object.getLong("version");
                        String string2 = object.getString(DialogData.ActionBtn.ACTION_URL);
                        JSONObject jSONObject = object.getJSONObject(AHEWrapperView.DATA);
                        if (!TextUtils.isEmpty(string) && l != null && !TextUtils.isEmpty(string2) && jSONObject != null) {
                            AHETemplateItem aHETemplateItem = new AHETemplateItem();
                            aHETemplateItem.name = string;
                            aHETemplateItem.version = l.longValue();
                            aHETemplateItem.templateUrl = string2;
                            arrayList.add(aHETemplateItem);
                        }
                    }
                    if (x.f(baseConfigItem.params) && baseConfigItem.params.contains(IGlobalHouyiService.Constant.TYPE_DINAMICX)) {
                        HashMap map2 = new HashMap();
                        map2.put("popTrackTag", "true");
                        map2.put("activityUuid", baseConfigItem.activityUuid);
                        aj1.j.d(InitPoplayer.TAG, "stillHaveDX", map2);
                    }
                } catch (Throwable th) {
                    c40.l.b("AEHouyiProcessor_prefetchAHETemplates", th);
                    LogUtil.e("AEHouyiProcessor", th, new Object[0]);
                }
            }
        }
        if (c40.a.a().b()) {
            new x0(com.lazada.msg.ui.component.translationpanel.i.a("AEPoplayer", true)).h().k(arrayList);
        } else {
            s().o().k(arrayList);
        }
    }

    public final void L(PopxListResult popxListResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2005229154")) {
            iSurgeon.surgeon$dispatch("-2005229154", new Object[]{this, popxListResult});
            return;
        }
        try {
            PopxListResult popxListResultU = u(popxListResult, "processDataAndTriggerImmediately", I(popxListResult));
            if (PopxListResult.isInvalid(popxListResultU)) {
                LogUtil.w("AEHouyiProcessor", "processDataAndTriggerImmediately, popxListResult isInvalid, return", new Object[0]);
                return;
            }
            long jElapsedRealtime = H() ? SystemClock.elapsedRealtime() : 0L;
            K(popxListResultU.popxMap);
            synchronized (AEHouyiProcessor.class) {
                e0(popxListResultU.configSet, popxListResultU.popxMap);
            }
            if (H()) {
                LogUtil.d("AEHouyiProcessor", "processDataAndTriggerImmediately, consume: " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", new Object[0]);
            }
        } catch (Throwable th) {
            c40.l.b("AEHouyiProcessor_processDataAndTriggerImmediately", th);
            LogUtil.e("AEHouyiProcessor", th, new Object[0]);
        }
    }

    public final void M(d40.c cVar) {
        ArrayList<d40.c> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "786197637")) {
            iSurgeon.surgeon$dispatch("786197637", new Object[]{this, cVar});
        } else {
            if (cVar == null || (arrayList = this.g) == null) {
                return;
            }
            arrayList.remove(cVar);
        }
    }

    public final void N(PopLayerAHEView popLayerAHEView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-750979600")) {
            iSurgeon.surgeon$dispatch("-750979600", new Object[]{this, popLayerAHEView});
            return;
        }
        ArrayList<d40.a> arrayList = this.f;
        if (arrayList != null) {
            arrayList.remove(popLayerAHEView);
        }
    }

    public final void O(PopLayerAHEView popLayerAHEView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-986814648")) {
            iSurgeon.surgeon$dispatch("-986814648", new Object[]{this, popLayerAHEView});
            return;
        }
        ArrayList<GetCouponPhaseCallback> arrayList = this.d;
        if (arrayList != null) {
            arrayList.remove(popLayerAHEView);
        }
    }

    public final void P(AEBasePopLayerView aEBasePopLayerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-254715760")) {
            iSurgeon.surgeon$dispatch("-254715760", new Object[]{this, aEBasePopLayerView});
            return;
        }
        ArrayList<u30.a> arrayList = this.e;
        if (arrayList != null) {
            arrayList.remove(aEBasePopLayerView);
        }
    }

    public final Uri Q(Uri uri, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-780210915")) {
            return (Uri) iSurgeon.surgeon$dispatch("-780210915", new Object[]{this, uri, "dida_url", str});
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        HashMap map = new HashMap();
        for (String str2 : queryParameterNames) {
            map.put(str2, uri.getQueryParameter(str2));
        }
        map.put("dida_url", str);
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() != null) {
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append((String) entry.getKey());
                sb.append("=");
                sb.append((String) entry.getValue());
            }
        }
        return uri.buildUpon().clearQuery().encodedQuery(sb.toString()).build();
    }

    public final void R(Activity activity, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "29529157")) {
            iSurgeon.surgeon$dispatch("29529157", new Object[]{this, activity, map});
            return;
        }
        if (map == null) {
            HashMap mapA = android.taobao.windvane.jsbridge.c.a("popTrackTag", "true", PhotoPickerActivity.BIZ_CODE, "POP");
            mapA.put("sceneCode", "runtimePullRequest");
            mapA.put("message", "paramsEmpty");
            mapA.put("launchTID", t());
            aj1.j.e("AEUGBizParamsErrorEvent", mapA);
            return;
        }
        String str = map.get(PhotoPickerActivity.BIZ_CODE);
        String str2 = map.get("positionId");
        if (x.c(str)) {
            HashMap mapA2 = android.taobao.windvane.jsbridge.c.a("popTrackTag", "true", PhotoPickerActivity.BIZ_CODE, "POP");
            mapA2.put("sceneCode", "runtimePullRequest");
            mapA2.put("message", "lackOfParam");
            mapA2.put("params", JSON.toJSONString(map));
            mapA2.put("launchTID", t());
            aj1.j.e("AEUGBizParamsErrorEvent", mapA2);
            return;
        }
        if (x.c(str2)) {
            HashMap mapA3 = android.taobao.windvane.jsbridge.c.a("popTrackTag", "true", PhotoPickerActivity.BIZ_CODE, "POP");
            mapA3.put("sceneCode", "runtimePullRequest");
            mapA3.put("message", "lackOfParam");
            mapA3.put("params", JSON.toJSONString(map));
            aj1.j.e("AEUGBizParamsErrorEvent", mapA3);
            return;
        }
        HashMap mapA4 = android.taobao.windvane.jsbridge.c.a("popTrackTag", "true", PhotoPickerActivity.BIZ_CODE, "POP");
        mapA4.put("params", JSON.toJSONString(map));
        mapA4.put("launchTID", t());
        aj1.j.e("runtimePullParamChecked", mapA4);
        PopxListExtraParamHolder.INSTANCE.updateExtParams(map);
        z30.c cVar = new z30.c();
        cVar.f(str2);
        cVar.c(map);
        hc.f.d().k(cVar).h(new c(), true).j(false).f().u();
        aj1.j.e("Pop_RuntimePull", new HashMap<String, String>() { // from class: com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor.5
            {
                put("popTrackTag", "true");
            }
        });
        s().c0(null, true, map.get("positionSign"));
    }

    public final void S(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "520130589")) {
            iSurgeon.surgeon$dispatch("520130589", new Object[]{this, str});
            return;
        }
        try {
            JSONObject object = JSON.parseObject(str);
            if (!x.c(object.getString("name")) && !x.c(object.getString(DialogData.ActionBtn.ACTION_URL)) && !x.c(object.getString("version"))) {
                BaseConfigItem baseConfigItem = new BaseConfigItem();
                Event eventK = r30.c.K(InternalTriggerController.g(), InitSecurityBridge.BLANK_STRING, InternalTriggerController.f(), InternalTriggerController.g(), InternalTriggerController.d());
                ConfigItem configItem = new ConfigItem();
                PopRequest.a aVar = new PopRequest.a();
                aVar.c = true;
                aVar.b = true;
                baseConfigItem.type = IGlobalHouyiService.Constant.TYPE_AHE;
                baseConfigItem.modalThreshold = 0.8d;
                configItem.level = 1;
                baseConfigItem.layerType = "level1";
                baseConfigItem.params = str;
                baseConfigItem.appear = true;
                baseConfigItem.pageFreqIntervalSecs = -1L;
                BaseConfigItem.GlobalExtension globalExtension = new BaseConfigItem.GlobalExtension();
                baseConfigItem.globalExtension = globalExtension;
                globalExtension.interactionType = "floatNotice";
                baseConfigItem.trackUuid = "manual_float_notice";
                com.aliexpress.android.globalhouyi.trigger.k kVar = new com.aliexpress.android.globalhouyi.trigger.k(eventK, baseConfigItem, PopLayer.m().r(), r30.c.L());
                kVar.u(PopRequest.Status.WAITING);
                kVar.t(new com.aliexpress.android.globalhouyi.layermanager.b(aVar, configItem));
                kVar.j().d = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(kVar);
                r30.c.L().B(kVar);
                this.a.postDelayed(new f(arrayList), 200L);
                return;
            }
            HashMap map = new HashMap();
            map.put("popTrackTag", "true");
            map.put(PhotoPickerActivity.BIZ_CODE, "POP");
            map.put("sceneCode", "linkPopLayerParamsError");
            map.put("message", "ParamsError");
            map.put("params", str);
            aj1.j.d("showFloatNotice", "AEUGBizParamsErrorEvent", map);
        } catch (Exception e2) {
            c40.l.a("AEHouyiProcessor_showFloatNotice", e2);
            e2.getMessage();
        }
    }

    public final void T(Activity activity, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-69965314")) {
            iSurgeon.surgeon$dispatch("-69965314", new Object[]{this, activity, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            try {
                Nav.d(activity).z("aecmd://app/poplayer?event=home");
            } catch (Exception e2) {
                c40.l.a("showHomePoplayer", e2);
                LogUtil.e("AEHouyiProcessor", e2, new Object[0]);
            }
        }
    }

    public final void U(Activity activity, String str) {
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-963184033")) {
            iSurgeon.surgeon$dispatch("-963184033", new Object[]{this, activity, str});
            return;
        }
        if (H()) {
            t30.f.k("showPopLayer, activity: " + activity + ", popLayerKey: " + str, new Throwable("invoke-trace"));
        }
        Intent intent = new Intent("com.alibaba.poplayer.PopLayer.action.POP");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1812057863")) {
            map = (Map) iSurgeon2.surgeon$dispatch("-1812057863", new Object[]{str});
        } else {
            map = new HashMap();
            String strF = jb0.a.t().f(str);
            if (!TextUtils.isEmpty(str)) {
                int i = ie.a.a;
                map = (Map) JSON.parseObject(strF, Map.class);
            }
        }
        if (map != null && !map.isEmpty()) {
            String str2 = (String) map.get("animation");
            if (TextUtils.isEmpty(str2)) {
                str2 = "empty";
            }
            intent.putExtra("event", "poplayer://android_" + str2);
            intent.putExtra("param", b.b.a(str, "&type=", str2, new StringBuilder("poplayerKey=")));
            l2.a.b(activity).d(intent);
        }
        LogUtil.i("AEHouyiProcessor", "showPopLayer, activity: " + activity + ", popLayerKey: " + str, new Object[0]);
    }

    public final void V(Activity activity, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-911549680")) {
            iSurgeon.surgeon$dispatch("-911549680", new Object[]{this, activity, map});
            return;
        }
        if (H()) {
            t30.f.k("showPopLayer, activity: " + activity + ", paramMap: " + map, new Throwable("invoke-trace"));
        }
        LogUtil.i("AEHouyiProcessor", "showPopLayer, activity: " + activity + ", paramMap: " + map, new Object[0]);
        if (map != null) {
            Intent intent = new Intent("com.alibaba.poplayer.PopLayer.action.POP");
            intent.putExtra("event", "poplayer://android_" + map.get("event"));
            map.remove("event");
            StringBuilder sb = new StringBuilder();
            for (String str : map.keySet()) {
                sb.append(str);
                sb.append("=");
                sb.append(map.get(str));
                sb.append("&");
            }
            intent.putExtra("param", sb.toString());
            l2.a.b(activity).d(intent);
        }
    }

    public final void W(AEBasicFragment aEBasicFragment, String str, String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1511045054")) {
            iSurgeon.surgeon$dispatch("1511045054", new Object[]{this, aEBasicFragment, str, str2, Boolean.valueOf(z)});
            return;
        }
        if (H()) {
            t30.f.k("showPopLayer, fragment: " + aEBasicFragment + ", params: " + str + ", fragmentName: " + str2 + ", useActivityParam: " + z, new Throwable("invoke-trace"));
        }
        y30.f.c().b();
        Intent intent = new Intent("com.alibaba.poplayer.PopLayer.action.FRAGMENT_SWITCH");
        intent.putExtra("fragment_name", str2);
        if (!x.c(str)) {
            intent.putExtra("fragment_param", str);
        }
        intent.putExtra("fragment_need_activity_param", z);
        try {
            l2.a.b(aEBasicFragment.requireContext()).d(intent);
            LogUtil.i("AEHouyiProcessor", "showPopLayer, fragment: " + aEBasicFragment + ", params: " + str + ", fragmentName: " + str2 + ", useActivityParam: " + z, new Object[0]);
        } catch (Exception e2) {
            c40.l.a("AEHouyiProcessor_showPopLayer_broadcast", e2);
            LogUtil.e("AEHouyiProcessor", e2, new Object[0]);
        }
    }

    public final void X(Activity activity, String str, IFetchResourceCallback iFetchResourceCallback) {
        HashMap map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-451366316")) {
            iSurgeon.surgeon$dispatch("-451366316", new Object[]{this, activity, str, iFetchResourceCallback});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            HashMap mapA = android.taobao.windvane.jsbridge.c.a("popTrackTag", "true", PhotoPickerActivity.BIZ_CODE, "POP");
            mapA.put("sceneCode", "getPopUiCommand");
            mapA.put("message", "lackOfParam");
            aj1.j.e("AEUGBizParamsErrorEvent", mapA);
            com.aliexpress.service.utils.l.a("AEHouyiProcessor", "showPopLayerByData positionSign is null", new Object[0]);
            if (iFetchResourceCallback != null) {
                iFetchResourceCallback.fetchFail();
                return;
            }
            return;
        }
        try {
            map = (HashMap) JSON.parseObject(str, HashMap.class);
        } catch (Throwable th) {
            HashMap mapB = androidx.appcompat.widget.k.b("popTrackTag", "true");
            androidx.appcompat.view.menu.c.c(th, new StringBuilder(), InitSecurityBridge.BLANK_STRING, mapB, "errorMsg");
            aj1.j.g("showPopLayerByData_Parse_Json_Error", mapB);
            com.aliexpress.service.utils.l.c("AEHouyiProcessor", i.a.a(th, new StringBuilder("showPopLayerByData_Parse_Json_Error:")), new Object[0]);
            map = null;
        }
        if (map == null || map.isEmpty()) {
            HashMap mapA2 = android.taobao.windvane.jsbridge.c.a("popTrackTag", "true", PhotoPickerActivity.BIZ_CODE, "POP");
            mapA2.put("sceneCode", "getPopUiCommand");
            mapA2.put("message", "lackOfParam");
            aj1.j.e("AEUGBizParamsErrorEvent", mapA2);
            com.aliexpress.service.utils.l.a("AEHouyiProcessor", "showPopLayerByData dataMap is null", new Object[0]);
            if (iFetchResourceCallback != null) {
                iFetchResourceCallback.fetchFail();
                return;
            }
            return;
        }
        String str2 = (String) map.get(PhotoPickerActivity.BIZ_CODE);
        String str3 = (String) map.get("positionSign");
        String str4 = (String) map.get("positionExtKey");
        HashMap map2 = map;
        StringBuilder sbC = ag0.i.c("showPopLayerByData bizCode:", str2, ",positionSign:,positionSign:", str3, ",positionExtKey:");
        sbC.append(str4);
        com.aliexpress.service.utils.l.a("AEHouyiProcessor", sbC.toString(), new Object[0]);
        if (str3 == null) {
            HashMap mapA3 = android.taobao.windvane.jsbridge.c.a("popTrackTag", "true", PhotoPickerActivity.BIZ_CODE, "POP");
            mapA3.put("sceneCode", "getPopUiCommand");
            mapA3.put("message", "lackOfParam");
            aj1.j.e("AEUGBizParamsErrorEvent", mapA3);
            com.aliexpress.service.utils.l.a("AEHouyiProcessor", "showPopLayerByData positionSign is null", new Object[0]);
            if (iFetchResourceCallback != null) {
                iFetchResourceCallback.fetchFail();
                return;
            }
            return;
        }
        String config = OrangeConfig.getInstance().getConfig("ae_android_pop_orange_config", "popUIPositionSignBlackList", InitSecurityBridge.BLANK_STRING);
        if (!x.c(config) && config.contains(str3)) {
            if (iFetchResourceCallback != null) {
                iFetchResourceCallback.fetchFail();
                com.aliexpress.service.utils.l.c("AEHouyiProcessor", "showPopLayerByData orange switch close", new Object[0]);
                return;
            }
            return;
        }
        HashMap mapA4 = android.taobao.windvane.jsbridge.c.a("popTrackTag", "true", "extKey", str4);
        mapA4.put(PhotoPickerActivity.BIZ_CODE, str2);
        mapA4.put("positionSign", str3);
        aj1.j.e("popxListUpdateParamChecked", mapA4);
        com.aliexpress.service.utils.l.a("AEHouyiProcessor", android.taobao.windvane.embed.a.c("showPopLayerByData extKey:", str4), new Object[0]);
        d61.e.b().b(new d(activity, map2, str, iFetchResourceCallback));
    }

    public final void Y(Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1269168110")) {
            iSurgeon.surgeon$dispatch("1269168110", new Object[]{this, activity, str});
            return;
        }
        if (H()) {
            t30.f.k("showPopLayerByUri, activity: " + activity + ", poplayerUri: " + str, new Throwable("invoke-trace"));
        }
        if (activity == null || activity.isFinishing() || TextUtils.isEmpty(str) || !str.startsWith("poplayer://android_")) {
            return;
        }
        Intent intent = new Intent("com.alibaba.poplayer.PopLayer.action.POP");
        HashMap<String, String> mapC = com.aliexpress.common.util.j.c(str);
        intent.putExtra("event", str);
        if (mapC != null && !mapC.isEmpty()) {
            if (str.contains("?")) {
                intent.putExtra("event", str.substring(0, str.indexOf("?")));
            }
            StringBuilder sb = new StringBuilder();
            for (String str2 : mapC.keySet()) {
                sb.append(str2);
                sb.append("=");
                sb.append(mapC.get(str2));
                sb.append("&");
            }
            intent.putExtra("param", sb.toString());
        }
        l2.a.b(activity).d(intent);
        LogUtil.i("AEHouyiProcessor", "showPopLayerByUri, activity: " + activity + ", poplayerUri: " + str, new Object[0]);
    }

    public final void Z(Activity activity, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1667130579")) {
            iSurgeon.surgeon$dispatch("1667130579", new Object[]{this, activity, str, str2});
            return;
        }
        if (H()) {
            t30.f.k("showPopLayer, activity: " + activity, new Throwable("invoke-trace"));
        }
        LogUtil.i("AEHouyiProcessor", "showPopLayer, activity: " + activity, new Object[0]);
        Intent intent = new Intent("com.alibaba.poplayer.PopLayer.action.POP");
        intent.putExtra("param", str2);
        intent.putExtra("event", Uri.parse(str).buildUpon().appendQueryParameter("openType", "directly").build().toString());
        l2.a.b(activity).d(intent);
    }

    public final void a0(Activity activity, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1496843936")) {
            iSurgeon.surgeon$dispatch("-1496843936", new Object[]{this, activity, map});
        } else {
            b0(activity, map, InitSecurityBridge.BLANK_STRING);
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x027e A[Catch: Exception -> 0x0089, TRY_LEAVE, TryCatch #2 {Exception -> 0x0089, blocks: (B:6:0x0040, B:9:0x006d, B:11:0x0079, B:15:0x0091, B:17:0x00a8, B:24:0x00c6, B:26:0x00cc, B:64:0x023d, B:66:0x027e, B:71:0x02a1, B:74:0x02b8, B:76:0x02c4, B:79:0x02e4, B:78:0x02de, B:70:0x0292, B:73:0x02b1, B:50:0x01a6, B:38:0x0113, B:52:0x01ec, B:54:0x01f7, B:57:0x0201, B:58:0x020b, B:60:0x0211, B:62:0x0228, B:67:0x0282, B:39:0x015a, B:41:0x0161, B:44:0x016b, B:46:0x0182, B:48:0x018b), top: B:87:0x0040, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x02b1 A[Catch: Exception -> 0x0089, TryCatch #2 {Exception -> 0x0089, blocks: (B:6:0x0040, B:9:0x006d, B:11:0x0079, B:15:0x0091, B:17:0x00a8, B:24:0x00c6, B:26:0x00cc, B:64:0x023d, B:66:0x027e, B:71:0x02a1, B:74:0x02b8, B:76:0x02c4, B:79:0x02e4, B:78:0x02de, B:70:0x0292, B:73:0x02b1, B:50:0x01a6, B:38:0x0113, B:52:0x01ec, B:54:0x01f7, B:57:0x0201, B:58:0x020b, B:60:0x0211, B:62:0x0228, B:67:0x0282, B:39:0x015a, B:41:0x0161, B:44:0x016b, B:46:0x0182, B:48:0x018b), top: B:87:0x0040, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x02c4 A[Catch: Exception -> 0x0089, TryCatch #2 {Exception -> 0x0089, blocks: (B:6:0x0040, B:9:0x006d, B:11:0x0079, B:15:0x0091, B:17:0x00a8, B:24:0x00c6, B:26:0x00cc, B:64:0x023d, B:66:0x027e, B:71:0x02a1, B:74:0x02b8, B:76:0x02c4, B:79:0x02e4, B:78:0x02de, B:70:0x0292, B:73:0x02b1, B:50:0x01a6, B:38:0x0113, B:52:0x01ec, B:54:0x01f7, B:57:0x0201, B:58:0x020b, B:60:0x0211, B:62:0x0228, B:67:0x0282, B:39:0x015a, B:41:0x0161, B:44:0x016b, B:46:0x0182, B:48:0x018b), top: B:87:0x0040, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x02de A[Catch: Exception -> 0x0089, TryCatch #2 {Exception -> 0x0089, blocks: (B:6:0x0040, B:9:0x006d, B:11:0x0079, B:15:0x0091, B:17:0x00a8, B:24:0x00c6, B:26:0x00cc, B:64:0x023d, B:66:0x027e, B:71:0x02a1, B:74:0x02b8, B:76:0x02c4, B:79:0x02e4, B:78:0x02de, B:70:0x0292, B:73:0x02b1, B:50:0x01a6, B:38:0x0113, B:52:0x01ec, B:54:0x01f7, B:57:0x0201, B:58:0x020b, B:60:0x0211, B:62:0x0228, B:67:0x0282, B:39:0x015a, B:41:0x0161, B:44:0x016b, B:46:0x0182, B:48:0x018b), top: B:87:0x0040, inners: #0, #3 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x02c4, please report this as an issue */
    public final void b0(Activity activity, Map<String, String> map, String str) {
        String str2;
        String strDecode;
        String str3 = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2126875434")) {
            iSurgeon.surgeon$dispatch("2126875434", new Object[]{this, activity, map, str});
            return;
        }
        try {
            BaseConfigItem baseConfigItem = new BaseConfigItem();
            Event eventK = r30.c.K(InternalTriggerController.g(), InitSecurityBridge.BLANK_STRING, InternalTriggerController.f(), InternalTriggerController.g(), InternalTriggerController.d());
            ConfigItem configItem = new ConfigItem();
            PopRequest.a aVar = new PopRequest.a();
            if (map.containsKey(DialogData.ActionBtn.ACTION_URL)) {
                String str4 = map.get(DialogData.ActionBtn.ACTION_URL);
                boolean zEquals = map.containsKey("bizType") ? "shake".equals(map.get("bizType")) : false;
                String str5 = map.get("activityUuid");
                boolean z = zEquals;
                String str6 = map.get("activityData");
                boolean z2 = x.f(str5) && x.f(str6);
                if (z2) {
                    if (H()) {
                        LogUtil.d("AEHouyiProcessor", "showWebPopLayer, manual case2, activityUuid=" + str5 + ", activityDataRaw=" + str6, new Object[0]);
                    }
                    try {
                        strDecode = URLDecoder.decode(str6, "UTF-8");
                        try {
                            if (H()) {
                                LogUtil.d("AEHouyiProcessor", "showWebPopLayer, manual case2, activityData=" + strDecode, new Object[0]);
                            }
                        } catch (Throwable th) {
                            th = th;
                            HashMap map2 = new HashMap();
                            map2.put("popTrackTag", "true");
                            map2.put("activityUuid", str5);
                            StringBuilder sb = new StringBuilder();
                            Throwable th2 = th;
                            sb.append(th2.getMessage());
                            sb.append(InitSecurityBridge.BLANK_STRING);
                            map2.put("errorMsg", sb.toString());
                            aj1.j.e("manual_web_pop_decode_failed", map2);
                            LogUtil.e("AEHouyiProcessor", "showWebPopLayer, URLDecoder decode failed, uuid=" + str5 + ", msg=" + th2.getMessage(), new Object[0]);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        strDecode = str6;
                    }
                    try {
                        JSON.parseObject(strDecode);
                        if (this.j == null) {
                            this.j = new ConcurrentHashMap<>();
                        }
                        this.j.put(str5, new org.json.JSONObject(strDecode).toString());
                        if (!str4.contains("activityUuid=") && !str4.contains("activityUuid%3D")) {
                            str4 = str4 + "%26activityUuid%3D" + str5;
                        }
                        map = map;
                        str3 = strDecode;
                        str2 = "manual_web_pop_invalid_data";
                    } catch (Throwable th4) {
                        HashMap map3 = new HashMap();
                        map3.put("popTrackTag", "true");
                        map3.put("activityUuid", str5);
                        map3.put("activityDataRaw", str6);
                        map3.put("errorMsg", th4.getMessage() + InitSecurityBridge.BLANK_STRING);
                        str2 = r10;
                        aj1.j.e(str2, map3);
                        LogUtil.e("AEHouyiProcessor", "showWebPopLayer, invalid activityData json, uuid=" + str5, new Object[0]);
                        str3 = strDecode;
                    }
                    map.put(r25, str4);
                    LogUtil.d("AEHouyiProcessor", "showWebPopLayer url:" + str4, new Object[0]);
                    aVar.c = true;
                    aVar.b = true;
                    baseConfigItem.bizType = map.get("bizType");
                    baseConfigItem.type = IGlobalHouyiService.Constant.TYPE_WEBVIEW;
                    baseConfigItem.modalThreshold = 0.8d;
                    baseConfigItem.layerType = "level4";
                    if (z2) {
                        baseConfigItem.uuid = str5;
                        baseConfigItem.activityUuid = str5;
                        try {
                            org.json.JSONObject jSONObject = new org.json.JSONObject(str3);
                            jSONObject.put(DialogData.ActionBtn.ACTION_URL, str4);
                            baseConfigItem.params = jSONObject.toString();
                        } catch (Throwable th5) {
                            HashMap map4 = new HashMap();
                            map4.put("errorMsg", th5.getMessage());
                            aj1.j.g(str2, map4);
                        }
                        baseConfigItem.url = str4;
                        BaseConfigItem.GlobalExtension globalExtension = new BaseConfigItem.GlobalExtension();
                        baseConfigItem.globalExtension = globalExtension;
                        globalExtension.interactionType = "poplayer";
                    } else {
                        baseConfigItem.params = JSON.toJSONString(map);
                    }
                    baseConfigItem.appear = true;
                    baseConfigItem.pageFreqIntervalSecs = -1L;
                    if (x.f(str)) {
                        baseConfigItem.trackUuid = "manual_web_pop_" + str;
                    } else {
                        baseConfigItem.trackUuid = "manual_web_pop";
                    }
                    configItem.level = 4;
                    com.aliexpress.android.globalhouyi.trigger.k kVar = new com.aliexpress.android.globalhouyi.trigger.k(eventK, baseConfigItem, PopLayer.m().r(), r30.c.L());
                    kVar.u(PopRequest.Status.WAITING);
                    kVar.t(new com.aliexpress.android.globalhouyi.layermanager.b(aVar, configItem));
                    ArrayList<? extends PopRequest> arrayList = new ArrayList<>();
                    arrayList.add(kVar);
                    com.aliexpress.android.globalhouyi.layermanager.d.f().m(arrayList);
                }
                str2 = "manual_web_pop_invalid_data";
                PopxListResult popxListResultY = s().y();
                if (popxListResultY != null && popxListResultY.popxMap.size() > 0 && !z) {
                    for (String str7 : popxListResultY.popxMap.keySet()) {
                        if (popxListResultY.popxMap.get(str7).contains("app/showwebpop")) {
                            str4 = str4 + "%26activityUuid%3D" + str7;
                            break;
                        }
                    }
                }
                map.put(r25, str4);
                LogUtil.d("AEHouyiProcessor", "showWebPopLayer url:" + str4, new Object[0]);
                aVar.c = true;
                aVar.b = true;
                baseConfigItem.bizType = map.get("bizType");
                baseConfigItem.type = IGlobalHouyiService.Constant.TYPE_WEBVIEW;
                baseConfigItem.modalThreshold = 0.8d;
                baseConfigItem.layerType = "level4";
                if (z2) {
                    baseConfigItem.uuid = str5;
                    baseConfigItem.activityUuid = str5;
                    org.json.JSONObject jSONObject2 = new org.json.JSONObject(str3);
                    jSONObject2.put(DialogData.ActionBtn.ACTION_URL, str4);
                    baseConfigItem.params = jSONObject2.toString();
                    baseConfigItem.url = str4;
                    BaseConfigItem.GlobalExtension globalExtension2 = new BaseConfigItem.GlobalExtension();
                    baseConfigItem.globalExtension = globalExtension2;
                    globalExtension2.interactionType = "poplayer";
                } else {
                    baseConfigItem.params = JSON.toJSONString(map);
                }
                baseConfigItem.appear = true;
                baseConfigItem.pageFreqIntervalSecs = -1L;
                if (x.f(str)) {
                    baseConfigItem.trackUuid = "manual_web_pop_" + str;
                } else {
                    baseConfigItem.trackUuid = "manual_web_pop";
                }
                configItem.level = 4;
                com.aliexpress.android.globalhouyi.trigger.k kVar2 = new com.aliexpress.android.globalhouyi.trigger.k(eventK, baseConfigItem, PopLayer.m().r(), r30.c.L());
                kVar2.u(PopRequest.Status.WAITING);
                kVar2.t(new com.aliexpress.android.globalhouyi.layermanager.b(aVar, configItem));
                ArrayList<? extends PopRequest> arrayList2 = new ArrayList<>();
                arrayList2.add(kVar2);
                com.aliexpress.android.globalhouyi.layermanager.d.f().m(arrayList2);
            }
        } catch (Exception e2) {
            c40.l.a("AEHouyiProcessor_showWebPopLayer", e2);
            e2.getMessage();
        }
    }

    public final void c0(b61.b bVar, boolean z, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "841078123")) {
            iSurgeon.surgeon$dispatch("841078123", new Object[]{this, bVar, Boolean.valueOf(z), str});
            return;
        }
        if (!LogUtil.isMainProcess(H())) {
            LogUtil.w("AEHouyiProcessor", "syncPopxList, not main process, return", new Object[0]);
            b40.f.f(null, "AEPopLayerSyncDataReturn", z(0L));
            return;
        }
        if (dh0.m.a.a()) {
            return;
        }
        if (LogUtil.isForeground(com.aidc.immortal.a.a) || !r.c()) {
            d61.e.b().b(new e(bVar, z, str));
            return;
        }
        com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class);
        if (com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class).isSendHomeUiInteractiveNoDelayEvent()) {
            LogUtil.w("AEHouyiProcessor", "syncPopxList, not foreground and not Interactive, return", new Object[0]);
            b40.f.f(null, "AEPopLayerBackgroundSync_Return", z(0L));
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IConfigUpdateAdapter
    public final void configsUpdateListener(String str, List<BaseConfigItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1674594729")) {
            iSurgeon.surgeon$dispatch("-1674594729", new Object[]{this, str, list});
        } else {
            t30.f.c("configsUpdateListener, fromType: %s, configItemList size: %s", str, list != null ? String.valueOf(list.size()) : "NULL");
        }
    }

    public final void d0(String str, Map<String, String> map, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1025554504")) {
            iSurgeon.surgeon$dispatch("-1025554504", new Object[]{this, str, map, Boolean.valueOf(z)});
            return;
        }
        synchronized (AEHouyiProcessor.class) {
            try {
                this.k = new PopxListResult(map, str);
                if (z) {
                    this.b.a0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e0(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "757321130")) {
            iSurgeon.surgeon$dispatch("757321130", new Object[]{this, str, map});
            return;
        }
        try {
            String str2 = this.k != null ? this.k.configSet : InitSecurityBridge.BLANK_STRING;
            if (!TextUtils.isEmpty(str2)) {
                if (str.contains(",")) {
                    String[] strArrSplit = str.split(",");
                    StringBuilder sb = new StringBuilder(str2);
                    for (String str3 : strArrSplit) {
                        if (!str2.contains(str3)) {
                            sb.append(",");
                            sb.append(str3);
                        }
                    }
                    str = sb.toString();
                } else if (str2.contains(str)) {
                    str = InitSecurityBridge.BLANK_STRING;
                } else {
                    str = str2 + "," + str;
                }
            }
            Map<String, String> map2 = this.k != null ? this.k.popxMap : null;
            if (map2 != null && !map2.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        map2.put(entry.getKey(), entry.getValue());
                    }
                }
                map = map2;
            }
            this.k = new PopxListResult(map, str);
            this.b.a0();
        } catch (Throwable th) {
            c40.l.b("updateCacheConfigAsyncIncremental", th);
            LogUtil.e("AEHouyiProcessor", th, new Object[0]);
        }
    }

    public final void g(d40.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-208331630")) {
            iSurgeon.surgeon$dispatch("-208331630", new Object[]{this, cVar});
            return;
        }
        if (cVar != null) {
            if (this.g == null) {
                this.g = new ArrayList<>();
            }
            if (this.g.contains(cVar)) {
                return;
            }
            this.g.add(cVar);
        }
    }

    public final void h(PopLayerAHEView popLayerAHEView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1141879235")) {
            iSurgeon.surgeon$dispatch("1141879235", new Object[]{this, popLayerAHEView});
            return;
        }
        if (this.f == null) {
            this.f = new ArrayList<>();
        }
        if (this.f.contains(popLayerAHEView)) {
            return;
        }
        this.f.add(popLayerAHEView);
    }

    public final void i(PopLayerAHEView popLayerAHEView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "277218459")) {
            iSurgeon.surgeon$dispatch("277218459", new Object[]{this, popLayerAHEView});
            return;
        }
        if (this.d == null) {
            this.d = new ArrayList<>();
        }
        if (this.d.contains(popLayerAHEView)) {
            return;
        }
        this.d.add(popLayerAHEView);
    }

    public final void j(AEBasePopLayerView aEBasePopLayerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-502600477")) {
            iSurgeon.surgeon$dispatch("-502600477", new Object[]{this, aEBasePopLayerView});
            return;
        }
        if (this.e == null) {
            this.e = new ArrayList<>();
        }
        if (this.e.contains(aEBasePopLayerView)) {
            return;
        }
        this.e.add(aEBasePopLayerView);
    }

    public final JSONObject k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1026634817")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1026634817", new Object[]{this});
        }
        JSONObject jSONObject = new JSONObject();
        if (dh0.f.h()) {
            jSONObject.put("systemDark", Boolean.valueOf(dh0.f.i()));
            jSONObject.put("aeAppDark", Boolean.valueOf(dh0.f.g()));
            return jSONObject;
        }
        Boolean bool = Boolean.FALSE;
        jSONObject.put("systemDark", bool);
        jSONObject.put("aeAppDark", bool);
        return jSONObject;
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1363647372")) {
            iSurgeon.surgeon$dispatch("-1363647372", new Object[]{this});
        } else if (c40.a.a().b()) {
            this.c = null;
        }
    }

    public final void m(AEBasicFragment aEBasicFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1955727690")) {
            iSurgeon.surgeon$dispatch("-1955727690", new Object[]{this, aEBasicFragment, str});
            return;
        }
        if (aEBasicFragment == null || str == null) {
            return;
        }
        try {
            Intent intent = new Intent("com.alibaba.poplayer.PopLayer.action.FRAGMENT_SWITCH");
            intent.putExtra("fragment_name", str);
            intent.putExtra("fragment_need_activity_param", false);
            intent.putExtra("param", "clean");
            l2.a.b(aEBasicFragment.requireContext()).d(intent);
        } catch (Exception e2) {
            c40.l.a("AEHouyiProcessor_clearFragmentPopTrace", e2);
            LogUtil.e("AEHouyiProcessor", e2, new Object[0]);
        }
    }

    public final com.aliexpress.android.globalhouyi.trigger.k n(Activity activity, String str, double d2, Map<String, String> map, String str2, AEPopLayerPureViewCallback aEPopLayerPureViewCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "492212440")) {
            return (com.aliexpress.android.globalhouyi.trigger.k) iSurgeon.surgeon$dispatch("492212440", new Object[]{this, activity, str, Double.valueOf(d2), map, str2, aEPopLayerPureViewCallback});
        }
        BaseConfigItem baseConfigItem = new BaseConfigItem();
        Event eventK = r30.c.K(InternalTriggerController.g(), InitSecurityBridge.BLANK_STRING, InternalTriggerController.f(), InternalTriggerController.g(), InternalTriggerController.d());
        ConfigItem configItem = new ConfigItem();
        PopRequest.a aVar = new PopRequest.a();
        if (IGlobalHouyiService.Constant.TYPE_WEBVIEW.equals(str) && !map.containsKey(DialogData.ActionBtn.ACTION_URL)) {
            if (aEPopLayerPureViewCallback == null) {
                return null;
            }
            aEPopLayerPureViewCallback.onPopLayerPureViewCreateFailed("web pop's url is null");
            return null;
        }
        s().y();
        aVar.c = true;
        aVar.b = true;
        baseConfigItem.type = str;
        baseConfigItem.modalThreshold = d2;
        baseConfigItem.params = JSON.toJSONString(map);
        baseConfigItem.appear = true;
        baseConfigItem.pageFreqIntervalSecs = -1L;
        if (x.f(str2)) {
            baseConfigItem.trackUuid = str2;
        }
        com.aliexpress.android.globalhouyi.trigger.k kVar = new com.aliexpress.android.globalhouyi.trigger.k(eventK, baseConfigItem, PopLayer.m().r(), r30.c.L());
        kVar.t(new com.aliexpress.android.globalhouyi.layermanager.b(aVar, configItem));
        return kVar;
    }

    public final AHEngine o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-609159999")) {
            return (AHEngine) iSurgeon.surgeon$dispatch("-609159999", new Object[]{this});
        }
        if (this.c == null) {
            synchronized (this) {
                try {
                    if (this.c == null) {
                        this.c = D();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.c;
    }

    public final void onApplicationEnterBackground(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2010372652")) {
            iSurgeon.surgeon$dispatch("-2010372652", new Object[]{this, application});
            return;
        }
        t30.f.a("AEHouyiProcessor", "onApplicationEnterBackground");
        x30.e.a.f();
        if (c40.a.a().b()) {
            EventCenter.b().d(EventBean.build(EventType.build(HouyiEventConstants.ON_APP_SWITCH_BACKGROUND_EVENT, HouyiEventConstants.ON_APP_SWITCH_BACKGROUND_EVENT_ID)));
            return;
        }
        ArrayList<u30.a> arrayList = this.e;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) arrayList.clone();
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            ((u30.a) arrayList2.get(i)).onEnterBackground();
        }
    }

    public final void onApplicationEnterForeground(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2025588631")) {
            iSurgeon.surgeon$dispatch("-2025588631", new Object[]{this, application});
            return;
        }
        x30.e.a.g();
        t30.f.a("AEHouyiProcessor", "onApplicationEnterForeground");
        if (c40.a.a().b()) {
            EventCenter.b().d(EventBean.build(EventType.build(HouyiEventConstants.ON_APP_SWITCH_FOREGROUND_EVENT, HouyiEventConstants.ON_APP_SWITCH_FOREGROUND_EVENT_ID)));
            return;
        }
        ArrayList<u30.a> arrayList = this.e;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) arrayList.clone();
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            ((u30.a) arrayList2.get(i)).onEnterForeground();
        }
    }

    public void onEventHandler(EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "421630015")) {
            iSurgeon.surgeon$dispatch("421630015", new Object[]{this, eventBean});
            return;
        }
        if (eventBean == null) {
            return;
        }
        int eventId = eventBean.getEventId();
        Handler handler = this.a;
        if (eventId == 100 && Objects.equals(eventBean.getEventName(), "AccountEventNew")) {
            handler.postDelayed(new i(this, 0), 300L);
        } else if (eventBean.getEventId() == 100 && Objects.equals(eventBean.getEventName(), "create_passkey_page_close")) {
            handler.postDelayed(new i(this, 0), 300L);
        }
    }

    public final Map<String, String> p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-350378788") ? (Map) iSurgeon.surgeon$dispatch("-350378788", new Object[]{this}) : this.j;
    }

    public final Map<String, String> q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "388009933") ? (Map) iSurgeon.surgeon$dispatch("388009933", new Object[]{this}) : this.m;
    }

    @Nullable
    public final Activity r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1950006054") ? (Activity) iSurgeon.surgeon$dispatch("-1950006054", new Object[]{this}) : this.b.r();
    }

    public final void v(Activity activity, String str, double d2, Map<String, String> map, AEPopLayerPureViewCallback aEPopLayerPureViewCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-116764481")) {
            iSurgeon.surgeon$dispatch("-116764481", new Object[]{this, activity, str, Double.valueOf(d2), map, aEPopLayerPureViewCallback});
        } else {
            w(activity, str, d2, map, "manual_pure_pop", aEPopLayerPureViewCallback);
        }
    }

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
    public final void w(Activity activity, String str, double d2, Map<String, String> map, String str2, AEPopLayerPureViewCallback aEPopLayerPureViewCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "711079753")) {
            iSurgeon.surgeon$dispatch("711079753", new Object[]{this, activity, str, Double.valueOf(d2), map, str2, aEPopLayerPureViewCallback});
            return;
        }
        try {
            if (map == null) {
                if (aEPopLayerPureViewCallback != null) {
                    aEPopLayerPureViewCallback.onPopLayerPureViewCreateFailed("paramMap is null");
                    return;
                }
                return;
            }
            com.aliexpress.android.globalhouyi.trigger.k kVarN = n(activity, str, d2, map, str2, aEPopLayerPureViewCallback);
            PopLayerBaseView popLayerBaseViewA = z20.a.c().a(activity, str);
            kVarN.r(popLayerBaseViewA);
            popLayerBaseViewA.setPopRequest(kVarN);
            try {
                popLayerBaseViewA.init(activity, kVarN);
            } catch (Throwable th) {
                c40.l.b("getPopPureView_init_error", th);
                t30.f.h("PopLayerView init fail.", th);
                if (aEPopLayerPureViewCallback != null) {
                    aEPopLayerPureViewCallback.onPopLayerPureViewCreateFailed("PopLayerView init fail." + th.getMessage());
                }
            }
            try {
                popLayerBaseViewA.onViewAdded(activity);
            } catch (Throwable th2) {
                c40.l.b("getPopPureView_onViewAdded_error", th2);
                t30.f.h("PopLayerView onViewAdded fail.", th2);
                if (aEPopLayerPureViewCallback != null) {
                    aEPopLayerPureViewCallback.onPopLayerPureViewCreateFailed("PopLayerView onViewAdded fail." + th2.getMessage());
                }
            }
            popLayerBaseViewA.displayMe();
            if (aEPopLayerPureViewCallback != null) {
                aEPopLayerPureViewCallback.onPopLayerPureViewCreated(popLayerBaseViewA);
            }
        } catch (Exception e2) {
            c40.l.a("AEHouyiProcessor_getPopPureView", e2);
            if (aEPopLayerPureViewCallback != null) {
                aEPopLayerPureViewCallback.onPopLayerPureViewCreateFailed(e2.getMessage());
            }
            e2.getMessage();
        }
    }

    public final String x(String str) {
        JSONArray jSONArray;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227258912")) {
            return (String) iSurgeon.surgeon$dispatch("-1227258912", new Object[]{this, str});
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject object = JSON.parseObject(str);
                if (object != null && (jSONArray = object.getJSONArray("result")) != null && !jSONArray.isEmpty() && (jSONObject = jSONArray.getJSONObject(0)) != null) {
                    String string = jSONObject.getString("activityId");
                    String string2 = jSONObject.getString("positionId");
                    JSONObject jSONObject2 = jSONObject.getJSONObject("content");
                    if (jSONObject2 != null) {
                        SharedPreferences.Editor editorEdit = com.aidc.immortal.a.a.getSharedPreferences("AE_POP_STORAGE", 0).edit();
                        editorEdit.putString("AE_POP_STORAGE_AERuntimePull", String.valueOf(jSONObject2));
                        editorEdit.apply();
                        JSONArray jSONArray2 = jSONObject.getJSONArray("uris");
                        String string3 = jSONObject2.getString(DialogData.ActionBtn.ACTION_URL);
                        String string4 = jSONObject2.getString("jsComboUrl");
                        JSONObject jSONObject3 = jSONObject2.getJSONObject(AHEWrapperView.DATA);
                        if (jSONObject3 != null) {
                            String string5 = jSONObject3.getString("deliveryLoginReferer");
                            String string6 = jSONObject3.getString(LoginRefererHolder.PRELOAD_EXT_PARAM);
                            if (!TextUtils.isEmpty(string5)) {
                                if (string == null) {
                                    string = InitSecurityBridge.BLANK_STRING;
                                }
                                this.n = string;
                                if (string2 == null) {
                                    string2 = InitSecurityBridge.BLANK_STRING;
                                }
                                this.p = string2;
                                this.o = string5;
                                if (string6 == null) {
                                    string6 = InitSecurityBridge.BLANK_STRING;
                                }
                                this.q = string6;
                                if (jSONArray2 != null && !jSONArray2.isEmpty()) {
                                    for (int i = 0; i < jSONArray2.size(); i++) {
                                        String string7 = jSONArray2.getString(i);
                                        if (!TextUtils.isEmpty(string7)) {
                                            this.r.add(string7);
                                        }
                                    }
                                }
                            }
                        }
                        if (x.f(string3)) {
                            Uri uriQ = Uri.parse(string3);
                            if (x.f(string4)) {
                                String queryParameter = uriQ.getQueryParameter("dida_url");
                                uriQ = x.f(queryParameter) ? Q(uriQ, String.valueOf(Uri.parse(queryParameter).buildUpon().appendQueryParameter("jsUrl", string4).build())) : uriQ.buildUpon().appendQueryParameter("jsUrl", string4).build();
                            }
                            return uriQ.toString();
                        }
                    }
                }
            } catch (Exception e2) {
                c40.l.a("getPopUrl", e2);
                return InitSecurityBridge.BLANK_STRING;
            }
        }
        return InitSecurityBridge.BLANK_STRING;
    }

    public final PopxListResult y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1121070396") ? (PopxListResult) iSurgeon.surgeon$dispatch("1121070396", new Object[]{this}) : this.k;
    }
}
