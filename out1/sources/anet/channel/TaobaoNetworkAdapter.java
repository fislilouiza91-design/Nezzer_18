package anet.channel;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import anet.channel.entity.ENV;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.preset.AEStrategyPresetIp;
import anet.channel.util.ALog;
import anetwork.channel.http.NetworkSdkSetting;
import com.ahe.jscore.sdk.env.EnvManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.FlowCenter;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.analysis.v3.FalcoGlobalTracer;
import com.taobao.analysis.v3.FalcoTracer;
import com.taobao.orange.OrangeConfig;
import com.taobao.tlog.adapter.AdapterForTLog;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TaobaoNetworkAdapter implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "awcn.TaobaoNetworkAdapter";
    public static AtomicBoolean isInited = new AtomicBoolean();

    public static final class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f3739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ HashMap f3740b;

        public a(Context context, HashMap map) {
            this.f3739a = context;
            this.f3740b = map;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-594967596")) {
                iSurgeon.surgeon$dispatch("-594967596", new Object[]{this});
                return;
            }
            TaobaoNetworkAdapter.initConfigAsync(this.f3739a, this.f3740b);
            if (anet.channel.b.S0()) {
                n3.b.a();
                n3.b.g();
            }
        }
    }

    public static final class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public class a implements v3.c {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // v3.c
            public final boolean a(String str, Map<String, String> map) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "414887370") ? ((Boolean) iSurgeon.surgeon$dispatch("414887370", new Object[]{this, str, map})).booleanValue() : "weex".equals(map.get("f-refer"));
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1722363689")) {
                iSurgeon.surgeon$dispatch("-1722363689", new Object[]{this});
                return;
            }
            try {
                if (g.o()) {
                    b3.a aVar = new b3.a(null);
                    aVar.a();
                    v3.b.a(aVar, new a());
                    for (v3.a aVar2 : w3.b.f16710d) {
                        Boolean boolH = u3.a.h(TextUtils.isEmpty(aVar2.f16571c) ? "network_http_cache_isolation" : "network_http_cache_" + aVar2.f16571c);
                        if (boolH != null && boolH.booleanValue()) {
                            b3.a aVar3 = new b3.a(aVar2);
                            aVar3.a();
                            v3.b.a(aVar3, aVar2.f16574f);
                        }
                    }
                }
            } catch (Exception e10) {
                ALog.d(TaobaoNetworkAdapter.TAG, "[httpCacheInit]error.", null, e10, new Object[0]);
            }
        }
    }

    private static void fillInitHosts() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1266327526")) {
            iSurgeon.surgeon$dispatch("-1266327526", new Object[0]);
            return;
        }
        if ("com.alibaba.aliexpresshd".equals(g.f())) {
            anet.channel.strategy.s.c().h("www.aliexpress.com", "/ssr");
            if (anet.channel.b.F()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add("acs.aliexpress.com");
                arrayList.add("recom-acs.aliexpress.com");
                arrayList.add("www.aliexpress.com/ssr");
                arrayList.add("ae-pic-a1.aliexpress-media.com");
                arrayList.add("assets.aliexpress-media.com");
                ALog.f(TAG, "add amdcPresetHosts: " + arrayList, null, new Object[0]);
                r3.g.f().a(arrayList);
            }
            r3.g.f().l(new ArrayList<String>() { // from class: anet.channel.TaobaoNetworkAdapter.2
                {
                    add("acs.aliexpress.com");
                }
            });
            return;
        }
        if (("com.lazada.android".equals(g.f()) || "com.lazada.android.dev".equals(g.f())) && anet.channel.b.F()) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("acs-m.lazada.co.id");
            arrayList2.add("acs-m.lazada.com.ph");
            arrayList2.add("acs-m.lazada.co.th");
            arrayList2.add("acs-m.lazada.com.my");
            arrayList2.add("acs-m.lazada.vn");
            arrayList2.add("acs-m.lazada.sg");
            ALog.f(TAG, "add amdcPresetHosts: " + arrayList2, null, new Object[0]);
            r3.g.f().a(arrayList2);
        }
    }

    public static void init(Context context, HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1994033843")) {
            iSurgeon.surgeon$dispatch("1994033843", new Object[]{context, map});
            return;
        }
        if (isInited.compareAndSet(false, true)) {
            i3.a aVar = new i3.a();
            if ((ALog.f4169d || !i3.a.class.getSimpleName().toLowerCase().contains("tlog")) && AdapterForTLog.isValid()) {
                ALog.f4168c = aVar;
            }
            c3.b bVar = new c3.b();
            if (w3.b.N != null) {
                w3.b.N.getClass();
                OrangeConfig.getInstance().unregisterListener(new String[]{"networkSdk"});
            }
            try {
                OrangeConfig.getInstance().registerListener(new String[]{"networkSdk", "amdc", "amdc_domain_version_config"}, new c3.a());
                c3.b.a("networkSdk", "network_empty_scheme_https_switch", "true");
                c3.b.a("amdc", "amdc_control_mode", null);
                c3.b.a("amdc_domain_version_config", "domain_version", null);
            } catch (Exception e10) {
                ALog.d("awcn.OrangeConfigImpl", "register fail", null, e10, new Object[0]);
            }
            w3.b.N = bVar;
            y2.a.f17057a = new y2.a.C0231a(new y2.c());
            fillInitHosts();
            if (map != null) {
                String str = (String) map.get("networkABComponent");
                String str2 = (String) map.get("networkABModule");
                if (str != null && str2 != null) {
                    u3.a.f16324e = str;
                    u3.a.f16325f = str2;
                    ALog.e("awcn.ABSwitchUtils", com.facebook.m.c("updateABSwitchConfig: ", str, ", ", str2), null, new Object[0]);
                }
                if (map.containsKey("isNextLaunch")) {
                    anet.channel.b.p3();
                }
                if ("com.taobao.taobao".equals((String) map.get("process"))) {
                    anet.channel.b.w1(true);
                    w3.b.f16723q = true;
                }
                Boolean boolH = u3.a.h("network_ticket_store");
                if (boolH != null) {
                    anet.channel.b.q3(boolH.booleanValue());
                }
            }
            u3.a.g(context);
            setCustomSettings();
            if (w3.b.M) {
                t3.b.g(new a(context, map));
                return;
            }
            initConfigAsync(context, map);
            if (anet.channel.b.S0()) {
                n3.b.a();
                n3.b.g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initConfigAsync(Context context, HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "717955507")) {
            iSurgeon.surgeon$dispatch("717955507", new Object[]{context, map});
            return;
        }
        x2.c cVar = new x2.c();
        try {
            FlowCenter.getInstance();
            cVar.f16860a = true;
        } catch (Exception unused) {
            cVar.f16860a = false;
            ALog.e("DefaultNetworkAnalysis", "no NWNetworkAnalysisSDK sdk", null, new Object[0]);
        }
        f3.a.f13282a = new f3.a.C0115a(cVar);
        x2.a aVar = new x2.a();
        try {
            SceneIdentifier.setContext(g.d());
            aVar.f16854a = true;
        } catch (Exception unused2) {
            aVar.f16854a = false;
            ALog.e("awcn.DefaultFullTraceAnalysis", "not support FullTraceAnalysis", null, new Object[0]);
        }
        try {
            Context contextD = g.d();
            if (contextD != null) {
                vq1.e.c = contextD;
            }
            vq1.b bVarA = vq1.e.a();
            if (bVarA != null) {
                g.d();
                bVarA.initialize();
            }
            aVar.f16855b = true;
        } catch (Exception unused3) {
            aVar.f16855b = false;
            ALog.e("awcn.DefaultFullTraceAnalysis", "not support NetworkDiagnosis", null, new Object[0]);
        }
        g3.a.C0121a c0121a = g3.a.f13433a;
        g3.a.f13433a = new g3.a.C0121a(aVar);
        x2.b bVar = new x2.b();
        bVar.f16856a = false;
        try {
            FalcoTracer falcoTracer = FalcoGlobalTracer.get();
            bVar.f16857b = falcoTracer;
            if (falcoTracer != null) {
                bVar.f16856a = true;
            }
        } catch (Exception unused4) {
            ALog.e("awcn.DefaultFullTraceAnalysisV3", "not support FullTraceAnalysis v3", null, new Object[0]);
        }
        g3.a.f13434b = new g3.a.b(bVar);
        t3.b.f(1, new b());
        if (map == null) {
            return;
        }
        anet.channel.b.A2(PreferenceManager.getDefaultSharedPreferences(context).getBoolean("IPV6_RATE_OPTIMIZE_EANBLE", true));
        recordInitEvent(map);
    }

    private static void recordInitEvent(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "718499052")) {
            iSurgeon.surgeon$dispatch("718499052", new Object[]{map});
            return;
        }
        if (map == null) {
            return;
        }
        try {
            HashMap map2 = new HashMap();
            map2.put(EnvManager.ENV, map.get("envIndex"));
            String str = Build.BRAND;
            if (TextUtils.isEmpty(str)) {
                str = Build.MANUFACTURER;
            }
            map2.put("brand", str);
            map2.put("model", Build.MODEL);
            map2.put("osVersion", Integer.valueOf(Build.VERSION.SDK_INT));
            map2.put("appKey", map.get("onlineAppKey"));
            map2.put("appVersion", g.b());
            map2.put("utdid", g.l());
            map2.put("userId", map.get("userId"));
            map2.put("isDebuggable", map.get("isDebuggable"));
            map2.put("process", g.f());
            map2.put("packageName", map.get("packageName"));
            boolean z10 = NetworkStatusHelper.f3968a;
            map2.put("netType", anet.channel.status.b.c());
            if (u3.s.g()) {
                map2.put("isHarmonyOS", 1);
                map2.put("harmonyVersion", u3.s.b());
            } else {
                map2.put("isHarmonyOS", 0);
            }
            g3.a.f13434b.b("App", map2.toString());
        } catch (Exception unused) {
            ALog.e(TAG, "[recordInitEvent]error.", null, new Object[0]);
        }
    }

    private static void registerPresetSession(String str, String str2, ConnProtocol connProtocol, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1554491148")) {
            iSurgeon.surgeon$dispatch("-1554491148", new Object[]{str, str2, connProtocol, Boolean.valueOf(z10)});
            return;
        }
        anet.channel.strategy.s.c().f(str, connProtocol);
        if (z10) {
            SessionCenter.getInstance(new c.a().c(str2).e(ENV.ONLINE).a()).get(u3.i.b(u3.q.b("https", "://", str)), 1, 0L);
        }
    }

    private static void setCustomSettings() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1365153660")) {
            iSurgeon.surgeon$dispatch("1365153660", new Object[0]);
            return;
        }
        if ("com.alibaba.aliexpresshd".equals(g.f())) {
            ArrayList<String> arrayList = new ArrayList<String>() { // from class: anet.channel.TaobaoNetworkAdapter.3
                {
                    add("acs.aliexpress.com");
                    add("recom-acs.aliexpress.com");
                    add("www.aliexpress.com/ssr");
                }
            };
            g.q("21371601");
            anet.channel.b.i3(arrayList);
            anet.channel.b.s();
            anet.channel.strategy.preset.b.c().d(new AEStrategyPresetIp());
            if (anet.channel.b.J0()) {
                w3.b.p(2, "acs.aliexpress.com");
                w3.b.p(2, "recom-acs.aliexpress.com");
                w3.b.p(2, "www.aliexpress.com/ssr");
                w3.b.P.addAll(arrayList);
                w3.b.G = 1000;
                SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
                editorEdit.putInt("network_session_wait_time", w3.b.G);
                editorEdit.apply();
                CopyOnWriteArrayList<String> copyOnWriteArrayList = anet.channel.b.f3799u0;
                if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
                    anet.channel.b.F2("[\"/gw/mtop.ae.gop.render\",\"/gw/mtop.ae.gop.render.plus\",\"/gw/mtop.aliexpress.adlink.smartnavi.smartNavigate.navigate.plus\",\"/gw/mtop.aliexpress.adlink.smartnavi.smartNavigate.navigate\",\"/gw/mtop.aliexpress.traffic.redirect.get\"]");
                }
            } else {
                w3.b.p(1, "acs.aliexpress.com");
                w3.b.p(1, "recom-acs.aliexpress.com");
                w3.b.p(1, "www.aliexpress.com/ssr");
            }
            if (anet.channel.b.f3783m1 == null || anet.channel.b.f3783m1.isEmpty()) {
                anet.channel.b.b3("{\"acs.aliexpress.com\":{\"reqTimeout\":5000},\"recom-acs.aliexpress.com\":{\"reqTimeout\":5000},\"www.aliexpress.com/ssr\":{\"reqTimeout\":5000}}");
            }
            try {
                if (anet.channel.b.c1() && g.o()) {
                    SessionCenter.getInstance().registerSessionInfo(o.a("acs.aliexpress.com"));
                }
            } catch (Throwable th2) {
                ALog.e(TAG, "TaobaoNetworkAdapter exception: " + Log.getStackTraceString(th2), null, new Object[0]);
            }
            anet.channel.session.j.n();
            q3.b.f15399b = new String[]{"acs.aliexpress.com"};
            anet.channel.b.y1("{\"url\":[\"https://acs.aliexpress.com/gw/mtop.global.payment.ae.async\",\"https://acs.aliexpress.com/gw/mtop.aliexpress.checkout.adjustorder\",\"https://acs.aliexpress.com/gw/mtop.aliexpress.checkout.createorder\",\"https://recom-acs.aliexpress.com/gw/mtop.ae.gop.render\",\"https://acs.aliexpress.com/gw/mtop.aliexpress.trade.cart.render\",\"https://acs.aliexpress.com/gw/mtop.aliexpress.pdp.sku.adjust\"],\"ping\":[\"200\"]}");
        }
    }
}
