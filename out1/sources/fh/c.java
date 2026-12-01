package fh;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.analytics.core.config.d;
import com.alibaba.analytics.core.config.f;
import com.alibaba.analytics.core.config.g;
import com.alibaba.analytics.core.config.h;
import com.alibaba.analytics.core.config.j;
import com.alibaba.analytics.core.config.k;
import com.alibaba.analytics.core.config.n;
import com.alibaba.analytics.core.config.s;
import com.alibaba.analytics.core.logbuilder.GoogleAdvertisingIdClient;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.core.sync.UploadMode;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.openid.OpenDeviceId;
import com.taobao.orange.OrangeConfig;
import com.ut.mini.UTAnalyticsDelegate;
import com.ut.mini.core.sign.IUTRequestAuthentication;
import com.ut.mini.extend.UTExtendSwitch;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import ph.e;
import ph.l;
import ph.m;
import ph.o;
import ph.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    public static final c E;
    public boolean A;
    public boolean B;
    public String C;
    public boolean D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f13358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f13359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile IUTRequestAuthentication f13361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f13362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f13363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f13364g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f13365h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f13366i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f13367j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f13368k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f13369l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f13370m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f13371n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<String, String> f13372o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f13373p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f13374q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public hh.a f13375r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public g f13376s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile String f13377t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f13378u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f13379v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f13380w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f13381x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f13382y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f13383z;

    public class a extends Thread {
        public a() {
            super("UtOaid");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            c cVar = c.this;
            try {
                String oaid = OpenDeviceId.getOAID(cVar.f13359b);
                if (!TextUtils.isEmpty(oaid) && TextUtils.isEmpty(cVar.f13378u)) {
                    cVar.f13378u = oaid;
                }
                e.f("Variables", "getOAID", cVar.f13378u);
            } catch (Throwable unused) {
            }
        }
    }

    public class b extends Thread {
        public b() {
            super("UtGaid");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                GoogleAdvertisingIdClient.a(c.this.f13359b);
                e.f("Variables", "initAdvertisingIdInfo");
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: fh.c$c, reason: collision with other inner class name */
    public class RunnableC0118c implements Runnable {
        public RunnableC0118c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = c.this;
            cVar.getClass();
            try {
                Map<String, String> mapB = ph.a.b(cVar.f13359b);
                if (mapB == null || ((HashMap) mapB).size() <= 0) {
                    return;
                }
                HashMap map = new HashMap();
                map.put(LogField.EVENTID.toString(), "1021");
                map.putAll(mapB);
                UTAnalyticsDelegate.getInstance().transferLog(map);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    static {
        c cVar = new c();
        cVar.f13359b = null;
        cVar.f13360c = null;
        cVar.f13361d = null;
        cVar.f13362e = null;
        cVar.f13363f = null;
        cVar.f13364g = null;
        cVar.f13365h = null;
        cVar.f13366i = null;
        cVar.f13367j = null;
        cVar.f13368k = null;
        cVar.f13369l = null;
        cVar.f13370m = false;
        cVar.f13371n = null;
        cVar.f13372o = null;
        cVar.f13373p = false;
        cVar.f13374q = false;
        cVar.f13375r = null;
        cVar.f13376s = null;
        cVar.f13377t = null;
        cVar.f13378u = CodeInputView.EMPTY_TEXT;
        cVar.f13379v = 0L;
        cVar.f13380w = false;
        cVar.f13381x = false;
        cVar.f13382y = false;
        cVar.f13383z = false;
        cVar.A = false;
        cVar.B = false;
        cVar.C = null;
        cVar.D = false;
        E = cVar;
    }

    public final void a(Map<String, String> map) {
        e.d();
        if (SplashScreen.track.spmD.equalsIgnoreCase(f.g().f("real_time_debug"))) {
            e.m("Variables", "Server Config turn off RealTimeDebug Mode!");
            return;
        }
        if (d.f8894a) {
            e.m("Variables", "Server Config(disable_ut_debug) turn off RealTimeDebug Mode!");
            return;
        }
        if (map != null) {
            if (!(E.k() && map.containsKey("debug_normal")) && map.containsKey("debug_api_url") && map.containsKey("debug_key")) {
                String str = map.get("debug_api_url");
                String str2 = map.get("debug_key");
                if (!m.e(str) && !m.e(str2)) {
                    synchronized (this) {
                        this.f13370m = true;
                    }
                    m(str2);
                }
                if (map.containsKey("debug_sampling_option")) {
                    n();
                }
                if (map.containsKey("debug_normal")) {
                    return;
                }
                e.f15322a = true;
                com.alibaba.analytics.core.sync.c cVar = com.alibaba.analytics.core.sync.c.f8995k;
                UploadMode uploadMode = UploadMode.REALTIME;
                if (uploadMode == null) {
                    cVar.getClass();
                } else if (cVar.f8997b != uploadMode) {
                    cVar.f8997b = uploadMode;
                    cVar.d();
                }
            }
        }
    }

    public final String b() {
        Map<String, String> mapB;
        if (TextUtils.isEmpty(this.f13363f) && (mapB = p.b(this.f13359b)) != null) {
            this.f13363f = (String) ((HashMap) mapB).get(LogField.APPVERSION);
        }
        return this.f13363f;
    }

    public final String c() {
        if (TextUtils.isEmpty(this.f13362e)) {
            String strA = l.a(this.f13359b, "channel");
            if (!TextUtils.isEmpty(strA)) {
                return strA;
            }
        }
        return this.f13362e;
    }

    public final synchronized boolean d() {
        if (d.f8894a) {
            return false;
        }
        return this.f13373p;
    }

    public final void e() {
        SharedPreferences sharedPreferences = this.f13359b.getSharedPreferences("UTCommon", 0);
        String string = sharedPreferences.getString("_lun", CodeInputView.EMPTY_TEXT);
        if (!m.e(string)) {
            try {
                this.f13365h = new String(ph.b.a(string.getBytes()), "UTF-8");
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
            }
        }
        String string2 = sharedPreferences.getString("_luid", CodeInputView.EMPTY_TEXT);
        if (!m.e(string2)) {
            try {
                this.f13367j = new String(ph.b.a(string2.getBytes()), "UTF-8");
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        }
        String string3 = sharedPreferences.getString("_openid", CodeInputView.EMPTY_TEXT);
        if (!m.e(string3)) {
            try {
                this.f13358a = new String(ph.b.a(string3.getBytes()), "UTF-8");
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        String string4 = sharedPreferences.getString("_usersite", CodeInputView.EMPTY_TEXT);
        if (m.e(string4)) {
            return;
        }
        try {
            this.f13369l = new String(ph.b.a(string4.getBytes()), "UTF-8");
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    public final synchronized Map<String, String> f() {
        return this.f13372o;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    public final synchronized void g(Application application) {
        Context applicationContext = application.getApplicationContext();
        this.f13359b = applicationContext;
        if (applicationContext == null) {
            e.m("Variables", "AnalyticsImp init failed, context is null");
            return;
        }
        e.j("Variables", "init", Boolean.valueOf(this.f13374q));
        if (this.f13374q) {
            j.a();
        } else {
            new a().start();
            new b().start();
            try {
                oh.m.a().c(this.f13359b);
            } catch (Throwable th2) {
                e.h(null, th2, new Object[0]);
            }
            try {
                lh.a aVar = lh.a.f14607c;
                aVar.getClass();
                aVar.f14608a = Thread.getDefaultUncaughtExceptionHandler();
                Thread.setDefaultUncaughtExceptionHandler(aVar);
            } catch (Throwable th3) {
                e.h(null, th3, new Object[0]);
            }
            e();
            new hh.c(this.f13359b, "ut.db", null, 2, null).f();
            this.f13375r = new hh.a(this.f13359b);
            Context context = this.f13359b;
            String[] strArr = kh.e.f14457a;
            if (context != null) {
                context.registerReceiver(kh.e.f14461e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                try {
                    kh.c.a(context);
                } catch (Exception unused) {
                }
                o oVarB = o.b();
                kh.e.a aVar2 = kh.e.f14462f;
                aVar2.f14463a = context;
                oVarB.getClass();
                o.d(aVar2);
            }
            if (OrangeConfig.class != 0) {
                this.f13376s = new n();
            } else {
                this.f13376s = new k();
            }
            this.f13376s.d(com.alibaba.analytics.core.config.p.c());
            this.f13376s.d(new h());
            this.f13376s.d(com.alibaba.appmonitor.sample.a.d());
            this.f13376s.d(com.alibaba.analytics.core.config.o.d());
            try {
                this.f13376s.d(f.g());
                jh.e eVarA = jh.e.a();
                eVarA.getClass();
                f.g().i("close_detect_ipv6", eVarA.f14246a);
                f.g().i("sample_ipv6", eVarA.f14247b);
                f.g().i("sw_plugin", new com.alibaba.analytics.core.config.c());
                f fVarG = f.g();
                com.alibaba.analytics.core.config.b bVar = new com.alibaba.analytics.core.config.b();
                com.alibaba.analytics.core.config.b.b(f.g().f("audid"));
                fVarG.i("audid", bVar);
                f fVarG2 = f.g();
                s sVar = new s();
                s.b(f.g().f("xmodule"));
                fVarG2.i("xmodule", sVar);
                f fVarG3 = f.g();
                d dVar = new d();
                d.b(f.g().f("disable_ut_debug"));
                fVarG3.i("disable_ut_debug", dVar);
                f fVarG4 = f.g();
                com.alibaba.analytics.core.config.e eVar = new com.alibaba.analytics.core.config.e();
                com.alibaba.analytics.core.config.e.b(f.g().f("spdy_close_callback"));
                fVarG4.i("spdy_close_callback", eVar);
                f.g().i("gProp", com.alibaba.analytics.core.config.l.c());
                mh.f.a().getClass();
                mh.f.b();
            } catch (Throwable unused2) {
            }
            this.f13376s.g();
            com.alibaba.analytics.core.logbuilder.g gVar = com.alibaba.analytics.core.logbuilder.g.f8974c;
            e.f("TimeStampAdjustMgr", "bTimeStampAdjust", Boolean.valueOf(UTExtendSwitch.bTimeStampAdjust));
            if (UTExtendSwitch.bTimeStampAdjust) {
                o oVarB2 = o.b();
                com.alibaba.analytics.core.logbuilder.f fVar = new com.alibaba.analytics.core.logbuilder.f();
                oVarB2.getClass();
                o.c(null, fVar, 0L);
            }
            gi.a.b(application);
            UTAnalyticsDelegate.getInstance().initUT(application);
            h();
            com.alibaba.analytics.core.sync.c.f8995k.b(this.f13359b);
            o oVarB3 = o.b();
            RunnableC0118c runnableC0118c = new RunnableC0118c();
            oVarB3.getClass();
            o.d(runnableC0118c);
            this.f13374q = true;
            e.j("Variables", "init", Boolean.valueOf(this.f13374q));
        }
    }

    public final void h() {
        Context context = this.f13359b;
        if (context == null) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("UTRealTimeDebug", 0);
        long j10 = sharedPreferences.getLong("debug_date", 0L);
        e.f(CodeInputView.EMPTY_TEXT, "debugDate", Long.valueOf(j10));
        if (System.currentTimeMillis() - j10 <= 14400000) {
            HashMap map = new HashMap();
            map.put("debug_api_url", sharedPreferences.getString("debug_api_url", CodeInputView.EMPTY_TEXT));
            map.put("debug_key", sharedPreferences.getString("debug_key", CodeInputView.EMPTY_TEXT));
            a(map);
        }
    }

    public final synchronized boolean i() {
        return this.f13380w;
    }

    public final synchronized boolean j() {
        return this.f13381x;
    }

    public final synchronized boolean k() {
        return this.f13370m;
    }

    public final synchronized void l() {
        this.f13380w = true;
    }

    public final synchronized void m(String str) {
        this.f13371n = str;
    }

    public final synchronized void n() {
        this.f13373p = true;
        gi.a.f13611a = true;
    }

    public final synchronized void o() {
        this.f13381x = true;
    }

    public final void p(Map<String, String> map) {
        if (this.f13359b == null) {
            return;
        }
        e.e(CodeInputView.EMPTY_TEXT, map);
        SharedPreferences.Editor editorEdit = this.f13359b.getSharedPreferences("UTRealTimeDebug", 0).edit();
        if (map == null || !map.containsKey("debug_store")) {
            editorEdit.putLong("debug_date", 0L);
        } else {
            editorEdit.putString("debug_api_url", map.get("debug_api_url"));
            editorEdit.putString("debug_key", map.get("debug_key"));
            editorEdit.putLong("debug_date", System.currentTimeMillis());
        }
        editorEdit.commit();
    }

    public final void q(String str) {
        Context context;
        if (m.e(str) || (context = this.f13359b) == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("UTCommon", 0).edit();
            editorEdit.putString("_lun", new String(ph.b.b(str.getBytes("UTF-8"))));
            editorEdit.commit();
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
    }

    public final void r() {
        synchronized (this) {
            this.f13370m = false;
        }
        m(null);
        com.alibaba.analytics.core.sync.c cVar = com.alibaba.analytics.core.sync.c.f8995k;
        UploadMode uploadMode = UploadMode.INTERVAL;
        if (uploadMode == null) {
            cVar.getClass();
        } else if (cVar.f8997b != uploadMode) {
            cVar.f8997b = uploadMode;
            cVar.d();
        }
        p(null);
    }

    public final void s(String str, String str2) {
        Context context;
        if (TextUtils.isEmpty(str)) {
            this.f13366i = null;
            if (!m.e(null)) {
                this.f13367j = null;
            }
            this.f13358a = null;
            return;
        }
        if (TextUtils.isEmpty(str2) && str.equals(this.f13366i)) {
            return;
        }
        this.f13366i = str;
        if (!m.e(str)) {
            this.f13367j = str;
        }
        this.f13358a = str2;
        if (!m.e(str) && (context = this.f13359b) != null) {
            try {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("UTCommon", 0).edit();
                editorEdit.putString("_luid", new String(ph.b.b(str.getBytes("UTF-8"))));
                editorEdit.commit();
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
            }
        }
        Context context2 = this.f13359b;
        if (context2 != null) {
            try {
                SharedPreferences.Editor editorEdit2 = context2.getSharedPreferences("UTCommon", 0).edit();
                if (TextUtils.isEmpty(str2)) {
                    editorEdit2.putString("_openid", null);
                } else {
                    editorEdit2.putString("_openid", new String(ph.b.b(str2.getBytes("UTF-8"))));
                }
                editorEdit2.commit();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }
}
