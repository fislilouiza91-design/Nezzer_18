package com.alibaba.aliexpress.gundam.init;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import anet.channel.SessionCenter;
import anet.channel.entity.ENV;
import anet.channel.g;
import anet.channel.o;
import anet.channel.util.ALog;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.middletier.fc.IFCComponent;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.t;
import com.aliexpress.service.utils.u;
import com.aliexpress.service.utils.x;
import com.braintreepayments.api.c3;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.AccsException;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import dc.f;
import dc.h;
import dh0.p;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.d;
import mtopsdk.mtop.intf.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class GdmNetConfig {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f7722n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f7723o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static GdmNetConfig f7724p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public GdmEnvModeEnum f7725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.alibaba.aliexpress.gundam.init.b.a f7726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7727c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.aliexpress.module.launcher.biz.task.a f7728d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ConcurrentHashMap f7729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<String, String> f7730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<String, String> f7731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f7732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f7733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f7734j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7735k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Context f7736l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String[] f7737m;

    public enum GdmEnvModeEnum {
        ONLINE(0),
        PREPARE(1),
        TEST(2);

        private final int envMode;

        GdmEnvModeEnum(int i10) {
            this.envMode = i10;
        }

        public int getEnvMode() {
            return this.envMode;
        }

        public boolean isOnline() {
            return ONLINE.getEnvMode() == getEnvMode();
        }

        public boolean isPrepare() {
            return PREPARE.getEnvMode() == getEnvMode();
        }

        public boolean isTest() {
            return TEST.getEnvMode() == getEnvMode();
        }

        public static GdmEnvModeEnum valueOf(int i10) {
            if (i10 != 1) {
                return i10 != 2 ? ONLINE : TEST;
            }
            return PREPARE;
        }
    }

    public class a implements ix1.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final String b(hx1.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "731099741")) {
                return (String) iSurgeon.surgeon$dispatch("731099741", new Object[]{this, aVar});
            }
            JSONObject jSONObjectL = com.alibaba.aliexpress.gundam.init.b.l();
            String lowerCase = "EMPTY";
            try {
                lowerCase = aVar.b.getApiName().toLowerCase();
                if (jSONObjectL == null || TextUtils.isEmpty(lowerCase) || !jSONObjectL.containsKey(lowerCase)) {
                    return "CONTINUE";
                }
                String string = jSONObjectL.getString(lowerCase);
                if (TextUtils.isEmpty(string)) {
                    return "CONTINUE";
                }
                aVar.d.customDomain = string;
                l.e("Network.GdmNetConfig", "addBeforeFilter apiName: %s, domain: %s", new Object[]{lowerCase, string});
                return "CONTINUE";
            } catch (Throwable th2) {
                l.b("Network.GdmNetConfig", android.taobao.windvane.embed.a.c("addBeforeFilter error, apiName: ", lowerCase), th2, new Object[0]);
                return "CONTINUE";
            }
        }

        public final String getName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-518830081") ? (String) iSurgeon.surgeon$dispatch("-518830081", new Object[]{this}) : "GdmNetConfig_addBeforeFilter";
        }
    }

    public static class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile AtomicBoolean f7738a;

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1392549516")) {
                iSurgeon.surgeon$dispatch("-1392549516", new Object[]{this});
                return;
            }
            if (this.f7738a.get()) {
                try {
                    String str = com.aidc.immortal.a.f6250d;
                    if (str != null) {
                        ACCSClient.getAccsClient("default").bindUser(str);
                        com.aliexpress.module.launcher.monitor.util.a.b("GdmNetConfig", "onAccsInitFinish, ACCSClient bindUser success", new Object[0]);
                    }
                } catch (AccsException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    public static class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f7739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f7740b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f7741c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f7742d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String[] f7743e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Context f7744f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public com.alibaba.aliexpress.gundam.init.b.a f7746h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public ConcurrentHashMap f7749k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Map<String, String> f7750l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Map<String, String> f7751m;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public GdmEnvModeEnum f7745g = GdmEnvModeEnum.ONLINE;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f7747i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public com.aliexpress.module.launcher.biz.task.a f7748j = null;

        public final GdmNetConfig a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1884202636")) {
                return (GdmNetConfig) iSurgeon.surgeon$dispatch("-1884202636", new Object[]{this});
            }
            dn.a.a = this.f7742d || Log.isLoggable("GdmDebugConfig_DebugAll", 2);
            if (this.f7744f == null) {
                this.f7744f = com.aidc.immortal.a.f6247a;
            }
            GdmNetConfig gdmNetConfig = new GdmNetConfig();
            gdmNetConfig.f7732h = this.f7739a;
            gdmNetConfig.f7733i = this.f7740b;
            gdmNetConfig.f7734j = this.f7741c;
            gdmNetConfig.f7735k = this.f7742d;
            gdmNetConfig.f7736l = this.f7744f;
            gdmNetConfig.f7737m = this.f7743e;
            gdmNetConfig.f7725a = this.f7745g;
            gdmNetConfig.f7726b = this.f7746h;
            gdmNetConfig.f7727c = this.f7747i;
            if (!dc.b.b() && this.f7749k == null) {
                try {
                    String string = this.f7744f.getResources().getString(2131889823);
                    String string2 = this.f7744f.getResources().getString(2131890696);
                    n(string, string2, string2);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            gdmNetConfig.f7729e = this.f7749k;
            gdmNetConfig.f7730f = this.f7750l;
            gdmNetConfig.f7731g = this.f7751m;
            gdmNetConfig.f7728d = this.f7748j;
            GdmNetConfig.f7724p = gdmNetConfig;
            return gdmNetConfig;
        }

        public final c b(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1324131779")) {
                return (c) iSurgeon.surgeon$dispatch("-1324131779", new Object[]{this, Boolean.valueOf(z10)});
            }
            this.f7742d = z10;
            return this;
        }

        public final c c(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "130358880") ? (c) iSurgeon.surgeon$dispatch("130358880", new Object[]{this, Boolean.valueOf(z10)}) : this;
        }

        public final c d(String[] strArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1310053436") ? (c) iSurgeon.surgeon$dispatch("-1310053436", new Object[]{this, strArr}) : this;
        }

        public final c e(String[] strArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1151251941") ? (c) iSurgeon.surgeon$dispatch("-1151251941", new Object[]{this, strArr}) : this;
        }

        public final c f(String[] strArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2098689395") ? (c) iSurgeon.surgeon$dispatch("2098689395", new Object[]{this, strArr}) : this;
        }

        public final c g(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "114740514")) {
                return (c) iSurgeon.surgeon$dispatch("114740514", new Object[]{this, str});
            }
            this.f7740b = str;
            return this;
        }

        public final c h(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "282093321")) {
                return (c) iSurgeon.surgeon$dispatch("282093321", new Object[]{this, str});
            }
            this.f7741c = str;
            return this;
        }

        public final c i(Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1888736445")) {
                return (c) iSurgeon.surgeon$dispatch("-1888736445", new Object[]{this, context});
            }
            this.f7744f = context;
            return this;
        }

        public final c j(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-797309166")) {
                return (c) iSurgeon.surgeon$dispatch("-797309166", new Object[]{this, Boolean.valueOf(z10)});
            }
            this.f7747i = z10;
            return this;
        }

        public final c k(GdmEnvModeEnum gdmEnvModeEnum) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "995914676")) {
                return (c) iSurgeon.surgeon$dispatch("995914676", new Object[]{this, gdmEnvModeEnum});
            }
            this.f7745g = gdmEnvModeEnum;
            return this;
        }

        public final c l(com.alibaba.aliexpress.gundam.init.b.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1520173697")) {
                return (c) iSurgeon.surgeon$dispatch("1520173697", new Object[]{this, aVar});
            }
            this.f7746h = aVar;
            return this;
        }

        public final c m(Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1728999513")) {
                return (c) iSurgeon.surgeon$dispatch("1728999513", new Object[]{this, map});
            }
            this.f7750l = map;
            return this;
        }

        public final void n(String str, String str2, String str3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1230405387")) {
                return;
            }
            this.f7749k = new ConcurrentHashMap(3);
            if (!TextUtils.isEmpty(str)) {
                this.f7749k.put("NETWORK_ERROR_MAPPING", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                this.f7749k.put("FLOW_LIMIT_ERROR_MAPPING", str2);
            }
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            this.f7749k.put("SERVICE_ERROR_MAPPING", str3);
        }

        public final c o(String[] strArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1103753775")) {
                return (c) iSurgeon.surgeon$dispatch("-1103753775", new Object[]{this, strArr});
            }
            this.f7743e = strArr;
            return this;
        }

        public final c p(com.aliexpress.module.launcher.biz.task.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2116712015")) {
                return (c) iSurgeon.surgeon$dispatch("2116712015", new Object[]{this, aVar});
            }
            this.f7748j = aVar;
            return this;
        }

        public final c q(Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-968249717")) {
                return (c) iSurgeon.surgeon$dispatch("-968249717", new Object[]{this, map});
            }
            this.f7751m = map;
            return this;
        }

        public final c r(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1527331771")) {
                return (c) iSurgeon.surgeon$dispatch("-1527331771", new Object[]{this, str});
            }
            this.f7739a = str;
            return this;
        }
    }

    static {
        b bVar = new b();
        bVar.f7738a = new AtomicBoolean(false);
        f7722n = bVar;
        f7723o = new int[]{0, 2};
    }

    public static void a(GdmNetConfig gdmNetConfig) {
        Mtop mtopG;
        gdmNetConfig.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1330077279")) {
            iSurgeon.surgeon$dispatch("1330077279", new Object[]{gdmNetConfig});
        } else {
            if (gdmNetConfig.f7728d == null || (mtopG = Mtop.g("INNER")) == null) {
                return;
            }
            RemoteLogin.setLoginImpl(mtopG, gdmNetConfig.f7728d);
        }
    }

    public static void b(GdmNetConfig gdmNetConfig) {
        boolean z10 = false;
        gdmNetConfig.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1575407503")) {
            iSurgeon.surgeon$dispatch("-1575407503", new Object[]{gdmNetConfig});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        tx1.a aVarA = e.a("INNER");
        if (aVarA != null) {
            try {
                HashMap map = new HashMap();
                try {
                    if (RemoteLogin.getLogin(aVarA.b) != null) {
                        z10 = true;
                    }
                } catch (Exception unused) {
                }
                map.put("key_login_module", Boolean.valueOf(z10));
                IFCComponent iFCComponent = (IFCComponent) SecurityGuardManager.getInstance(aVarA.e).getInterface(IFCComponent.class);
                if (iFCComponent != null) {
                    iFCComponent.setUp(aVarA.e, map);
                    aVarA.y.put("x-bx-version", iFCComponent.getFCPluginVersion());
                    com.alibaba.aliexpress.gundam.init.c.b(iFCComponent.getFCPluginVersion());
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.InnerSignImpl", (String) null, aVarA.a + " [GdmNetConfig#initMtop]init ifcComponent succeed.init time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                }
            } catch (Exception e10) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(aVarA.a);
                sb2.append(" [GdmNetConfig#initMtop]init ifcComponent failed with unknown exception, appKeyIndex=");
                TBSdkLog.e("mtopsdk.InnerSignImpl", (String) null, com.alibaba.fastjson.serializer.b.c(aVarA.i, ",authCode=null", sb2), e10);
            } catch (SecException e11) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(aVarA.a);
                sb3.append(" [GdmNetConfig#initMtop]init ifcComponent failed with errorCode ");
                sb3.append(e11.getErrorCode());
                sb3.append(",appKeyIndex=");
                TBSdkLog.e("mtopsdk.InnerSignImpl", (String) null, com.alibaba.fastjson.serializer.b.c(aVarA.i, ",authCode=null", sb3), e11);
            }
        }
    }

    public static void c(Mtop mtop) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "159581011")) {
            iSurgeon.surgeon$dispatch("159581011", new Object[]{mtop});
        } else {
            ((mx1.a) mtop.d.D).a.add(0, new a());
        }
    }

    public static GdmNetConfig e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2011453938")) {
            return (GdmNetConfig) iSurgeon.surgeon$dispatch("-2011453938", new Object[0]);
        }
        GdmNetConfig gdmNetConfig = f7724p;
        if (gdmNetConfig != null) {
            return gdmNetConfig;
        }
        l.c("Network.GdmNetConfig", "currConfig cannot be null. Please run GdmNetBuilder#build first. Still init.", new Object[0]);
        return new c().a();
    }

    public static void n(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2046181850")) {
            iSurgeon.surgeon$dispatch("2046181850", new Object[]{context});
            return;
        }
        Mtop.instance("INNER", context).k();
        com.aidc.immortal.a.f6250d = null;
        try {
            ACCSClient.getAccsClient("default").unbindUser();
        } catch (AccsException e10) {
            e10.printStackTrace();
        }
        com.alibaba.aliexpress.gundam.init.c.c(context);
    }

    public static void o(Mtop mtop) {
        boolean z10 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1472029362")) {
            iSurgeon.surgeon$dispatch("-1472029362", new Object[]{mtop});
            return;
        }
        try {
            String strB = tg0.l.b();
            if (TextUtils.isEmpty(strB)) {
                strB = tg0.e.q().g();
            } else {
                z10 = true;
            }
            mtop.getClass();
            TBSdkLog.g("mtopsdk.Mtop", (String) null, "[setCountry] set NetworkProperty country=" + strB + ",isSignCountry=" + z10);
            g.t(strB);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void p(Context context, String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "755586736")) {
            iSurgeon.surgeon$dispatch("755586736", new Object[]{context, str, str2, str3});
            return;
        }
        Mtop mtopInstance = Mtop.instance("INNER", context);
        if (x.a(str, mtopInstance.h((String) null))) {
            return;
        }
        mtopInstance.l((String) null, str, str2, (String) null);
        if (str3 != null) {
            try {
                ACCSClient.getAccsClient("default").bindUser(str3);
                com.aliexpress.module.launcher.monitor.util.a.b("GdmNetConfig", "updateUserInfo, ACCSClient bindUser success", new Object[0]);
            } catch (AccsException unused) {
                f7722n.f7738a.compareAndSet(false, true);
                com.aliexpress.module.launcher.monitor.util.a.c("GdmNetConfig", "updateUserInfo, ACCSClient bindUser error", new Object[0]);
            }
        }
        com.aidc.immortal.a.f6250d = str3;
        com.alibaba.aliexpress.gundam.init.c.d(context, str, str2, str3);
    }

    public static void q(AEApp aEApp, String str, String str2, String str3, boolean z10, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "628398830")) {
            iSurgeon.surgeon$dispatch("628398830", new Object[]{aEApp, str, str2, str3, Boolean.valueOf(z10), str4});
            return;
        }
        Mtop mtopInstance = Mtop.instance("INNER", aEApp);
        if (x.a(str, mtopInstance.h((String) null))) {
            return;
        }
        if (z10) {
            mtopInstance.l((String) null, str, str2, str4);
        } else {
            mtopInstance.l((String) null, str, str2, (String) null);
            o(mtopInstance);
        }
        if (str3 != null) {
            try {
                ACCSClient.getAccsClient("default").bindUser(str3);
                com.aliexpress.module.launcher.monitor.util.a.b("GdmNetConfig", "updateUserInfo with userCountry, ACCSClient bindUser success", new Object[0]);
            } catch (AccsException unused) {
                f7722n.f7738a.compareAndSet(false, true);
                com.aliexpress.module.launcher.monitor.util.a.c("GdmNetConfig", "updateUserInfo with userCountry, ACCSClient bindUser error", new Object[0]);
            }
        }
        com.aidc.immortal.a.f6250d = str3;
        com.alibaba.aliexpress.gundam.init.c.d(aEApp, str, str2, str3);
    }

    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "628557762") ? (String) iSurgeon.surgeon$dispatch("628557762", new Object[]{this}) : this.f7733i;
    }

    public final GdmEnvModeEnum f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-239482480") ? (GdmEnvModeEnum) iSurgeon.surgeon$dispatch("-239482480", new Object[]{this}) : this.f7725a;
    }

    public final dc.c g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1154698559") ? (dc.c) iSurgeon.surgeon$dispatch("1154698559", new Object[]{this}) : this.f7726b;
    }

    public final Map<String, String> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "829135643") ? (Map) iSurgeon.surgeon$dispatch("829135643", new Object[]{this}) : this.f7730f;
    }

    public final EnvModeEnum i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1728246154")) {
            return (EnvModeEnum) iSurgeon.surgeon$dispatch("1728246154", new Object[]{this});
        }
        GdmEnvModeEnum gdmEnvModeEnum = this.f7725a;
        EnvModeEnum envModeEnum = EnvModeEnum.ONLINE;
        if (gdmEnvModeEnum != null) {
            switch (gdmEnvModeEnum.envMode) {
                case 1:
                    return EnvModeEnum.PREPARE;
                case 2:
                    return EnvModeEnum.TEST;
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    return EnvModeEnum.PREPARE;
            }
        }
        return envModeEnum;
    }

    public final Map<String, String> j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-613465559") ? (Map) iSurgeon.surgeon$dispatch("-613465559", new Object[]{this}) : this.f7731g;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x02e1  */
    public final void k() {
        TBSdkLog.LogEnable logEnable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-821278424")) {
            iSurgeon.surgeon$dispatch("-821278424", new Object[]{this});
            return;
        }
        if (!u.a(com.aidc.immortal.a.f6247a)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1051078373")) {
                iSurgeon2.surgeon$dispatch("-1051078373", new Object[]{this});
            } else {
                com.alibaba.aliexpress.gundam.init.a.c(this.f7725a);
                AEApp aEApp = this.f7736l;
                if (aEApp == null) {
                    aEApp = com.aidc.immortal.a.f6247a;
                }
                com.alibaba.aliexpress.gundam.init.a.b(aEApp, !TextUtils.isEmpty(this.f7732h) ? this.f7732h : wa0.a.b(), this.f7735k, f7722n);
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2085596747")) {
            iSurgeon3.surgeon$dispatch("-2085596747", new Object[]{this});
        } else {
            tc.a.b(this.f7736l);
        }
        if (!p.j()) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            String str = InstrumentAPI.support(iSurgeon4, "1422440340") ? (String) iSurgeon4.surgeon$dispatch("1422440340", new Object[]{this}) : this.f7737m[this.f7725a.getEnvMode()];
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-1465332620")) {
                iSurgeon5.surgeon$dispatch("-1465332620", new Object[]{this, str});
            } else {
                anet.channel.b.w1(false);
                ENV env = (!this.f7725a.isOnline() && this.f7725a.isPrepare()) ? ENV.PREPARE : ENV.ONLINE;
                anet.channel.c cVarA = new anet.channel.c.a().c(this.f7733i).e(env).f("default").a();
                SessionCenter.init(this.f7736l, cVarA);
                g.y(this.f7732h);
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "571704153") ? ((Boolean) iSurgeon6.surgeon$dispatch("571704153", new Object[]{this})).booleanValue() : this.f7727c) {
                    SessionCenter.getInstance(cVarA).registerSessionInfo(o.b(str, true, false, null, null, null));
                }
                SessionCenter.getInstance(cVarA).registerPublicKey(str, 5);
                SessionCenter.getInstance(cVarA).registerPublicKey("api.aliexpress.com", 5);
                SessionCenter.getInstance(cVarA).registerPublicKey("gtr.aliexpress.com", 5);
                l.e("Network.GdmNetConfig", "setupSessionCenter, mtopHost: " + str + ", env " + env, new Object[0]);
            }
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "-1765192512")) {
            iSurgeon7.surgeon$dispatch("-1765192512", new Object[]{this});
            return;
        }
        if (this.f7735k) {
            TBSdkLog.b = false;
            TBSdkLog.a = true;
            TBSdkLog.LogEnable logEnable2 = TBSdkLog.LogEnable.VerboseEnable;
            if (logEnable2 != null) {
                TBSdkLog.c = logEnable2;
                logEnable2.toString();
            }
            ALog.setUseTlog(false);
        } else {
            TBSdkLog.b = true;
            TBSdkLog.a = false;
            ALog.setUseTlog(true);
            if (t.a && (logEnable = TBSdkLog.LogEnable.WarnEnable) != null) {
                TBSdkLog.c = logEnable;
                logEnable.toString();
            }
        }
        ConcurrentHashMap concurrentHashMap = this.f7729e;
        if (concurrentHashMap != null) {
            tx1.c.v.putAll(concurrentHashMap);
        }
        if (t.a) {
            e.b("INNER", this.f7733i);
        }
        int[] iArr = f7723o;
        e.c(iArr[0], iArr[1], "INNER");
        e.d("INNER", this.f7734j);
        gx1.c cVar = new gx1.c();
        tx1.c.t = cVar;
        fx1.c.a = cVar;
        TBSdkLog.g("mtopsdk.MtopSetting", (String) null, "[setMtopConfigListener] set MtopConfigListener succeed.");
        mtopsdk.mtop.util.e.h(new d(cVar));
        e.f("INNER");
        e.e("INNER", new d4.a());
        Mtop mtopInstance = Mtop.instance("INNER", this.f7736l, this.f7732h);
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "-966718068")) {
            iSurgeon8.surgeon$dispatch("-966718068", new Object[]{this, mtopInstance});
        } else if (com.alibaba.aliexpress.gundam.init.b.b() && this.f7725a.isOnline()) {
            if (mtopInstance.g) {
                tx1.a aVar = mtopInstance.d;
                if (aVar != null && aVar.D != null) {
                    l.e("Network.GdmNetConfig", "setMtopCustomDomain, mtopInstance isInited, add filter success", new Object[0]);
                    c(mtopInstance);
                }
            } else {
                h hVar = new h(mtopInstance);
                tx1.a aVarA = e.a("INNER");
                Mtop mtop = aVarA.b;
                if (mtop != null) {
                    if (!mtop.g) {
                        aVarA.G = hVar;
                        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.g("mtopsdk.MtopSetting", (String) null, aVarA.a + " [setMtopInitFinishListener] set init finish listener succeed.");
                        }
                    } else if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.MtopSetting", (String) null, aVarA.a + " [setMtopInitFinishListener] not set mtopInitFinishListener: has init finish");
                    }
                }
            }
        }
        o(mtopInstance);
        String strC = ne.a.c(this.f7736l);
        if (strC != null) {
            mtopInstance.d.getClass();
            mtopsdk.xstate.b.f(mtopInstance.c, "deviceId", strC);
        } else {
            mtopInstance.getClass();
        }
        String str2 = this.f7732h;
        if (str2 != null) {
            mtopInstance.d.k = str2;
            mtopsdk.xstate.b.f(mtopInstance.c, "ttid", str2);
            vx1.c cVar2 = mtopInstance.d.t;
            if (cVar2 != null) {
                cVar2.a(str2);
            }
        }
        if (this.f7735k) {
            TBSdkLog.a = true;
        }
        if (p.h()) {
            ISurgeon iSurgeon9 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon9, "-828158417") ? ((Boolean) iSurgeon9.surgeon$dispatch("-828158417", new Object[]{this})).booleanValue() : "true".equalsIgnoreCase(this.f7736l.getSharedPreferences("ae_enable_startup_optimize_sp", 0).getString("enable_delay_init_fc_component", "true"))) {
                new Handler(Looper.getMainLooper()).postDelayed(new f(this), 2000L);
            } else {
                mtopsdk.mtop.util.e.h(new dc.g(this));
            }
        } else {
            mtopsdk.mtop.util.e.h(new dc.g(this));
        }
        String str3 = this.f7737m[GdmEnvModeEnum.ONLINE.getEnvMode()];
        String str4 = this.f7737m[GdmEnvModeEnum.PREPARE.getEnvMode()];
        String str5 = this.f7737m[GdmEnvModeEnum.TEST.getEnvMode()];
        tx1.a aVarA2 = e.a("INNER");
        if (c3.e(str3)) {
            aVarA2.F.b(EnvModeEnum.ONLINE, str3);
        }
        if (c3.e(str4)) {
            aVarA2.F.b(EnvModeEnum.PREPARE, str4);
        }
        if (c3.e(str5)) {
            aVarA2.F.b(EnvModeEnum.TEST, str5);
        }
        GdmEnvModeEnum gdmEnvModeEnum = this.f7725a;
        ISurgeon iSurgeon10 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon10, "-258525777")) {
            iSurgeon10.surgeon$dispatch("-258525777", new Object[]{this, mtopInstance, gdmEnvModeEnum});
        } else {
            EnvModeEnum envModeEnum = EnvModeEnum.ONLINE;
            if (gdmEnvModeEnum.isPrepare()) {
                envModeEnum = EnvModeEnum.PREPARE;
            } else if (gdmEnvModeEnum.isTest()) {
                envModeEnum = EnvModeEnum.TEST;
            }
            if (envModeEnum != null) {
                tx1.a aVar2 = mtopInstance.d;
                if (aVar2.c != envModeEnum) {
                    boolean zD = mtopsdk.common.util.c.d(aVar2.e);
                    String str6 = mtopInstance.c;
                    if (zD || aVar2.u.compareAndSet(true, false)) {
                        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.g("mtopsdk.Mtop", (String) null, str6 + " [switchEnvMode]MtopSDK switchEnvMode called.envMode=" + envModeEnum);
                        }
                        mtopsdk.mtop.util.e.h(new mtopsdk.mtop.intf.a(mtopInstance, envModeEnum));
                    } else {
                        TBSdkLog.d("mtopsdk.Mtop", (String) null, str6 + " [switchEnvMode]release package can switch environment only once!");
                    }
                }
            }
        }
        com.alibaba.aliexpress.gundam.init.c.a aVar3 = new com.alibaba.aliexpress.gundam.init.c.a();
        aVar3.c(this.f7735k).d(this.f7732h).a(this.f7733i).b(this.f7734j);
        com.alibaba.aliexpress.gundam.init.c.a(aVar3, this.f7736l);
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1775050771") ? ((Boolean) iSurgeon.surgeon$dispatch("-1775050771", new Object[]{this})).booleanValue() : this.f7735k;
    }

    @Deprecated
    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1173956768")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1173956768", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
