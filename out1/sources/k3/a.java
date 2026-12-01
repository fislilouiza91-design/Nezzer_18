package k3;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.SessionCenter;
import anet.channel.k;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.Http3DetectStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.n;
import anet.channel.strategy.q;
import anet.channel.util.ALog;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import u3.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static d3.a f14324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f14325b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static SharedPreferences f14330g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f14326c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f14327d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicBoolean f14328e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static long f14329f = 21600000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f14331h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0146a f14332i = new C0146a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f14333j = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f14334k = new c();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicInteger f14335l = new AtomicInteger(1);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d f14336m = new d();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final e f14337n = new e();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final f f14338o = new f();

    /* JADX INFO: renamed from: k3.a$a, reason: collision with other inner class name */
    public static final class C0146a implements anet.channel.strategy.e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // anet.channel.strategy.e
        public final boolean a(anet.channel.strategy.d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-531001529")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-531001529", new Object[]{this, dVar})).booleanValue();
            }
            String str = dVar.getProtocol().protocol;
            return "http3".equals(str) || "http3plain".equals(str) || "http3_1rtt".equals(str);
        }
    }

    public static final class b implements anet.channel.strategy.e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // anet.channel.strategy.e
        public final boolean a(anet.channel.strategy.d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-538760888")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-538760888", new Object[]{this, dVar})).booleanValue();
            }
            String str = dVar.getProtocol().protocol;
            return ("http3".equals(str) || "http3plain".equals(str) || "http3_1rtt".equals(str)) && dVar.getIpSource() == 0;
        }
    }

    public static final class c implements anet.channel.strategy.e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // anet.channel.strategy.e
        public final boolean a(anet.channel.strategy.d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-546520247")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-546520247", new Object[]{this, dVar})).booleanValue();
            }
            return dVar.getIpSource() == 0 && (dVar.getProtocol().isHttp2() || dVar.getProtocol().isHttp3());
        }
    }

    public static final class d implements anet.channel.strategy.g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: k3.a$d$a, reason: collision with other inner class name */
        public class RunnableC0147a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ q.g f14339a;

            public RunnableC0147a(q.g gVar) {
                this.f14339a = gVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1021142220")) {
                    iSurgeon.surgeon$dispatch("-1021142220", new Object[]{this});
                    return;
                }
                boolean zK1 = anet.channel.b.k1();
                q.g gVar = this.f14339a;
                d dVar = d.this;
                if (zK1) {
                    d.b(dVar, gVar.f4137c);
                } else {
                    d.c(dVar, gVar.f4136b);
                }
            }
        }

        public static void b(d dVar, q.d[] dVarArr) {
            dVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1999478049")) {
                iSurgeon.surgeon$dispatch("1999478049", new Object[]{dVar, dVarArr});
                return;
            }
            if (dVarArr == null || dVarArr.length == 0) {
                return;
            }
            for (q.d dVar2 : dVarArr) {
                String str = dVar2.f4105a;
                if (!anet.channel.b.o0(str) && dVar2.f4115k != null && !str.contains("/")) {
                    int i10 = 0;
                    while (true) {
                        q.i[] iVarArr = dVar2.f4115k;
                        if (i10 >= iVarArr.length) {
                            break;
                        }
                        q.b[] bVarArr = iVarArr[i10].f4148a;
                        if (bVarArr != null && bVarArr.length != 0) {
                            for (q.b bVar : bVarArr) {
                                q.c[] cVarArr = bVar.f4094b;
                                if (cVarArr != null && cVarArr.length != 0) {
                                    for (q.c cVar : cVarArr) {
                                        String str2 = cVar.f4097b;
                                        if ("http3".equals(str2) || "http3plain".equals(str2) || "http3_1rtt".equals(str2)) {
                                            if (!str.equals(a.f14325b)) {
                                                a.f14325b = str;
                                                SharedPreferences.Editor editorEdit = a.f14330g.edit();
                                                editorEdit.putString("http3_detector_host", a.f14325b);
                                                editorEdit.apply();
                                            }
                                            boolean z10 = NetworkStatusHelper.f3968a;
                                            a.j(anet.channel.status.b.f3974c);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        i10++;
                    }
                }
            }
        }

        public static void c(d dVar, q.e[] eVarArr) {
            dVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1189872225")) {
                iSurgeon.surgeon$dispatch("1189872225", new Object[]{dVar, eVarArr});
                return;
            }
            if (eVarArr == null || eVarArr.length == 0) {
                return;
            }
            for (int i10 = 0; i10 < eVarArr.length; i10++) {
                String str = eVarArr[i10].f4117a;
                if (!anet.channel.b.o0(str) && !str.contains("/")) {
                    q.a[] aVarArr = eVarArr[i10].f4124h;
                    if (aVarArr != null && aVarArr.length > 0) {
                        for (q.a aVar : aVarArr) {
                            String str2 = aVar.f4082b;
                            if ("http3".equals(str2) || "http3plain".equals(str2) || "http3_1rtt".equals(str2)) {
                                if (!str.equals(a.f14325b)) {
                                    a.f14325b = str;
                                    SharedPreferences.Editor editorEdit = a.f14330g.edit();
                                    editorEdit.putString("http3_detector_host", a.f14325b);
                                    editorEdit.apply();
                                }
                                boolean z10 = NetworkStatusHelper.f3968a;
                                a.j(anet.channel.status.b.f3974c);
                                return;
                            }
                        }
                    }
                    q.j[] jVarArr = eVarArr[i10].f4125i;
                    if (jVarArr != null) {
                        for (q.j jVar : jVarArr) {
                            q.a aVar2 = jVar.f4152b;
                            if (aVar2 != null) {
                                String str3 = aVar2.f4082b;
                                if ("http3".equals(str3) || "http3plain".equals(str3) || "http3_1rtt".equals(str3)) {
                                    if (!str.equals(a.f14325b)) {
                                        a.f14325b = str;
                                        SharedPreferences.Editor editorEdit2 = a.f14330g.edit();
                                        editorEdit2.putString("http3_detector_host", a.f14325b);
                                        editorEdit2.apply();
                                    }
                                    boolean z11 = NetworkStatusHelper.f3968a;
                                    a.j(anet.channel.status.b.f3974c);
                                    return;
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        }

        @Override // anet.channel.strategy.g
        public final void a(q.g gVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2069600110")) {
                iSurgeon.surgeon$dispatch("2069600110", new Object[]{this, gVar});
            } else {
                t3.b.c(new RunnableC0147a(gVar));
            }
        }
    }

    public static final class e implements NetworkStatusHelper.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // anet.channel.status.NetworkStatusHelper.b
        public final void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2078652273")) {
                iSurgeon.surgeon$dispatch("2078652273", new Object[]{this, networkStatus});
                return;
            }
            boolean z10 = NetworkStatusHelper.f3968a;
            if (!anet.channel.status.b.f3981j || a.f14324a == null) {
                return;
            }
            String strC = NetworkStatusHelper.c(networkStatus);
            d3.a aVar = a.f14324a;
            synchronized (aVar.f12693a) {
                aVar.f12693a.remove(strC);
            }
        }
    }

    public static final class f implements u3.d.InterfaceC0205d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // u3.d.InterfaceC0205d
        public final void background() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-208432376")) {
                iSurgeon.surgeon$dispatch("-208432376", new Object[]{this});
            }
        }

        @Override // u3.d.InterfaceC0205d
        public final void forground() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1752576444")) {
                iSurgeon.surgeon$dispatch("-1752576444", new Object[]{this});
            } else if (a.f14331h) {
                boolean z10 = NetworkStatusHelper.f3968a;
                a.j(anet.channel.status.b.f3974c);
            }
        }
    }

    public static final class g implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ NetworkStatusHelper.NetworkStatus f14341a;

        /* JADX INFO: renamed from: k3.a$g$a, reason: collision with other inner class name */
        public class C0148a implements e3.c {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ anet.channel.strategy.d f14342a;

            public C0148a(anet.channel.strategy.d dVar) {
                this.f14342a = dVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r10v1 */
            /* JADX WARN: Type inference failed for: r10v2, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r10v3 */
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
            @Override // e3.c
            public final void onEvent(k kVar, int i10, e3.b bVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1517413360")) {
                    iSurgeon.surgeon$dispatch("1517413360", new Object[]{this, kVar, Integer.valueOf(i10), bVar});
                    return;
                }
                ?? r10 = i10 == 1 ? 1 : 0;
                a.f14331h = false;
                if (anet.channel.g.m() && r10 == 0) {
                    a.f14331h = true;
                    return;
                }
                String strC = NetworkStatusHelper.c(g.this.f14341a);
                ALog.e("awcn.Http3ConnDetector", "enable http3", null, "uniqueId", strC, "enable", Boolean.valueOf((boolean) r10));
                a.f14324a.d(strC, r10);
                if (r10 == 0) {
                    a.f14324a.f12696d = FelinCountDownView.HOURS_MILL;
                }
                kVar.close(false, "http3Detect close");
                Http3DetectStat http3DetectStat = new Http3DetectStat(a.f14325b, this.f14342a);
                http3DetectStat.ret = r10;
                if (r10 == 0 && bVar != null) {
                    http3DetectStat.code = bVar.f13022a;
                }
                http3DetectStat.isBg = anet.channel.g.m() ? "bg" : "fg";
                http3DetectStat.isBgAndHasEnterBg = anet.channel.g.n() ? "bg" : "fg";
                y2.a.f17057a.commitStat(http3DetectStat);
                if (r10 != 0) {
                    a.b();
                }
            }
        }

        public g(NetworkStatusHelper.NetworkStatus networkStatus) {
            this.f14341a = networkStatus;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-822592598")) {
                iSurgeon.surgeon$dispatch("-822592598", new Object[]{this});
                return;
            }
            if (TextUtils.isEmpty(a.f14325b)) {
                ALog.e("awcn.Http3ConnDetector", "h3 detect startDetect", null, "host is null");
                return;
            }
            List<anet.channel.strategy.d> listE = n.a().e(a.f14325b, a.f14332i);
            if (listE.isEmpty()) {
                ALog.e("awcn.Http3ConnDetector", "startDetect", null, "http3 strategy is null.");
                return;
            }
            anet.channel.strategy.d dVar = listE.get(0);
            TnetSpdySession tnetSpdySession = new TnetSpdySession(anet.channel.g.d(), new e3.a("https://" + a.f14325b, a8.a.c(a.f14335l, new StringBuilder("Http3Detect")), a.a(dVar)));
            tnetSpdySession.registerEventcb(257, new C0148a(dVar));
            tnetSpdySession.mSessionStat.isCommitted = true;
            tnetSpdySession.connect();
        }
    }

    public static anet.channel.strategy.d a(anet.channel.strategy.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1258454815") ? (anet.channel.strategy.d) iSurgeon.surgeon$dispatch("-1258454815", new Object[]{dVar}) : new k3.b(dVar);
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "316657782")) {
            iSurgeon.surgeon$dispatch("316657782", new Object[0]);
            return;
        }
        Context contextD = anet.channel.g.d();
        if (contextD == null) {
            return;
        }
        Intent intent = new Intent("com.aidc.network.intent.action.H3DETECTSUCC");
        intent.setPackage(anet.channel.g.d().getPackageName());
        intent.putExtra("detectSucc", "true");
        intent.putExtra("detectHost", f14325b);
        contextD.sendBroadcast(intent);
    }

    public static int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-353594213")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-353594213", new Object[0])).intValue();
        }
        d3.a aVar = f14324a;
        if (aVar == null) {
            return -1;
        }
        boolean z10 = NetworkStatusHelper.f3968a;
        return aVar.a(NetworkStatusHelper.c(anet.channel.status.b.f3974c));
    }

    public static boolean d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "602513588") ? ((Boolean) iSurgeon.surgeon$dispatch("602513588", new Object[]{str})).booleanValue() : r3.g.f().e().contains(str);
    }

    public static boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1201940034")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1201940034", new Object[0])).booleanValue();
        }
        return c() == 1;
    }

    public static boolean f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1654902844")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1654902844", new Object[]{str})).booleanValue();
        }
        if (!u3.a.f16333n.booleanValue()) {
            return e();
        }
        int iC = c();
        boolean z10 = d(str) || e();
        if (d(str)) {
            ALog.f("awcn.Http3ConnDetector", "isHttp3HostEnable", null, "isEnable", Boolean.valueOf(z10), "detectHttp3Status", iC == 0 ? "fail" : Integer.valueOf(iC), "host", str);
        }
        return z10;
    }

    public static void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "290090161")) {
            iSurgeon.surgeon$dispatch("290090161", new Object[0]);
            return;
        }
        try {
            if (f14326c.compareAndSet(false, true)) {
                ALog.e("awcn.Http3ConnDetector", "registerListener", null, "http3Enable", Boolean.valueOf(anet.channel.b.q0()));
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(anet.channel.g.d());
                f14330g = defaultSharedPreferences;
                f14325b = defaultSharedPreferences.getString("http3_detector_host", CodeInputView.EMPTY_TEXT);
                h();
                NetworkStatusHelper.a(f14337n);
                u3.d.e(f14338o);
                n.a().j(f14336m);
            }
        } catch (Exception e10) {
            ALog.d("awcn.Http3ConnDetector", "[registerListener]error", null, e10, new Object[0]);
        }
    }

    public static void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1246379794")) {
            iSurgeon.surgeon$dispatch("-1246379794", new Object[0]);
            return;
        }
        if (anet.channel.b.X()) {
            boolean z10 = NetworkStatusHelper.f3968a;
            if (!j(anet.channel.status.b.f3974c) || TextUtils.isEmpty(f14325b) || n.a().e(f14325b, f14332i).isEmpty()) {
                Set<String> setG = r3.g.f().g();
                if (setG.isEmpty()) {
                    return;
                }
                Iterator<String> it = setG.iterator();
                while (it.hasNext()) {
                    SessionCenter.getInstance().get(i.b(u3.q.b("https", "://", it.next())), 1, 0L);
                }
            }
        }
    }

    public static void i(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-757681472")) {
            iSurgeon.surgeon$dispatch("-757681472", new Object[]{Long.valueOf(j10)});
        } else {
            if (j10 < 0) {
                return;
            }
            ALog.f("awcn.Http3ConnDetector", androidx.credentials.e.b(j10, "setDetectValidTime: "), null, new Object[0]);
            f14329f = j10;
        }
    }

    public static boolean j(NetworkStatusHelper.NetworkStatus networkStatus) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1894576764") ? ((Boolean) iSurgeon.surgeon$dispatch("1894576764", new Object[]{networkStatus})).booleanValue() : k(networkStatus, false);
    }

    public static boolean k(NetworkStatusHelper.NetworkStatus networkStatus, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1397616800")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1397616800", new Object[]{networkStatus, Boolean.valueOf(z10)})).booleanValue();
        }
        ALog.f("awcn.Http3ConnDetector", "h3detect startDetect", null, "isNetworkStatusChange", Boolean.valueOf(z10));
        if (!anet.channel.b.q0()) {
            ALog.f("awcn.Http3ConnDetector", "startDetect", null, "http3 global config close.");
            return false;
        }
        if (f14328e.get()) {
            ALog.e("awcn.Http3ConnDetector", "tnet exception.", null, new Object[0]);
            return false;
        }
        if (!NetworkStatusHelper.d()) {
            return false;
        }
        if (f14327d.compareAndSet(false, true)) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                SpdyAgent.getInstance(anet.channel.g.d(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION).InitializeSecurityStuff();
                ALog.e("awcn.Http3ConnDetector", "tnet init http3.", null, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th2) {
                ALog.d("awcn.Http3ConnDetector", "tnet init http3 error.", null, th2, new Object[0]);
                f14328e.set(true);
                return false;
            }
        }
        String strC = NetworkStatusHelper.c(anet.channel.status.b.f3974c);
        if (f14324a == null) {
            d3.a aVar = new d3.a(f14329f);
            f14324a = aVar;
            if (aVar.a(strC) == 0) {
                f14324a.f12696d = FelinCountDownView.HOURS_MILL;
            }
        }
        if (f14324a.b(strC)) {
            t3.b.c(new g(networkStatus));
            return true;
        }
        int iA = f14324a.a(strC);
        ALog.e("awcn.Http3ConnDetector", "h3 detect 未过期，不需要探测", null, "detectStatus", iA == 0 ? "fail" : Integer.valueOf(iA), "isNetworkStatusChange", Boolean.valueOf(z10));
        return false;
    }

    public static void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1942232010")) {
            iSurgeon.surgeon$dispatch("1942232010", new Object[]{Boolean.TRUE});
            return;
        }
        if (f14324a == null) {
            f14324a = new d3.a(f14329f);
        }
        d3.a aVar = f14324a;
        boolean z10 = NetworkStatusHelper.f3968a;
        aVar.d(NetworkStatusHelper.c(anet.channel.status.b.f3974c), true);
    }
}
