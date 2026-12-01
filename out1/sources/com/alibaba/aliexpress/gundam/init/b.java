package com.alibaba.aliexpress.gundam.init;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.config.EnvConfig;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.t;
import com.aliexpress.service.utils.u;
import dc.j;
import dc.m;
import dc.n;
import dc.o;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import ke.i;
import tg0.e;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile AtomicBoolean f7756a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile AtomicBoolean f7757b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static List<String> f7758c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f7759d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f7760e = {"acs.aliexpress.com", "pre-acs.aliexpress.com", "acs-m.waptest.taobao.net"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f7761f = {"msg-global.m.taobao.com", "pre-msg.aliexpress.com", "pre-msg.aliexpress.com"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f7762g = {"jm-msg-global.aliexpress.com", "pre-jm-msg.aliexpress.com", "pre-jm-msg.aliexpress.com"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f7763h = {"amdc.aliexpress.com", "pre-amdc.aliexpress.com", "daily-amdc.aliexpress.com"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f7764i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static JSONObject f7765j = null;

    public class a implements dc.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // dc.c
        public final void a(HashMap map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "272402534")) {
                iSurgeon.surgeon$dispatch("272402534", new Object[]{this, map});
                return;
            }
            String strSubstring = i.f14428c;
            if (TextUtils.isEmpty(strSubstring)) {
                return;
            }
            if (strSubstring.length() > 100) {
                strSubstring = strSubstring.substring(0, 100);
            }
            map.put("p", strSubstring);
        }
    }

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-286453191")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-286453191", new Object[0])).booleanValue();
        }
        return true;
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2070690226")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2070690226", new Object[0])).booleanValue();
        }
        return true;
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1189367489")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1189367489", new Object[0])).booleanValue();
        }
        return true;
    }

    public static GdmNetConfig.GdmEnvModeEnum d(EnvConfig envConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2085625365")) {
            return (GdmNetConfig.GdmEnvModeEnum) iSurgeon.surgeon$dispatch("2085625365", new Object[]{envConfig});
        }
        if (envConfig == EnvConfig.TEST) {
            return GdmNetConfig.GdmEnvModeEnum.TEST;
        }
        return envConfig == EnvConfig.PREPARE ? GdmNetConfig.GdmEnvModeEnum.PREPARE : GdmNetConfig.GdmEnvModeEnum.ONLINE;
    }

    public static String[] e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-409702274") ? (String[]) iSurgeon.surgeon$dispatch("-409702274", new Object[0]) : f7760e;
    }

    public static synchronized void f(Context context, EnvConfig envConfig, boolean z10, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1806252549")) {
            iSurgeon.surgeon$dispatch("-1806252549", new Object[]{context, envConfig, Boolean.valueOf(z10), Boolean.valueOf(z11)});
        } else {
            g(context, envConfig, z10, z11, null);
        }
    }

    public static synchronized void g(Context context, EnvConfig envConfig, boolean z10, boolean z11, com.aliexpress.module.launcher.biz.task.a aVar) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Map<String, String> mapA;
        Map<String, String> mapB;
        try {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-310638911")) {
                iSurgeon.surgeon$dispatch("-310638911", new Object[]{context, envConfig, Boolean.valueOf(z10), Boolean.valueOf(z11), aVar});
                return;
            }
            if (f7756a.get()) {
                return;
            }
            if (!o.b()) {
                new Thread(new j()).start();
            }
            String appKey = k.d(za0.b.class).getAppKey();
            GdmNetConfig.GdmEnvModeEnum gdmEnvModeEnumD = d(envConfig);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1503629972")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1503629972", new Object[]{Boolean.valueOf(z11)})).booleanValue();
            } else {
                zBooleanValue = z11;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "752015191")) {
                zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("752015191", new Object[]{Boolean.valueOf(z11)})).booleanValue();
            } else {
                zBooleanValue2 = z11;
            }
            anet.channel.b.o2(zBooleanValue2);
            ISurgeon iSurgeon4 = $surgeonFlag;
            boolean zBooleanValue3 = InstrumentAPI.support(iSurgeon4, "68513035") ? ((Boolean) iSurgeon4.surgeon$dispatch("68513035", new Object[0])).booleanValue() : false;
            if (zBooleanValue3) {
                anet.channel.b.J1();
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            f7759d = InstrumentAPI.support(iSurgeon5, "-968413131") ? ((Boolean) iSurgeon5.surgeon$dispatch("-968413131", new Object[0])).booleanValue() : false;
            l.e("Network.init", "process launch setHttp3Enable enableHttp3:" + zBooleanValue2 + ", isAmdcRequestWithSid: " + zBooleanValue3 + ", isNewTrackErrorLogic: " + f7759d + ", isMainProcess:" + z11, new Object[0]);
            i.f14441p = zBooleanValue2;
            if (z10) {
                mapA = dc.i.a();
                mapB = dc.i.b();
            } else {
                mapA = null;
                mapB = null;
            }
            GdmNetConfig gdmNetConfigA = new GdmNetConfig.c().b(z10).g(appKey).h(com.aliexpress.service.utils.a.k(context)).i(context).o(e()).e(f7761f).d(f7762g).f(f7763h).c(z11).k(gdmEnvModeEnumD).r(wa0.a.b()).l(f7764i).j(zBooleanValue).m(mapA).q(mapB).p(aVar).a();
            f7757b.compareAndSet(false, true);
            dc.b.a(context);
            gdmNetConfigA.k();
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1248780412")) {
                iSurgeon6.surgeon$dispatch("-1248780412", new Object[0]);
            } else {
                sc.c.c(new dc.l());
                sc.a.b(new m());
                sc.c.d(new n());
            }
            o.f();
            if (n()) {
                d20.a aVar2 = d20.a.a;
                aVar2.b();
                if (t.a) {
                    new Handler(Looper.getMainLooper()).postDelayed(new dc.k(), 6000L);
                } else {
                    aVar2.a();
                }
            }
            f7756a.set(true);
            if (z10) {
                try {
                    dc.i.c(context);
                } catch (Throwable th2) {
                    l.i("Network.init", "initDebugLogic occur error in %s", th2, new Object[]{u.c(context)});
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public static boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-696713954")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-696713954", new Object[0])).booleanValue();
        }
        return true;
    }

    public static boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "144558530")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("144558530", new Object[0])).booleanValue();
        }
        return true;
    }

    public static boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-924658864") ? ((Boolean) iSurgeon.surgeon$dispatch("-924658864", new Object[0])).booleanValue() : f7756a.get();
    }

    public static boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1893369582") ? ((Boolean) iSurgeon.surgeon$dispatch("1893369582", new Object[0])).booleanValue() : f7759d;
    }

    public static JSONObject l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2028253359")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("2028253359", new Object[0]);
        }
        if (f7765j == null) {
            try {
                f7765j = JSON.parseObject(ib0.a.c().n("mtopCustomDomainBasedApiConfig", (String) null));
                l.e("Network.init", "mtopCustomDomainBasedApiConfig: " + f7765j, new Object[0]);
            } catch (Throwable th2) {
                f7765j = new JSONObject();
                l.b("Network.init", "parse mtopCustomDomainBasedApiConfig error", th2, new Object[0]);
            }
        }
        return f7765j;
    }

    public static boolean m(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1755624049")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1755624049", new Object[]{str})).booleanValue();
        }
        if (f7758c == null) {
            f7758c = Arrays.asList(ib0.a.c().n("excludeMwuaApiList", CodeInputView.EMPTY_TEXT).split(","));
        }
        return f7758c.contains(str);
    }

    public static boolean n() {
        boolean zA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1010281174")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1010281174", new Object[0])).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1753144434")) {
            zA = ((Boolean) iSurgeon2.surgeon$dispatch("1753144434", new Object[0])).booleanValue();
        } else {
            zA = Log.isLoggable("NetworkOpt", 2) ? true : ib0.a.c().a("enable_saas_account_locator_opt", false);
        }
        if (zA) {
            return d20.a.a.g().containsKey(e.q().g().toLowerCase());
        }
        return true;
    }

    public static boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "685655085") ? ((Boolean) iSurgeon.surgeon$dispatch("685655085", new Object[0])).booleanValue() : f7757b.get();
    }
}
