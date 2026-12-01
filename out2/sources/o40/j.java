package o40;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.SystemClock;
import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.widget.TextView;
import androidx.credentials.d1;
import aq0.a0;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.CartChoiceBarView;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.home.base.monitor.RenderFlowRecord;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.TimeTracer;
import com.aliexpress.component.ahe.event.AHEHTapEventHandler;
import com.aliexpress.component.media.video.controller.AEDetailVideoControllerView;
import com.aliexpress.component.performance.DeviceEvaluateManager;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.update.service.IUpdateService;
import com.aliexpress.service.config.IAppConfig;
import com.taobao.application.common.impl.ApmImpl;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.util.TimeUtils;
import dh0.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import o40.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static long A0;

    @Nullable
    public static com.aliexpress.module.home.v4.source.i A1;
    public static long B0;

    @Nullable
    public static Boolean B1;
    public static boolean C;
    public static long C0;
    public static boolean C1;
    public static boolean D;
    public static long D0;
    public static boolean D1;
    public static int E;
    public static long E0;
    public static boolean E1;
    public static boolean F;
    public static long F0;

    @NotNull
    public static Map<String, String> F1;
    public static boolean G;

    @NotNull
    public static final JSONArray G1;
    public static boolean H;

    @NotNull
    public static final String H1;
    public static boolean I;
    public static boolean I0;

    @NotNull
    public static final String I1;
    public static boolean J;
    public static boolean J0;

    @NotNull
    public static final String J1;
    public static boolean K;
    public static boolean K0;

    @NotNull
    public static final String K1;
    public static boolean L;
    public static boolean L0;

    @NotNull
    public static final String L1;
    public static boolean M;
    public static boolean M0;

    @NotNull
    public static final String M1;
    public static boolean N;

    @Nullable
    public static Boolean N0;

    @NotNull
    public static final String N1;
    public static boolean O;
    public static boolean O0;
    public static boolean P;

    @Nullable
    public static Map<String, ? extends Object> P0;
    public static boolean Q;
    public static boolean R;
    public static long S;
    public static int X0;

    @Nullable
    public static JSONArray Y0;
    public static long Z;

    @Nullable
    public static JSONArray Z0;
    public static long a1;
    public static boolean b0;
    public static long b1;
    public static long c0;
    public static long c1;
    public static boolean d;
    public static long d0;
    public static long d1;

    @Nullable
    public static TimeTracer.TimeRecord e;
    public static long e0;
    public static long e1;

    @Nullable
    public static TimeTracer.TimeRecord f;
    public static long f0;
    public static long g;

    @Nullable
    public static TimeTracer.TimeRecord h;
    public static long h0;
    public static boolean h1;

    @Nullable
    public static TimeTracer.TimeRecord i;
    public static long i0;
    public static boolean i1;

    @Nullable
    public static TimeTracer.TimeRecord j;
    public static long j0;

    @Nullable
    public static Boolean j1;

    @Nullable
    public static TimeTracer.TimeRecord k;
    public static boolean k1;

    @Nullable
    public static TimeTracer.TimeRecord l;
    public static boolean l1;

    @Nullable
    public static TimeTracer.TimeRecord m;
    public static boolean m0;
    public static int m1;

    @Nullable
    public static TimeTracer.TimeRecord n;
    public static long o;
    public static boolean o1;

    @Nullable
    public static TimeTracer.TimeRecord p;
    public static long p0;
    public static boolean p1;
    public static long q;
    public static long q0;
    public static boolean q1;
    public static long r;
    public static long r0;
    public static boolean r1;

    @Nullable
    public static TimeTracer.TimeRecord s;
    public static long s0;

    @Nullable
    public static TimeTracer.TimeRecord t;
    public static long t0;

    @NotNull
    public static final ConcurrentHashMap<String, Long> t1;

    @Nullable
    public static TimeTracer.TimeRecord u;
    public static long u0;

    @Nullable
    public static Boolean u1;

    @Nullable
    public static TimeTracer.TimeRecord v;
    public static long v0;

    @NotNull
    public static final ArrayList<String> v1;

    @Nullable
    public static TimeTracer.TimeRecord w;
    public static long w0;
    public static boolean w1;

    @Nullable
    public static TimeTracer.TimeRecord x;
    public static long x0;
    public static boolean x1;
    public static boolean y;
    public static long y0;
    public static boolean y1;
    public static boolean z;
    public static long z0;
    public static long z1;

    @NotNull
    public static final j a = new j();

    @NotNull
    public static final String b = "HomeFlowMonitor-PerfLogger::";

    @NotNull
    public static final AtomicBoolean c = new AtomicBoolean(false);

    @Nullable
    public static String A = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public static String B = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public static final String T = "SP";

    @NotNull
    public static String U = "DB";

    @NotNull
    public static String V = "null";

    @NotNull
    public static String W = "null";

    @NotNull
    public static String X = "0";

    @NotNull
    public static String Y = "0";

    @NotNull
    public static String a0 = "0";

    @Nullable
    public static String g0 = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public static String k0 = "0";

    @NotNull
    public static final String l0 = "0";

    @NotNull
    public static final HashMap<String, String> n0 = new HashMap<>();

    @NotNull
    public static final RenderFlowRecord o0 = new RenderFlowRecord();
    public static final long G0 = AEDetailVideoControllerView.ControllAutoHideDuration;

    @Nullable
    public static String H0 = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public static final LinkedHashMap<String, Long> Q0 = new LinkedHashMap<>();

    @NotNull
    public static final LinkedHashMap<String, Long> R0 = new LinkedHashMap<>();

    @NotNull
    public static final HashMap S0 = new HashMap();

    @NotNull
    public static final HashMap T0 = new HashMap();
    public static final List<a> U0 = com.aliexpress.android.aesearch.category.module.categorynav.d.b();

    @NotNull
    public static final HashMap V0 = new HashMap();
    public static final long W0 = -1;
    public static int f1 = -1;
    public static int g1 = -1;

    @NotNull
    public static String n1 = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public static final LinkedHashMap s1 = new LinkedHashMap();

    static {
        ApmImpl.instance().setAppLaunchInteractiveListener(new i());
        t1 = new ConcurrentHashMap<>();
        v1 = kotlin.collections.r.c(new String[]{"HFOnCreate", "HFOnCreateView", "HFOnResume", "HFOnViewCreated", "HFOnActivityCreated", "ADC_NewInstance_Index_0"});
        F1 = new HashMap();
        G1 = new JSONArray();
        H1 = "bottomBarClick";
        I1 = "multiTabClick";
        J1 = "actionMove";
        K1 = "actionName";
        L1 = "timeStamp";
        M1 = "deltaTimeAfterRender";
        N1 = "deltaTimeAfterNetRender";
    }

    public static void a(String str, int i2, int i3, long j2, long j3, long j4, long j5, long j6) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1711649019")) {
            iSurgeon.surgeon$dispatch("-1711649019", new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i3), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6)});
            return;
        }
        if ("com.alibaba.aliexpresshd.home.ui.MainActivity".equals(str)) {
            HashMap map = V0;
            map.put("apmInteractiveTime", String.valueOf(j3));
            map.put("apmProcessStartTime", String.valueOf(j4));
            map.put("apmLaunchMode", String.valueOf(i3));
            map.put("pageVisibleInteractive", String.valueOf(j2 - j4));
            map.put("apmLaunchStartTime", String.valueOf(j5));
            map.put("apmInteractive", String.valueOf(j3 - j4));
        }
        h hVar = h.a;
        String strC0 = a.c0();
        if (hVar.c()) {
            StringBuilder sbB = v.b(strC0, ": ");
            sbB.append("AppLaunchInteractive pageName: " + ((Object) str) + " errorCode: " + i2 + " mode: " + i3 + " interactiveTime: " + j3 + " processStartTime: " + j4 + " launchStartTime: " + j5 + " curLaunchStartTime: " + j6);
            System.out.println((Object) sbB.toString());
            if (hVar.d()) {
                hVar.a().add("AppLaunchInteractive pageName: " + ((Object) str) + " errorCode: " + i2 + " mode: " + i3 + " interactiveTime: " + j3 + " processStartTime: " + j4 + " launchStartTime: " + j5 + " curLaunchStartTime: " + j6);
            }
        }
    }

    public final int A() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-566604117") ? ((Integer) iSurgeon.surgeon$dispatch("-566604117", new Object[]{this})).intValue() : g1;
    }

    public final void A0(long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "786935774")) {
            iSurgeon.surgeon$dispatch("786935774", new Object[]{this, Long.valueOf(j2)});
        } else {
            j0 = j2;
        }
    }

    public final void A1(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1514183234")) {
            iSurgeon.surgeon$dispatch("1514183234", new Object[]{this, str, str2});
            return;
        }
        if (t0()) {
            return;
        }
        if (str == null) {
            str = "0";
        }
        X = str;
        if (str2 == null) {
            str2 = "0";
        }
        Y = str2;
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            sb.append(": ");
            StringBuilder sb2 = new StringBuilder("APMLaunchEvent: LaunchDuration = ");
            j jVar = a;
            sb2.append(jVar.l());
            sb2.append(", interactiveTime = ");
            sb2.append(jVar.H());
            sb.append(sb2.toString());
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                hVar.a().add("APMLaunchEvent: LaunchDuration = " + jVar.l() + ", interactiveTime = " + jVar.H());
            }
        }
    }

    public final void A2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "362567323")) {
            iSurgeon.surgeon$dispatch("362567323", new Object[]{this});
            return;
        }
        if (b1 != 0) {
            q.a.p();
            return;
        }
        b1 = System.currentTimeMillis();
        h hVar = h.a;
        if (hVar.c()) {
            System.out.println((Object) (b + ": " + kotlin.jvm.internal.i.l(Long.valueOf(b1 - z0), "method: trackMeasure end， cost ")));
            if (hVar.d()) {
                hVar.a().add(kotlin.jvm.internal.i.l(Long.valueOf(b1 - z0), "method: trackMeasure end， cost "));
            }
        }
    }

    public final int B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-594879768") ? ((Integer) iSurgeon.surgeon$dispatch("-594879768", new Object[]{this})).intValue() : f1;
    }

    public final void B0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "287721462")) {
            iSurgeon.surgeon$dispatch("287721462", new Object[]{this, Boolean.TRUE});
        } else {
            l1 = true;
        }
    }

    public final void B1(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-728766795")) {
            iSurgeon.surgeon$dispatch("-728766795", new Object[]{this, jSONObject});
        } else {
            G1.add(jSONObject);
        }
    }

    public final void B2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "179086708")) {
            iSurgeon.surgeon$dispatch("179086708", new Object[]{this});
            return;
        }
        if (z0 != 0) {
            q.a.q();
            return;
        }
        h hVar = h.a;
        if (hVar.c()) {
            System.out.println((Object) a0.b(new StringBuilder(), b, ": method: trackMeasure start"));
            if (hVar.d()) {
                hVar.a().add("method: trackMeasure start");
            }
        }
        z0 = System.currentTimeMillis();
    }

    public final long C() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1150008767") ? ((Long) iSurgeon.surgeon$dispatch("-1150008767", new Object[]{this})).longValue() : G0;
    }

    public final void C0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1208558936")) {
            iSurgeon.surgeon$dispatch("-1208558936", new Object[]{this, Boolean.TRUE});
        } else {
            k1 = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:15:0x0033, B:37:0x0076, B:39:0x0087, B:40:0x0091, B:42:0x009e, B:44:0x00ab, B:43:0x00a9, B:20:0x003d, B:21:0x0041, B:23:0x0047, B:25:0x0050, B:34:0x006f, B:29:0x0057, B:31:0x005f, B:33:0x006b), top: B:48:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0047 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:15:0x0033, B:37:0x0076, B:39:0x0087, B:40:0x0091, B:42:0x009e, B:44:0x00ab, B:43:0x00a9, B:20:0x003d, B:21:0x0041, B:23:0x0047, B:25:0x0050, B:34:0x006f, B:29:0x0057, B:31:0x005f, B:33:0x006b), top: B:48:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0050 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:15:0x0033, B:37:0x0076, B:39:0x0087, B:40:0x0091, B:42:0x009e, B:44:0x00ab, B:43:0x00a9, B:20:0x003d, B:21:0x0041, B:23:0x0047, B:25:0x0050, B:34:0x006f, B:29:0x0057, B:31:0x005f, B:33:0x006b), top: B:48:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:15:0x0033, B:37:0x0076, B:39:0x0087, B:40:0x0091, B:42:0x009e, B:44:0x00ab, B:43:0x00a9, B:20:0x003d, B:21:0x0041, B:23:0x0047, B:25:0x0050, B:34:0x006f, B:29:0x0057, B:31:0x005f, B:33:0x006b), top: B:48:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x005f A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:15:0x0033, B:37:0x0076, B:39:0x0087, B:40:0x0091, B:42:0x009e, B:44:0x00ab, B:43:0x00a9, B:20:0x003d, B:21:0x0041, B:23:0x0047, B:25:0x0050, B:34:0x006f, B:29:0x0057, B:31:0x005f, B:33:0x006b), top: B:48:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:? A[LOOP:0: B:21:0x0041->B:52:?, LOOP_END, SYNTHETIC] */
    public final void C1(@NotNull String str, @Nullable String str2) {
        String string;
        JSONObject jSONObject;
        ISurgeon iSurgeon;
        String str3;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1626814255")) {
            iSurgeon2.surgeon$dispatch("1626814255", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "name");
        if (z) {
            return;
        }
        JSONArray jSONArray = G1;
        boolean z2 = jSONArray != null;
        String str4 = K1;
        if (z2) {
            try {
                if (!jSONArray.isEmpty()) {
                    for (Object obj : jSONArray) {
                        string = null;
                        if (obj instanceof JSONObject) {
                            jSONObject = (JSONObject) obj;
                        } else {
                            jSONObject = null;
                        }
                        if (jSONObject == null) {
                            iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1270982889")) {
                                str3 = (String) iSurgeon.surgeon$dispatch("-1270982889", new Object[]{this});
                            } else {
                                str3 = str4;
                            }
                            string = jSONObject.getString(str3);
                        }
                        if (kotlin.jvm.internal.i.a(string, str)) {
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return;
            }
        } else {
            while (r3.hasNext()) {
                string = null;
                if (obj instanceof JSONObject) {
                    jSONObject = (JSONObject) obj;
                } else {
                    jSONObject = null;
                }
                if (jSONObject == null) {
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1270982889")) {
                        str3 = (String) iSurgeon.surgeon$dispatch("-1270982889", new Object[]{this});
                    } else {
                        str3 = str4;
                    }
                    string = jSONObject.getString(str3);
                }
                if (kotlin.jvm.internal.i.a(string, str)) {
                    return;
                }
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1270982889")) {
            str4 = (String) iSurgeon3.surgeon$dispatch("-1270982889", new Object[]{this});
        }
        jSONObject2.put(str4, str);
        ISurgeon iSurgeon4 = $surgeonFlag;
        jSONObject2.put(InstrumentAPI.support(iSurgeon4, "80265376") ? (String) iSurgeon4.surgeon$dispatch("80265376", new Object[]{this}) : L1, Long.valueOf(jCurrentTimeMillis));
        jSONObject2.put("extraParam", str2);
        Result.constructor-impl(Boolean.valueOf(jSONArray.add(jSONObject2)));
    }

    public final void C2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1379407311")) {
            iSurgeon.surgeon$dispatch("-1379407311", new Object[]{this});
        } else if (a1 == 0) {
            a1 = System.currentTimeMillis();
        }
    }

    public final boolean D() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-108867486") ? ((Boolean) iSurgeon.surgeon$dispatch("-108867486", new Object[]{this})).booleanValue() : R;
    }

    public final void D0(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1283379937")) {
            iSurgeon.surgeon$dispatch("-1283379937", new Object[]{this, Integer.valueOf(i2)});
        } else {
            E = i2;
        }
    }

    public final void D1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721307737")) {
            iSurgeon.surgeon$dispatch("-1721307737", new Object[]{this, str});
            return;
        }
        if (!z) {
            E0 = System.currentTimeMillis();
        }
        if (t0()) {
            q.a.a(str);
            return;
        }
        A = str;
        TimeTracer.b(s);
        long jA = com.aliexpress.module.launcher.monitor.util.b.a();
        r = jA;
        String str2 = b;
        com.aliexpress.module.launcher.monitor.util.a.b(str2, kotlin.jvm.internal.i.l(Long.valueOf(jA), "lifecycle--appCreate2GetNetworkData: "), new Object[0]);
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sbB = v.b(str2, ": ");
            StringBuilder sb = new StringBuilder("NetSourceApiEnd cost   ");
            TimeTracer.TimeRecord timeRecord = s;
            sb.append(timeRecord == null ? null : Long.valueOf(timeRecord.getTime()));
            sb.append(">>>");
            sbB.append(sb.toString());
            System.out.println((Object) sbB.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                StringBuilder sb2 = new StringBuilder("NetSourceApiEnd cost   ");
                TimeTracer.TimeRecord timeRecord2 = s;
                sb2.append(timeRecord2 != null ? Long.valueOf(timeRecord2.getTime()) : null);
                sb2.append(">>>");
                arrayListA.add(sb2.toString());
            }
        }
    }

    public final void D2() {
        Object obj;
        j jVar = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1512212023")) {
            iSurgeon.surgeon$dispatch("1512212023", new Object[]{this});
            return;
        }
        n.a.a();
        if (z) {
            q.a.r();
            return;
        }
        if (m0) {
            if (E1) {
                return;
            }
            Map<String, String> mapE = e();
            ke.i.u("PageRenderStatistics_V2", mapE);
            E1 = true;
            h hVar = h.a;
            if (hVar.c()) {
                System.out.println((Object) (b + ": " + kotlin.jvm.internal.i.l(mapE, "HomeFlowMonitor:: param =  ")));
                if (hVar.d()) {
                    hVar.a().add(kotlin.jvm.internal.i.l(mapE, "HomeFlowMonitor:: param =  "));
                }
            }
            v0(F1);
            return;
        }
        try {
            AtomicBoolean atomicBoolean = com.aliexpress.module.launcher.monitor.d.b;
            com.aliexpress.module.launcher.monitor.d dVar = com.aliexpress.module.launcher.monitor.d.a.a;
            boolean zG0 = jVar.g0();
            long J2 = jVar.J();
            long jK = jVar.K();
            dVar.getClass();
            com.aliexpress.module.launcher.monitor.d.c(J2, jK, zG0);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        y = true;
        z = true;
        try {
            Map<String, String> mapE2 = jVar.e();
            ke.i.u("PageRenderStatistics", mapE2);
            if (kotlin.jvm.internal.i.a(N0, Boolean.TRUE)) {
                x40.g.c(jVar.j(), A, jVar.N());
            } else if (kotlin.jvm.internal.i.a(N0, Boolean.FALSE)) {
                String str = B;
                if (str == null) {
                    str = InitSecurityBridge.BLANK_STRING;
                }
                x40.g.b(str, A, jVar.N());
            }
            if (jVar.F() || jVar.G()) {
                x40.f.d.j("produceSPCountValid", true);
            } else {
                x40.f.d.j("produceSPCountValid", false);
            }
            h hVar2 = h.a;
            String strC0 = jVar.c0();
            if (hVar2.c()) {
                System.out.println((Object) (strC0 + ": " + kotlin.jvm.internal.i.l(mapE2, "HomeFlowMonitor:: param =  ")));
                if (hVar2.d()) {
                    hVar2.a().add(kotlin.jvm.internal.i.l(mapE2, "HomeFlowMonitor:: param =  "));
                }
            }
            jVar.v0(F1);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            h hVar3 = h.a;
            String strC1 = jVar.c0();
            if (hVar3.c()) {
                StringBuilder sbB = v.b(strC1, ": ");
                sbB.append(kotlin.jvm.internal.i.l(th3.getMessage(), "HomeFlowMonitor:: track error: "));
                System.out.println((Object) sbB.toString());
                if (hVar3.d()) {
                    hVar3.a().add(kotlin.jvm.internal.i.l(th3.getMessage(), "HomeFlowMonitor:: track error: "));
                }
            }
        }
    }

    public final boolean E() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "330123988")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("330123988", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void E0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-800256157")) {
            iSurgeon.surgeon$dispatch("-800256157", new Object[]{this, Boolean.TRUE});
        } else {
            O = true;
        }
    }

    public final void E1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1365072010")) {
            iSurgeon.surgeon$dispatch("-1365072010", new Object[]{this});
            return;
        }
        if (!z) {
            D0 = System.currentTimeMillis();
        }
        if (t0()) {
            q.a.b();
            return;
        }
        h hVar = h.a;
        if (hVar.c()) {
            System.out.println((Object) a0.b(new StringBuilder(), b, ": NetSourceApiStart"));
            if (hVar.d()) {
                hVar.a().add("NetSourceApiStart");
            }
        }
        s = TimeTracer.a("NetSourceApi.start");
    }

    public final boolean F() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1149789691") ? ((Boolean) iSurgeon.surgeon$dispatch("1149789691", new Object[]{this})).booleanValue() : o1;
    }

    public final void F0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1647813004")) {
            iSurgeon.surgeon$dispatch("-1647813004", new Object[]{this, Boolean.TRUE});
        } else {
            P = true;
        }
    }

    public final void F1(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "952418478")) {
            iSurgeon.surgeon$dispatch("952418478", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            F = z2;
        }
    }

    public final boolean G() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1184001375") ? ((Boolean) iSurgeon.surgeon$dispatch("1184001375", new Object[]{this})).booleanValue() : q1;
    }

    public final void G0(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "928299711")) {
            iSurgeon.surgeon$dispatch("928299711", new Object[]{this, Integer.valueOf(i2)});
        } else {
            g1 = i2;
        }
    }

    public final void G1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1119141061")) {
            iSurgeon.surgeon$dispatch("-1119141061", new Object[]{this});
            return;
        }
        if (t0()) {
            q.a.c();
            return;
        }
        n.a.o();
        O0 = true;
        TimeTracer.b(n);
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            sb.append(": ");
            TimeTracer.TimeRecord timeRecord = n;
            sb.append(kotlin.jvm.internal.i.l(timeRecord == null ? null : Long.valueOf(timeRecord.getTime()), "RenderCacheEnd cost:   "));
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                TimeTracer.TimeRecord timeRecord2 = n;
                arrayListA.add(kotlin.jvm.internal.i.l(timeRecord2 != null ? Long.valueOf(timeRecord2.getTime()) : null, "RenderCacheEnd cost:   "));
            }
        }
    }

    @NotNull
    public final String H() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "568012773")) {
            return (String) iSurgeon.surgeon$dispatch("568012773", new Object[]{this});
        }
        String str = (String) V0.get("apmInteractive");
        return str == null ? InitSecurityBridge.BLANK_STRING : str;
    }

    public final void H0(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "790898106")) {
            iSurgeon.surgeon$dispatch("790898106", new Object[]{this, Integer.valueOf(i2)});
        } else {
            f1 = i2;
        }
    }

    public final void H1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1791769984")) {
            iSurgeon.surgeon$dispatch("1791769984", new Object[]{this, str});
            return;
        }
        if (t0()) {
            q.a.d(str);
            return;
        }
        A = str;
        O0 = false;
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            sb.append(": ");
            TimeTracer.TimeRecord timeRecord = n;
            sb.append(kotlin.jvm.internal.i.l(timeRecord == null ? null : Long.valueOf(timeRecord.getTime()), "RenderCacheFail cost: "));
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                TimeTracer.TimeRecord timeRecord2 = n;
                arrayListA.add(kotlin.jvm.internal.i.l(timeRecord2 != null ? Long.valueOf(timeRecord2.getTime()) : null, "RenderCacheFail cost: "));
            }
        }
        TimeTracer.b(n);
    }

    @NotNull
    public final String I() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "699247231") ? (String) iSurgeon.surgeon$dispatch("699247231", new Object[]{this}) : T;
    }

    public final void I0(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2136717654")) {
            iSurgeon.surgeon$dispatch("-2136717654", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            R = z2;
        }
    }

    public final void I1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2108495340")) {
            iSurgeon.surgeon$dispatch("-2108495340", new Object[]{this});
            return;
        }
        if (t0()) {
            q.a.e();
            return;
        }
        j2("parseCacheDataEnd");
        I0 = true;
        h hVar = h.a;
        boolean zC = hVar.c();
        String str = b;
        if (zC) {
            System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(str, ": RenderCacheStart"));
            if (hVar.d()) {
                hVar.a().add("RenderCacheStart");
            }
        }
        o = System.currentTimeMillis();
        n = TimeTracer.a("HomeFragment.renderCacheStart");
        p = TimeTracer.a("HomeFragment.renderCacheStart");
        q = com.aliexpress.module.launcher.monitor.util.b.a();
        n.a.g();
        if (E0 > 0) {
            L0 = true;
        }
        com.aliexpress.module.launcher.monitor.util.a.b(str, a50.a.d(new StringBuilder("appCreate2CacheRenderStart: "), q, " >>>>>>>>>>>"), new Object[0]);
    }

    public final long J() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-366325487") ? ((Long) iSurgeon.surgeon$dispatch("-366325487", new Object[]{this})).longValue() : w0;
    }

    public final void J0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1733058678")) {
            iSurgeon.surgeon$dispatch("-1733058678", new Object[]{this, Boolean.TRUE});
        } else {
            b0 = true;
        }
    }

    public final void J1(@Nullable String str, @Nullable String str2, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-677412649")) {
            iSurgeon.surgeon$dispatch("-677412649", new Object[]{this, str, Boolean.valueOf(z2), str2});
            return;
        }
        boolean zT0 = t0();
        RenderFlowRecord renderFlowRecord = o0;
        if (zT0 || m0) {
            if (m0 && renderFlowRecord.j()) {
                w1 = true;
            }
            if (t0() && renderFlowRecord.j()) {
                x1 = true;
            }
            q.a.f(str, str2, z2);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-165154980")) {
            iSurgeon2.surgeon$dispatch("-165154980", new Object[]{this});
        } else if (renderFlowRecord.f().e() == 0) {
            renderFlowRecord.f().i(r0);
            renderFlowRecord.f().h(y0);
            renderFlowRecord.f().f(p0);
            renderFlowRecord.f().g(q0);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - p0;
        if (jCurrentTimeMillis < G0) {
            if (!h()) {
                L1(str2, str, z2);
            }
            K1(str2, str, z2);
            renderFlowRecord.k(str, str2, z2);
            return;
        }
        if (z1 == 0) {
            z1 = jCurrentTimeMillis;
        }
        if (renderFlowRecord.j()) {
            y1 = true;
        }
        y = true;
        h hVar = h.a;
        if (hVar.c()) {
            System.out.println((Object) a0.b(new StringBuilder(), b, ": track end, trace floor skip"));
            if (hVar.d()) {
                hVar.a().add("track end, trace floor skip");
            }
        }
    }

    public final long K() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-303174631") ? ((Long) iSurgeon.surgeon$dispatch("-303174631", new Object[]{this})).longValue() : x0;
    }

    public final void K0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2127079369")) {
            iSurgeon.surgeon$dispatch("2127079369", new Object[]{this, Boolean.TRUE});
        } else {
            o1 = true;
        }
    }

    public final void K1(String str, String str2, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-223962483")) {
            iSurgeon.surgeon$dispatch("-223962483", new Object[]{this, str, str2, Boolean.valueOf(z2)});
            return;
        }
        x40.e eVar = x40.e.a;
        boolean zK0 = eVar.k0();
        String str3 = b;
        LinkedHashMap<String, Long> linkedHashMap = Q0;
        if (zK0 && "AHE-SnapShot".equals(str)) {
            if (linkedHashMap.containsKey(str2)) {
                return;
            }
            linkedHashMap.put(str2, Long.valueOf(System.currentTimeMillis() - y0));
            System.currentTimeMillis();
            s0 = System.currentTimeMillis() - r0;
            v0 = System.currentTimeMillis() - p0;
            u0 = System.currentTimeMillis() - q0;
            x0 = System.currentTimeMillis();
            h hVar = h.a;
            if (hVar.c()) {
                StringBuilder sbB = v.b(str3, ": ");
                StringBuilder sbB2 = d20.c.b("lifecycle--bind floor : ", str2, ", isCache = ", ", renderType = ", z2);
                sbB2.append((Object) str);
                sbB2.append(" -555");
                sbB.append(sbB2.toString());
                System.out.println((Object) sbB.toString());
                if (hVar.d()) {
                    ArrayList<String> arrayListA = hVar.a();
                    StringBuilder sbB3 = d20.c.b("lifecycle--bind floor : ", str2, ", isCache = ", ", renderType = ", z2);
                    sbB3.append((Object) str);
                    sbB3.append(" -555");
                    arrayListA.add(sbB3.toString());
                    return;
                }
                return;
            }
            return;
        }
        if (!I0 || eVar.k0()) {
            J0 = true;
            if (linkedHashMap.containsKey(str2)) {
                return;
            }
            linkedHashMap.put(str2, Long.valueOf(System.currentTimeMillis() - y0));
            w0 = TimeUtils.currentTimeMillis();
            h hVar2 = h.a;
            if (hVar2.c()) {
                StringBuilder sbB4 = v.b(str3, ": ");
                sbB4.append("lifecycle--bind floor : " + ((Object) str2) + ", isCache = " + z2 + " ---777");
                System.out.println((Object) sbB4.toString());
                if (hVar2.d()) {
                    hVar2.a().add("lifecycle--bind floor : " + ((Object) str2) + ", isCache = " + z2 + " ---777");
                    return;
                }
                return;
            }
            return;
        }
        if (!z2 || linkedHashMap.containsKey(str2)) {
            return;
        }
        linkedHashMap.put(str2, Long.valueOf(System.currentTimeMillis() - y0));
        System.currentTimeMillis();
        s0 = System.currentTimeMillis() - r0;
        u0 = System.currentTimeMillis() - q0;
        w0 = TimeUtils.currentTimeMillis();
        x0 = System.currentTimeMillis();
        h hVar3 = h.a;
        if (hVar3.c()) {
            StringBuilder sbB5 = v.b(str3, ": ");
            StringBuilder sbB6 = d20.c.b("lifecycle--bind floor : ", str2, ", isCache = ", ", renderType = ", z2);
            sbB6.append((Object) str);
            sbB6.append(" ---666");
            sbB5.append(sbB6.toString());
            System.out.println((Object) sbB5.toString());
            if (hVar3.d()) {
                ArrayList<String> arrayListA2 = hVar3.a();
                StringBuilder sbB7 = d20.c.b("lifecycle--bind floor : ", str2, ", isCache = ", ", renderType = ", z2);
                sbB7.append((Object) str);
                sbB7.append(" ---666");
                arrayListA2.add(sbB7.toString());
            }
        }
    }

    @Nullable
    public final Map<String, Object> L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "35201960") ? (Map) iSurgeon.surgeon$dispatch("35201960", new Object[]{this}) : P0;
    }

    public final void L0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "998816229")) {
            iSurgeon.surgeon$dispatch("998816229", new Object[]{this, Boolean.TRUE});
        } else {
            q1 = true;
        }
    }

    public final void L1(String str, String str2, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1776360036")) {
            iSurgeon.surgeon$dispatch("-1776360036", new Object[]{this, str, str2, Boolean.valueOf(z2)});
            return;
        }
        boolean zK0 = x40.e.a.k0();
        String str3 = b;
        LinkedHashMap<String, Long> linkedHashMap = R0;
        if (zK0 && "AHE-SnapShot".equals(str)) {
            if (linkedHashMap.containsKey(str2)) {
                return;
            }
            linkedHashMap.put(str2, Long.valueOf(System.currentTimeMillis() - y0));
            t0 = System.currentTimeMillis() - r0;
            System.currentTimeMillis();
            h hVar = h.a;
            if (hVar.c()) {
                StringBuilder sbB = v.b(str3, ": ");
                StringBuilder sbB2 = d20.c.b("lifecycle--bind floor : ", str2, ", isCache = ", ", renderType = ", z2);
                sbB2.append((Object) str);
                sbB2.append(" --111");
                sbB.append(sbB2.toString());
                System.out.println((Object) sbB.toString());
                if (hVar.d()) {
                    ArrayList<String> arrayListA = hVar.a();
                    StringBuilder sbB3 = d20.c.b("lifecycle--bind floor : ", str2, ", isCache = ", ", renderType = ", z2);
                    sbB3.append((Object) str);
                    sbB3.append(" --111");
                    arrayListA.add(sbB3.toString());
                    return;
                }
                return;
            }
            return;
        }
        if (!"AHE-SnapShot".equals(str) && z2) {
            if (linkedHashMap.containsKey(str2)) {
                return;
            }
            t0 = System.currentTimeMillis() - r0;
            System.currentTimeMillis();
            h hVar2 = h.a;
            if (hVar2.c()) {
                StringBuilder sbB4 = v.b(str3, ": ");
                StringBuilder sbB5 = d20.c.b("lifecycle--bind floor : ", str2, ", isCache = ", ", renderType = ", z2);
                sbB5.append((Object) str);
                sbB5.append(" --222");
                sbB4.append(sbB5.toString());
                System.out.println((Object) sbB4.toString());
                if (hVar2.d()) {
                    ArrayList<String> arrayListA2 = hVar2.a();
                    StringBuilder sbB6 = d20.c.b("lifecycle--bind floor : ", str2, ", isCache = ", ", renderType = ", z2);
                    sbB6.append((Object) str);
                    sbB6.append(" --222");
                    arrayListA2.add(sbB6.toString());
                    return;
                }
                return;
            }
            return;
        }
        K0 = true;
        if (linkedHashMap.containsKey(str2)) {
            return;
        }
        linkedHashMap.put(str2, Long.valueOf(System.currentTimeMillis() - y0));
        t0 = System.currentTimeMillis() - r0;
        h hVar3 = h.a;
        if (hVar3.c()) {
            StringBuilder sbB7 = v.b(str3, ": ");
            sbB7.append("lifecycle--bind floor : " + ((Object) str2) + ", isCache = " + z2 + " --333");
            System.out.println((Object) sbB7.toString());
            if (hVar3.d()) {
                hVar3.a().add("lifecycle--bind floor : " + ((Object) str2) + ", isCache = " + z2 + " --333");
            }
        }
    }

    @NotNull
    public final String M() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1392938855") ? (String) iSurgeon.surgeon$dispatch("-1392938855", new Object[]{this}) : U;
    }

    public final void M0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1072058950")) {
            iSurgeon.surgeon$dispatch("-1072058950", new Object[]{this, Boolean.TRUE});
        } else {
            D1 = true;
        }
    }

    public final void M1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1025509426")) {
            iSurgeon.surgeon$dispatch("1025509426", new Object[]{this});
        }
    }

    @Nullable
    public final String N() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2100385703") ? (String) iSurgeon.surgeon$dispatch("-2100385703", new Object[]{this}) : H0;
    }

    public final void N0(@Nullable Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-928231450")) {
            iSurgeon.surgeon$dispatch("-928231450", new Object[]{this, map});
        } else {
            P0 = map;
        }
    }

    public final void N1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1510136363")) {
            iSurgeon.surgeon$dispatch("-1510136363", new Object[]{this});
            return;
        }
        if (t0()) {
            q.a.g();
            return;
        }
        h hVar = h.a;
        boolean zC = hVar.c();
        String str = b;
        if (zC) {
            System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(str, ":    "));
            if (hVar.d()) {
                hVar.a().add("   ");
            }
        }
        r0 = System.currentTimeMillis();
        B0 = SystemClock.uptimeMillis();
        f = TimeTracer.a("HomeRenderFlowTotalCost");
        h = TimeTracer.a("MainActivityToHomeFragmentOnCreate");
        e = TimeTracer.a("MainActivityToHomeViewPagerFragmentOnCreate");
        if (hVar.c()) {
            StringBuilder sbB = v.b(str, ": ");
            sbB.append(kotlin.jvm.internal.i.l(Long.valueOf(r0), "-- MainActivityOnCreate timeStamps = "));
            System.out.println((Object) sbB.toString());
            if (hVar.d()) {
                hVar.a().add(kotlin.jvm.internal.i.l(Long.valueOf(r0), "-- MainActivityOnCreate timeStamps = "));
            }
        }
    }

    @NotNull
    public final String O() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "784533784") ? (String) iSurgeon.surgeon$dispatch("784533784", new Object[]{this}) : I1;
    }

    public final void O0(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1310733453")) {
            iSurgeon.surgeon$dispatch("1310733453", new Object[]{this, str});
        } else {
            V = str;
        }
    }

    public final void O1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "23450612")) {
            iSurgeon.surgeon$dispatch("23450612", new Object[]{this});
            return;
        }
        if (t0()) {
            q.a.h();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "942725365")) {
            iSurgeon2.surgeon$dispatch("942725365", new Object[]{this});
        }
        p0 = System.currentTimeMillis();
        TimeTracer.b(h);
        TimeTracer.b(i);
        h hVar = h.a;
        boolean zC = hVar.c();
        String str = b;
        if (zC) {
            System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(str, ": lifecycle--HomeFragmentOnCreate"));
            if (hVar.d()) {
                hVar.a().add("lifecycle--HomeFragmentOnCreate");
            }
        }
        if (hVar.c()) {
            StringBuilder sbB = v.b(str, ": ");
            StringBuilder sb = new StringBuilder("lifecycle--HomePagerFragmentToHomeFragmentOnCreateRecord cost : ");
            TimeTracer.TimeRecord timeRecord = i;
            sb.append(timeRecord == null ? null : Long.valueOf(timeRecord.getTime()));
            sb.append("ms");
            sbB.append(sb.toString());
            System.out.println((Object) sbB.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                StringBuilder sb2 = new StringBuilder("lifecycle--HomePagerFragmentToHomeFragmentOnCreateRecord cost : ");
                TimeTracer.TimeRecord timeRecord2 = i;
                sb2.append(timeRecord2 != null ? Long.valueOf(timeRecord2.getTime()) : null);
                sb2.append("ms");
                arrayListA.add(sb2.toString());
            }
        }
        j = TimeTracer.a("HomeFragment.trackOnResumeStart");
    }

    @NotNull
    public final String P() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1144404386") ? (String) iSurgeon.surgeon$dispatch("1144404386", new Object[]{this}) : l0;
    }

    public final void P0(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2100095235")) {
            iSurgeon.surgeon$dispatch("-2100095235", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "<set-?>");
            U = str;
        }
    }

    public final void P1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-568061957")) {
            iSurgeon.surgeon$dispatch("-568061957", new Object[]{this});
        }
    }

    @NotNull
    public final String Q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1501448702") ? (String) iSurgeon.surgeon$dispatch("-1501448702", new Object[]{this}) : k0;
    }

    public final void Q0(long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1612169722")) {
            iSurgeon.surgeon$dispatch("-1612169722", new Object[]{this, Long.valueOf(j2)});
        } else {
            S = j2;
        }
    }

    public final void Q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1632738191")) {
            iSurgeon.surgeon$dispatch("1632738191", new Object[]{this});
        }
    }

    @NotNull
    public final Map<String, String> R() {
        char c2;
        long jLongValue;
        j jVar;
        long jLongValue2;
        String string;
        String string2;
        String string3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "930668487")) {
            return (Map) iSurgeon.surgeon$dispatch("930668487", new Object[]{this});
        }
        try {
            j jVar2 = a;
            Pair pair = new Pair("isHitPreRequest", String.valueOf(jVar2.h0()));
            Pair pair2 = new Pair("isRenderByPreRequest", String.valueOf(jVar2.m0()));
            Pair pair3 = new Pair("apiStartTime", String.valueOf(D0));
            Pair pair4 = new Pair("apiEndTime", String.valueOf(E0));
            String strX = jVar2.X();
            String str = InitSecurityBridge.BLANK_STRING;
            if (strX == null) {
                strX = InitSecurityBridge.BLANK_STRING;
            }
            Pair pair5 = new Pair("serverRT", strX);
            ISurgeon iSurgeon2 = $surgeonFlag;
            Pair pair6 = new Pair("preRequestCostTime", String.valueOf(InstrumentAPI.support(iSurgeon2, "2043620635") ? ((Long) iSurgeon2.surgeon$dispatch("2043620635", new Object[]{jVar2})).longValue() : c0));
            ISurgeon iSurgeon3 = $surgeonFlag;
            Pair pair7 = new Pair("preRequestBeforeCostTime", String.valueOf(InstrumentAPI.support(iSurgeon3, "817327900") ? ((Long) iSurgeon3.surgeon$dispatch("817327900", new Object[]{jVar2})).longValue() : h0));
            ISurgeon iSurgeon4 = $surgeonFlag;
            Pair pair8 = new Pair("preRequestAfterCostTime", String.valueOf(InstrumentAPI.support(iSurgeon4, "165122247") ? ((Long) iSurgeon4.surgeon$dispatch("165122247", new Object[]{jVar2})).longValue() : i0));
            ISurgeon iSurgeon5 = $surgeonFlag;
            Pair pair9 = new Pair("buildRequestCostTime", String.valueOf(InstrumentAPI.support(iSurgeon5, "1592808998") ? ((Long) iSurgeon5.surgeon$dispatch("1592808998", new Object[]{jVar2})).longValue() : j0));
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "218885051")) {
                c2 = 0;
                jLongValue = ((Long) iSurgeon6.surgeon$dispatch("218885051", new Object[]{jVar2})).longValue();
            } else {
                c2 = 0;
                jLongValue = e0;
            }
            Pair pair10 = new Pair("mtopTotalCostTime", String.valueOf(jLongValue));
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "1424609616")) {
                jVar = jVar2;
                Object[] objArr = new Object[1];
                objArr[c2] = jVar;
                jLongValue2 = ((Long) iSurgeon7.surgeon$dispatch("1424609616", objArr)).longValue();
            } else {
                jVar = jVar2;
                jLongValue2 = d0;
            }
            Pair pair11 = new Pair("oneWayCostTime", String.valueOf(jLongValue2));
            TimeTracer.TimeRecord timeRecord = u;
            String str2 = "0";
            if (timeRecord == null || (string = Long.valueOf(timeRecord.getStart()).toString()) == null) {
                string = "0";
            }
            Pair pair12 = new Pair("netResponseParseStartTime", string);
            Pair pair13 = new Pair("isNetRenderFlowWork", String.valueOf(M0));
            Boolean bool = N0;
            if (bool == null || (string2 = bool.toString()) == null) {
                string2 = "null";
            }
            Pair pair14 = new Pair("isNetRenderFlowSuccess", string2);
            TimeTracer.TimeRecord timeRecord2 = t;
            if (timeRecord2 != null && (string3 = Long.valueOf(timeRecord2.getStart()).toString()) != null) {
                str2 = string3;
            }
            Pair pair15 = new Pair("netRenderStartTime", str2);
            Pair pair16 = new Pair("netRenderFlowEndTime", String.valueOf(g));
            Pair pair17 = new Pair("isNetCallbackBeforeCache", String.valueOf(jVar.j0()));
            String str3 = B;
            if (str3 == null) {
                str3 = InitSecurityBridge.BLANK_STRING;
            }
            Pair pair18 = new Pair("apiResultCode", str3);
            String str4 = A;
            if (str4 == null) {
                str4 = InitSecurityBridge.BLANK_STRING;
            }
            Pair pair19 = new Pair("apiResultMsg", str4);
            String strN = jVar.N();
            if (strN != null) {
                str = strN;
            }
            Pair pair20 = new Pair("eagleEyeTraceId", str);
            Pair[] pairArr = new Pair[20];
            pairArr[c2] = pair;
            pairArr[1] = pair2;
            pairArr[2] = pair3;
            pairArr[3] = pair4;
            pairArr[4] = pair5;
            pairArr[5] = pair6;
            pairArr[6] = pair7;
            pairArr[7] = pair8;
            pairArr[8] = pair9;
            pairArr[9] = pair10;
            pairArr[10] = pair11;
            pairArr[11] = pair12;
            pairArr[12] = pair13;
            pairArr[13] = pair14;
            pairArr[14] = pair15;
            pairArr[15] = pair16;
            pairArr[16] = pair17;
            pairArr[17] = pair18;
            pairArr[18] = pair19;
            pairArr[19] = pair20;
            return i0.k(pairArr);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return i0.e();
        }
    }

    public final void R0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1859242075")) {
            iSurgeon.surgeon$dispatch("-1859242075", new Object[]{this, str});
        } else {
            H0 = str;
        }
    }

    public final void R1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-100073772")) {
            iSurgeon.surgeon$dispatch("-100073772", new Object[]{this});
        }
    }

    @NotNull
    public final Map<String, String> S() {
        String string;
        String string2;
        String string3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-470295987")) {
            return (Map) iSurgeon.surgeon$dispatch("-470295987", new Object[]{this});
        }
        try {
            j jVar = a;
            jVar.getClass();
            ISurgeon iSurgeon2 = $surgeonFlag;
            Pair pair = new Pair("simplePreloadHomeDataStart", String.valueOf(InstrumentAPI.support(iSurgeon2, "-295403409") ? ((Boolean) iSurgeon2.surgeon$dispatch("-295403409", new Object[]{jVar})).booleanValue() : K));
            ISurgeon iSurgeon3 = $surgeonFlag;
            Pair pair2 = new Pair("simplePreloadHomeDataSuccess", String.valueOf(InstrumentAPI.support(iSurgeon3, "477663022") ? ((Boolean) iSurgeon3.surgeon$dispatch("477663022", new Object[]{jVar})).booleanValue() : L));
            ISurgeon iSurgeon4 = $surgeonFlag;
            Pair pair3 = new Pair("isPreRenderDowngradeToV0Flow", String.valueOf(InstrumentAPI.support(iSurgeon4, "-1569199422") ? ((Boolean) iSurgeon4.surgeon$dispatch("-1569199422", new Object[]{jVar})).booleanValue() : M));
            ISurgeon iSurgeon5 = $surgeonFlag;
            Pair pair4 = new Pair("isPreRenderToV0FlowDataSuccess", String.valueOf(InstrumentAPI.support(iSurgeon5, "1437178532") ? ((Boolean) iSurgeon5.surgeon$dispatch("1437178532", new Object[]{jVar})).booleanValue() : N));
            ISurgeon iSurgeon6 = $surgeonFlag;
            Pair pair5 = new Pair("isDowngradeToV0Flow", String.valueOf(InstrumentAPI.support(iSurgeon6, "1783077753") ? ((Boolean) iSurgeon6.surgeon$dispatch("1783077753", new Object[]{jVar})).booleanValue() : O));
            ISurgeon iSurgeon7 = $surgeonFlag;
            Pair pair6 = new Pair("isDowngradeToV0FlowDataSuccess", String.valueOf(InstrumentAPI.support(iSurgeon7, "-1004190720") ? ((Boolean) iSurgeon7.surgeon$dispatch("-1004190720", new Object[]{jVar})).booleanValue() : P));
            ISurgeon iSurgeon8 = $surgeonFlag;
            Pair pair7 = new Pair("isMergeHomeDataStart", String.valueOf(InstrumentAPI.support(iSurgeon8, "1319402432") ? ((Boolean) iSurgeon8.surgeon$dispatch("1319402432", new Object[]{jVar})).booleanValue() : H));
            ISurgeon iSurgeon9 = $surgeonFlag;
            Pair pair8 = new Pair("isMergeHomeDataSuccess", String.valueOf(InstrumentAPI.support(iSurgeon9, "1822882367") ? ((Boolean) iSurgeon9.surgeon$dispatch("1822882367", new Object[]{jVar})).booleanValue() : I));
            ISurgeon iSurgeon10 = $surgeonFlag;
            Pair pair9 = new Pair("isCombineFlowStart", String.valueOf(InstrumentAPI.support(iSurgeon10, "-1522533556") ? ((Boolean) iSurgeon10.surgeon$dispatch("-1522533556", new Object[]{jVar})).booleanValue() : k1));
            ISurgeon iSurgeon11 = $surgeonFlag;
            Pair pair10 = new Pair("isCombineFlowFail", String.valueOf(InstrumentAPI.support(iSurgeon11, "-762598010") ? ((Boolean) iSurgeon11.surgeon$dispatch("-762598010", new Object[]{jVar})).booleanValue() : l1));
            Pair pair11 = new Pair("hitAHEEngineAsyncInit", String.valueOf(jVar.D()));
            TimeTracer.TimeRecord timeRecord = w;
            String str = "0";
            if (timeRecord == null || (string = Long.valueOf(timeRecord.getStart()).toString()) == null) {
                string = "0";
            }
            Pair pair12 = new Pair("preLoadDBCacheStartTime", string);
            TimeTracer.TimeRecord timeRecord2 = v;
            if (timeRecord2 == null || (string2 = Long.valueOf(timeRecord2.getStart()).toString()) == null) {
                string2 = "0";
            }
            Pair pair13 = new Pair("preloadDataParseStartTime", string2);
            TimeTracer.TimeRecord timeRecord3 = x;
            if (timeRecord3 != null && (string3 = Long.valueOf(timeRecord3.getStart()).toString()) != null) {
                str = string3;
            }
            return i0.k(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, new Pair("preRenderDXTemplateStartTime", str)});
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return i0.e();
        }
    }

    public final void S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1716912989")) {
            iSurgeon.surgeon$dispatch("-1716912989", new Object[]{this, Boolean.TRUE});
        } else {
            i1 = true;
        }
    }

    public final void S1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1900974883")) {
            iSurgeon.surgeon$dispatch("1900974883", new Object[]{this});
            return;
        }
        if (t0()) {
            q.a.i();
            return;
        }
        x40.e.a.X0();
        q0 = System.currentTimeMillis();
        TimeTracer.TimeRecord timeRecord = j;
        if ((timeRecord == null ? 0L : timeRecord.getTime()) == 0) {
            TimeTracer.b(j);
            TimeTracer.b(k);
            h hVar = h.a;
            boolean zC = hVar.c();
            String str = b;
            if (zC) {
                StringBuilder sbB = v.b(str, ": ");
                TimeTracer.TimeRecord timeRecord2 = j;
                sbB.append(kotlin.jvm.internal.i.l(timeRecord2 == null ? null : Long.valueOf(timeRecord2.getTime()), "lifecycle--HomeFragmentResumeEnd cost   "));
                System.out.println((Object) sbB.toString());
                if (hVar.d()) {
                    ArrayList<String> arrayListA = hVar.a();
                    TimeTracer.TimeRecord timeRecord3 = j;
                    arrayListA.add(kotlin.jvm.internal.i.l(timeRecord3 == null ? null : Long.valueOf(timeRecord3.getTime()), "lifecycle--HomeFragmentResumeEnd cost   "));
                }
            }
            if (hVar.c()) {
                StringBuilder sbB2 = v.b(str, ": ");
                TimeTracer.TimeRecord timeRecord4 = k;
                sbB2.append(kotlin.jvm.internal.i.l(timeRecord4 == null ? null : Long.valueOf(timeRecord4.getTime()), "lifecycle--homePagerFragmentCreateToHomeFragmentResumeRecord cost   "));
                System.out.println((Object) sbB2.toString());
                if (hVar.d()) {
                    ArrayList<String> arrayListA2 = hVar.a();
                    TimeTracer.TimeRecord timeRecord5 = k;
                    arrayListA2.add(kotlin.jvm.internal.i.l(timeRecord5 != null ? Long.valueOf(timeRecord5.getTime()) : null, "lifecycle--homePagerFragmentCreateToHomeFragmentResumeRecord cost   "));
                }
            }
        }
    }

    public final boolean T() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1579124316") ? ((Boolean) iSurgeon.surgeon$dispatch("-1579124316", new Object[]{this})).booleanValue() : r1;
    }

    public final void T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-933473868")) {
            iSurgeon.surgeon$dispatch("-933473868", new Object[]{this, Boolean.TRUE});
        } else {
            H = true;
        }
    }

    public final void T1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2076396352")) {
            iSurgeon.surgeon$dispatch("-2076396352", new Object[]{this});
        }
    }

    public final String U() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2051003835")) {
            return (String) iSurgeon.surgeon$dispatch("2051003835", new Object[]{this});
        }
        if (!I0) {
            if (!M0) {
                return "failed";
            }
            Boolean bool = N0;
            if (kotlin.jvm.internal.i.a(bool, Boolean.TRUE)) {
                return "success";
            }
            return kotlin.jvm.internal.i.a(bool, Boolean.FALSE) ? "failed" : "loadingBack";
        }
        if (O0) {
            return "success";
        }
        if (!M0) {
            return "failed";
        }
        Boolean bool2 = N0;
        if (kotlin.jvm.internal.i.a(bool2, Boolean.TRUE)) {
            return "success";
        }
        return kotlin.jvm.internal.i.a(bool2, Boolean.FALSE) ? "failed" : "loadingBack";
    }

    public final void U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1861399531")) {
            iSurgeon.surgeon$dispatch("-1861399531", new Object[]{this, Boolean.TRUE});
        } else {
            I = true;
        }
    }

    public final void U1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1871932360")) {
            iSurgeon.surgeon$dispatch("-1871932360", new Object[]{this, str});
            return;
        }
        if (t0()) {
            return;
        }
        h hVar = h.a;
        if (hVar.c()) {
            System.out.println((Object) (b + ": " + kotlin.jvm.internal.i.l(str, "traceHomeFragmentUIStateChange ...   ")));
            if (hVar.d()) {
                hVar.a().add(kotlin.jvm.internal.i.l(str, "traceHomeFragmentUIStateChange ...   "));
            }
        }
    }

    @NotNull
    public final Map<String, String> V() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "209417727")) {
            return (Map) iSurgeon.surgeon$dispatch("209417727", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            String strU = U();
            if (kotlin.jvm.internal.i.a(strU, "success")) {
                Long lValueOf = null;
                if (I0) {
                    long j2 = w0;
                    TimeTracer.TimeRecord timeRecord = p;
                    if (timeRecord != null) {
                        lValueOf = Long.valueOf(timeRecord.getEnd());
                    }
                    linkedHashMap.put("uiRenderTime", String.valueOf(j2 - (lValueOf == null ? w0 : lValueOf.longValue())));
                } else {
                    long j3 = w0;
                    TimeTracer.TimeRecord timeRecord2 = t;
                    if (timeRecord2 != null) {
                        lValueOf = Long.valueOf(timeRecord2.getStart());
                    }
                    linkedHashMap.put("uiRenderTime", String.valueOf(j3 - (lValueOf == null ? w0 : lValueOf.longValue())));
                }
            } else if (kotlin.jvm.internal.i.a(strU, "loadingBack")) {
                long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
                if (I0) {
                    TimeTracer.TimeRecord timeRecord3 = p;
                    linkedHashMap.put("uiRenderTime", String.valueOf(jCurrentTimeMillis - (timeRecord3 == null ? jCurrentTimeMillis : timeRecord3.getEnd())));
                } else {
                    TimeTracer.TimeRecord timeRecord4 = t;
                    linkedHashMap.put("uiRenderTime", String.valueOf(jCurrentTimeMillis - (timeRecord4 == null ? jCurrentTimeMillis : timeRecord4.getStart())));
                }
            } else {
                linkedHashMap.put("uiRenderTime", "0");
            }
            kotlin.jvm.internal.i.a(strU, "success");
            linkedHashMap.put("isFirstOpenAfterInstall", String.valueOf(x40.e.a.g0()));
            linkedHashMap.put("isCacheRenderFlowSuccess", String.valueOf(O0));
            Boolean bool = N0;
            String str = InitSecurityBridge.BLANK_STRING;
            if (bool != null && (string = bool.toString()) != null) {
                str = string;
            }
            linkedHashMap.put("isNetRenderFlowSuccess", str);
            linkedHashMap.put("isHitPreRequest", String.valueOf(b0));
        } catch (Throwable th) {
            com.aliexpress.service.utils.l.d(b, th, new Object[0]);
            linkedHashMap.put("uiRenderTime", "0");
        }
        return i0.q(linkedHashMap);
    }

    public final void V0(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-37326353")) {
            iSurgeon.surgeon$dispatch("-37326353", new Object[]{this, Integer.valueOf(i2)});
        } else {
            m1 = i2;
        }
    }

    public final void V1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2032592948")) {
            iSurgeon.surgeon$dispatch("2032592948", new Object[]{this});
            return;
        }
        A0 = System.currentTimeMillis();
        h hVar = h.a;
        if (hVar.c()) {
            System.out.println((Object) (b + ": " + kotlin.jvm.internal.i.l(Long.valueOf(A0), "lifecycle--首页定制可交互时间触发 timeStamp = ")));
            if (hVar.d()) {
                hVar.a().add(kotlin.jvm.internal.i.l(Long.valueOf(A0), "lifecycle--首页定制可交互时间触发 timeStamp = "));
            }
        }
    }

    @NotNull
    public final String W() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1972923068") ? (String) iSurgeon.surgeon$dispatch("-1972923068", new Object[]{this}) : n1;
    }

    public final void W0(long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1686419025")) {
            iSurgeon.surgeon$dispatch("1686419025", new Object[]{this, Long.valueOf(j2)});
        } else {
            e0 = j2;
        }
    }

    public final void W1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "659719940")) {
            iSurgeon.surgeon$dispatch("659719940", new Object[]{this});
        } else {
            C0 = System.currentTimeMillis();
        }
    }

    @Nullable
    public final String X() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1223358248") ? (String) iSurgeon.surgeon$dispatch("-1223358248", new Object[]{this}) : g0;
    }

    public final void X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-237189765")) {
            iSurgeon.surgeon$dispatch("-237189765", new Object[]{this, Boolean.TRUE});
        } else {
            C1 = true;
        }
    }

    public final void X1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1690362590")) {
            iSurgeon.surgeon$dispatch("-1690362590", new Object[]{this});
            return;
        }
        if (t0()) {
            q.a.j();
            return;
        }
        y0 = System.currentTimeMillis();
        TimeTracer.b(e);
        k = TimeTracer.a("homePagerFragmentCreateToHomeFragmentResumeRecord");
        i = TimeTracer.a("viewPagerFragmentCreateToHomeFragmentOnCreateRecord");
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            sb.append(": ");
            StringBuilder sb2 = new StringBuilder("lifecycle--MainActivity -> HomeViewPagerFragmentOnCreate: cost   ");
            TimeTracer.TimeRecord timeRecord = e;
            sb2.append(timeRecord == null ? null : Long.valueOf(timeRecord.getTime()));
            sb2.append("ms");
            sb.append(sb2.toString());
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                StringBuilder sb3 = new StringBuilder("lifecycle--MainActivity -> HomeViewPagerFragmentOnCreate: cost   ");
                TimeTracer.TimeRecord timeRecord2 = e;
                sb3.append(timeRecord2 != null ? Long.valueOf(timeRecord2.getTime()) : null);
                sb3.append("ms");
                arrayListA.add(sb3.toString());
            }
        }
    }

    public final boolean Y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-57734509") ? ((Boolean) iSurgeon.surgeon$dispatch("-57734509", new Object[]{this})).booleanValue() : Q;
    }

    public final void Y0(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1710725300")) {
            iSurgeon.surgeon$dispatch("1710725300", new Object[]{this, str});
        } else {
            k0 = str;
        }
    }

    public final void Y1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1843830205")) {
            iSurgeon.surgeon$dispatch("1843830205", new Object[]{this});
            return;
        }
        if (t0()) {
            return;
        }
        h hVar = h.a;
        if (hVar.c()) {
            System.out.println((Object) a0.b(new StringBuilder(), b, ": HomeViewPagerFragmentOnCreateView"));
            if (hVar.d()) {
                hVar.a().add("HomeViewPagerFragmentOnCreateView");
            }
        }
        l = TimeTracer.a("HomeViewPagerFragment.onCreateView");
    }

    @NotNull
    public final Map<String, String> Z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "216752222")) {
            return (Map) iSurgeon.surgeon$dispatch("216752222", new Object[]{this});
        }
        try {
            x40.e eVar = x40.e.a;
            Pair pair = new Pair("isSnapShotFlow", String.valueOf(eVar.k0()));
            Pair pair2 = new Pair("isStartSnapShotFlow", String.valueOf(eVar.l0()));
            j jVar = a;
            Pair pair3 = new Pair("isSnapShotDataEmpty", String.valueOf(jVar.q0()));
            Pair pair4 = new Pair("snapShotDataValid", String.valueOf(jVar.Y()));
            Object objJ = eVar.J();
            if (objJ == null) {
                objJ = "null";
            }
            Pair pair5 = new Pair("snapShotDataReady", objJ.toString());
            ISurgeon iSurgeon2 = $surgeonFlag;
            Pair pair6 = new Pair("isStartMTLSPFlow", String.valueOf(InstrumentAPI.support(iSurgeon2, "820035891") ? ((Boolean) iSurgeon2.surgeon$dispatch("820035891", new Object[]{jVar})).booleanValue() : h1));
            Pair pair7 = new Pair("isMTLSPDataValid", String.valueOf(jVar.i0()));
            ISurgeon iSurgeon3 = $surgeonFlag;
            Pair pair8 = new Pair("isMTLRenderSuccess", String.valueOf(InstrumentAPI.support(iSurgeon3, "-1433885223") ? ((Boolean) iSurgeon3.surgeon$dispatch("-1433885223", new Object[]{jVar})).booleanValue() : false));
            ISurgeon iSurgeon4 = $surgeonFlag;
            Pair pair9 = new Pair("mtlSPCount", String.valueOf(InstrumentAPI.support(iSurgeon4, "-663614189") ? ((Integer) iSurgeon4.surgeon$dispatch("-663614189", new Object[]{jVar})).intValue() : m1));
            ISurgeon iSurgeon5 = $surgeonFlag;
            return i0.k(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair("snapShotFlowInnerStartTime", String.valueOf(InstrumentAPI.support(iSurgeon5, "515353430") ? ((Long) iSurgeon5.surgeon$dispatch("515353430", new Object[]{jVar})).longValue() : F0)), new Pair("MTLBindTimeStamp", String.valueOf(W0)), new Pair("SPPreloadFailImage", jVar.W())});
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return i0.e();
        }
    }

    public final void Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "130234327")) {
            iSurgeon.surgeon$dispatch("130234327", new Object[]{this, null});
        } else {
            A1 = null;
        }
    }

    public final void Z1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1266328622")) {
            iSurgeon.surgeon$dispatch("-1266328622", new Object[]{this});
            return;
        }
        if (t0()) {
            return;
        }
        TimeTracer.b(l);
        m = TimeTracer.a("MainActivityToHomeFragmentOnInit");
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            sb.append(": ");
            TimeTracer.TimeRecord timeRecord = l;
            sb.append(kotlin.jvm.internal.i.l(timeRecord == null ? null : Long.valueOf(timeRecord.getTime()), "lifecycle--HomeViewPagerFragment-onCreateView-onViewCreated begin cost   "));
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                TimeTracer.TimeRecord timeRecord2 = l;
                arrayListA.add(kotlin.jvm.internal.i.l(timeRecord2 != null ? Long.valueOf(timeRecord2.getTime()) : null, "lifecycle--HomeViewPagerFragment-onCreateView-onViewCreated begin cost   "));
            }
        }
    }

    public final long a0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1036059921") ? ((Long) iSurgeon.surgeon$dispatch("-1036059921", new Object[]{this})).longValue() : e1;
    }

    public final void a1(long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-545500428")) {
            iSurgeon.surgeon$dispatch("-545500428", new Object[]{this, Long.valueOf(j2)});
        } else {
            d0 = j2;
        }
    }

    public final void a2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1544524777")) {
            iSurgeon.surgeon$dispatch("1544524777", new Object[]{this});
            return;
        }
        if (t0()) {
            return;
        }
        TimeTracer.b(m);
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            sb.append(": ");
            TimeTracer.TimeRecord timeRecord = m;
            sb.append(kotlin.jvm.internal.i.l(timeRecord == null ? null : Long.valueOf(timeRecord.getTime()), "lifecycle--HomeViewPagerFragment-OnViewCreated cost   "));
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                TimeTracer.TimeRecord timeRecord2 = m;
                arrayListA.add(kotlin.jvm.internal.i.l(timeRecord2 != null ? Long.valueOf(timeRecord2.getTime()) : null, "lifecycle--HomeViewPagerFragment-OnViewCreated cost   "));
            }
        }
    }

    public final void b(@NotNull com.aliexpress.module.home.v4.source.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1769522967")) {
            iSurgeon.surgeon$dispatch("1769522967", new Object[]{this, iVar});
        } else {
            A1 = iVar;
        }
    }

    public final boolean b0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "565179054") ? ((Boolean) iSurgeon.surgeon$dispatch("565179054", new Object[]{this})).booleanValue() : p1;
    }

    public final void b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1226827506")) {
            iSurgeon.surgeon$dispatch("1226827506", new Object[]{this, Boolean.TRUE});
        } else {
            M = true;
        }
    }

    public final void b2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1019916925")) {
            iSurgeon.surgeon$dispatch("-1019916925", new Object[]{this});
            return;
        }
        if (t0()) {
            return;
        }
        h hVar = h.a;
        if (hVar.c()) {
            System.out.println((Object) a0.b(new StringBuilder(), b, ": LaunchPreRequester.parseDBCacheStart"));
            if (hVar.d()) {
                hVar.a().add("LaunchPreRequester.parseDBCacheStart");
            }
        }
        v = TimeTracer.a("LaunchPreRequester.startDBCacheParse");
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1552442934") ? ((Long) iSurgeon.surgeon$dispatch("-1552442934", new Object[]{this})).longValue() : android.taobao.windvane.connect.b.d() + (Z - r0);
    }

    @NotNull
    public final String c0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "742934685") ? (String) iSurgeon.surgeon$dispatch("742934685", new Object[]{this}) : b;
    }

    public final void c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1020189776")) {
            iSurgeon.surgeon$dispatch("1020189776", new Object[]{this, Boolean.TRUE});
        } else {
            N = true;
        }
    }

    public final void c2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-257020905")) {
            iSurgeon.surgeon$dispatch("-257020905", new Object[]{this});
            return;
        }
        if (t0()) {
            return;
        }
        TimeTracer.b(x);
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            sb.append(": ");
            StringBuilder sb2 = new StringBuilder("LaunchPreRequester.preRenderDXTemplate cost   ");
            TimeTracer.TimeRecord timeRecord = x;
            sb2.append(timeRecord == null ? null : Long.valueOf(timeRecord.getTime()));
            sb2.append("ms");
            sb.append(sb2.toString());
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                StringBuilder sb3 = new StringBuilder("LaunchPreRequester.preRenderDXTemplate cost   ");
                TimeTracer.TimeRecord timeRecord2 = x;
                sb3.append(timeRecord2 != null ? Long.valueOf(timeRecord2.getTime()) : null);
                sb3.append("ms");
                arrayListA.add(sb3.toString());
            }
        }
    }

    public final void d(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1024968529")) {
            iSurgeon.surgeon$dispatch("1024968529", new Object[]{this, str, str2});
        } else {
            if (t0()) {
                return;
            }
            n0.put(str, str2);
        }
    }

    public final void d0(int i2, @Nullable JSONArray jSONArray, @Nullable JSONArray jSONArray2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1655404900")) {
            iSurgeon.surgeon$dispatch("1655404900", new Object[]{this, Integer.valueOf(i2), jSONArray, jSONArray2});
            return;
        }
        Y0 = jSONArray;
        Z0 = jSONArray2;
        X0 = i2;
    }

    public final void d1(long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "959646661")) {
            iSurgeon.surgeon$dispatch("959646661", new Object[]{this, Long.valueOf(j2)});
        } else {
            i0 = j2;
        }
    }

    public final void d2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1755253744")) {
            iSurgeon.surgeon$dispatch("1755253744", new Object[]{this});
        } else {
            if (t0()) {
                return;
            }
            x = TimeTracer.a("PreRenderPresenter.renderDXTemplate");
        }
    }

    public final Map<String, String> e() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object next;
        Long l2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1059057735")) {
            return (Map) iSurgeon.surgeon$dispatch("-1059057735", new Object[]{this});
        }
        boolean zG0 = x40.e.a.g0();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strU = U();
        linkedHashMap.put("renderStatus", strU);
        boolean zA = kotlin.jvm.internal.i.a(strU, "success");
        LinkedHashMap<String, Long> linkedHashMap2 = Q0;
        if (zA && !linkedHashMap2.isEmpty()) {
            Iterator<T> it = linkedHashMap2.entrySet().iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    long jLongValue = ((Number) ((Map.Entry) next).getValue()).longValue();
                    do {
                        Object next2 = it.next();
                        long jLongValue2 = ((Number) ((Map.Entry) next2).getValue()).longValue();
                        if (jLongValue < jLongValue2) {
                            next = next2;
                            jLongValue = jLongValue2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            Map.Entry entry = (Map.Entry) next;
            linkedHashMap.put("totalCost", (entry == null || (l2 = (Long) entry.getValue()) == null) ? null : l2.toString());
        } else if (kotlin.jvm.internal.i.a(strU, "loadingBack")) {
            linkedHashMap.put("totalCost", String.valueOf(System.currentTimeMillis() - y0));
        } else {
            linkedHashMap.put("totalCost", k0);
        }
        linkedHashMap.put("shipto", tg0.e.q().g());
        linkedHashMap.put(ManifestProperty.FetchType.NETWORK, u.a(com.aidc.immortal.a.a));
        linkedHashMap.put("networkCost", k0);
        TimeTracer.TimeRecord timeRecord = s;
        linkedHashMap.put("netApiRequestCost", timeRecord == null ? null : Long.valueOf(timeRecord.getTime()).toString());
        linkedHashMap.put("deviceLevel", DeviceEvaluateManager.a.e());
        IUpdateService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IUpdateService.class);
        linkedHashMap.put("newDeviceLevel", serviceInstance == null ? null : Integer.valueOf(serviceInstance.getDeviceLevel()).toString());
        g gVar = g.a;
        String strF = gVar.f();
        TimeTracer.TimeRecord timeRecord2 = f;
        linkedHashMap.put(strF, timeRecord2 == null ? null : Long.valueOf(timeRecord2.getTime()).toString());
        String strC = gVar.c();
        TimeTracer.TimeRecord timeRecord3 = n;
        linkedHashMap.put(strC, timeRecord3 == null ? null : Long.valueOf(timeRecord3.getTime()).toString());
        String strD = gVar.d();
        TimeTracer.TimeRecord timeRecord4 = j;
        linkedHashMap.put(strD, timeRecord4 == null ? null : Long.valueOf(timeRecord4.getTime()).toString());
        String strE = gVar.e();
        TimeTracer.TimeRecord timeRecord5 = e;
        linkedHashMap.put(strE, timeRecord5 == null ? null : Long.valueOf(timeRecord5.getTime()).toString());
        String strH = gVar.h();
        TimeTracer.TimeRecord timeRecord6 = k;
        linkedHashMap.put(strH, timeRecord6 == null ? null : Long.valueOf(timeRecord6.getTime()).toString());
        String strG = gVar.g();
        TimeTracer.TimeRecord timeRecord7 = i;
        linkedHashMap.put(strG, timeRecord7 == null ? null : Long.valueOf(timeRecord7.getTime()).toString());
        String strI = gVar.i();
        TimeTracer.TimeRecord timeRecord8 = p;
        linkedHashMap.put(strI, timeRecord8 == null ? null : Long.valueOf(timeRecord8.getTime()).toString());
        String strJ = gVar.j();
        TimeTracer.TimeRecord timeRecord9 = v;
        linkedHashMap.put(strJ, timeRecord9 == null ? null : Long.valueOf(timeRecord9.getTime()).toString());
        linkedHashMap.put(gVar.a(), String.valueOf(C));
        linkedHashMap.put(gVar.b(), String.valueOf(F));
        linkedHashMap.put("isCacheRenderFlowSuccess", String.valueOf(O0));
        Boolean bool = N0;
        linkedHashMap.put("isNetRenderFlowSuccess", bool == null ? null : bool.toString());
        linkedHashMap.put("isFromCache", String.valueOf(I0));
        linkedHashMap.put("loadCacheType", U);
        TimeTracer.TimeRecord timeRecord10 = w;
        linkedHashMap.put("loadCacheTime", timeRecord10 == null ? null : Long.valueOf(timeRecord10.getTime()).toString());
        linkedHashMap.put("dbCacheSize", String.valueOf(E));
        linkedHashMap.put("isHitPreRequest", String.valueOf(b0));
        linkedHashMap.put("isFirstOpenAfterInstall", String.valueOf(zG0));
        linkedHashMap.put("errorInfo", A);
        linkedHashMap.put("bizType", "homepage");
        linkedHashMap.put("gopPageId", x40.e.a.B());
        StringBuilder sb = new StringBuilder();
        Iterator<Map.Entry<String, Long>> it2 = linkedHashMap2.entrySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next().getKey());
        }
        linkedHashMap.put("floorList", sb.toString());
        linkedHashMap.put("openAppType", android.taobao.windvane.connect.b.g.toString());
        linkedHashMap.put("appCreate2GetCache", String.valueOf(q));
        linkedHashMap.put("appCreate2GetNetworkData", String.valueOf(r));
        linkedHashMap.put("Application-FloorRenderEnd", String.valueOf(p()));
        linkedHashMap.put("Application-FloorRenderEndV1", String.valueOf(o()));
        linkedHashMap.put("Warmup-Application-FloorRenderEnd", String.valueOf(s0));
        linkedHashMap.put("HomeFragmentResume-Cache-FloorRenderEnd", String.valueOf(u0));
        linkedHashMap.put("Application-ApmInteractive", String.valueOf(c()));
        linkedHashMap.put("Application-Cache-FloorImageOnScreenEnd", String.valueOf(m()));
        ISurgeon iSurgeon2 = $surgeonFlag;
        linkedHashMap.put("MainActivityCreate-Cache-FloorImageOnScreenEnd", String.valueOf(InstrumentAPI.support(iSurgeon2, "-547385041") ? ((Long) iSurgeon2.surgeon$dispatch("-547385041", new Object[]{this})).longValue() : e.a.f() - r0));
        ISurgeon iSurgeon3 = $surgeonFlag;
        linkedHashMap.put("HomeViewPagerFragment-Cache-FloorImageOnScreenEnd", String.valueOf(InstrumentAPI.support(iSurgeon3, "-2079804459") ? ((Long) iSurgeon3.surgeon$dispatch("-2079804459", new Object[]{this})).longValue() : e.a.f() - y0));
        ISurgeon iSurgeon4 = $surgeonFlag;
        linkedHashMap.put("HomeFragmentResume-Cache-FloorImageOnScreenEnd", String.valueOf(InstrumentAPI.support(iSurgeon4, "595641914") ? ((Long) iSurgeon4.surgeon$dispatch("595641914", new Object[]{this})).longValue() : e.a.f() - q0));
        x40.e eVar = x40.e.a;
        linkedHashMap.put("isHitPerfBeyondAB", String.valueOf(eVar.d0()));
        linkedHashMap.put("isEnablePainterStrategy", String.valueOf(eVar.a0()));
        linkedHashMap.put("isEnableDXAsyncRender", String.valueOf(eVar.V()));
        e eVar2 = e.a;
        linkedHashMap.put("asyncRenderRatio", String.valueOf(eVar2.b()));
        linkedHashMap.put("asyncRenderMissTemplateList", eVar2.g().toString());
        linkedHashMap.put("isEnableAsyncInflate", String.valueOf(eVar.k()));
        linkedHashMap.put("isAsyncInflateMainXmlHit", String.valueOf(eVar.M()));
        linkedHashMap.put("isAsyncInflateBottomBarHit", String.valueOf(eVar.L()));
        linkedHashMap.put("isAsyncInflateTabLayoutHit", String.valueOf(eVar.N()));
        TimeTracer.TimeRecord timeRecord11 = f;
        linkedHashMap.put("MainCreateToNetRenderCost", timeRecord11 == null ? null : Long.valueOf(timeRecord11.getTime()).toString());
        linkedHashMap.put("traceId", H0);
        TimeTracer.TimeRecord timeRecord12 = s;
        linkedHashMap.put("allDataTime", timeRecord12 == null ? null : Long.valueOf(timeRecord12.getTime()).toString());
        TimeTracer.TimeRecord timeRecord13 = u;
        linkedHashMap.put("bizParseTime", timeRecord13 == null ? null : Long.valueOf(timeRecord13.getTime()).toString());
        TimeTracer.TimeRecord timeRecord14 = t;
        linkedHashMap.put("uiRenderTime", timeRecord14 == null ? null : Long.valueOf(timeRecord14.getTime()).toString());
        if (eVar.c0()) {
            obj2 = "0";
            obj = "1";
        } else {
            obj = "0";
            obj2 = obj;
        }
        linkedHashMap.put("flashType", obj);
        linkedHashMap.put("launchType", eVar.O() ? "1" : "2");
        linkedHashMap.put("renderType", eVar.G());
        linkedHashMap.put("netRenderType", eVar.F());
        String str = "false";
        if (eVar.k0()) {
            str = "true";
        }
        linkedHashMap.put("isFromSnapshot", str);
        linkedHashMap.put("isTopBarReload", String.valueOf(d));
        linkedHashMap.put("safeViewConfigurationErrorMsg", eVar.H());
        linkedHashMap.put("applicationCost", String.valueOf(android.taobao.windvane.connect.b.d()));
        linkedHashMap.put("cacheDXInfo", eVar.d().toString());
        linkedHashMap.put("dxInfo", eVar.h().toString());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("flashType", eVar.c0() ? "1" : obj2);
        jSONObject.put("isFirstOpenAfterInstall", String.valueOf(eVar.g0()));
        jSONObject.put("launcherSysType", GlobalStats.launcherSysType);
        j jVar = a;
        jSONObject.put("SPPreloadFailImage", jVar.W().toString());
        jSONObject.put("refreshByUser", String.valueOf(jVar.T()));
        Boolean boolI = eVar.I();
        jSONObject.put("skipCacheRender", String.valueOf(boolI == null ? false : boolI.booleanValue()));
        jSONObject.put("spDataReuseCount", String.valueOf(nt.e.a.f()));
        x40.c cVar = x40.c.a;
        jSONObject.put("optSPStorageFlow", String.valueOf(cVar.i("optSPStorageFlow", false)));
        ISurgeon iSurgeon5 = $surgeonFlag;
        jSONObject.put("spFirstScreenOnly", String.valueOf(InstrumentAPI.support(iSurgeon5, "1516566902") ? ((Boolean) iSurgeon5.surgeon$dispatch("1516566902", new Object[]{jVar})).booleanValue() : false));
        ISurgeon iSurgeon6 = $surgeonFlag;
        jSONObject.put("needInitEngine", String.valueOf(InstrumentAPI.support(iSurgeon6, "1157459977") ? ((Boolean) iSurgeon6.surgeon$dispatch("1157459977", new Object[]{jVar})).booleanValue() : C1));
        ISurgeon iSurgeon7 = $surgeonFlag;
        jSONObject.put("hitSPToAsyncRender", String.valueOf(InstrumentAPI.support(iSurgeon7, "-1862902294") ? ((Boolean) iSurgeon7.surgeon$dispatch("-1862902294", new Object[]{jVar})).booleanValue() : D1));
        jSONObject.put("hitSPCountValidOpt", String.valueOf(jVar.F()));
        jSONObject.put("startSPCountValidOptV2", String.valueOf(jVar.b0()));
        jSONObject.put("hitSPCountValidOptV2", String.valueOf(jVar.G()));
        jSONObject.put("optHomeTabLayout", String.valueOf(eVar.p()));
        jSONObject.put("enableSearchSP", String.valueOf(eVar.x()));
        x40.f fVar = x40.f.d;
        jSONObject.put("consumeSPCountValid", Boolean.valueOf(fVar.a("produceSPCountValid", false)));
        jSONObject.put("produceSPCountValid", String.valueOf(jVar.F() || jVar.G()));
        jSONObject.put("isSPSuccessOnce", String.valueOf(fVar.a("isSPSuccessOnce", false)));
        jSONObject.put("isCacheFlowLazyOpt", String.valueOf(eVar.T()));
        jSONObject.put("isCacheFlowLazyOptHit", String.valueOf(eVar.U()));
        jSONObject.put("isRenderByPreRequest", String.valueOf(jVar.m0()));
        jSONObject.put("isHitPreRequest", String.valueOf(jVar.h0()));
        jSONObject.put("failSPToAsyncRender", Boolean.valueOf(x40.c.a.i("spToAsyncRender", false)));
        ISurgeon iSurgeon8 = $surgeonFlag;
        jSONObject.put("preRequestCostTime", String.valueOf(InstrumentAPI.support(iSurgeon8, "2043620635") ? ((Long) iSurgeon8.surgeon$dispatch("2043620635", new Object[]{jVar})).longValue() : c0));
        ISurgeon iSurgeon9 = $surgeonFlag;
        jSONObject.put("onwWayCostTime", String.valueOf(InstrumentAPI.support(iSurgeon9, "1424609616") ? ((Long) iSurgeon9.surgeon$dispatch("1424609616", new Object[]{jVar})).longValue() : d0));
        ISurgeon iSurgeon10 = $surgeonFlag;
        jSONObject.put("apiTime", String.valueOf(InstrumentAPI.support(iSurgeon10, "-379068726") ? ((Long) iSurgeon10.surgeon$dispatch("-379068726", new Object[]{jVar})).longValue() : f0));
        ISurgeon iSurgeon11 = $surgeonFlag;
        jSONObject.put("mtopTotalCostTime", String.valueOf(InstrumentAPI.support(iSurgeon11, "218885051") ? ((Long) iSurgeon11.surgeon$dispatch("218885051", new Object[]{jVar})).longValue() : e0));
        jSONObject.put("serverRT", jVar.X());
        ISurgeon iSurgeon12 = $surgeonFlag;
        jSONObject.put("preRequestBeforeCostTime", String.valueOf(InstrumentAPI.support(iSurgeon12, "817327900") ? ((Long) iSurgeon12.surgeon$dispatch("817327900", new Object[]{jVar})).longValue() : h0));
        ISurgeon iSurgeon13 = $surgeonFlag;
        jSONObject.put("preRequestAfterCostTime", String.valueOf(InstrumentAPI.support(iSurgeon13, "165122247") ? ((Long) iSurgeon13.surgeon$dispatch("165122247", new Object[]{jVar})).longValue() : i0));
        ISurgeon iSurgeon14 = $surgeonFlag;
        jSONObject.put("buildRequestCostTime", String.valueOf(InstrumentAPI.support(iSurgeon14, "1592808998") ? ((Long) iSurgeon14.surgeon$dispatch("1592808998", new Object[]{jVar})).longValue() : j0));
        jSONObject.put("spFirstScreenRadio", String.valueOf(eVar2.d()));
        jSONObject.put("isNeedReLoadSPData", String.valueOf(eVar.f0()));
        jSONObject.put("spDataLoadCostOnMain", String.valueOf(jVar.a0()));
        jSONObject.put("enableXmlParseOpt", String.valueOf(eVar.c()));
        ISurgeon iSurgeon15 = $surgeonFlag;
        jSONObject.put("isCombineFlowStart", String.valueOf(InstrumentAPI.support(iSurgeon15, "-1522533556") ? ((Boolean) iSurgeon15.surgeon$dispatch("-1522533556", new Object[]{jVar})).booleanValue() : k1));
        ISurgeon iSurgeon16 = $surgeonFlag;
        jSONObject.put("isCombineFlowFail", String.valueOf(InstrumentAPI.support(iSurgeon16, "-762598010") ? ((Boolean) iSurgeon16.surgeon$dispatch("-762598010", new Object[]{jVar})).booleanValue() : l1));
        ISurgeon iSurgeon17 = $surgeonFlag;
        jSONObject.put("isStartMTLSPFlow", String.valueOf(InstrumentAPI.support(iSurgeon17, "820035891") ? ((Boolean) iSurgeon17.surgeon$dispatch("820035891", new Object[]{jVar})).booleanValue() : h1));
        jSONObject.put("isMTLSPDataValid", String.valueOf(jVar.i0()));
        ISurgeon iSurgeon18 = $surgeonFlag;
        jSONObject.put("spRenderSuccess", Boolean.valueOf(InstrumentAPI.support(iSurgeon18, "-1433885223") ? ((Boolean) iSurgeon18.surgeon$dispatch("-1433885223", new Object[]{jVar})).booleanValue() : false));
        ISurgeon iSurgeon19 = $surgeonFlag;
        jSONObject.put("spCardCount", Integer.valueOf(InstrumentAPI.support(iSurgeon19, "-663614189") ? ((Integer) iSurgeon19.surgeon$dispatch("-663614189", new Object[]{jVar})).intValue() : m1));
        jSONObject.put("isScreenScroll", String.valueOf(eVar2.j()));
        jSONObject.put("isScrollBeforeNetBack", String.valueOf(jVar.p0()));
        jSONObject.put("skipFirstScreenLimit", String.valueOf(eVar.j0()));
        jSONObject.put("disableImagePreload", String.valueOf(eVar.a()));
        jSONObject.put("enablePreloadMenuDrawable", String.valueOf(eVar.v()));
        jSONObject.put("enableOptBottom", String.valueOf(eVar.t()));
        jSONObject.put("filterBeforeSize", String.valueOf(jVar.B()));
        jSONObject.put("filterAfterSize", String.valueOf(jVar.A()));
        jSONObject.put("floorSPCount", String.valueOf(eVar.K()));
        jSONObject.put("produceSPCount", String.valueOf(m.a.d()));
        jSONObject.put("isReturnByUserInteractive", String.valueOf(w1));
        jSONObject.put("isReturnByTrackEnd", String.valueOf(x1));
        jSONObject.put("isReturnByTimeInValid", String.valueOf(y1));
        jSONObject.put("dxPreRenderMergeFloorCount", String.valueOf(eVar.f()));
        Boolean bool2 = B1;
        jSONObject.put("disableTraceFloorTimeValue", bool2 == null ? null : bool2.toString());
        jSONObject.put("isAlreadyCacheInteractive", String.valueOf(jVar.f0()));
        jSONObject.put("enableHomeScreenShot", String.valueOf(eVar.m()));
        jSONObject.put("snapShotDataValid", String.valueOf(jVar.Y()));
        jSONObject.put("isStartSnapShotFlow", String.valueOf(eVar.l0()));
        Boolean boolJ = eVar.J();
        jSONObject.put("snapShotDataReady", boolJ == null ? null : boolJ.toString());
        jSONObject.put("isSnapShotDataEmpty", String.valueOf(jVar.q0()));
        jSONObject.put("hitDXEngineLazyInit", String.valueOf(jVar.E()));
        jSONObject.put("hitAHEEngineAsyncInit", String.valueOf(jVar.D()));
        ISurgeon iSurgeon20 = $surgeonFlag;
        jSONObject.put("isMergeHomeDataStart", String.valueOf(InstrumentAPI.support(iSurgeon20, "1319402432") ? ((Boolean) iSurgeon20.surgeon$dispatch("1319402432", new Object[]{jVar})).booleanValue() : H));
        ISurgeon iSurgeon21 = $surgeonFlag;
        jSONObject.put("isMergeHomeDataSuccess", String.valueOf(InstrumentAPI.support(iSurgeon21, "1822882367") ? ((Boolean) iSurgeon21.surgeon$dispatch("1822882367", new Object[]{jVar})).booleanValue() : I));
        ISurgeon iSurgeon22 = $surgeonFlag;
        jSONObject.put("simplePreloadHomeDataStart", String.valueOf(InstrumentAPI.support(iSurgeon22, "-295403409") ? ((Boolean) iSurgeon22.surgeon$dispatch("-295403409", new Object[]{jVar})).booleanValue() : K));
        ISurgeon iSurgeon23 = $surgeonFlag;
        jSONObject.put("simplePreloadHomeDataSuccess", String.valueOf(InstrumentAPI.support(iSurgeon23, "477663022") ? ((Boolean) iSurgeon23.surgeon$dispatch("477663022", new Object[]{jVar})).booleanValue() : L));
        ISurgeon iSurgeon24 = $surgeonFlag;
        jSONObject.put("isDowngradeToV0Flow", String.valueOf(InstrumentAPI.support(iSurgeon24, "1783077753") ? ((Boolean) iSurgeon24.surgeon$dispatch("1783077753", new Object[]{jVar})).booleanValue() : O));
        ISurgeon iSurgeon25 = $surgeonFlag;
        jSONObject.put("isDowngradeToV0FlowDataSuccess", String.valueOf(InstrumentAPI.support(iSurgeon25, "-1004190720") ? ((Boolean) iSurgeon25.surgeon$dispatch("-1004190720", new Object[]{jVar})).booleanValue() : P));
        ISurgeon iSurgeon26 = $surgeonFlag;
        jSONObject.put("isPRDowngradeToV0Flow", String.valueOf(InstrumentAPI.support(iSurgeon26, "-1569199422") ? ((Boolean) iSurgeon26.surgeon$dispatch("-1569199422", new Object[]{jVar})).booleanValue() : M));
        ISurgeon iSurgeon27 = $surgeonFlag;
        jSONObject.put("isPRDowngradeToV0FlowDataSuccess", String.valueOf(InstrumentAPI.support(iSurgeon27, "1437178532") ? ((Boolean) iSurgeon27.surgeon$dispatch("1437178532", new Object[]{jVar})).booleanValue() : N));
        jSONObject.put("isPreloadBySelfAgainSuccess", String.valueOf(jVar.k0()));
        jSONObject.put("isCacheRenderFlowSuccess", String.valueOf(O0));
        Boolean bool3 = N0;
        jSONObject.put("isNetRenderFlowSuccess", bool3 == null ? null : bool3.toString());
        jSONObject.put("isFromCache", String.valueOf(jVar.g0()));
        TimeTracer.TimeRecord timeRecord15 = w;
        jSONObject.put("loadCacheTime", timeRecord15 == null ? null : Long.valueOf(timeRecord15.getTime()).toString());
        jSONObject.put("dbCacheSize", String.valueOf(jVar.u()));
        jSONObject.put("launchType", eVar.O() ? "1" : "2");
        jSONObject.put("preRenderThreadCount", String.valueOf(eVar.g()));
        jSONObject.put("isPreloadDBCacheSuccess", String.valueOf(jVar.l0()));
        ISurgeon iSurgeon28 = $surgeonFlag;
        linkedHashMap.put("loadCacheFrom", InstrumentAPI.support(iSurgeon28, "-1144364791") ? (String) iSurgeon28.surgeon$dispatch("-1144364791", new Object[]{jVar}) : V);
        ISurgeon iSurgeon29 = $surgeonFlag;
        linkedHashMap.put("saveCacheFrom", InstrumentAPI.support(iSurgeon29, "1909596114") ? (String) iSurgeon29.surgeon$dispatch("1909596114", new Object[]{jVar}) : W);
        jSONObject.put("applicationCost", String.valueOf(android.taobao.windvane.connect.b.d()));
        jSONObject.put("securitySignDegrade", cVar.i("securitySignDegrade", false) ? r2 : str);
        jSONObject.put("isFromSnapshot", eVar.k0() ? r2 : "false");
        jSONObject.put("isHitPerfBeyondAB", String.valueOf(eVar.d0()));
        jSONObject.put("isNetCallbackBeforeCache", String.valueOf(jVar.j0()));
        jSONObject.put("interactiveFirstFrame", String.valueOf(jVar.n()));
        jSONObject.put("homeTotalCost", String.valueOf(s0));
        jSONObject.put("homeTotalCostOpt", String.valueOf(t0));
        jSONObject.put("isRunOtherRecord", String.valueOf(jVar.n0()));
        jSONObject.put("isRunOtherRecordOpt", String.valueOf(jVar.o0()));
        if (y1) {
            jSONObject.put("invalidRecord", "true");
        }
        TimeTracer.TimeRecord timeRecord16 = e;
        jSONObject.put("mainActivityToVPCreate", String.valueOf(timeRecord16 == null ? null : Long.valueOf(timeRecord16.getTime())));
        TimeTracer.TimeRecord timeRecord17 = k;
        jSONObject.put("VPCreateToHomeFragResume", timeRecord17 == null ? null : Long.valueOf(timeRecord17.getTime()).toString());
        jSONObject.put("homeFragResumeToInteractive", String.valueOf(u0));
        jSONObject.put("homeFragCreateToInteractive", String.valueOf(v0));
        jSONObject.put("VPMeasureCost", String.valueOf(b1 - z0));
        jSONObject.put("VPLayoutCost", String.valueOf(d1 - c1));
        jSONObject.put("VPMeasureBeforeGapCost", String.valueOf(z0 - a1));
        jSONObject.put("VPLayoutBeforeGapCost", String.valueOf(c1 - b1));
        jSONObject.put("adcTotalCost", String.valueOf(jVar.f()));
        TimeTracer.TimeRecord timeRecord18 = n;
        jSONObject.put("cacheFlowPrepareTime", timeRecord18 == null ? null : Long.valueOf(timeRecord18.getTime()).toString());
        RenderFlowRecord renderFlowRecord = o0;
        long jI = renderFlowRecord.i();
        ISurgeon iSurgeon30 = $surgeonFlag;
        jSONObject.put("snapShotFlowInnerTTI", String.valueOf(jI - (InstrumentAPI.support(iSurgeon30, "515353430") ? ((Long) iSurgeon30.surgeon$dispatch("515353430", new Object[]{jVar})).longValue() : F0)));
        jSONObject.put("cacheFlowInnerTTI", String.valueOf(renderFlowRecord.e() - o));
        jSONObject.put("netFlowInnerTTI", String.valueOf(renderFlowRecord.g() - D0));
        jSONObject.put("netApiEndToFirstRenderStartTime", String.valueOf(E0 - jVar.K()));
        jSONObject.put("netApiEndTTI", String.valueOf(jVar.j()));
        jSONObject.put("netSendToCallbackTime", String.valueOf(E0 - D0));
        jSONObject.put("netMtopTotalCostTime", jVar.Q());
        jSONObject.put("netMtopAPITime", jVar.P());
        jSONObject.put("isAsyncInflateMainXmlHit", String.valueOf(eVar.M()));
        jSONObject.put("isAsyncInflateBottomBarHit", String.valueOf(eVar.L()));
        jSONObject.put("isAsyncInflateTabLayoutHit", String.valueOf(eVar.N()));
        jSONObject.put("asyncRenderRatio", String.valueOf(eVar2.b()));
        jSONObject.put("appStartTime", String.valueOf(com.aliexpress.module.launcher.monitor.util.b.b.get()));
        jSONObject.put("homeStartTime", String.valueOf(C0));
        jSONObject.put("homeEndTime", String.valueOf(A0));
        jSONObject.put("homeFragmentCreateTime", String.valueOf(p0));
        jSONObject.put("lastRenderSystemTime", String.valueOf(jVar.K()));
        jSONObject.put("lastRenderSystemClockTime", String.valueOf(jVar.J()));
        jSONObject.put("mainOnCreateTime", String.valueOf(B0));
        jSONObject.put("floorRecordToFragmentCreateTimeDelta", String.valueOf(z1));
        jSONObject.put("enableNewHomeAdapter", String.valueOf(eVar.r()));
        jSONObject.put("enableADCLazyInit", String.valueOf(eVar.i()));
        jSONObject.put("createdActivitySize", String.valueOf(X0));
        JSONArray jSONArray = Y0;
        jSONObject.put("createdActivityInfo", jSONArray == null ? null : jSONArray.toString());
        JSONArray jSONArray2 = Z0;
        jSONObject.put("createdActivityIntentInfo", jSONArray2 == null ? null : jSONArray2.toString());
        jSONObject.put("totalMemory", Long.valueOf(com.aliexpress.turtle.base.util.b.a(com.aidc.immortal.a.a)));
        jSONObject.put("densityDpi", Integer.valueOf(jVar.v()));
        for (Map.Entry<String, Object> entry2 : jVar.z().entrySet()) {
            jSONObject.put(entry2.getKey(), entry2.getValue().toString());
        }
        HashMap map = V0;
        if (!map.isEmpty()) {
            jSONObject.putAll(map);
        }
        try {
            Map<String, Object> mapL = jVar.L();
            Object obj5 = mapL == null ? null : mapL.get("applicationStart");
            if (obj5 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
            }
            long jLongValue3 = ((Long) obj5).longValue();
            Map<String, Object> mapL2 = jVar.L();
            Object obj6 = mapL2 == null ? null : mapL2.get("applicationEnd");
            if (obj6 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
            }
            long jLongValue4 = ((Long) obj6).longValue();
            jSONObject.put("forkProcessCost", Long.valueOf(jLongValue3 - android.taobao.windvane.connect.b.j));
            Map<String, Object> mapL3 = jVar.L();
            jSONObject.put("processCreateCost", mapL3 == null ? null : mapL3.get("applicationCost"));
            obj3 = Result.constructor-impl(jSONObject.put("activityCreateCost", Long.valueOf(B0 - jLongValue4)));
            Throwable th = Result.exceptionOrNull-impl(obj3);
            if (th != null) {
                th.printStackTrace();
                kotlin.l lVar = kotlin.l.a;
            }
            Float fT = jVar.t();
            if (fT != null) {
                linkedHashMap.put("cpuUsage", fT.toString());
            }
            Map<String, String> mapA = o0.a();
            F1 = mapA;
            jSONObject.putAll(mapA);
            jVar.w0(jSONObject);
            try {
                if (jVar.L() != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    Map<String, Object> mapL4 = jVar.L();
                    if (mapL4 != null) {
                        for (Map.Entry<String, Object> entry3 : mapL4.entrySet()) {
                            jSONObject2.put(entry3.getKey(), entry3.getValue());
                        }
                        kotlin.l lVar2 = kotlin.l.a;
                    }
                    jSONObject.put("launch_info", jSONObject2.toString());
                }
                ConcurrentHashMap<String, Long> concurrentHashMap = t1;
                if (!concurrentHashMap.isEmpty()) {
                    JSONObject jSONObject3 = new JSONObject();
                    for (Map.Entry<String, Long> entry4 : concurrentHashMap.entrySet()) {
                        jSONObject3.put(entry4.getKey(), entry4.getValue());
                    }
                    jSONObject.put("home_method_info", jSONObject3.toString());
                }
                obj4 = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                obj4 = Result.constructor-impl(kotlin.g.a(th2));
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj4);
            if (th3 != null) {
                h hVar = h.a;
                String strC0 = jVar.c0();
                if (hVar.c()) {
                    StringBuilder sbB = v.b(strC0, ": ");
                    sbB.append(kotlin.jvm.internal.i.l(th3.getMessage(), "HomeFlowMonitor:: track error launch: "));
                    System.out.println((Object) sbB.toString());
                    if (hVar.d()) {
                        hVar.a().add(kotlin.jvm.internal.i.l(th3.getMessage(), "HomeFlowMonitor:: track error launch: "));
                    }
                }
                kotlin.l lVar3 = kotlin.l.a;
            }
            jSONObject.put("device_level", String.valueOf(a41.a.b.d()));
            int iR = jVar.r();
            if (iR != -1) {
                jSONObject.put("battery", String.valueOf(iR));
            }
            kotlin.l lVar4 = kotlin.l.a;
            linkedHashMap.put("bizData", jSONObject.toJSONString());
            linkedHashMap.put("TTI", String.valueOf(o()));
            HashMap map2 = V0;
            if (map2.containsKey("apmInteractive")) {
                linkedHashMap.put("c_apm", map2.get("apmInteractive"));
            }
            e0(linkedHashMap);
            linkedHashMap.putAll(S0);
            linkedHashMap.putAll(T0);
            linkedHashMap.put("actionTimeStampArr", g().toJSONString());
            return linkedHashMap;
        } catch (Throwable th4) {
            obj3 = Result.constructor-impl(kotlin.g.a(th4));
        }
    }

    public final void e0(LinkedHashMap linkedHashMap) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1093070235")) {
            iSurgeon.surgeon$dispatch("1093070235", new Object[]{this, linkedHashMap});
            return;
        }
        if (ib0.a.c().a("enableEnd2EndMonitorUniqueId", false)) {
            try {
                Activity activityF = kb0.a.c().f();
                TextView textView = activityF == null ? null : (TextView) activityF.findViewById(2131363250);
                if (textView == null) {
                    return;
                }
                String string = textView.getText().toString();
                if (string.length() > 0) {
                    linkedHashMap.put("report_uniqueId", string);
                }
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                th2.printStackTrace();
            }
        }
    }

    public final void e1(long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-517976152")) {
            iSurgeon.surgeon$dispatch("-517976152", new Object[]{this, Long.valueOf(j2)});
        } else {
            h0 = j2;
        }
    }

    public final void e2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1917361376")) {
            iSurgeon.surgeon$dispatch("1917361376", new Object[]{this});
            return;
        }
        if (t0()) {
            return;
        }
        TimeTracer.b(v);
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            sb.append(": ");
            StringBuilder sb2 = new StringBuilder("LaunchPreRequester.parseDBCacheEnd cost   ");
            TimeTracer.TimeRecord timeRecord = v;
            sb2.append(timeRecord == null ? null : Long.valueOf(timeRecord.getTime()));
            sb2.append("ms");
            sb.append(sb2.toString());
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                StringBuilder sb3 = new StringBuilder("LaunchPreRequester.parseDBCacheEnd cost   ");
                TimeTracer.TimeRecord timeRecord2 = v;
                sb3.append(timeRecord2 != null ? Long.valueOf(timeRecord2.getTime()) : null);
                sb3.append("ms");
                arrayListA.add(sb3.toString());
            }
        }
    }

    public final long f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "160325372")) {
            return ((Long) iSurgeon.surgeon$dispatch("160325372", new Object[]{this})).longValue();
        }
        try {
            Iterator<String> it = v1.iterator();
            long j2 = 0;
            while (it.hasNext()) {
                Long l2 = t1.get(it.next());
                Long l3 = l2 instanceof Long ? l2 : null;
                long jLongValue = l3 == null ? 0L : l3.longValue();
                if (1 <= jLongValue && jLongValue <= 99) {
                    j2 += jLongValue;
                }
            }
            return (b1 - z0) - j2;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return 0L;
        }
    }

    public final boolean f0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1659136953")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1659136953", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void f1(long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-228947319")) {
            iSurgeon.surgeon$dispatch("-228947319", new Object[]{this, Long.valueOf(j2)});
        } else {
            c0 = j2;
        }
    }

    public final void f2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1198383491")) {
            iSurgeon.surgeon$dispatch("1198383491", new Object[]{this});
            return;
        }
        if (t0()) {
            return;
        }
        TimeTracer.b(w);
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            sb.append(": ");
            StringBuilder sb2 = new StringBuilder("LaunchPreRequester.loadDBCacheEnd cost   ");
            TimeTracer.TimeRecord timeRecord = w;
            sb2.append(timeRecord == null ? null : Long.valueOf(timeRecord.getTime()));
            sb2.append("ms");
            sb.append(sb2.toString());
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                StringBuilder sb3 = new StringBuilder("LaunchPreRequester.loadDBCacheEnd cost   ");
                TimeTracer.TimeRecord timeRecord2 = w;
                sb3.append(timeRecord2 != null ? Long.valueOf(timeRecord2.getTime()) : null);
                sb3.append("ms");
                arrayListA.add(sb3.toString());
            }
        }
    }

    @NotNull
    public final JSONArray g() {
        JSONArray jSONArray = G1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-66493236")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("-66493236", new Object[]{this});
        }
        try {
            AHEHTapEventHandler.Companion companion = AHEHTapEventHandler.INSTANCE;
            if (!companion.d().isEmpty()) {
                jSONArray.add(companion.d());
            }
            if (!companion.d().isEmpty()) {
                jSONArray.add(companion.d());
            }
            for (Object obj : jSONArray) {
                JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject != null) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    Object obj2 = jSONObject.get(InstrumentAPI.support(iSurgeon2, "80265376") ? (String) iSurgeon2.surgeon$dispatch("80265376", new Object[]{this}) : L1);
                    Long l2 = obj2 instanceof Long ? (Long) obj2 : null;
                    long jLongValue = l2 == null ? 0L : l2.longValue();
                    long jK = jLongValue - K();
                    long j2 = jLongValue - g;
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    jSONObject.put(InstrumentAPI.support(iSurgeon3, "-641784601") ? (String) iSurgeon3.surgeon$dispatch("-641784601", new Object[]{this}) : M1, Long.valueOf(jK));
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    jSONObject.put(InstrumentAPI.support(iSurgeon4, "1192097257") ? (String) iSurgeon4.surgeon$dispatch("1192097257", new Object[]{this}) : N1, Long.valueOf(j2));
                }
            }
            Result.constructor-impl(kotlin.l.a);
            return jSONArray;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return jSONArray;
        }
    }

    public final boolean g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-110851477") ? ((Boolean) iSurgeon.surgeon$dispatch("-110851477", new Object[]{this})).booleanValue() : I0;
    }

    public final void g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-99775110")) {
            iSurgeon.surgeon$dispatch("-99775110", new Object[]{this, Boolean.TRUE});
        } else {
            D = true;
        }
    }

    public final void g2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "239539804")) {
            iSurgeon.surgeon$dispatch("239539804", new Object[]{this});
            return;
        }
        if (t0()) {
            return;
        }
        h hVar = h.a;
        if (hVar.c()) {
            System.out.println((Object) a0.b(new StringBuilder(), b, ": LaunchPreRequester.loadDBCacheStart"));
            if (hVar.d()) {
                hVar.a().add("LaunchPreRequester.loadDBCacheStart");
            }
        }
        w = TimeTracer.a("LaunchPreRequester.loadDBCacheStart");
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1075835244")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1075835244", new Object[]{this})).booleanValue();
        }
        if (B1 == null) {
            B1 = Boolean.valueOf(x40.c.a.i("disableTraceFloorTimeOpt", false));
        }
        return kotlin.jvm.internal.i.a(B1, Boolean.TRUE);
    }

    public final boolean h0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-679379854") ? ((Boolean) iSurgeon.surgeon$dispatch("-679379854", new Object[]{this})).booleanValue() : b0;
    }

    public final void h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1975876008")) {
            iSurgeon.surgeon$dispatch("1975876008", new Object[]{this, Boolean.TRUE});
        } else {
            r1 = true;
        }
    }

    public final void h2(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2106253712")) {
            iSurgeon.surgeon$dispatch("-2106253712", new Object[]{this, Boolean.valueOf(z2)});
            return;
        }
        C = z2;
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            sb.append(": ");
            j jVar = a;
            sb.append(kotlin.jvm.internal.i.l(Integer.valueOf(jVar.u()), "HomeFlowMonitor:: dbCacheSize: "));
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                hVar.a().add(kotlin.jvm.internal.i.l(Integer.valueOf(jVar.u()), "HomeFlowMonitor:: dbCacheSize: "));
            }
        }
    }

    @NotNull
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2119780003") ? (String) iSurgeon.surgeon$dispatch("-2119780003", new Object[]{this}) : J1;
    }

    public final boolean i0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1814684913") ? ((Boolean) iSurgeon.surgeon$dispatch("1814684913", new Object[]{this})).booleanValue() : i1;
    }

    public final void i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1209012524")) {
            iSurgeon.surgeon$dispatch("1209012524", new Object[]{this, Boolean.TRUE});
        } else {
            J = true;
        }
    }

    public final void i2(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1224056836")) {
            iSurgeon.surgeon$dispatch("-1224056836", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "methodName");
        if (!y() || t0()) {
            q.a.k(str);
            return;
        }
        ConcurrentHashMap<String, Long> concurrentHashMap = t1;
        Long lValueOf = concurrentHashMap.get(str);
        if (lValueOf == null) {
            lValueOf = Long.valueOf(System.currentTimeMillis());
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - lValueOf.longValue();
        concurrentHashMap.put(str, Long.valueOf(jCurrentTimeMillis));
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            sb.append(": ");
            sb.append("method: " + str + "， cost " + jCurrentTimeMillis);
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                hVar.a().add("method: " + str + "， cost " + jCurrentTimeMillis);
            }
        }
    }

    public final long j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1776933737") ? ((Long) iSurgeon.surgeon$dispatch("1776933737", new Object[]{this})).longValue() : android.taobao.windvane.connect.b.d() + (E0 - r0);
    }

    public final boolean j0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1327187392") ? ((Boolean) iSurgeon.surgeon$dispatch("-1327187392", new Object[]{this})).booleanValue() : L0;
    }

    public final void j1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-818826687")) {
            iSurgeon.surgeon$dispatch("-818826687", new Object[]{this, str});
        } else if (TextUtils.isEmpty(B)) {
            B = str;
        }
    }

    public final void j2(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1044033323")) {
            iSurgeon.surgeon$dispatch("-1044033323", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "methodName");
        if (!y() || t0()) {
            q.a.l(str);
        } else {
            t1.put(str, Long.valueOf(System.currentTimeMillis()));
        }
    }

    @NotNull
    public final Map<String, String> k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1413858642")) {
            return (Map) iSurgeon.surgeon$dispatch("1413858642", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            for (Map.Entry entry : V0.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (str2 == null) {
                    str2 = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMap.put(str, str2);
            }
            j jVar = a;
            linkedHashMap.put("apmLaunchDuration", jVar.l());
            ISurgeon iSurgeon2 = $surgeonFlag;
            linkedHashMap.put("interactiveTime", InstrumentAPI.support(iSurgeon2, "1110352210") ? (String) iSurgeon2.surgeon$dispatch("1110352210", new Object[]{jVar}) : Y);
            linkedHashMap.put("displayDuration", jVar.w());
            linkedHashMap.put("Application-ApmInteractive", String.valueOf(jVar.c()));
            Result.constructor-impl(kotlin.l.a);
            return linkedHashMap;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return linkedHashMap;
        }
    }

    public final boolean k0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1646175614") ? ((Boolean) iSurgeon.surgeon$dispatch("-1646175614", new Object[]{this})).booleanValue() : D;
    }

    public final void k1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2072325687")) {
            iSurgeon.surgeon$dispatch("-2072325687", new Object[]{this, Boolean.TRUE});
        } else {
            J0 = true;
        }
    }

    public final void k2(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1533010440")) {
            iSurgeon.surgeon$dispatch("1533010440", new Object[]{this, str, Boolean.FALSE, "AHE"});
            return;
        }
        com.aliexpress.module.home.v4.source.i iVar = A1;
        if (iVar != null) {
            iVar.b();
        }
        if (t0()) {
            return;
        }
        if (System.currentTimeMillis() - p0 < G0) {
            if (!h()) {
                L1("AHE", str, false);
            }
            K1("AHE", str, false);
            o0.k(str, "AHE", false);
            return;
        }
        y = true;
        h hVar = h.a;
        if (hVar.c()) {
            System.out.println((Object) a0.b(new StringBuilder(), b, ": track end, trace floor skip"));
            if (hVar.d()) {
                hVar.a().add("track end, trace floor skip");
            }
        }
    }

    @NotNull
    public final String l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "304464808") ? (String) iSurgeon.surgeon$dispatch("304464808", new Object[]{this}) : X;
    }

    public final boolean l0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1023297696") ? ((Boolean) iSurgeon.surgeon$dispatch("-1023297696", new Object[]{this})).booleanValue() : C;
    }

    public final void l1(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1073079526")) {
            iSurgeon.surgeon$dispatch("-1073079526", new Object[]{this, str});
        } else {
            n1 = str;
        }
    }

    public final void l2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1463102624")) {
            iSurgeon.surgeon$dispatch("-1463102624", new Object[]{this, InitSecurityBridge.BLANK_STRING});
            return;
        }
        if (t0()) {
            q.a.m();
            return;
        }
        n.a.j();
        N0 = Boolean.TRUE;
        g = System.currentTimeMillis();
        TimeTracer.b(t);
        TimeTracer.b(f);
        i2("SourceNetRenderCodeFlow");
        h hVar = h.a;
        boolean zC = hVar.c();
        String str = b;
        if (zC) {
            StringBuilder sbB = v.b(str, ": ");
            TimeTracer.TimeRecord timeRecord = t;
            sbB.append(kotlin.jvm.internal.i.l(timeRecord == null ? null : Long.valueOf(timeRecord.getTime()), "RenderNetSourceEnd cost   "));
            System.out.println((Object) sbB.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                TimeTracer.TimeRecord timeRecord2 = t;
                arrayListA.add(kotlin.jvm.internal.i.l(timeRecord2 == null ? null : Long.valueOf(timeRecord2.getTime()), "RenderNetSourceEnd cost   "));
            }
        }
        if (hVar.c()) {
            StringBuilder sbB2 = v.b(str, ": ");
            TimeTracer.TimeRecord timeRecord3 = f;
            sbB2.append(kotlin.jvm.internal.i.l(timeRecord3 == null ? null : Long.valueOf(timeRecord3.getTime()), "NetHomeFlowTotalCost cost   "));
            System.out.println((Object) sbB2.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA2 = hVar.a();
                TimeTracer.TimeRecord timeRecord4 = f;
                arrayListA2.add(kotlin.jvm.internal.i.l(timeRecord4 != null ? Long.valueOf(timeRecord4.getTime()) : null, "NetHomeFlowTotalCost cost   "));
            }
        }
    }

    public final long m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "985481560") ? ((Long) iSurgeon.surgeon$dispatch("985481560", new Object[]{this})).longValue() : android.taobao.windvane.connect.b.d() + (e.a.f() - r0);
    }

    public final boolean m0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1111420232") ? ((Boolean) iSurgeon.surgeon$dispatch("1111420232", new Object[]{this})).booleanValue() : J;
    }

    public final void m1(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1494240996")) {
            iSurgeon.surgeon$dispatch("1494240996", new Object[]{this, str});
        } else {
            W = str;
        }
    }

    public final void m2(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1463779781")) {
            iSurgeon.surgeon$dispatch("1463779781", new Object[]{this, str});
            return;
        }
        if (t0()) {
            return;
        }
        A = str;
        N0 = Boolean.FALSE;
        TimeTracer.b(t);
        TimeTracer.b(f);
        h hVar = h.a;
        boolean zC = hVar.c();
        String str2 = b;
        if (zC) {
            StringBuilder sbB = v.b(str2, ": ");
            TimeTracer.TimeRecord timeRecord = t;
            sbB.append(kotlin.jvm.internal.i.l(timeRecord == null ? null : Long.valueOf(timeRecord.getTime()), "RenderNetSourceEnd cost   "));
            System.out.println((Object) sbB.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                TimeTracer.TimeRecord timeRecord2 = t;
                arrayListA.add(kotlin.jvm.internal.i.l(timeRecord2 == null ? null : Long.valueOf(timeRecord2.getTime()), "RenderNetSourceEnd cost   "));
            }
        }
        if (hVar.c()) {
            StringBuilder sbB2 = v.b(str2, ": ");
            TimeTracer.TimeRecord timeRecord3 = f;
            sbB2.append(kotlin.jvm.internal.i.l(timeRecord3 == null ? null : Long.valueOf(timeRecord3.getTime()), "NetRender fail, NetHomeFlowTotalCost cost   "));
            System.out.println((Object) sbB2.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA2 = hVar.a();
                TimeTracer.TimeRecord timeRecord4 = f;
                arrayListA2.add(kotlin.jvm.internal.i.l(timeRecord4 != null ? Long.valueOf(timeRecord4.getTime()) : null, "NetRender fail, NetHomeFlowTotalCost cost   "));
            }
        }
    }

    public final long n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1053413726") ? ((Long) iSurgeon.surgeon$dispatch("-1053413726", new Object[]{this})).longValue() : android.taobao.windvane.connect.b.d() + (A0 - r0);
    }

    public final boolean n0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1526125323") ? ((Boolean) iSurgeon.surgeon$dispatch("1526125323", new Object[]{this})).booleanValue() : J0;
    }

    public final void n1(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-290865092")) {
            iSurgeon.surgeon$dispatch("-290865092", new Object[]{this, bool});
        } else {
            j1 = bool;
        }
    }

    public final void n2(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1161198393")) {
            iSurgeon.surgeon$dispatch("1161198393", new Object[]{this, str});
            return;
        }
        if (t0()) {
            return;
        }
        n.a.k();
        j2("SourceNetRenderCodeFlow");
        H0 = str;
        M0 = true;
        h hVar = h.a;
        if (hVar.c()) {
            System.out.println((Object) a0.b(new StringBuilder(), b, ": RenderNetSourceStart"));
            if (hVar.d()) {
                hVar.a().add("RenderNetSourceStart");
            }
        }
        t = TimeTracer.a("RenderNetSource.Start");
    }

    public final long o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1130487876") ? ((Long) iSurgeon.surgeon$dispatch("-1130487876", new Object[]{this})).longValue() : android.taobao.windvane.connect.b.d() + s0;
    }

    public final boolean o0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-541376716") ? ((Boolean) iSurgeon.surgeon$dispatch("-541376716", new Object[]{this})).booleanValue() : K0;
    }

    public final void o1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "848272134")) {
            iSurgeon.surgeon$dispatch("848272134", new Object[]{this, str});
        } else {
            g0 = str;
        }
    }

    public final void o2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "84243046")) {
            iSurgeon.surgeon$dispatch("84243046", new Object[]{this});
            return;
        }
        if (t0()) {
            return;
        }
        i2("SourceNetResponseParse");
        TimeTracer.b(u);
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            sb.append(": ");
            TimeTracer.TimeRecord timeRecord = u;
            sb.append(kotlin.jvm.internal.i.l(timeRecord == null ? null : Long.valueOf(timeRecord.getTime()), "NetSourceParseEnd cost   "));
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                TimeTracer.TimeRecord timeRecord2 = u;
                arrayListA.add(kotlin.jvm.internal.i.l(timeRecord2 != null ? Long.valueOf(timeRecord2.getTime()) : null, "NetSourceParseEnd cost   "));
            }
        }
    }

    public final long p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "758031575")) {
            return ((Long) iSurgeon.surgeon$dispatch("758031575", new Object[]{this})).longValue();
        }
        return x40.e.a.O() ? android.taobao.windvane.connect.b.d() + s0 : s0;
    }

    @Nullable
    public final Boolean p0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-883608942") ? (Boolean) iSurgeon.surgeon$dispatch("-883608942", new Object[]{this}) : j1;
    }

    public final void p1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1001844779")) {
            iSurgeon.surgeon$dispatch("-1001844779", new Object[]{this, Boolean.TRUE});
        } else {
            K = true;
        }
    }

    public final void p2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1002571137")) {
            iSurgeon.surgeon$dispatch("-1002571137", new Object[]{this});
            return;
        }
        if (t0()) {
            return;
        }
        j2("SourceNetResponseParse");
        u = TimeTracer.a("NetSource.startParse");
        h hVar = h.a;
        if (hVar.c()) {
            System.out.println((Object) a0.b(new StringBuilder(), b, ": NetSourceParseStart"));
            if (hVar.d()) {
                hVar.a().add("NetSourceParseStart");
            }
        }
    }

    @NotNull
    public final String q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-795880069") ? (String) iSurgeon.surgeon$dispatch("-795880069", new Object[]{this}) : H1;
    }

    public final boolean q0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1576680594") ? ((Boolean) iSurgeon.surgeon$dispatch("1576680594", new Object[]{this})).booleanValue() : G;
    }

    public final void q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1153631734")) {
            iSurgeon.surgeon$dispatch("1153631734", new Object[]{this, Boolean.TRUE});
        } else {
            L = true;
        }
    }

    public final void q2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-301949856")) {
            iSurgeon.surgeon$dispatch("-301949856", new Object[]{this});
            return;
        }
        if (t0()) {
            return;
        }
        n.a.f();
        i2("parseCacheDataEnd");
        TimeTracer.b(p);
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            sb.append(": ");
            TimeTracer.TimeRecord timeRecord = p;
            sb.append(kotlin.jvm.internal.i.l(timeRecord == null ? null : Long.valueOf(timeRecord.getTime()), "parseCacheDataEnd cost: "));
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                TimeTracer.TimeRecord timeRecord2 = p;
                arrayListA.add(kotlin.jvm.internal.i.l(timeRecord2 != null ? Long.valueOf(timeRecord2.getTime()) : null, "parseCacheDataEnd cost: "));
            }
        }
    }

    public final int r() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "978176073")) {
            return ((Integer) iSurgeon.surgeon$dispatch("978176073", new Object[]{this})).intValue();
        }
        int intExtra = -1;
        try {
            AEApp aEApp = com.aidc.immortal.a.a;
            kotlin.jvm.internal.i.e(aEApp, "getContext()");
            ISurgeon iSurgeon2 = $surgeonFlag;
            kotlin.l lVar = null;
            Intent intentRegisterReceiver = InstrumentAPI.support(iSurgeon2, "503066317") ? (Intent) iSurgeon2.surgeon$dispatch("503066317", new Object[]{this, aEApp}) : aEApp.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                intExtra = (int) ((intentRegisterReceiver.getIntExtra("level", -1) / intentRegisterReceiver.getIntExtra("scale", -1)) * 100);
                lVar = kotlin.l.a;
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
        return intExtra;
    }

    @NotNull
    public final AtomicBoolean r0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-964185865") ? (AtomicBoolean) iSurgeon.surgeon$dispatch("-964185865", new Object[]{this}) : c;
    }

    public final void r1(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1391366506")) {
            iSurgeon.surgeon$dispatch("1391366506", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            G = z2;
        }
    }

    public final void r2(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-358529128")) {
            iSurgeon.surgeon$dispatch("-358529128", new Object[]{this, str});
            return;
        }
        if (t0()) {
            return;
        }
        if (System.currentTimeMillis() - p0 < G0) {
            o0.k(str, "AHE-SnapShot-Finish", true);
            return;
        }
        y = true;
        h hVar = h.a;
        if (hVar.c()) {
            System.out.println((Object) a0.b(new StringBuilder(), b, ": track end, trace floor skip"));
            if (hVar.d()) {
                hVar.a().add("track end, trace floor skip");
            }
        }
    }

    @NotNull
    public final Map<String, String> s() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-54814484")) {
            return (Map) iSurgeon.surgeon$dispatch("-54814484", new Object[]{this});
        }
        try {
            j jVar = a;
            jVar.getClass();
            ISurgeon iSurgeon2 = $surgeonFlag;
            Pair pair = new Pair("loadCacheFrom", InstrumentAPI.support(iSurgeon2, "-1144364791") ? (String) iSurgeon2.surgeon$dispatch("-1144364791", new Object[]{jVar}) : V);
            ISurgeon iSurgeon3 = $surgeonFlag;
            Pair pair2 = new Pair("saveCacheFrom", InstrumentAPI.support(iSurgeon3, "1909596114") ? (String) iSurgeon3.surgeon$dispatch("1909596114", new Object[]{jVar}) : W);
            Pair pair3 = new Pair("isPreloadDBCacheSuccess", String.valueOf(jVar.l0()));
            Pair pair4 = new Pair("isPreloadBySelfAgainSuccess", String.valueOf(jVar.k0()));
            ISurgeon iSurgeon4 = $surgeonFlag;
            Pair pair5 = new Pair("isAlreadyCacheLoad", String.valueOf(InstrumentAPI.support(iSurgeon4, "1969245361") ? ((Boolean) iSurgeon4.surgeon$dispatch("1969245361", new Object[]{jVar})).booleanValue() : false));
            Pair pair6 = new Pair("loadCacheType", jVar.M());
            Pair pair7 = new Pair("dbCacheSize", String.valueOf(jVar.u()));
            Pair pair8 = new Pair("isFromCache", String.valueOf(jVar.g0()));
            Pair pair9 = new Pair("renderCacheFlowStartTime", String.valueOf(o));
            TimeTracer.TimeRecord timeRecord = p;
            String str = "0";
            if (timeRecord != null && (string = Long.valueOf(timeRecord.getStart()).toString()) != null) {
                str = string;
            }
            return i0.k(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair("parseCacheDataStartTime", str), new Pair("isUseCacheParseDataSuccess", String.valueOf(F)), new Pair("lastRenderSystemTime", String.valueOf(jVar.K())), new Pair("lastRenderSystemClockTime", String.valueOf(jVar.J())), new Pair("isCacheRenderFlowSuccess", String.valueOf(O0))});
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return i0.e();
        }
    }

    public final boolean s0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1343850410") ? ((Boolean) iSurgeon.surgeon$dispatch("1343850410", new Object[]{this})).booleanValue() : d;
    }

    public final void s1(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1701162137")) {
            iSurgeon.surgeon$dispatch("1701162137", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            Q = z2;
        }
    }

    public final void s2(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "957066853")) {
            iSurgeon.surgeon$dispatch("957066853", new Object[]{this, str, IGlobalHouyiService.Constant.TYPE_AHE});
        } else {
            o.a.a(str);
        }
    }

    public final Float t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1926555523")) {
            return (Float) iSurgeon.surgeon$dispatch("-1926555523", new Object[]{this});
        }
        try {
            HashMap map = T0;
            if (!map.isEmpty()) {
                HashMap map2 = S0;
                if (!map2.isEmpty()) {
                    String str = (String) map.get("cpu_idle_time_end");
                    Float fValueOf = str == null ? null : Float.valueOf(Float.parseFloat(str));
                    kotlin.jvm.internal.i.c(fValueOf);
                    float fFloatValue = fValueOf.floatValue();
                    String str2 = (String) map2.get("cpu_idle_time_start");
                    Float fValueOf2 = str2 == null ? null : Float.valueOf(Float.parseFloat(str2));
                    kotlin.jvm.internal.i.c(fValueOf2);
                    float fFloatValue2 = fFloatValue - fValueOf2.floatValue();
                    String str3 = (String) map.get("cpu_total_time_end");
                    Float fValueOf3 = str3 == null ? null : Float.valueOf(Float.parseFloat(str3));
                    kotlin.jvm.internal.i.c(fValueOf3);
                    float fFloatValue3 = fValueOf3.floatValue();
                    String str4 = (String) map2.get("cpu_total_time_start");
                    Float fValueOf4 = str4 == null ? null : Float.valueOf(Float.parseFloat(str4));
                    kotlin.jvm.internal.i.c(fValueOf4);
                    return Float.valueOf(1 - (fFloatValue2 / (fFloatValue3 - fValueOf4.floatValue())));
                }
            }
            Result.constructor-impl(kotlin.l.a);
            return null;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return null;
        }
    }

    public final boolean t0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1238256460") ? ((Boolean) iSurgeon.surgeon$dispatch("1238256460", new Object[]{this})).booleanValue() : y;
    }

    public final void t1(long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1638201426")) {
            iSurgeon.surgeon$dispatch("-1638201426", new Object[]{this, Long.valueOf(j2)});
        } else {
            F0 = j2;
        }
    }

    public final void t2(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2015797445")) {
            iSurgeon.surgeon$dispatch("2015797445", new Object[]{this, str, str2});
        } else {
            o.a.b(str, str2);
        }
    }

    public final int u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-625268149") ? ((Integer) iSurgeon.surgeon$dispatch("-625268149", new Object[]{this})).intValue() : E;
    }

    public final boolean u0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-693759712")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-693759712", new Object[]{this})).booleanValue();
        }
        return z || E1;
    }

    public final void u1(long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "896377909")) {
            iSurgeon.surgeon$dispatch("896377909", new Object[]{this, Long.valueOf(j2)});
        } else {
            e1 = j2;
        }
    }

    public final void u2(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-977081954")) {
            iSurgeon.surgeon$dispatch("-977081954", new Object[]{this, str, str2});
        } else {
            o.a.c(str, str2);
        }
    }

    public final int v() {
        Resources resources;
        DisplayMetrics displayMetrics;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-811195861")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-811195861", new Object[]{this})).intValue();
        }
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        if (baseInitApplication == null || (resources = baseInitApplication.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.densityDpi;
    }

    public final void v0(Map<String, String> map) {
        IAppConfig iAppConfigA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1734758220")) {
            iSurgeon.surgeon$dispatch("1734758220", new Object[]{this, map});
            return;
        }
        y51.c cVarB = y51.c.b();
        if (cVarB == null || (iAppConfigA = cVarB.a()) == null || !iAppConfigA.isDebug()) {
            h hVar = h.a;
            if (!hVar.c() && !hVar.d()) {
                return;
            }
        }
        StringBuilder sbA = m0.b.a("\n-------------HomeLoadFlow track start-------------");
        StringBuilder sb = new StringBuilder("\n");
        String str = b;
        sb.append(str);
        sb.append(" isFirstInstall = ");
        x40.e eVar = x40.e.a;
        sb.append(eVar.g0());
        sbA.append(sb.toString());
        sbA.append("\n" + str + " isNetRenderFlowSuccess = " + N0);
        sbA.append("\n" + str + " isCacheRenderFlowSuccess = " + O0);
        sbA.append("\n" + str + " dataSourceIsFromCache = " + C);
        sbA.append("\n" + str + " isHitPreRequest = " + b0);
        if (C) {
            StringBuilder sbA2 = androidx.appcompat.view.a.a("\n", str, " LaunchPreRequester.dbCacheSize: ");
            sbA2.append(E);
            sbA.append(sbA2.toString());
            sbA.append("\n" + str + " LaunchPreRequester.isUseCacheParseDataSuccess: " + F);
            StringBuilder sb2 = new StringBuilder("\n");
            sb2.append(str);
            sb2.append(" LaunchPreRequester.preLoadDBCacheCost: ");
            TimeTracer.TimeRecord timeRecord = w;
            sb2.append(timeRecord == null ? null : Long.valueOf(timeRecord.getTime()));
            sbA.append(sb2.toString());
            StringBuilder sb3 = new StringBuilder("\n");
            sb3.append(str);
            sb3.append(" LaunchPreRequester.preloadParseDBCacheCost: ");
            TimeTracer.TimeRecord timeRecord2 = v;
            sb3.append(timeRecord2 == null ? null : Long.valueOf(timeRecord2.getTime()));
            sbA.append(sb3.toString());
            StringBuilder sb4 = new StringBuilder("\n");
            sb4.append(str);
            sb4.append(" LaunchPreRequester.parseDBCacheCost: ");
            TimeTracer.TimeRecord timeRecord3 = p;
            sb4.append(timeRecord3 == null ? null : Long.valueOf(timeRecord3.getTime()));
            sbA.append(sb4.toString());
            StringBuilder sb5 = new StringBuilder("\n");
            sb5.append(str);
            sb5.append(" LaunchPreRequester.preRenderDXTemplateCost: ");
            TimeTracer.TimeRecord timeRecord4 = x;
            sb5.append(timeRecord4 == null ? null : Long.valueOf(timeRecord4.getTime()));
            sbA.append(sb5.toString());
        } else {
            sbA.append(kotlin.jvm.internal.i.l(Long.valueOf(S), "\nHomeFlowMonitor:: mainThreadLoadDBCacheTime: "));
        }
        StringBuilder sbB = d1.b(sbA, "\n  ", "\n", str, " HomePagerFragmentOnViewCreated: ");
        TimeTracer.TimeRecord timeRecord5 = m;
        sbB.append(timeRecord5 == null ? null : Long.valueOf(timeRecord5.getTime()));
        sbA.append(sbB.toString());
        sbA.append("\n" + str + " netApiRequestCost: " + k0);
        StringBuilder sb6 = new StringBuilder("\n");
        sb6.append(str);
        sb6.append(" NetApiFlowCost: ");
        TimeTracer.TimeRecord timeRecord6 = s;
        sb6.append(timeRecord6 == null ? null : Long.valueOf(timeRecord6.getTime()));
        sbA.append(sb6.toString());
        StringBuilder sb7 = new StringBuilder("\n");
        sb7.append(str);
        sb7.append(" NetSourceParserCost: ");
        TimeTracer.TimeRecord timeRecord7 = u;
        sb7.append(timeRecord7 == null ? null : Long.valueOf(timeRecord7.getTime()));
        sbA.append(sb7.toString());
        StringBuilder sb8 = new StringBuilder("\n");
        sb8.append(str);
        sb8.append(" RenderNetSourceCost: ");
        TimeTracer.TimeRecord timeRecord8 = t;
        sb8.append(timeRecord8 == null ? null : Long.valueOf(timeRecord8.getTime()));
        sbA.append(sb8.toString());
        StringBuilder sb9 = new StringBuilder("\n");
        sb9.append(str);
        sb9.append(" HomeNetFlowTotalCost: ");
        TimeTracer.TimeRecord timeRecord9 = f;
        sb9.append(timeRecord9 == null ? null : Long.valueOf(timeRecord9.getTime()));
        sbA.append(sb9.toString());
        StringBuilder sb10 = new StringBuilder("\n");
        sb10.append(str);
        sb10.append(" HomeCacheFlowTotalCost: ");
        TimeTracer.TimeRecord timeRecord10 = n;
        sb10.append(timeRecord10 == null ? null : Long.valueOf(timeRecord10.getTime()));
        sbA.append(sb10.toString());
        String str2 = eVar.O() ? "冷启动" : "热启动";
        StringBuilder sbA3 = androidx.appcompat.view.a.a("\n", str, " lifecycle--keyInfo--是否命中启动优化链路: ");
        sbA3.append(eVar.d0() ? "是" : "否");
        sbA.append(sbA3.toString());
        StringBuilder sb11 = new StringBuilder("\n");
        sb11.append(str);
        sb11.append(" lifecycle--keyInfo--快照开关: ");
        sb11.append(eVar.m() ? "打开，ANC容器" : "关闭，FC容器");
        sbA.append(sb11.toString());
        StringBuilder sb12 = new StringBuilder("\n");
        sb12.append(str);
        sb12.append(" lifecycle--keyInfo--快照是否生效: ");
        sb12.append(eVar.k0() ? "快照" : "非快照");
        sbA.append(sb12.toString());
        StringBuilder sb13 = new StringBuilder("\n");
        sb13.append(str);
        sb13.append(" lifecycle--keyInfo--快照数据是否有效: ");
        sb13.append(eVar.i0() ? "是" : "否");
        sbA.append(sb13.toString());
        Map<String, ? extends Object> map2 = P0;
        Object obj = map2 == null ? null : map2.get("applicationStart");
        Long l2 = obj instanceof Long ? (Long) obj : null;
        long jLongValue = l2 == null ? 0L : l2.longValue();
        Map<String, ? extends Object> map3 = P0;
        Object obj2 = map3 == null ? null : map3.get("applicationEnd");
        Long l3 = obj2 instanceof Long ? (Long) obj2 : null;
        long jLongValue2 = l3 != null ? l3.longValue() : 0L;
        StringBuilder sbA4 = androidx.appcompat.view.a.a("\n", str, " lifecycle--keyInfo--整体耗时: ");
        sbA4.append(o());
        sbA4.append(" ***");
        sbA.append(sbA4.toString());
        sbA.append("\n" + str + " lifecycle--keyInfo--启动耗时: " + android.taobao.windvane.connect.b.d() + " ，（到MainActivity创建完成，不包含任何方法执行） ***");
        StringBuilder sbB2 = d1.b(sbA, com.facebook.m.a(jLongValue2, jLongValue, d1.b(sbA, com.facebook.m.a(jLongValue, android.taobao.windvane.connect.b.j, androidx.appcompat.view.a.a("\n", str, " lifecycle--keyInfo--fork耗时: ")), "\n", str, " lifecycle--keyInfo--App创建耗时: ")), "\n", str, " lifecycle--keyInfo--AppAttach耗时: ");
        Map<String, ? extends Object> map4 = P0;
        sbB2.append(map4 == null ? null : map4.get("appAttachCost"));
        sbA.append(sbB2.toString());
        StringBuilder sb14 = new StringBuilder("\n");
        sb14.append(str);
        sb14.append(" lifecycle--keyInfo--AppCreate耗时: ");
        Map<String, ? extends Object> map5 = P0;
        sb14.append(map5 == null ? null : map5.get("appCreateCost"));
        sbA.append(sb14.toString());
        StringBuilder sb15 = new StringBuilder("\n");
        sb15.append(str);
        sb15.append(" lifecycle--keyInfo--Activity创建耗时: ");
        StringBuilder sbB3 = d1.b(sbA, com.facebook.m.a(r0, jLongValue2, sb15), "\n", str, " lifecycle--keyInfo--首页耗时: ");
        sbB3.append(s0);
        sbB3.append(" ***");
        sbA.append(sbB3.toString());
        StringBuilder sbA5 = androidx.appcompat.view.a.a("\n", str, " lifecycle--keyInfo--首页耗时Opt: ");
        sbA5.append(t0);
        sbA5.append(" ***");
        sbA.append(sbA5.toString());
        StringBuilder sbA6 = androidx.appcompat.view.a.a("\n", str, " lifecycle--keyInfo--MainActivityCreate - HomeViewPagerFragmentOnCreate: ");
        TimeTracer.TimeRecord timeRecord11 = e;
        sbA6.append(timeRecord11 == null ? null : Long.valueOf(timeRecord11.getTime()));
        sbA6.append(" ***");
        sbA.append(sbA6.toString());
        StringBuilder sb16 = new StringBuilder("\n");
        sb16.append(str);
        sb16.append(" lifecycle--keyInfo--HomeViewPagerFragmentCreate - HomeFragmentResume: ");
        TimeTracer.TimeRecord timeRecord12 = k;
        sb16.append((Object) (timeRecord12 == null ? null : Long.valueOf(timeRecord12.getTime()).toString()));
        sb16.append(" ***");
        sbA.append(sb16.toString());
        sbA.append("\n" + str + " lifecycle--keyInfo--HomeFragmentResume - 上屏结束): " + u0 + " ***");
        String str3 = map.get("cacheTTI");
        String str4 = map.get("netTTI");
        if (eVar.k0()) {
            String str5 = map.get("snapShotTTI");
            String str6 = map.get("snapshotToCacheTTITime");
            StringBuilder sbB4 = d1.b(sbA, "\n" + str + " lifecycle--keyInfo--snapShotTTI: " + ((Object) str5) + '}', "\n", str, " lifecycle--keyInfo--cacheTTI: ");
            sbB4.append((Object) str3);
            sbB4.append(" , snapshotToCacheTTITime = ");
            sbB4.append((Object) str6);
            sbB4.append('}');
            sbA.append(sbB4.toString());
        } else {
            sbA.append("\n" + str + " lifecycle--keyInfo--cacheTTI: " + ((Object) str3) + '}');
        }
        RenderFlowRecord renderFlowRecord = o0;
        if (renderFlowRecord.h().b().size() > 0) {
            StringBuilder sbA7 = androidx.appcompat.view.a.a("\n", str, " lifecycle--keyInfo--otherTTI: ");
            sbA7.append((Object) map.get("otherTTI"));
            sbA7.append('}');
            sbA.append(sbA7.toString());
        }
        sbA.append("\n" + str + " lifecycle--keyInfo--netTTI: " + ((Object) str4) + " , cacheToNetTTI = " + ((Object) map.get("cacheToNetTTITime")) + '}');
        String str7 = map.get("snapShotInteractiveTTI");
        if (!TextUtils.isEmpty(str7)) {
            sbA.append("\n" + str + " lifecycle--keyInfo--snapShotInteractiveTTI: " + ((Object) str7) + '}');
        }
        if (eVar.k0()) {
            sbA.append(com.facebook.m.a(renderFlowRecord.i(), F0, androidx.appcompat.view.a.a("\n", str, " lifecycle--keyInfo--snapShotFlowInnerTTI:")));
        }
        StringBuilder sbA8 = androidx.appcompat.view.a.a("\n", str, " lifecycle--keyInfo--cacheFlowPrepareTime:");
        TimeTracer.TimeRecord timeRecord13 = n;
        sbA8.append((Object) (timeRecord13 == null ? null : Long.valueOf(timeRecord13.getTime()).toString()));
        sbA.append(sbA8.toString());
        StringBuilder sb17 = new StringBuilder("\n");
        sb17.append(str);
        sb17.append(" lifecycle--keyInfo--cacheFlowInnerTTI:");
        StringBuilder sbB5 = d1.b(sbA, com.facebook.m.a(renderFlowRecord.g(), D0, d1.b(sbA, com.facebook.m.a(renderFlowRecord.e(), o, sb17), "\n", str, " lifecycle--keyInfo--netFlowInnerTTI:")), "\n", str, " lifecycle--keyInfo--netApiEndTTI:");
        sbB5.append(j());
        sbA.append(sbB5.toString());
        StringBuilder sb18 = new StringBuilder("\n");
        sb18.append(str);
        sb18.append(" lifecycle--keyInfo--netApiEndToFirstRenderStartTime:");
        StringBuilder sbB6 = d1.b(sbA, com.facebook.m.a(E0, x0, sb18), "\n", str, " lifecycle--keyInfo--renderType: ");
        sbB6.append(eVar.G());
        sbB6.append('}');
        sbA.append(sbB6.toString());
        sbA.append("\n" + str + " lifecycle--keyInfo--openAppType: " + ((Object) android.taobao.windvane.connect.b.g) + " ***");
        StringBuilder sbB7 = d1.b(sbA, android.taobao.windvane.jsbridge.a.a(new StringBuilder("\n"), str, " lifecycle--keyInfo--startUpType: ", str2, " ***"), "\n", str, " lifecycle--keyInfo--快照足屏率: ");
        e eVar2 = e.a;
        sbB7.append(eVar2.d());
        sbA.append(sbB7.toString());
        sbA.append("\n" + str + " lifecycle--keyInfo--DX异步渲染命中率: " + eVar2.b());
        sbA.append("\n" + str + " lifecycle--keyInfo--DX异步渲染未命中模版: " + eVar2.g());
        String strB = android.taobao.windvane.extra.uc.i.b("\n", str, " lifecycle--keyInfo--interactiveV1（首页框架渲染完成）");
        ISurgeon iSurgeon2 = $surgeonFlag;
        s.d(sbA, new String[]{strB, String.valueOf(InstrumentAPI.support(iSurgeon2, "1135080855") ? ((Long) iSurgeon2.surgeon$dispatch("1135080855", new Object[]{this})).longValue() : (C0 - r0) + android.taobao.windvane.connect.b.d())});
        s.d(sbA, new String[]{android.taobao.windvane.extra.uc.i.b("\n", str, " lifecycle--keyInfo--interactiveV2（首帧渲染完成）"), String.valueOf(n())});
        s.d(sbA, new String[]{android.taobao.windvane.extra.uc.i.b("\n", str, " lifecycle--keyInfo--interactiveV3（图片上屏完成）"), String.valueOf(m())});
        s.d(sbA, new String[]{android.taobao.windvane.extra.uc.i.b("\n", str, " lifecycle--keyInfo--interactiveV4（二刷完成）"), String.valueOf(g - com.aliexpress.module.launcher.monitor.util.b.b.get())});
        s.d(sbA, new String[]{android.taobao.windvane.extra.uc.i.b("\n", str, " lifecycle--keyInfo--校准启动耗时"), String.valueOf(r0 - com.aliexpress.module.launcher.monitor.util.b.b.get())});
        s.d(sbA, new String[]{android.taobao.windvane.extra.uc.i.b("\n", str, " lifecycle--keyInfo--校准启动耗时"), String.valueOf(android.taobao.windvane.connect.b.d())});
        sbA.append("\n" + str + " lifecycle--keyInfo-- 详细耗时（方法累计耗时）--------start------------");
        sbA.append("\n" + str + " lifecycle--keyInfo------- MainActivity ------");
        StringBuilder sb19 = new StringBuilder("\n");
        sb19.append(str);
        sb19.append(" MainActivity_sendPreMtopRequest: ");
        ConcurrentHashMap<String, Long> concurrentHashMap = t1;
        sb19.append(concurrentHashMap.get("sendPreMtopRequest"));
        sbA.append(sb19.toString());
        StringBuilder sbB8 = d1.b(sbA, "\n" + str + " MainActivity_superOnCreate: " + concurrentHashMap.get("superOnCreate"), "\n", str, " MainActivity_checkSplashScreen: ");
        sbB8.append(concurrentHashMap.get("MainOnCreate_checkSplashScreen"));
        sbA.append(sbB8.toString());
        StringBuilder sbB9 = d1.b(sbA, "\n" + str + " MainActivity_TrackHelperInitialize: " + concurrentHashMap.get("MainOnCreate_TrackHelperInitialize"), "\n", str, " MainActivity_setOnContentView: ");
        sbB9.append(concurrentHashMap.get("innerSetContentView"));
        sbA.append(sbB9.toString());
        StringBuilder sbB10 = d1.b(sbA, "\n" + str + " MainActivity_createMenu: " + concurrentHashMap.get("Main_initNavigation_createMenu"), "\n", str, " MainActivity_selectItem: ");
        sbB10.append(concurrentHashMap.get("MainNavSelectItem"));
        sbA.append(sbB10.toString());
        sbA.append("\n" + str + " MainActivity_onStart: " + concurrentHashMap.get("MainOnStart"));
        StringBuilder sb20 = new StringBuilder("\n");
        sb20.append(str);
        sb20.append(" lifecycle--keyInfo-- HVP Create--------");
        sbA.append(sb20.toString());
        StringBuilder sbA9 = androidx.appcompat.view.a.a("\n", str, " HVP_inflateView: ");
        sbA9.append(concurrentHashMap.get("HVPInflateView"));
        sbA.append(sbA9.toString());
        StringBuilder sbB11 = d1.b(sbA, "\n" + str + " HVP_onCreateView_findView: " + concurrentHashMap.get("ANCVP_onCreateView_findView"), "\n", str, " HVP_initViewPager: ");
        sbB11.append(concurrentHashMap.get("TopBar_initViewPager"));
        sbA.append(sbB11.toString());
        StringBuilder sbB12 = d1.b(sbA, "\n" + str + " HVP_TopBar_notifyDataChange: " + concurrentHashMap.get("TopBar_notifyDataChange"), "\n", str, " HVP_TopBar_updateSelectedTabUI: ");
        sbB12.append(concurrentHashMap.get("HVP_TopBar_updateSelectedTabUI"));
        sbA.append(sbB12.toString());
        StringBuilder sbB13 = d1.b(sbA, "\n" + str + " HVP_TopBar_bindTab: " + concurrentHashMap.get("HVP_TopBar_bindTab"), "\n", str, " HVP_TopBar_notifyViewPagerChange: ");
        sbB13.append(concurrentHashMap.get("TopBar_notifyViewPagerChange"));
        sbA.append(sbB13.toString());
        StringBuilder sb21 = new StringBuilder("\n");
        sb21.append(str);
        sb21.append(" HVP_TopBar_selectFirstTab_createTabItem: ");
        sb21.append(concurrentHashMap.get("HVP_TopBar_selectFirstTab_createTabItem"));
        sb21.append(" + ");
        sb21.append(eVar.N() ? "异步" : InitSecurityBridge.BLANK_STRING);
        sbA.append(sb21.toString());
        sbA.append("\n" + str + " HVP_TopBar_selectFirstTab_renderTabText: " + concurrentHashMap.get("HVP_TopBar_selectFirstTab_renderTabItemText"));
        StringBuilder sbA10 = androidx.appcompat.view.a.a("\n", str, " MainActivity_onResume: ");
        sbA10.append(concurrentHashMap.get("MainOnResume"));
        sbA.append(sbA10.toString());
        StringBuilder sb22 = new StringBuilder("\n");
        sb22.append(str);
        sb22.append(" VPMeasureBeforeGapCost: ");
        sbA.append(com.facebook.m.a(z0, a1, sb22));
        sbA.append("\n" + str + " lifecycle--keyInfo-- HVP Measure start-------");
        StringBuilder sbB14 = d1.b(sbA, com.facebook.m.a(b1, z0, androidx.appcompat.view.a.a("\n", str, " VPMeasureCost: ")), "\n", str, " VPMeasure_ADC_NewInstance_Index_0: ");
        sbB14.append(concurrentHashMap.get("ADC_NewInstance_Index_0"));
        sbA.append(sbB14.toString());
        StringBuilder sbB15 = d1.b(sbA, "\n" + str + " VPMeasure_ADC_NewInstance_Index_1: " + concurrentHashMap.get("ADC_NewInstance_Index_1"), "\n", str, " VPMeasure_ADC_NewInstance_Index_2: ");
        sbB15.append(concurrentHashMap.get("ADC_NewInstance_Index_2"));
        sbA.append(sbB15.toString());
        StringBuilder sbB16 = d1.b(sbA, "\n" + str + " VPMeasure_HomeFragmentCreateCost: " + concurrentHashMap.get("HFOnCreate"), "\n", str, " VPMeasure_HomeFragmentCreateViewCost: ");
        sbB16.append(concurrentHashMap.get("HFOnCreateView"));
        sbA.append(sbB16.toString());
        StringBuilder sbB17 = d1.b(sbA, "\n" + str + " VPMeasure_HomeFragmentOnViewCreated: " + concurrentHashMap.get("HFOnViewCreated"), "\n", str, " VPMeasure_HomeFragmentOnActivityCreated: ");
        sbB17.append(concurrentHashMap.get("HFOnActivityCreated"));
        sbA.append(sbB17.toString());
        StringBuilder sbB18 = d1.b(sbA, "\n" + str + " VPMeasure_HomeFragmentResumeCost: " + concurrentHashMap.get("HFOnResume"), "\n", str, " VPMeasure_adcTotalCost: ");
        sbB18.append(f());
        sbA.append(sbB18.toString());
        sbA.append("\n" + str + " lifecycle--keyInfo-- HVP Measure end-------");
        StringBuilder sb23 = new StringBuilder("\n");
        sb23.append(str);
        sb23.append(" VPLayoutBeforeGapCost: ");
        sbA.append(com.facebook.m.a(c1, b1, sb23));
        sbA.append("\n" + str + " lifecycle--keyInfo-- HVP Layout------");
        sbA.append(com.facebook.m.a(d1, c1, androidx.appcompat.view.a.a("\n", str, " VPLayoutCost: ")));
        sbA.append("\n" + str + " lifecycle--keyInfo-- 详细耗时（方法累计耗时）--------end------------");
        sbA.append("\n" + str + " lifecycle--keyInfo-- 其它信息 ------");
        StringBuilder sbB19 = d1.b(sbA, "\n" + str + " VPMeasure_HomeFragment_HFInitAHEEngine: " + concurrentHashMap.get("HFOnViewCreated_initAHEEngine"), "\n", str, " VPMeasure_HomeFragment_HFInitDXEngine: ");
        sbB19.append(concurrentHashMap.get("HFOnViewCreated_initDXEngine"));
        sbA.append(sbB19.toString());
        sbA.append("\n" + str + " isReturnByUserInteractive: " + w1);
        sbA.append("\n" + str + " isReturnByTrackEnd: " + x1);
        sbA.append("\n" + str + " isReturnByTimeInValid: " + y1);
        sbA.append("\n" + str + " isRunOtherRecord: " + J0);
        sbA.append("\n" + str + " homeFragmentCreateToFloorRecordTime: " + z1);
        sbA.append("\n" + str + " 异步inflate MainXml 命中 = " + eVar.M());
        StringBuilder sbA11 = androidx.appcompat.view.a.a("\n", str, " 异步inflate MainBottomMenu 命中 =  ");
        sbA11.append(eVar.L());
        sbA.append(sbA11.toString());
        sbA.append("\n" + str + " 异步inflate MultiTab 命中 = " + eVar.N());
        JSONArray jSONArray = G1;
        if (!jSONArray.isEmpty()) {
            s.d(sbA, new String[]{android.taobao.windvane.extra.uc.i.b("\n", str, " lifecycle--keyInfo--首页用户触发时间"), jSONArray.toString()});
        }
        sbA.append("\n----------HomeLoadFlow track end----------\n");
        if (h.a.d()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(" ********** ");
            arrayList.add("\n\n-------------App-Home track start-------------");
            if (P0 != null) {
                JSONObject jSONObject = new JSONObject();
                Map<String, ? extends Object> map6 = P0;
                if (map6 != null) {
                    for (Map.Entry<String, ? extends Object> entry : map6.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                        arrayList.add("\n" + entry.getKey() + ':' + entry.getValue() + ' ');
                    }
                    kotlin.l lVar = kotlin.l.a;
                }
            }
            String string = sbA.toString();
            kotlin.jvm.internal.i.e(string, "stringBuilder.toString()");
            arrayList.add(string);
            arrayList.add("-------------App-Home track end-------------\n\n");
            arrayList.add(" ********** ");
            l.a.c(arrayList);
        }
        h hVar2 = h.a;
        if (hVar2.c()) {
            StringBuilder sbB20 = v.b(str, ": ");
            String string2 = sbA.toString();
            kotlin.jvm.internal.i.e(string2, "stringBuilder.toString()");
            sbB20.append(string2);
            System.out.println((Object) sbB20.toString());
            if (hVar2.d()) {
                ArrayList<String> arrayListA = hVar2.a();
                String string3 = sbA.toString();
                kotlin.jvm.internal.i.e(string3, "stringBuilder.toString()");
                arrayListA.add(string3);
            }
        }
        if (hVar2.c()) {
            System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(str, ":   "));
            if (hVar2.d()) {
                hVar2.a().add(CartChoiceBarView.spaceAfterAmount);
            }
        }
        if (hVar2.c()) {
            System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(str, ": -----------------HomeFlowMonitorEnd-------------------"));
            if (hVar2.d()) {
                hVar2.a().add("-----------------HomeFlowMonitorEnd-------------------");
            }
        }
        if (hVar2.c()) {
            System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(str, ":   "));
            if (hVar2.d()) {
                hVar2.a().add(CartChoiceBarView.spaceAfterAmount);
            }
        }
    }

    public final void v1(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1808705697")) {
            iSurgeon.surgeon$dispatch("1808705697", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            h1 = z2;
        }
    }

    public final void v2(@Nullable String str, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1940938822")) {
            iSurgeon.surgeon$dispatch("-1940938822", new Object[]{this, str, map});
        } else {
            o.a.d(str, map);
        }
    }

    @NotNull
    public final String w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-385164423") ? (String) iSurgeon.surgeon$dispatch("-385164423", new Object[]{this}) : a0;
    }

    public final void w0(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-854711423")) {
            iSurgeon.surgeon$dispatch("-854711423", new Object[]{this, jSONObject});
            return;
        }
        HashMap map = new HashMap();
        map.put("applicationCost", String.valueOf(android.taobao.windvane.connect.b.d()));
        HashMap map2 = new HashMap();
        x40.e eVar = x40.e.a;
        map2.put("isEnableDXAsyncRender", String.valueOf(eVar.V()));
        map2.put("isHitPerfBeyondAB", String.valueOf(eVar.d0()));
        map2.put("isAsyncInflateMainXmlHit", String.valueOf(eVar.M()));
        map2.put("isAsyncInflateBottomBarHit", String.valueOf(eVar.L()));
        map2.put("isAsyncInflateTabLayoutHit", String.valueOf(eVar.N()));
        map2.put("isEnableDXAsyncRender", String.valueOf(eVar.V()));
        map2.put("isEnablePainterStrategy", String.valueOf(eVar.a0()));
        map2.put("asyncRenderRatio", String.valueOf(e.a.b()));
        map2.put("isCodeStart", eVar.O() ? "1" : "2");
        map2.put("flashType", eVar.c0() ? "1" : "0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1704774879")) {
            iSurgeon2.surgeon$dispatch("-1704774879", new Object[]{this, map2});
        } else {
            try {
                JSONArray jSONArray = new JSONArray();
                List<a> list = U0;
                kotlin.jvm.internal.i.e(list, "adcContainerLoadTimeList");
                for (a aVar : list) {
                    JSONObject jSONObject2 = new JSONObject();
                    String strB = aVar.b();
                    if (strB == null || strB.length() == 0) {
                        TimeTracer.TimeRecord timeRecordC = aVar.c();
                        aVar.e(String.valueOf(timeRecordC == null ? null : Long.valueOf(timeRecordC.getTime())));
                        aVar.f();
                    }
                    String strD = aVar.d();
                    if (strD == null) {
                        strD = ManifestProperty.FetchType.DEFAULT;
                    }
                    jSONObject2.put("type", strD);
                    jSONObject2.put("index", aVar.a());
                    jSONObject2.put("realTime", aVar.b());
                    jSONArray.add(jSONObject2);
                }
                String jSONString = JSON.toJSONString(jSONArray);
                kotlin.jvm.internal.i.e(jSONString, "toJSONString(resultADCArr)");
                map2.put("adcCostTime", jSONString);
            } catch (Exception e2) {
                h hVar = h.a;
                if (hVar.c()) {
                    System.out.println((Object) (b + ": " + kotlin.jvm.internal.i.l(e2.getMessage(), "trackADC error: ")));
                    if (hVar.d()) {
                        hVar.a().add(kotlin.jvm.internal.i.l(e2.getMessage(), "trackADC error: "));
                    }
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("TTI", String.valueOf(o()));
        o.a.e(linkedHashMap);
        HashMap map3 = new HashMap();
        map3.put("appStartTime", String.valueOf(com.aliexpress.module.launcher.monitor.util.b.b.get()));
        map3.put("homeStartTime", String.valueOf(C0));
        map3.put("homeEndTime", String.valueOf(A0));
        map3.put("perf_homerender1_start", String.valueOf(r0));
        map3.put("perf_homerender1_end", String.valueOf(x0));
        map3.put("perf_homerender_request_start", String.valueOf(D0));
        map3.put("perf_homerender_request_end", String.valueOf(E0));
        jSONObject.put("perf_launch_info", map);
        jSONObject.put("perf_home_render_info", linkedHashMap);
        jSONObject.put("perf_home_render_info_optl", map3);
        jSONObject.put("perf_other_info", map2);
    }

    public final void w1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "68012918")) {
            iSurgeon.surgeon$dispatch("68012918", new Object[]{this, Boolean.TRUE});
        } else {
            p1 = true;
        }
    }

    public final void w2(@Nullable Integer num, @Nullable String str) {
        TimeTracer.TimeRecord timeRecordC;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1046083279")) {
            iSurgeon.surgeon$dispatch("1046083279", new Object[]{this, str, num});
            return;
        }
        if (t0()) {
            return;
        }
        try {
            List<a> list = U0;
            kotlin.jvm.internal.i.e(list, "adcContainerLoadTimeList");
            Iterator<T> it = list.iterator();
            do {
                timeRecordC = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.i.a(((a) next).d(), str));
            a aVar = (a) next;
            if (aVar != null) {
                timeRecordC = aVar.c();
            }
            if (timeRecordC != null) {
                i2(kotlin.jvm.internal.i.l(num, "ADC_NewInstance_Index_"));
                TimeTracer.b(timeRecordC);
            }
        } catch (Exception e2) {
            h hVar = h.a;
            if (hVar.c()) {
                StringBuilder sb = new StringBuilder();
                sb.append(b);
                sb.append(": ");
                sb.append("LaunchPreRequester traceTemplateRenderStageEnd error ,type = " + ((Object) str) + " , index = " + num + " , error: " + ((Object) e2.getMessage()));
                System.out.println((Object) sb.toString());
                if (hVar.d()) {
                    hVar.a().add("LaunchPreRequester traceTemplateRenderStageEnd error ,type = " + ((Object) str) + " , index = " + num + " , error: " + ((Object) e2.getMessage()));
                }
            }
        }
    }

    @NotNull
    public final HashMap<String, String> x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1869529824") ? (HashMap) iSurgeon.surgeon$dispatch("-1869529824", new Object[]{this}) : n0;
    }

    public final void x0(@Nullable MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "773129044")) {
            iSurgeon.surgeon$dispatch("773129044", new Object[]{this, mainActivity});
        } else if (cd0.j.a.a()) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("LAUNCH_COMPLETE_ACTION");
            intentFilter.addAction("LAUNCH_DISPLAY_ACTION");
            l2.a.b(mainActivity).c(new BroadcastReceiver() { // from class: com.aliexpress.android.home.base.monitor.HomeFlowMonitor$registerAPMLaunchBroadCast$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.BroadcastReceiver
                public void onReceive(@Nullable Context context, @Nullable Intent intent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1305935428")) {
                        iSurgeon2.surgeon$dispatch("-1305935428", new Object[]{this, context, intent});
                        return;
                    }
                    if (intent == null) {
                        return;
                    }
                    if (i.a(intent.getAction(), "LAUNCH_COMPLETE_ACTION")) {
                        j.a.A1(intent.getStringExtra("launchDuration"), intent.getStringExtra("interactiveTime"));
                    } else if (i.a(intent.getAction(), "LAUNCH_DISPLAY_ACTION")) {
                        j.a.z1(intent.getStringExtra("displayDuration"));
                    }
                }
            }, intentFilter);
        }
    }

    public final void x1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "857229322")) {
            iSurgeon.surgeon$dispatch("857229322", new Object[]{this, Boolean.TRUE});
        } else {
            d = true;
        }
    }

    public final void x2(@Nullable Integer num, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-338061226")) {
            iSurgeon.surgeon$dispatch("-338061226", new Object[]{this, str, num});
            return;
        }
        if (t0()) {
            return;
        }
        try {
            U0.add(new a(str, num, TimeTracer.a(str)));
            j2(kotlin.jvm.internal.i.l(num, "ADC_NewInstance_Index_"));
        } catch (Exception e2) {
            h hVar = h.a;
            if (hVar.c()) {
                StringBuilder sb = new StringBuilder();
                sb.append(b);
                sb.append(": ");
                sb.append("LaunchPreRequester trackADCContainerLoadStart error ,type = " + ((Object) str) + " , index = " + num + " , error: " + ((Object) e2.getMessage()));
                System.out.println((Object) sb.toString());
                if (hVar.d()) {
                    hVar.a().add("LaunchPreRequester trackADCContainerLoadStart error ,type = " + ((Object) str) + " , index = " + num + " , error: " + ((Object) e2.getMessage()));
                }
            }
        }
    }

    public final boolean y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-754176713")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-754176713", new Object[]{this})).booleanValue();
        }
        if (u1 == null) {
            u1 = Boolean.valueOf(x40.c.a.i("methodCostTrace", true) || Log.isLoggable("methodCostTrace", 2));
        }
        return kotlin.jvm.internal.i.a(u1, Boolean.TRUE) || Log.isLoggable("methodCostTrace", 2);
    }

    public final void y0(long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-637934046")) {
            iSurgeon.surgeon$dispatch("-637934046", new Object[]{this, Long.valueOf(j2)});
        } else {
            f0 = j2;
        }
    }

    public final void y1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-848406462")) {
            iSurgeon.surgeon$dispatch("-848406462", new Object[]{this, Boolean.TRUE});
        } else {
            m0 = true;
        }
    }

    public final void y2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-603491007")) {
            iSurgeon.surgeon$dispatch("-603491007", new Object[]{this});
            return;
        }
        if (d1 != 0) {
            q.a.n();
            return;
        }
        d1 = System.currentTimeMillis();
        h hVar = h.a;
        if (hVar.c()) {
            System.out.println((Object) (b + ": " + kotlin.jvm.internal.i.l(Long.valueOf(d1 - c1), "method: trackLayout end cost ")));
            if (hVar.d()) {
                hVar.a().add(kotlin.jvm.internal.i.l(Long.valueOf(d1 - c1), "method: trackLayout end cost "));
            }
        }
    }

    @NotNull
    public final Map<String, Object> z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-442057643") ? (Map) iSurgeon.surgeon$dispatch("-442057643", new Object[]{this}) : s1;
    }

    public final void z0(long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "314071053")) {
            iSurgeon.surgeon$dispatch("314071053", new Object[]{this, Long.valueOf(j2)});
        } else {
            Z = j2;
        }
    }

    public final void z1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-145799104")) {
            iSurgeon.surgeon$dispatch("-145799104", new Object[]{this, str});
            return;
        }
        if (t0()) {
            return;
        }
        if (str == null) {
            str = "0";
        }
        a0 = str;
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            sb.append(": ");
            j jVar = a;
            sb.append(kotlin.jvm.internal.i.l(jVar.w(), "APMDisplayEvent: displayDuration = "));
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                hVar.a().add(kotlin.jvm.internal.i.l(jVar.w(), "APMDisplayEvent: displayDuration = "));
            }
        }
    }

    public final void z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-490032486")) {
            iSurgeon.surgeon$dispatch("-490032486", new Object[]{this});
            return;
        }
        if (c1 != 0) {
            q.a.o();
            return;
        }
        h hVar = h.a;
        if (hVar.c()) {
            System.out.println((Object) a0.b(new StringBuilder(), b, ": method: trackLayout start"));
            if (hVar.d()) {
                hVar.a().add("method: trackLayout start");
            }
        }
        c1 = System.currentTimeMillis();
    }
}
