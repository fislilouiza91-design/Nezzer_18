package anet.channel;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.ConnProtocol;
import anet.channel.util.ALog;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static CopyOnWriteArrayList<String> A = null;
    public static CopyOnWriteArrayList<String> B = null;
    public static volatile boolean C = true;
    public static volatile CopyOnWriteArrayList<String> D = null;
    public static volatile boolean E = true;
    public static volatile boolean F = true;
    public static CopyOnWriteArrayList<String> G = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f3745a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f3748b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f3751c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f3754d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile boolean f3757e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile boolean f3760f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile long f3763g = 43200000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile boolean f3766h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile boolean f3769i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile boolean f3772j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile boolean f3775k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile boolean f3778l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile boolean f3781m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f3784n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f3786o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile boolean f3788p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile boolean f3790q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static volatile boolean f3792r = false;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static volatile boolean f3793r0 = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static volatile int f3794s = 10000;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static volatile boolean f3796t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static volatile boolean f3798u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static volatile boolean f3800v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static volatile int f3802w = -1;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static String f3803w0 = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static volatile boolean f3804x = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static volatile boolean f3806y = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static volatile boolean f3808z = true;
    public static final AtomicBoolean H = new AtomicBoolean(false);
    public static volatile boolean I = true;
    public static volatile boolean J = true;
    public static volatile boolean K = false;
    public static volatile boolean L = false;
    public static volatile boolean M = false;
    public static volatile boolean N = true;
    public static volatile boolean O = true;
    public static CopyOnWriteArrayList<String> P = null;
    public static CopyOnWriteArrayList<String> Q = null;
    public static CopyOnWriteArrayList<String> R = null;
    public static volatile boolean S = true;
    public static volatile boolean T = false;
    public static volatile boolean U = true;
    public static volatile boolean V = false;
    public static volatile boolean W = false;
    public static volatile boolean X = true;
    public static volatile CopyOnWriteArrayList<String> Y = null;
    public static volatile long Z = 250;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static volatile boolean f3746a0 = true;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static boolean f3749b0 = true;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static volatile boolean f3752c0 = true;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static volatile boolean f3755d0 = false;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static volatile boolean f3758e0 = true;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static volatile boolean f3761f0 = false;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static volatile boolean f3764g0 = true;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static volatile CopyOnWriteArrayList<String> f3767h0 = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static volatile boolean f3770i0 = true;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static volatile boolean f3773j0 = true;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static volatile boolean f3776k0 = true;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static volatile boolean f3779l0 = true;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static volatile boolean f3782m0 = false;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static volatile boolean f3785n0 = true;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static volatile boolean f3787o0 = true;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static volatile boolean f3789p0 = true;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static volatile CopyOnWriteArrayList<String> f3791q0 = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static volatile boolean f3795s0 = true;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static CopyOnWriteArrayList<Integer> f3797t0 = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static CopyOnWriteArrayList<String> f3799u0 = null;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static volatile boolean f3801v0 = true;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static boolean f3805x0 = false;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static volatile boolean f3807y0 = true;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static volatile boolean f3809z0 = true;
    public static volatile boolean A0 = true;
    public static volatile boolean B0 = true;
    public static volatile boolean C0 = true;
    public static volatile boolean D0 = false;
    public static volatile boolean E0 = false;
    public static volatile boolean F0 = true;
    public static volatile boolean G0 = false;
    public static volatile boolean H0 = false;
    public static boolean I0 = false;
    public static volatile boolean J0 = false;
    public static volatile boolean K0 = false;
    public static boolean L0 = false;
    public static ConcurrentHashMap<String, List<String>> M0 = null;
    public static volatile long N0 = 200;
    public static volatile boolean O0 = false;
    public static final CopyOnWriteArrayList<String> P0 = new CopyOnWriteArrayList<>();
    public static volatile boolean Q0 = false;
    public static volatile boolean R0 = false;
    public static volatile boolean S0 = true;
    public static volatile boolean T0 = true;
    public static int U0 = 5;
    public static int V0 = 5;
    public static int W0 = 5;
    public static int X0 = 60;
    public static int Y0 = 4;
    public static volatile boolean Z0 = true;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public static volatile boolean f3747a1 = false;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static volatile boolean f3750b1 = true;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public static volatile boolean f3753c1 = true;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static volatile boolean f3756d1 = true;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public static volatile boolean f3759e1 = false;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public static volatile boolean f3762f1 = false;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public static volatile boolean f3765g1 = false;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public static volatile boolean f3768h1 = false;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static CopyOnWriteArrayList<String> f3771i1 = null;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public static CopyOnWriteArrayList<String> f3774j1 = null;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public static volatile boolean f3777k1 = false;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public static volatile int f3780l1 = 0;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public static volatile ConcurrentHashMap f3783m1 = new ConcurrentHashMap();

    public static final class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f3810a;

        public a(Context context) {
            this.f3810a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2101377736")) {
                iSurgeon.surgeon$dispatch("2101377736", new Object[]{this});
            } else {
                b.b(this.f3810a);
            }
        }
    }

    /* JADX INFO: renamed from: anet.channel.b$b, reason: collision with other inner class name */
    public static final class RunnableC0036b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f3811a;

        public RunnableC0036b(String str) {
            this.f3811a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "293923273")) {
                iSurgeon.surgeon$dispatch("293923273", new Object[]{this});
            } else {
                b.a(this.f3811a);
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3812a = 5000;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f3813b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f3814c = new ArrayList();
    }

    public static boolean A(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "450631562")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("450631562", new Object[]{str})).booleanValue();
        }
        if (D == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return D.contains(str);
    }

    public static boolean A0(u3.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-963972426")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-963972426", new Object[]{iVar})).booleanValue();
        }
        if (f3783m1 != null) {
            String unionHostAndPath = SessionCenter.getUnionHostAndPath(iVar);
            if (f3783m1.containsKey(unionHostAndPath)) {
                c cVar = (c) f3783m1.get(unionHostAndPath);
                String str = iVar.f16357c;
                if (cVar != null && !cVar.f3814c.isEmpty()) {
                    for (String str2 : cVar.f3814c) {
                        if (str != null && str.startsWith(str2)) {
                            ALog.f("awcn.AwcnConfig", "isInReqFastTimeoutOptHosts in apiWhiteList", null, "httpUrl", iVar);
                            return true;
                        }
                    }
                    ALog.f("awcn.AwcnConfig", "isInReqFastTimeoutOptHosts not in apiWhiteList", null, "httpUrl", iVar);
                    return false;
                }
                if (cVar != null && !cVar.f3813b.isEmpty()) {
                    for (String str3 : cVar.f3813b) {
                        if (str != null && str.startsWith(str3)) {
                            ALog.f("awcn.AwcnConfig", "isInReqFastTimeoutOptHosts in apiBlacklist", null, "httpUrl", iVar);
                            return false;
                        }
                    }
                }
                ALog.f("awcn.AwcnConfig", "isInReqFastTimeoutOptHosts host support", iVar.f16361g, "host", unionHostAndPath);
                return true;
            }
        }
        return false;
    }

    public static void A1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "804905037")) {
            iSurgeon.surgeon$dispatch("804905037", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3762f1 = z10;
        }
    }

    public static void A2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1359778505")) {
            iSurgeon.surgeon$dispatch("-1359778505", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3772j = z10;
            ALog.e("awcn.AwcnConfig", "[setIpv6RateOptimizeEnable]", null, AHEScrollableLayout.MSG_PROPERTY_status, Boolean.valueOf(z10));
        }
    }

    public static boolean B() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1048930446")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1048930446", new Object[0])).booleanValue();
        }
        if (u3.a.f16341v == 0) {
            return O0;
        }
        return O0 && u3.a.f16341v > 0;
    }

    public static boolean B0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1442218026") ? ((Boolean) iSurgeon.surgeon$dispatch("-1442218026", new Object[0])).booleanValue() : K;
    }

    public static void B1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1981498030")) {
            iSurgeon.surgeon$dispatch("-1981498030", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3755d0 = z10;
        }
    }

    public static void B2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1173528100")) {
            iSurgeon.surgeon$dispatch("1173528100", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3781m = z10;
        }
    }

    public static boolean C() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-732334475") ? ((Boolean) iSurgeon.surgeon$dispatch("-732334475", new Object[0])).booleanValue() : f3762f1;
    }

    public static boolean C0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2024816219") ? ((Boolean) iSurgeon.surgeon$dispatch("2024816219", new Object[0])).booleanValue() : f3769i;
    }

    public static void C1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1146166340")) {
            iSurgeon.surgeon$dispatch("-1146166340", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3801v0 = z10;
        }
    }

    public static void C2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1726556555")) {
            iSurgeon.surgeon$dispatch("1726556555", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3778l = z10;
        }
    }

    public static boolean D() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2131824336") ? ((Boolean) iSurgeon.surgeon$dispatch("2131824336", new Object[0])).booleanValue() : f3755d0;
    }

    public static boolean D0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "155234033") ? ((Boolean) iSurgeon.surgeon$dispatch("155234033", new Object[0])).booleanValue() : I;
    }

    public static void D1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "798311375")) {
            iSurgeon.surgeon$dispatch("798311375", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3752c0 = z10;
        }
    }

    public static void D2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1059136040")) {
            iSurgeon.surgeon$dispatch("-1059136040", new Object[]{Boolean.TRUE});
        } else {
            f3805x0 = true;
        }
    }

    public static boolean E() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1488008922") ? ((Boolean) iSurgeon.surgeon$dispatch("-1488008922", new Object[0])).booleanValue() : f3801v0;
    }

    public static boolean E0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "95139028") ? ((Boolean) iSurgeon.surgeon$dispatch("95139028", new Object[0])).booleanValue() : f3766h;
    }

    public static void E1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1071501889")) {
            iSurgeon.surgeon$dispatch("1071501889", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3807y0 = z10;
        }
    }

    public static void E2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1020810313")) {
            iSurgeon.surgeon$dispatch("-1020810313", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3750b1 = z10;
        }
    }

    public static boolean F() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-770637773") ? ((Boolean) iSurgeon.surgeon$dispatch("-770637773", new Object[0])).booleanValue() : f3752c0;
    }

    public static boolean F0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "270108552") ? ((Boolean) iSurgeon.surgeon$dispatch("270108552", new Object[0])).booleanValue() : f3775k;
    }

    public static void F1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2031641202")) {
            iSurgeon.surgeon$dispatch("-2031641202", new Object[]{Boolean.valueOf(z10)});
        } else {
            Q0 = z10;
        }
    }

    public static void F2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1056057181")) {
            iSurgeon.surgeon$dispatch("-1056057181", new Object[]{str});
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f3799u0 = copyOnWriteArrayList;
            ALog.e("awcn.AwcnConfig", "[setLongLinkRetryBlackList]", null, String.valueOf(copyOnWriteArrayList));
        } catch (Exception e10) {
            ALog.e("awcn.AwcnConfig", "[setLongLinkRetryBlackList] error ", null, Log.getStackTraceString(e10));
        }
    }

    public static boolean G() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "938833409") ? ((Boolean) iSurgeon.surgeon$dispatch("938833409", new Object[0])).booleanValue() : f3807y0;
    }

    public static boolean G0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "706415735") ? ((Boolean) iSurgeon.surgeon$dispatch("706415735", new Object[0])).booleanValue() : f3772j;
    }

    public static void G1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "503028383")) {
            iSurgeon.surgeon$dispatch("503028383", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3770i0 = z10;
        }
    }

    public static void G2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1366187153")) {
            iSurgeon.surgeon$dispatch("1366187153", new Object[]{Boolean.valueOf(z10)});
        } else {
            C0 = z10;
        }
    }

    public static boolean H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-901275116") ? ((Boolean) iSurgeon.surgeon$dispatch("-901275116", new Object[0])).booleanValue() : Q0;
    }

    public static boolean H0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1406087742") ? ((Boolean) iSurgeon.surgeon$dispatch("1406087742", new Object[0])).booleanValue() : f3781m;
    }

    public static void H1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-622009363")) {
            iSurgeon.surgeon$dispatch("-622009363", new Object[]{Boolean.valueOf(z10)});
        } else {
            R0 = z10;
        }
    }

    public static void H2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-199045689")) {
            iSurgeon.surgeon$dispatch("-199045689", new Object[]{Boolean.valueOf(z10)});
        } else {
            U = z10;
        }
    }

    public static boolean I() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "829488527")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("829488527", new Object[0])).booleanValue();
        }
        return f3770i0 && u3.a.f16329j.booleanValue();
    }

    public static boolean I0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2051604683") ? ((Boolean) iSurgeon.surgeon$dispatch("2051604683", new Object[0])).booleanValue() : f3750b1;
    }

    public static void I1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1145467144")) {
            iSurgeon.surgeon$dispatch("-1145467144", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3782m0 = z10;
        }
    }

    public static void I2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-402021488")) {
            iSurgeon.surgeon$dispatch("-402021488", new Object[]{Boolean.valueOf(z10)});
        } else {
            V = z10;
        }
    }

    public static boolean J() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "52920021") ? ((Boolean) iSurgeon.surgeon$dispatch("52920021", new Object[0])).booleanValue() : R0;
    }

    public static boolean J0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1128994211")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1128994211", new Object[0])).booleanValue();
        }
        if (Z0()) {
            return false;
        }
        return C0;
    }

    public static void J1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2088093317")) {
            iSurgeon.surgeon$dispatch("2088093317", new Object[]{Boolean.TRUE});
        } else {
            f3745a = true;
        }
    }

    public static void J2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "583482690")) {
            iSurgeon.surgeon$dispatch("583482690", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3792r = z10;
        }
    }

    public static boolean K() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1113100158")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1113100158", new Object[0])).booleanValue();
        }
        return true;
    }

    public static boolean K0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1309213606")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1309213606", new Object[0])).booleanValue();
        }
        return U && V;
    }

    public static void K1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-881594439")) {
            iSurgeon.surgeon$dispatch("-881594439", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3756d1 = z10;
        }
    }

    public static void K2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1326205322")) {
            iSurgeon.surgeon$dispatch("-1326205322", new Object[]{Boolean.valueOf(z10)});
        } else {
            F = z10;
        }
    }

    public static boolean L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-102513046") ? ((Boolean) iSurgeon.surgeon$dispatch("-102513046", new Object[0])).booleanValue() : f3782m0;
    }

    public static boolean L0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1116577637")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1116577637", new Object[0])).booleanValue();
        }
        return false;
    }

    public static void L1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1075143672")) {
            iSurgeon.surgeon$dispatch("1075143672", new Object[]{Boolean.valueOf(z10)});
        } else {
            A0 = z10;
        }
    }

    public static void L2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1028422351")) {
            iSurgeon.surgeon$dispatch("-1028422351", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3758e0 = z10;
        }
    }

    public static boolean M() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "928600790") ? ((Boolean) iSurgeon.surgeon$dispatch("928600790", new Object[0])).booleanValue() : f3786o;
    }

    public static boolean M0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "588800352") ? ((Boolean) iSurgeon.surgeon$dispatch("588800352", new Object[0])).booleanValue() : f3792r;
    }

    public static void M1(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-267400620")) {
            iSurgeon.surgeon$dispatch("-267400620", new Object[]{Long.valueOf(j10)});
        } else {
            Z = j10;
        }
    }

    public static void M2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "73939439")) {
            iSurgeon.surgeon$dispatch("73939439", new Object[]{Boolean.valueOf(z10)});
        }
    }

    public static boolean N() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "658274236") ? ((Boolean) iSurgeon.surgeon$dispatch("658274236", new Object[0])).booleanValue() : f3784n;
    }

    public static boolean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "611014751") ? ((Boolean) iSurgeon.surgeon$dispatch("611014751", new Object[0])).booleanValue() : F;
    }

    public static void N1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-970048339")) {
            iSurgeon.surgeon$dispatch("-970048339", new Object[]{Boolean.valueOf(z10)});
        } else {
            X = z10;
        }
    }

    public static void N2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370498114")) {
            iSurgeon.surgeon$dispatch("1370498114", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3790q = z10;
        }
    }

    public static boolean O() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1110174013") ? ((Boolean) iSurgeon.surgeon$dispatch("1110174013", new Object[0])).booleanValue() : f3745a;
    }

    public static boolean O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1818501231") ? ((Boolean) iSurgeon.surgeon$dispatch("-1818501231", new Object[0])).booleanValue() : f3758e0;
    }

    public static void O1(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "13212451")) {
            iSurgeon.surgeon$dispatch("13212451", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            Y = copyOnWriteArrayList;
        } catch (Exception e10) {
            ALog.d("awcn.AwcnConfig", "[setComplexConnectWhiteList] error", null, e10, new Object[0]);
        }
    }

    public static void O2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1259019603")) {
            iSurgeon.surgeon$dispatch("-1259019603", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3789p0 = z10;
        }
    }

    public static boolean P() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "115455696") ? ((Boolean) iSurgeon.surgeon$dispatch("115455696", new Object[0])).booleanValue() : W;
    }

    public static boolean P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-475085472") ? ((Boolean) iSurgeon.surgeon$dispatch("-475085472", new Object[0])).booleanValue() : f3790q;
    }

    public static void P1(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1710827460")) {
            iSurgeon.surgeon$dispatch("-1710827460", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            CopyOnWriteArrayList<Integer> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                copyOnWriteArrayList.add(Integer.valueOf(jSONArray.getInt(i10)));
            }
            f3797t0 = copyOnWriteArrayList;
            ALog.e("awcn.AwcnConfig", "[setConnFailOptCodeList]", null, String.valueOf(copyOnWriteArrayList));
        } catch (Exception e10) {
            ALog.e("awcn.AwcnConfig", "[setConnFailOptCodeList] error ", null, Log.getStackTraceString(e10));
        }
    }

    public static void P2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1291458663")) {
            iSurgeon.surgeon$dispatch("1291458663", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3773j0 = z10;
        }
    }

    public static boolean Q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1653881909") ? ((Boolean) iSurgeon.surgeon$dispatch("1653881909", new Object[0])).booleanValue() : f3756d1;
    }

    public static boolean Q0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-537259967") ? ((Boolean) iSurgeon.surgeon$dispatch("-537259967", new Object[0])).booleanValue() : f3789p0;
    }

    public static void Q1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-781966058")) {
            iSurgeon.surgeon$dispatch("-781966058", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3795s0 = z10;
        }
    }

    public static void Q2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-261261417")) {
            iSurgeon.surgeon$dispatch("-261261417", new Object[]{Boolean.valueOf(z10)});
        } else {
            O = z10;
        }
    }

    public static boolean R() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "313323161")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("313323161", new Object[0])).booleanValue();
        }
        return false;
    }

    public static boolean R0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1027280283") ? ((Boolean) iSurgeon.surgeon$dispatch("1027280283", new Object[0])).booleanValue() : f3773j0;
    }

    public static void R1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903351671")) {
            iSurgeon.surgeon$dispatch("-903351671", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3804x = z10;
        }
    }

    public static void R2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1954846155")) {
            iSurgeon.surgeon$dispatch("-1954846155", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            P = copyOnWriteArrayList;
        } catch (Exception e10) {
            ALog.d("awcn.AwcnConfig", "[setOkhttpHostWhiteList] error", null, e10, new Object[0]);
        }
    }

    public static boolean S() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1350283370") ? ((Boolean) iSurgeon.surgeon$dispatch("-1350283370", new Object[0])).booleanValue() : A0;
    }

    public static boolean S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1689017961") ? ((Boolean) iSurgeon.surgeon$dispatch("-1689017961", new Object[0])).booleanValue() : O;
    }

    public static void S1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2044286620")) {
            iSurgeon.surgeon$dispatch("2044286620", new Object[]{Boolean.valueOf(z10)});
            return;
        }
        f3749b0 = z10;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
        editorEdit.putBoolean("NETWORK_DECOMPRESS_ENABLE", f3749b0);
        editorEdit.apply();
    }

    public static void S2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1126485055")) {
            iSurgeon.surgeon$dispatch("-1126485055", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            Q = copyOnWriteArrayList;
        } catch (Exception e10) {
            ALog.d("awcn.AwcnConfig", "[setOkhttpPreBuildList] error", null, e10, new Object[0]);
        }
    }

    public static boolean T() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1443378239") ? ((Boolean) iSurgeon.surgeon$dispatch("-1443378239", new Object[0])).booleanValue() : X;
    }

    public static boolean T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1666807868")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1666807868", new Object[0])).booleanValue();
        }
        return f3793r0 || u3.a.f16330k.booleanValue();
    }

    public static void T1(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "509483909")) {
            iSurgeon.surgeon$dispatch("509483909", new Object[]{context});
            return;
        }
        String packageName = context != null ? context.getPackageName() : CodeInputView.EMPTY_TEXT;
        if ("com.alibaba.aliexpresshd".equals(packageName)) {
            f3745a = false;
            if (r3.c.f15589b.length == 0) {
                r3.c.f15589b = new String[]{"amdc.aliexpress.com", "pre-amdc.aliexpress.com", "daily-amdc.aliexpress.com"};
            }
            f3803w0 = "[{\"host\":\"acs.aliexpress.com\",\"protocol\":\"http3_1rtt\"},{\"host\":\"www.aliexpress.com/ssr\",\"mappingHost\":\"acs.aliexpress.com\",\"protocol\":\"http3_1rtt\"},{\"host\":\"recom-acs.aliexpress.com\",\"protocol\":\"http3_1rtt\"}]";
            return;
        }
        if ("com.lazada.android.dev".equals(packageName) || "com.lazada.android".equals(packageName)) {
            if (r3.c.f15589b.length == 0) {
                r3.c.f15589b = new String[]{"amdc.lazada.com", "amdc-wapa.lazada.com", "amdc-waptest.lazada.com"};
            }
        } else if ("com.miravia.android.dev".equals(packageName) || "com.miravia.android".equals(packageName)) {
            if (r3.c.f15589b.length == 0) {
                r3.c.f15589b = new String[]{"amdc.miravia.net", "amdc-wapa.lazada.com", "amdc-waptest.lazada.com"};
            }
        } else if ("com.alibaba.intl.android.apps.poseidon".equals(packageName)) {
            if (r3.c.f15589b.length == 0) {
                r3.c.f15589b = new String[]{"amdc.alibaba.com", "pre-amdc.alibaba.com", "daily-amdc.aliexpress.com"};
            }
        } else if (r3.c.f15589b.length == 0) {
            r3.c.f15589b = new String[]{"amdc.aliexpress.com", "pre-amdc.aliexpress.com", "daily-amdc.aliexpress.com"};
        }
    }

    public static void T2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1808277280")) {
            iSurgeon.surgeon$dispatch("-1808277280", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3793r0 = z10;
        }
    }

    public static boolean U() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "436234168") ? ((Boolean) iSurgeon.surgeon$dispatch("436234168", new Object[0])).booleanValue() : f3795s0;
    }

    public static boolean U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1648601419") ? ((Boolean) iSurgeon.surgeon$dispatch("-1648601419", new Object[0])).booleanValue() : f3809z0;
    }

    public static void U1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "662897195")) {
            iSurgeon.surgeon$dispatch("662897195", new Object[]{Boolean.valueOf(z10)});
        } else {
            E = z10;
        }
    }

    public static void U2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1223264615")) {
            iSurgeon.surgeon$dispatch("1223264615", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f3791q0 = copyOnWriteArrayList;
        } catch (Exception e10) {
            ALog.d("awcn.AwcnConfig", "[setPhaseTimeHeaderKeys] error", null, e10, new Object[0]);
        }
    }

    public static boolean V() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-286482587") ? ((Boolean) iSurgeon.surgeon$dispatch("-286482587", new Object[0])).booleanValue() : f3804x;
    }

    public static boolean V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "649764234") ? ((Boolean) iSurgeon.surgeon$dispatch("649764234", new Object[0])).booleanValue() : f3768h1;
    }

    public static void V1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1866916459")) {
            iSurgeon.surgeon$dispatch("1866916459", new Object[]{Boolean.valueOf(z10)});
        } else {
            Z0 = z10;
        }
    }

    public static void V2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "417218745")) {
            iSurgeon.surgeon$dispatch("417218745", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3809z0 = z10;
        }
    }

    public static boolean W() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "540734749") ? ((Boolean) iSurgeon.surgeon$dispatch("540734749", new Object[0])).booleanValue() : f3749b0;
    }

    public static boolean W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "408940060") ? ((Boolean) iSurgeon.surgeon$dispatch("408940060", new Object[0])).booleanValue() : S;
    }

    public static void W1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2017912619")) {
            iSurgeon.surgeon$dispatch("2017912619", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3746a0 = z10;
        }
    }

    public static void W2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142113311")) {
            iSurgeon.surgeon$dispatch("2142113311", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f3774j1 = copyOnWriteArrayList;
            ALog.e("awcn.AwcnConfig", "[setProbeConnErrCodeWhiteList]", null, String.valueOf(copyOnWriteArrayList));
        } catch (Exception e10) {
            ALog.d("awcn.AwcnConfig", "[setProbeConnErrCodeWhiteList] error", null, e10, new Object[0]);
        }
    }

    public static boolean X() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-625535997") ? ((Boolean) iSurgeon.surgeon$dispatch("-625535997", new Object[0])).booleanValue() : E;
    }

    public static boolean X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2144058178") ? ((Boolean) iSurgeon.surgeon$dispatch("2144058178", new Object[0])).booleanValue() : f3777k1;
    }

    public static void X1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155782850")) {
            iSurgeon.surgeon$dispatch("155782850", new Object[]{Boolean.valueOf(z10)});
        } else {
            J0 = z10;
        }
    }

    public static void X2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1798414517")) {
            iSurgeon.surgeon$dispatch("-1798414517", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f3771i1 = copyOnWriteArrayList;
            ALog.e("awcn.AwcnConfig", "[setProbeConnHostWhiteList]", null, String.valueOf(copyOnWriteArrayList));
        } catch (Exception e10) {
            ALog.d("awcn.AwcnConfig", "[setProbeConnHostWhiteList] error", null, e10, new Object[0]);
        }
    }

    public static boolean Y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "410302615") ? ((Boolean) iSurgeon.surgeon$dispatch("410302615", new Object[0])).booleanValue() : Z0;
    }

    public static boolean Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2049241820") ? ((Boolean) iSurgeon.surgeon$dispatch("2049241820", new Object[0])).booleanValue() : J;
    }

    public static void Y1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1057670568")) {
            iSurgeon.surgeon$dispatch("1057670568", new Object[]{Boolean.valueOf(z10)});
        } else {
            K0 = z10;
        }
    }

    public static void Y2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-797664168")) {
            iSurgeon.surgeon$dispatch("-797664168", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3768h1 = z10;
        }
    }

    public static boolean Z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-342504484")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-342504484", new Object[0])).booleanValue();
        }
        return false;
    }

    public static boolean Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1130046107") ? ((Boolean) iSurgeon.surgeon$dispatch("-1130046107", new Object[0])).booleanValue() : f3765g1;
    }

    public static void Z1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2021848549")) {
            iSurgeon.surgeon$dispatch("-2021848549", new Object[]{Boolean.TRUE});
        } else {
            I0 = true;
            ALog.f("awcn.AwcnConfig", "setEnablePicThreadPool", null, "enable", Boolean.TRUE);
        }
    }

    public static void Z2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-697219066")) {
            iSurgeon.surgeon$dispatch("-697219066", new Object[]{Boolean.valueOf(z10)});
        } else {
            S = z10;
        }
    }

    public static void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-29715364")) {
            iSurgeon.surgeon$dispatch("-29715364", new Object[]{str});
            return;
        }
        if (u3.a.f16335p.booleanValue()) {
            if (!TextUtils.isEmpty(str)) {
                ALog.f("awcn.AwcnConfig", "orange兜底长连策略.", null, "network_preset_session", str);
                u1(str);
                return;
            }
            String str2 = f3803w0;
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            ALog.f("awcn.AwcnConfig", "本地兜底长连策略.", null, "network_preset_session", str2);
            u1(str2);
        }
    }

    public static boolean a0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-654255741") ? ((Boolean) iSurgeon.surgeon$dispatch("-654255741", new Object[0])).booleanValue() : f3746a0;
    }

    public static boolean a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2046617680") ? ((Boolean) iSurgeon.surgeon$dispatch("-2046617680", new Object[0])).booleanValue() : f3806y;
    }

    public static void a2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-657837819")) {
            iSurgeon.surgeon$dispatch("-657837819", new Object[]{Boolean.valueOf(z10)});
        } else {
            H0 = z10;
        }
    }

    public static void a3(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-221235936")) {
            iSurgeon.surgeon$dispatch("-221235936", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3777k1 = z10;
        }
    }

    public static void b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "139102340")) {
            iSurgeon.surgeon$dispatch("139102340", new Object[]{context});
            return;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        F = defaultSharedPreferences.getBoolean("multi_path_monitor", true);
        R2(defaultSharedPreferences.getString("network_okhttp_white_list", null));
        S2(defaultSharedPreferences.getString("network_okhttp_pre_build_list", null));
        X2(defaultSharedPreferences.getString("network_probe_conn_host_white_list", null));
        W2(defaultSharedPreferences.getString("network_probe_conn_errcode_white_list", null));
        f3781m = defaultSharedPreferences.getBoolean("network_ipv6_rectification", true);
        N = defaultSharedPreferences.getBoolean("network_tunnel_enable", true);
        f3749b0 = defaultSharedPreferences.getBoolean("NETWORK_DECOMPRESS_ENABLE", true);
        U2(defaultSharedPreferences.getString("network_phase_time_header_key", CodeInputView.EMPTY_TEXT));
        String string = defaultSharedPreferences.getString("spdy_session_reuse_host", CodeInputView.EMPTY_TEXT);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1903321141")) {
            iSurgeon2.surgeon$dispatch("1903321141", new Object[]{string});
        } else if (!TextUtils.isEmpty(string)) {
            try {
                CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                JSONArray jSONArray = new JSONArray(string);
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    String string2 = jSONArray.getString(i10);
                    if (!TextUtils.isEmpty(string2)) {
                        copyOnWriteArrayList.add(string2);
                    }
                }
                f3767h0 = copyOnWriteArrayList;
            } catch (Exception e10) {
                ALog.d("awcn.AwcnConfig", "[setSpdySessionReuseHost] error", null, e10, new Object[0]);
            }
        }
        String string3 = defaultSharedPreferences.getString("network_http3_detect_valid_time", CodeInputView.EMPTY_TEXT);
        try {
            if (!TextUtils.isEmpty(string3)) {
                k3.a.i(Long.valueOf(string3).longValue());
            }
        } catch (Exception unused) {
        }
        String string4 = defaultSharedPreferences.getString("network_preset_session", CodeInputView.EMPTY_TEXT);
        T1(context);
        t3.b.h(new RunnableC0036b(string4), 100L, TimeUnit.MILLISECONDS);
    }

    public static boolean b0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1545608436") ? ((Boolean) iSurgeon.surgeon$dispatch("-1545608436", new Object[0])).booleanValue() : J0;
    }

    public static boolean b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-637177298") ? ((Boolean) iSurgeon.surgeon$dispatch("-637177298", new Object[0])).booleanValue() : f3747a1;
    }

    public static void b2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "617936560")) {
            iSurgeon.surgeon$dispatch("617936560", new Object[]{Boolean.valueOf(z10)});
        } else {
            G0 = z10;
        }
    }

    public static void b3(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1904988745")) {
            iSurgeon.surgeon$dispatch("1904988745", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                c cVar = new c();
                if (jSONObject2.has("reqTimeout")) {
                    cVar.f3812a = jSONObject2.getInt("reqTimeout");
                }
                if (jSONObject2.has("apiBlacklist")) {
                    JSONArray jSONArray = jSONObject2.getJSONArray("apiBlacklist");
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        cVar.f3813b.add(jSONArray.getString(i10));
                    }
                }
                if (jSONObject2.has("apiWhitelist")) {
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("apiWhitelist");
                    for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                        cVar.f3814c.add(jSONArray2.getString(i11));
                    }
                }
                f3783m1.put(next, cVar);
            }
        } catch (Exception e10) {
            ALog.d("awcn.AwcnConfig", "[setReqFastTimeoutOptConfigs] error ", null, e10, new Object[0]);
        }
    }

    public static void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-635960868")) {
            iSurgeon.surgeon$dispatch("-635960868", new Object[]{Boolean.TRUE});
            return;
        }
        f3798u = true;
        ALog.e("awcn.AwcnConfig", "[forceDisableH3]", null, "isDisable", Boolean.TRUE);
        if (g.d() != null) {
            PreferenceManager.getDefaultSharedPreferences(g.d()).edit().putBoolean("network_disable_vpn_h3", true).apply();
        }
    }

    public static boolean c0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1781244262") ? ((Boolean) iSurgeon.surgeon$dispatch("1781244262", new Object[0])).booleanValue() : K0;
    }

    public static boolean c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "723103439")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("723103439", new Object[0])).booleanValue();
        }
        boolean z10 = D0 || u3.a.f16339t.booleanValue();
        ALog.f("awcn.AwcnConfig", "isSessionInfoOpt", null, "isEnable", Boolean.valueOf(z10));
        return z10;
    }

    public static void c2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1055630861")) {
            iSurgeon.surgeon$dispatch("1055630861", new Object[]{Boolean.valueOf(z10)});
        } else {
            L0 = z10;
            ALog.f("awcn.AwcnConfig", "setEnableReqPriority", null, "enable", Boolean.valueOf(z10));
        }
    }

    public static void c3(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137209891")) {
            iSurgeon.surgeon$dispatch("-137209891", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3765g1 = z10;
        }
    }

    public static void d(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1040487588")) {
            iSurgeon.surgeon$dispatch("1040487588", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3798u = z10;
            ALog.e("awcn.AwcnConfig", "[forceDisableVpnHttp3]", null, "isDisable", Boolean.valueOf(z10));
        }
    }

    public static boolean d0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-30326681") ? ((Boolean) iSurgeon.surgeon$dispatch("-30326681", new Object[0])).booleanValue() : I0;
    }

    public static boolean d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1740097397") ? ((Boolean) iSurgeon.surgeon$dispatch("-1740097397", new Object[0])).booleanValue() : T;
    }

    public static void d2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1443293569")) {
            iSurgeon.surgeon$dispatch("-1443293569", new Object[]{Boolean.valueOf(z10)});
        } else {
            F0 = z10;
        }
    }

    public static void d3(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "367035294")) {
            iSurgeon.surgeon$dispatch("367035294", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3806y = z10;
        }
    }

    public static int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2119673524") ? ((Integer) iSurgeon.surgeon$dispatch("-2119673524", new Object[0])).intValue() : f3794s;
    }

    public static boolean e0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-932870979") ? ((Boolean) iSurgeon.surgeon$dispatch("-932870979", new Object[0])).booleanValue() : H0;
    }

    public static boolean e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634746056")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1634746056", new Object[0])).booleanValue();
        }
        return false;
    }

    public static void e2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "338088145")) {
            iSurgeon.surgeon$dispatch("338088145", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
        } catch (Exception e10) {
            ALog.d("awcn.AwcnConfig", "[setExceptionDetectUrl] error", null, e10, new Object[0]);
        }
    }

    public static void e3(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-540189772")) {
            iSurgeon.surgeon$dispatch("-540189772", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3747a1 = z10;
        }
    }

    public static long f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-567196584") ? ((Long) iSurgeon.surgeon$dispatch("-567196584", new Object[0])).longValue() : Z;
    }

    public static boolean f0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1616938930") ? ((Boolean) iSurgeon.surgeon$dispatch("1616938930", new Object[0])).booleanValue() : G0;
    }

    public static boolean f1(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-430358074")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-430358074", new Object[]{str})).booleanValue();
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = R;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        return R.contains(str);
    }

    public static void f2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1488999826")) {
            iSurgeon.surgeon$dispatch("-1488999826", new Object[]{str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                f3780l1 = Integer.parseInt(str.trim());
            } catch (Throwable unused) {
            }
        }
    }

    public static void f3(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "925625311")) {
            iSurgeon.surgeon$dispatch("925625311", new Object[]{Boolean.valueOf(z10)});
        } else {
            D0 = z10;
        }
    }

    public static int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1207927524") ? ((Integer) iSurgeon.surgeon$dispatch("1207927524", new Object[0])).intValue() : f3780l1;
    }

    public static boolean g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1631058101") ? ((Boolean) iSurgeon.surgeon$dispatch("1631058101", new Object[0])).booleanValue() : L0;
    }

    public static boolean g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "622204818") ? ((Boolean) iSurgeon.surgeon$dispatch("622204818", new Object[0])).booleanValue() : S0;
    }

    public static void g2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1348980396")) {
            iSurgeon.surgeon$dispatch("-1348980396", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3787o0 = z10;
        }
    }

    public static void g3(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1695509495")) {
            iSurgeon.surgeon$dispatch("1695509495", new Object[]{Boolean.valueOf(z10)});
        } else {
            T = z10;
        }
    }

    public static long h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2040302162") ? ((Long) iSurgeon.surgeon$dispatch("-2040302162", new Object[0])).longValue() : f3763g;
    }

    public static boolean h0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-803980625") ? ((Boolean) iSurgeon.surgeon$dispatch("-803980625", new Object[0])).booleanValue() : F0;
    }

    public static boolean h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-913652196") ? ((Boolean) iSurgeon.surgeon$dispatch("-913652196", new Object[0])).booleanValue() : T0;
    }

    public static void h2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1280587830")) {
            iSurgeon.surgeon$dispatch("-1280587830", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3759e1 = z10;
        }
    }

    public static void h3(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-41296200")) {
            iSurgeon.surgeon$dispatch("-41296200", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            R = copyOnWriteArrayList;
        } catch (Exception e10) {
            ALog.d("awcn.AwcnConfig", "[setSocketBoostHost] error", null, e10, new Object[0]);
        }
    }

    public static List<String> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1311880028") ? (List) iSurgeon.surgeon$dispatch("-1311880028", new Object[0]) : Q;
    }

    public static boolean i0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-284262885")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-284262885", new Object[0])).booleanValue();
        }
        return f3780l1 > 0;
    }

    public static boolean i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "612834168") ? ((Boolean) iSurgeon.surgeon$dispatch("612834168", new Object[0])).booleanValue() : f3808z;
    }

    public static void i2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-7673869")) {
            iSurgeon.surgeon$dispatch("-7673869", new Object[]{Boolean.valueOf(z10)});
        }
    }

    public static void i3(ArrayList<String> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1422492211")) {
            iSurgeon.surgeon$dispatch("-1422492211", new Object[]{arrayList});
        } else if (f3767h0.isEmpty()) {
            f3767h0.addAll(arrayList);
            ALog.f("awcn.AwcnConfig", "setSpdySessionReuseHostDefault", null, "hosts", arrayList);
        }
    }

    public static List<String> j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1797166422") ? (List) iSurgeon.surgeon$dispatch("1797166422", new Object[0]) : f3791q0;
    }

    public static boolean j0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1532364786") ? ((Boolean) iSurgeon.surgeon$dispatch("-1532364786", new Object[0])).booleanValue() : f3787o0;
    }

    public static boolean j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1940855400") ? ((Boolean) iSurgeon.surgeon$dispatch("-1940855400", new Object[0])).booleanValue() : f3753c1;
    }

    public static void j2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "919509810")) {
            iSurgeon.surgeon$dispatch("919509810", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3761f0 = z10;
        }
    }

    public static void j3(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1730614351")) {
            iSurgeon.surgeon$dispatch("-1730614351", new Object[]{Boolean.valueOf(z10)});
        }
    }

    public static long k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1636467621")) {
            return ((Long) iSurgeon.surgeon$dispatch("1636467621", new Object[0])).longValue();
        }
        try {
            long j10 = u3.a.f16341v;
            if (j10 > 0) {
                return j10;
            }
            ConcurrentHashMap<String, List<String>> concurrentHashMap = M0;
            if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                List<String> list = M0.get("ping");
                if (list == null) {
                    return N0;
                }
                N0 = Long.parseLong(list.get(0));
                return N0;
            }
            return N0;
        } catch (Throwable th2) {
            ALog.d("awcn.AwcnConfig", "[getFullLowLatencyPingTime] error", null, th2, new Object[0]);
            N0 = 200L;
        }
    }

    public static boolean k0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-441162280") ? ((Boolean) iSurgeon.surgeon$dispatch("-441162280", new Object[0])).booleanValue() : f3759e1;
    }

    public static boolean k1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "116018408")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("116018408", new Object[0])).booleanValue();
        }
        return M || !v();
    }

    public static void k2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "102892785")) {
            iSurgeon.surgeon$dispatch("102892785", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3764g0 = z10;
        }
    }

    public static void k3(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416021571")) {
            iSurgeon.surgeon$dispatch("1416021571", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ALog.f("awcn.AwcnConfig", "setStandbySessionConfig", null, "config", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            boolean zHas = jSONObject.has("maxRetryPerHour");
            String string = CodeInputView.EMPTY_TEXT;
            String string2 = zHas ? jSONObject.getString("maxRetryPerHour") : CodeInputView.EMPTY_TEXT;
            if (TextUtils.isEmpty(string2)) {
                Y0 = Integer.parseInt(string2);
            }
            String string3 = jSONObject.has("switchIntervalForCon") ? jSONObject.getString("switchIntervalForCon") : CodeInputView.EMPTY_TEXT;
            if (TextUtils.isEmpty(string3)) {
                X0 = Integer.parseInt(string3);
            }
            String string4 = jSONObject.has("timeoutCheck") ? jSONObject.getString("timeoutCheck") : CodeInputView.EMPTY_TEXT;
            if (TextUtils.isEmpty(string4)) {
                V0 = Integer.parseInt(string4);
            }
            String string5 = jSONObject.has("connectTimeout") ? jSONObject.getString("connectTimeout") : CodeInputView.EMPTY_TEXT;
            if (TextUtils.isEmpty(string5)) {
                W0 = Integer.parseInt(string5);
            }
            if (jSONObject.has("receivePacketTimeout")) {
                string = jSONObject.getString("receivePacketTimeout");
            }
            if (TextUtils.isEmpty(string)) {
                U0 = Integer.parseInt(string);
            }
        } catch (Exception e10) {
            ALog.d("awcn.AwcnConfig", "[setStandbySessionConfig] error", null, e10, new Object[0]);
        }
    }

    public static int l(u3.i iVar) {
        c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-505331822")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-505331822", new Object[]{iVar})).intValue();
        }
        if (f3783m1 == null || (cVar = (c) f3783m1.get(SessionCenter.getUnionHostAndPath(iVar))) == null) {
            return -1;
        }
        return cVar.f3812a;
    }

    public static boolean l0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-108377828") ? ((Boolean) iSurgeon.surgeon$dispatch("-108377828", new Object[0])).booleanValue() : f3761f0;
    }

    public static boolean l1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1315194870") ? ((Boolean) iSurgeon.surgeon$dispatch("-1315194870", new Object[0])).booleanValue() : f3788p;
    }

    public static void l2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1890895539")) {
            iSurgeon.surgeon$dispatch("-1890895539", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            G = copyOnWriteArrayList;
        } catch (Exception e10) {
            ALog.d("awcn.AwcnConfig", "[setHarmonyWhiteList] error", null, e10, new Object[0]);
        }
    }

    public static void l3(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1361483012")) {
            iSurgeon.surgeon$dispatch("-1361483012", new Object[]{Boolean.valueOf(z10)});
        } else {
            S0 = z10;
        }
    }

    public static int m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-287714391") ? ((Integer) iSurgeon.surgeon$dispatch("-287714391", new Object[0])).intValue() : W0;
    }

    public static boolean m0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1208435503") ? ((Boolean) iSurgeon.surgeon$dispatch("-1208435503", new Object[0])).booleanValue() : f3764g0;
    }

    public static boolean m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1966765527") ? ((Boolean) iSurgeon.surgeon$dispatch("1966765527", new Object[0])).booleanValue() : L;
    }

    public static void m2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-202066593")) {
            iSurgeon.surgeon$dispatch("-202066593", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3754d = z10;
        }
    }

    public static void m3(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2018933242")) {
            iSurgeon.surgeon$dispatch("-2018933242", new Object[]{Boolean.valueOf(z10)});
        } else {
            T0 = z10;
        }
    }

    public static int n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "685356083") ? ((Integer) iSurgeon.surgeon$dispatch("685356083", new Object[0])).intValue() : Y0;
    }

    public static boolean n0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1099107933") ? ((Boolean) iSurgeon.surgeon$dispatch("-1099107933", new Object[0])).booleanValue() : f3754d;
    }

    public static boolean n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-317872411") ? ((Boolean) iSurgeon.surgeon$dispatch("-317872411", new Object[0])).booleanValue() : f3757e;
    }

    public static void n2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-741002532")) {
            iSurgeon.surgeon$dispatch("-741002532", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            A = copyOnWriteArrayList;
        } catch (Exception e10) {
            ALog.d("awcn.AwcnConfig", "[setHttp3BlackList] error", null, e10, new Object[0]);
        }
    }

    public static void n3(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "14381482")) {
            iSurgeon.surgeon$dispatch("14381482", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3808z = z10;
        }
    }

    public static int o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1584242486") ? ((Integer) iSurgeon.surgeon$dispatch("-1584242486", new Object[0])).intValue() : U0;
    }

    public static boolean o0(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-766649687")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-766649687", new Object[]{str})).booleanValue();
        }
        if (TextUtils.isEmpty(str) || (copyOnWriteArrayList = A) == null) {
            return false;
        }
        return copyOnWriteArrayList.contains(str);
    }

    public static boolean o1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-570200525") ? ((Boolean) iSurgeon.surgeon$dispatch("-570200525", new Object[0])).booleanValue() : N;
    }

    public static void o2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1653016324")) {
            iSurgeon.surgeon$dispatch("-1653016324", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3796t = z10;
            ALog.e("awcn.AwcnConfig", "[setHttp3Enable]", null, "enable", Boolean.valueOf(z10));
        }
    }

    public static void o3(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "352132278")) {
            iSurgeon.surgeon$dispatch("352132278", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3753c1 = z10;
        }
    }

    public static int p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1983767698") ? ((Integer) iSurgeon.surgeon$dispatch("-1983767698", new Object[0])).intValue() : X0;
    }

    public static boolean p0(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2062892609")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2062892609", new Object[]{str})).booleanValue();
        }
        if (TextUtils.isEmpty(str) || (copyOnWriteArrayList = B) == null) {
            return false;
        }
        return copyOnWriteArrayList.contains(str);
    }

    public static boolean p1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1457927595") ? ((Boolean) iSurgeon.surgeon$dispatch("-1457927595", new Object[0])).booleanValue() : f3776k0;
    }

    public static void p2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2037245454")) {
            iSurgeon.surgeon$dispatch("-2037245454", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            B = copyOnWriteArrayList;
        } catch (Exception e10) {
            ALog.d("awcn.AwcnConfig", "[setHttp3WhiteList] error", null, e10, new Object[0]);
        }
    }

    public static void p3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1557647484")) {
            iSurgeon.surgeon$dispatch("-1557647484", new Object[]{Boolean.TRUE});
        } else {
            f3788p = true;
        }
    }

    public static int q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-223175527") ? ((Integer) iSurgeon.surgeon$dispatch("-223175527", new Object[0])).intValue() : V0;
    }

    public static boolean q0() {
        Boolean bool;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1228774246")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1228774246", new Object[0])).booleanValue();
        }
        boolean z10 = f3796t && (((bool = u3.a.f16326g) != null && bool.booleanValue()) || f3800v);
        boolean z11 = NetworkStatusHelper.f3968a;
        if (!anet.channel.status.b.f3981j || !f3798u) {
            return z10;
        }
        ALog.e("awcn.AwcnConfig", "vpn isHttp3Enable return.", null, "forceDisableH3", Boolean.valueOf(f3798u));
        return false;
    }

    public static boolean q1(String str) {
        List<String> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-843058017")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-843058017", new Object[]{str})).booleanValue();
        }
        ConcurrentHashMap<String, List<String>> concurrentHashMap = M0;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-718084307")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("-718084307", new Object[]{str, concurrentHashMap, "url"})).booleanValue();
        }
        if (str != null && !TextUtils.isEmpty(str) && concurrentHashMap != null && (list = concurrentHashMap.get("url")) != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (str.startsWith(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void q2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1489772308")) {
            iSurgeon.surgeon$dispatch("1489772308", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            D = copyOnWriteArrayList;
        } catch (Exception e10) {
            ALog.d("awcn.AwcnConfig", "[setHttpDetectWhiteList] error", null, e10, new Object[0]);
        }
    }

    public static void q3(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-580134185")) {
            iSurgeon.surgeon$dispatch("-580134185", new Object[]{Boolean.valueOf(z10)});
        } else {
            L = z10;
        }
    }

    public static int r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2061379393") ? ((Integer) iSurgeon.surgeon$dispatch("2061379393", new Object[0])).intValue() : f3802w;
    }

    public static boolean r0() {
        Boolean bool;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "686331938")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("686331938", new Object[0])).booleanValue();
        }
        return f3796t && (((bool = u3.a.f16326g) != null && bool.booleanValue()) || f3800v);
    }

    public static boolean r1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-22068331")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-22068331", new Object[0])).booleanValue();
        }
        return false;
    }

    public static void r2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1507672015")) {
            iSurgeon.surgeon$dispatch("-1507672015", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
        } catch (Exception e10) {
            ALog.d("awcn.AwcnConfig", "[setHttpDnsNotifyWhiteList] error", null, e10, new Object[0]);
        }
    }

    public static void r3(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460156195")) {
            iSurgeon.surgeon$dispatch("-1460156195", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3757e = z10;
        }
    }

    public static void s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1084021805")) {
            iSurgeon.surgeon$dispatch("-1084021805", new Object[]{Boolean.TRUE});
        } else {
            f3800v = true;
            ALog.e("awcn.AwcnConfig", "[ignoreXquicAB]", null, "isIgnore", Boolean.TRUE);
        }
    }

    public static boolean s0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "767003175") ? ((Boolean) iSurgeon.surgeon$dispatch("767003175", new Object[0])).booleanValue() : f3785n0;
    }

    public static boolean s1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1340617423") ? ((Boolean) iSurgeon.surgeon$dispatch("1340617423", new Object[0])).booleanValue() : E0;
    }

    public static void s2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1699078294")) {
            iSurgeon.surgeon$dispatch("1699078294", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3751c = z10;
        }
    }

    public static void s3(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "62340731")) {
            iSurgeon.surgeon$dispatch("62340731", new Object[]{Boolean.valueOf(z10)});
        } else {
            N = z10;
        }
    }

    public static void t(Context context) {
        Boolean boolH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "119865844")) {
            iSurgeon.surgeon$dispatch("119865844", new Object[]{context});
            return;
        }
        if (H.compareAndSet(false, true)) {
            try {
                if (Log.isLoggable("awcn_useSysLogPrint", 2)) {
                    E0 = true;
                    ALog.f("awcn.AwcnConfig", "useSysLogPrint is true", null, new Object[0]);
                }
            } catch (Throwable unused) {
            }
            boolean z10 = f3805x0;
            f3786o = z10;
            f3784n = z10;
            ALog.f("awcn.AwcnConfig", "awcnconfig init", null, "isLaunchOptimized", Boolean.valueOf(z10));
            l2(u3.p.a(context).getString("multi_path_harmony_white_list", "[\"2.0.0\",\"3.0.0\"]"));
            Boolean boolH2 = u3.a.h("network_bssid_remove");
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            if (defaultSharedPreferences.contains("amdc_protocol_degraded")) {
                C = defaultSharedPreferences.getBoolean("amdc_protocol_degraded", true);
            }
            try {
                boolH = u3.a.h("network_strategy_update");
                boolH.getClass();
                ALog.e("awcn.Utils", "[isABGlobalFeatureOpened]", null, "featureName", "network_strategy_update", AHEScrollableLayout.MSG_PROPERTY_status, boolH);
            } catch (Throwable unused2) {
                ALog.e("awcn.Utils", "ABGlobal get error", null, new Object[0]);
                boolH = null;
            }
            if (boolH != null) {
                M = boolH.booleanValue();
            }
            if (boolH2 != null && boolH2.booleanValue()) {
                W = true;
            }
            f3752c0 = defaultSharedPreferences.getBoolean("amdc_request_optimize", true);
            f3755d0 = defaultSharedPreferences.getBoolean("amdc_request_optv2", false);
            O = defaultSharedPreferences.getBoolean("network_okhttp_enable", true);
            f3758e0 = defaultSharedPreferences.getBoolean("amdc_net_detect_switch", true);
            defaultSharedPreferences.getBoolean("h3_detect_opt_v2", false);
            f3761f0 = defaultSharedPreferences.getBoolean("h3_heartbeat_opt", false);
            f3764g0 = defaultSharedPreferences.getBoolean("h3_ip_sort_opt", true);
            defaultSharedPreferences.getBoolean("spdy_session_reuse_opt", false);
            defaultSharedPreferences.getBoolean("amdc_net_detect_sort_switch", true);
            f3770i0 = defaultSharedPreferences.getBoolean("amdc_v7_switch2", true);
            f3773j0 = defaultSharedPreferences.getBoolean("okhttp_sdk_enable", true);
            f3776k0 = defaultSharedPreferences.getBoolean("union_host_path_enable", true);
            f3779l0 = defaultSharedPreferences.getBoolean("network_addon_headers_enable", true);
            f3782m0 = defaultSharedPreferences.getBoolean("async_ab_data_enable", false);
            f3787o0 = defaultSharedPreferences.getBoolean("network_h2_cdn_enable", true);
            ALog.e("awcn.AwcnConfig", "init config,network_h2_cdn_enable:" + f3787o0, null, new Object[0]);
            f3789p0 = defaultSharedPreferences.getBoolean("network_phase_time_switch_key", true);
            f3793r0 = defaultSharedPreferences.getBoolean("network_detect_sorted_key", false);
            f3795s0 = defaultSharedPreferences.getBoolean("network_conn_fail_opt2", true);
            f3807y0 = defaultSharedPreferences.getBoolean("amdc_secdata_enable", true);
            f3801v0 = defaultSharedPreferences.getBoolean("amdc_request_cnt_opt", true);
            f3809z0 = defaultSharedPreferences.getBoolean("network_preset_ip_enable", true);
            A0 = defaultSharedPreferences.getBoolean("network_cname_opt_enable", true);
            B0 = defaultSharedPreferences.getBoolean("network_vpn_opt_enable", true);
            C0 = defaultSharedPreferences.getBoolean("network_longlink_retry_opt", true);
            D0 = defaultSharedPreferences.getBoolean("network_session_info_opt", false);
            if (defaultSharedPreferences.contains("detect_enable_tnet_detect")) {
                F0 = defaultSharedPreferences.getBoolean("detect_enable_tnet_detect", false);
            }
            if (defaultSharedPreferences.contains("network_disable_vpn_h3")) {
                f3798u = defaultSharedPreferences.getBoolean("network_disable_vpn_h3", false);
            }
            if (defaultSharedPreferences.contains("network_amdc_use_okhttp2")) {
                Q0 = defaultSharedPreferences.getBoolean("network_amdc_use_okhttp2", false);
                ALog.f("awcn.AwcnConfig", "init config,network_amdc_use_okhttp2:" + Q0, null, new Object[0]);
            }
            if (defaultSharedPreferences.contains("network_app_init_amdc2")) {
                R0 = defaultSharedPreferences.getBoolean("network_app_init_amdc2", false);
                ALog.f("awcn.AwcnConfig", "init config,network_app_init_amdc2:" + R0, null, new Object[0]);
            }
            if (defaultSharedPreferences.contains("network_standby_session_enable")) {
                S0 = defaultSharedPreferences.getBoolean("network_standby_session_enable", false);
                ALog.f("awcn.AwcnConfig", "init config,network_standby_session_enable:" + S0, null, new Object[0]);
            }
            if (defaultSharedPreferences.contains("network_standby_session_req_enable")) {
                T0 = defaultSharedPreferences.getBoolean("network_standby_session_req_enable", false);
                ALog.f("awcn.AwcnConfig", "init config,network_standby_session_req_enable:" + T0, null, new Object[0]);
            }
            if (defaultSharedPreferences.contains("network_detect_executor_opt")) {
                Z0 = defaultSharedPreferences.getBoolean("network_detect_executor_opt", false);
                ALog.f("awcn.AwcnConfig", "init config,network_detect_executor_opt:" + Z0, null, new Object[0]);
            }
            if (defaultSharedPreferences.contains("network_session_error_close")) {
                f3747a1 = defaultSharedPreferences.getBoolean("network_session_error_close", false);
                ALog.f("awcn.AwcnConfig", "init config,network_session_error_close:" + f3747a1, null, new Object[0]);
            }
            if (defaultSharedPreferences.contains("network_standby_session_config")) {
                k3(defaultSharedPreferences.getString("network_standby_session_config", CodeInputView.EMPTY_TEXT));
            }
            if (defaultSharedPreferences.contains("network_cname_cdn_change")) {
                J0 = defaultSharedPreferences.getBoolean("network_cname_cdn_change", false);
                ALog.f("awcn.AwcnConfig", "init config,network_cname_cdn_change:" + J0, null, new Object[0]);
            }
            if (defaultSharedPreferences.contains("network_deprecated_session_close")) {
                K0 = defaultSharedPreferences.getBoolean("network_deprecated_session_close", false);
                ALog.f("awcn.AwcnConfig", "init config,network_deprecated_session_close:" + K0, null, new Object[0]);
            }
            if (defaultSharedPreferences.contains("enable_race_session")) {
                G0 = defaultSharedPreferences.getBoolean("enable_race_session", false);
                ALog.f("awcn.AwcnConfig", "init config,enable_race_session:" + G0, null, new Object[0]);
            }
            if (defaultSharedPreferences.contains("enable_race_2nd_session_major")) {
                H0 = defaultSharedPreferences.getBoolean("enable_race_2nd_session_major", false);
                ALog.f("awcn.AwcnConfig", "init config,enable_race_2nd_session_major:" + H0, null, new Object[0]);
            }
            if (defaultSharedPreferences.contains("race_session_config")) {
                anet.channel.session.j.m(defaultSharedPreferences.getString("race_session_config", CodeInputView.EMPTY_TEXT));
            }
            if (defaultSharedPreferences.contains("network_allow_net_full_low_latency_enable")) {
                O0 = defaultSharedPreferences.getBoolean("network_allow_net_full_low_latency_enable", false);
            }
            if (defaultSharedPreferences.contains("network_low_latency_url_white_list_key")) {
                y1(defaultSharedPreferences.getString("network_low_latency_url_white_list_key", null));
            }
            String string = defaultSharedPreferences.getString("network_longlink_retry_blacklist", CodeInputView.EMPTY_TEXT);
            if (!TextUtils.isEmpty(string)) {
                F2(string);
            }
            String string2 = defaultSharedPreferences.getString("network_strategy_valid_time", CodeInputView.EMPTY_TEXT);
            if (!TextUtils.isEmpty(string2)) {
                try {
                    anet.channel.strategy.r.k(Long.parseLong(string2));
                } catch (Throwable unused3) {
                }
            }
            P1(defaultSharedPreferences.getString("network_conn_fail_opt_code_list", CodeInputView.EMPTY_TEXT));
            if (defaultSharedPreferences.contains("network_enable_request_priority")) {
                L0 = defaultSharedPreferences.getBoolean("network_enable_request_priority", false);
                ALog.f("awcn.AwcnConfig", "init config,network_enable_request_priority:" + L0, null, new Object[0]);
            }
            if (defaultSharedPreferences.contains("network_local_strategy_trans_opt")) {
                f3750b1 = defaultSharedPreferences.getBoolean("network_local_strategy_trans_opt", false);
                ALog.f("awcn.AwcnConfig", "init config,network_local_strategy_trans_opt:" + f3750b1, null, new Object[0]);
            }
            if (defaultSharedPreferences.contains("network_strategy_orange_version_fetch")) {
                f3753c1 = defaultSharedPreferences.getBoolean("network_strategy_orange_version_fetch", false);
                ALog.f("awcn.AwcnConfig", "init config,network_strategy_orange_version_fetch:" + f3753c1, null, new Object[0]);
            }
            if (defaultSharedPreferences.contains("network_service_channel_process_opt")) {
                f3756d1 = defaultSharedPreferences.getBoolean("network_service_channel_process_opt", false);
                ALog.f("awcn.AwcnConfig", "init config,network_service_channel_process_opt:" + f3756d1, null, new Object[0]);
            }
            if (defaultSharedPreferences.contains("network_h2_cdn_use_tnet_h2s")) {
                f3759e1 = defaultSharedPreferences.getBoolean("network_h2_cdn_use_tnet_h2s", false);
                ALog.f("awcn.AwcnConfig", "init config,network_h2_cdn_use_tnet_h2s:" + f3759e1, null, new Object[0]);
            }
            if (defaultSharedPreferences.contains("network_amdc_first_req_merge_opt")) {
                f3762f1 = defaultSharedPreferences.getBoolean("network_amdc_first_req_merge_opt", false);
                ALog.f("awcn.AwcnConfig", "init config,network_amdc_first_req_merge_opt:" + f3762f1, null, new Object[0]);
            }
            if (defaultSharedPreferences.contains("req_fast_timeout_opt")) {
                f3765g1 = defaultSharedPreferences.getBoolean("req_fast_timeout_opt", false);
            }
            if (defaultSharedPreferences.contains("req_fast_timeout_opt_configs")) {
                String string3 = defaultSharedPreferences.getString("req_fast_timeout_opt_configs", CodeInputView.EMPTY_TEXT);
                if (!TextUtils.isEmpty(string3)) {
                    b3(string3);
                }
            }
            if (defaultSharedPreferences.contains("network_probe_connectivity_enable")) {
                f3768h1 = defaultSharedPreferences.getBoolean("network_probe_connectivity_enable", false);
            }
            if (defaultSharedPreferences.contains("network_race_session_ucb")) {
                f3777k1 = defaultSharedPreferences.getBoolean("network_race_session_ucb", false);
                ALog.f("awcn.AwcnConfig", "init config,network_race_session_ucb:" + f3777k1, null, new Object[0]);
            }
            if (defaultSharedPreferences.contains("network_fail_h3_strategy_remove")) {
                f2(defaultSharedPreferences.getString("network_fail_h3_strategy_remove", null));
                ALog.f("awcn.AwcnConfig", "init config,network_fail_h3_strategy_remove:" + f3780l1, null, new Object[0]);
            }
            if (z10) {
                t3.b.g(new a(context));
            } else {
                b(context);
            }
        }
    }

    public static boolean t0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-946446800")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-946446800", new Object[0])).booleanValue();
        }
        return true;
    }

    public static boolean t1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1107395420") ? ((Boolean) iSurgeon.surgeon$dispatch("1107395420", new Object[0])).booleanValue() : B0;
    }

    public static void t2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-640193975")) {
            iSurgeon.surgeon$dispatch("-640193975", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3760f = z10;
        }
    }

    public static void t3(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "967163373")) {
            iSurgeon.surgeon$dispatch("967163373", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3776k0 = z10;
        }
    }

    public static boolean u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "380067007")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("380067007", new Object[0])).booleanValue();
        }
        return false;
    }

    public static boolean u0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1579337528") ? ((Boolean) iSurgeon.surgeon$dispatch("1579337528", new Object[0])).booleanValue() : f3751c;
    }

    public static void u1(String str) {
        String string;
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-518649425")) {
            iSurgeon.surgeon$dispatch("-518649425", new Object[]{str});
            return;
        }
        if (!g.o() || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            int i11 = 0;
            while (i11 < length) {
                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                if (jSONObject.has("host")) {
                    try {
                        string = jSONObject.getString("host");
                    } catch (Exception e10) {
                        e = e10;
                        ALog.d("awcn.AwcnConfig", "[registerPresetSessions]", null, e, new Object[i10]);
                        return;
                    }
                } else {
                    string = CodeInputView.EMPTY_TEXT;
                }
                if (!s3.b.a(string)) {
                    return;
                }
                String string2 = jSONObject.has("protocol") ? jSONObject.getString("protocol") : null;
                if (string2 != null) {
                    String string3 = jSONObject.has("rtt") ? jSONObject.getString("rtt") : null;
                    String string4 = jSONObject.has("publickey") ? jSONObject.getString("publickey") : null;
                    String string5 = jSONObject.has("mappingHost") ? jSONObject.getString("mappingHost") : null;
                    if (string5 != null) {
                        anet.channel.strategy.s.c().g(string, string5, ConnProtocol.valueOf(string2, string3, string4));
                    } else {
                        anet.channel.strategy.s.c().f(string, ConnProtocol.valueOf(string2, string3, string4));
                    }
                    if (jSONObject.has("isKeepAlive") && jSONObject.getBoolean("isKeepAlive")) {
                        SessionCenter.getInstance().registerSessionInfo(o.a(string));
                    }
                }
                i11++;
                i10 = 0;
            }
        } catch (Exception e11) {
            e = e11;
            i10 = 0;
        }
    }

    public static void u2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1200398024")) {
            iSurgeon.surgeon$dispatch("-1200398024", new Object[]{Boolean.valueOf(z10)});
        } else {
            K = z10;
        }
    }

    public static void u3(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "528207474")) {
            iSurgeon.surgeon$dispatch("528207474", new Object[]{Boolean.valueOf(z10)});
        } else {
            B0 = z10;
        }
    }

    public static boolean v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1156453907") ? ((Boolean) iSurgeon.surgeon$dispatch("-1156453907", new Object[0])).booleanValue() : C;
    }

    public static boolean v0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1625676507") ? ((Boolean) iSurgeon.surgeon$dispatch("-1625676507", new Object[0])).booleanValue() : f3760f;
    }

    public static void v1(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1864337858")) {
            iSurgeon.surgeon$dispatch("-1864337858", new Object[]{Integer.valueOf(i10)});
            return;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        if (i10 > 600000) {
            i10 = 600000;
        }
        f3794s = i10;
    }

    public static void v2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1558039207")) {
            iSurgeon.surgeon$dispatch("1558039207", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3769i = z10;
        }
    }

    public static void v3(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1530553473")) {
            iSurgeon.surgeon$dispatch("1530553473", new Object[]{Integer.valueOf(i10)});
        } else {
            if (i10 < 0) {
                return;
            }
            f3802w = i10;
        }
    }

    public static boolean w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "277772411") ? ((Boolean) iSurgeon.surgeon$dispatch("277772411", new Object[0])).booleanValue() : f3748b;
    }

    public static boolean w0(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-559482138") ? ((Boolean) iSurgeon.surgeon$dispatch("-559482138", new Object[]{Integer.valueOf(i10)})).booleanValue() : f3797t0.contains(Integer.valueOf(i10));
    }

    public static void w1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2059447219")) {
            iSurgeon.surgeon$dispatch("2059447219", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3748b = z10;
        }
    }

    public static void w2(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1067522218")) {
            iSurgeon.surgeon$dispatch("-1067522218", new Object[]{Long.valueOf(j10)});
        } else {
            f3763g = j10;
        }
    }

    public static boolean x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2040399733") ? ((Boolean) iSurgeon.surgeon$dispatch("2040399733", new Object[0])).booleanValue() : f3779l0;
    }

    public static boolean x0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1844631586")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1844631586", new Object[]{str})).booleanValue();
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = G;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return false;
        }
        return G.contains(str) || G.contains("*");
    }

    public static void x1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1702526201")) {
            iSurgeon.surgeon$dispatch("1702526201", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3779l0 = z10;
        }
    }

    public static void x2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1772410243")) {
            iSurgeon.surgeon$dispatch("-1772410243", new Object[]{Boolean.valueOf(z10)});
        } else {
            I = z10;
        }
    }

    public static boolean y(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "981812507")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("981812507", new Object[]{str})).booleanValue();
        }
        if (Y == null || TextUtils.isEmpty(str)) {
            return false;
        }
        if (Y.contains("*")) {
            return true;
        }
        return Y.contains(str);
    }

    public static boolean y0(u3.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1449385086")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1449385086", new Object[]{iVar})).booleanValue();
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = f3799u0;
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            for (String str : f3799u0) {
                String str2 = iVar.f16357c;
                if (str2 != null && str2.startsWith(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void y1(String str) {
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1228112950")) {
            iSurgeon.surgeon$dispatch("1228112950", new Object[]{str});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-25445743")) {
            concurrentHashMap = (ConcurrentHashMap) iSurgeon2.surgeon$dispatch("-25445743", new Object[]{str});
        } else if (TextUtils.isEmpty(str)) {
            concurrentHashMap = null;
        } else {
            ConcurrentHashMap<String, List<String>> concurrentHashMap2 = new ConcurrentHashMap<>();
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject.get(next);
                    try {
                        if ("*".equals(obj)) {
                            concurrentHashMap2.put(next, P0);
                        } else if (obj instanceof JSONArray) {
                            JSONArray jSONArray = (JSONArray) obj;
                            int length = jSONArray.length();
                            ArrayList arrayList = new ArrayList(length);
                            for (int i10 = 0; i10 < length; i10++) {
                                Object obj2 = jSONArray.get(i10);
                                if (obj2 instanceof String) {
                                    arrayList.add((String) obj2);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                concurrentHashMap2.put(next, arrayList);
                            }
                        }
                    } catch (JSONException unused) {
                    }
                }
            } catch (JSONException e10) {
                ALog.d("awcn.AwcnConfig", "setArrayListAllMatch failed", null, e10, new Object[0]);
            }
            concurrentHashMap = concurrentHashMap2;
        }
        M0 = concurrentHashMap;
    }

    public static void y2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1667256698")) {
            iSurgeon.surgeon$dispatch("1667256698", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3766h = z10;
        }
    }

    public static boolean z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-177311891") ? ((Boolean) iSurgeon.surgeon$dispatch("-177311891", new Object[0])).booleanValue() : f3778l;
    }

    public static boolean z0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1952547840")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1952547840", new Object[]{str})).booleanValue();
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = u3.a.f16327h;
        if ((copyOnWriteArrayList != null && (copyOnWriteArrayList.contains("*") || u3.a.f16327h.contains(str))) || r3.g.f().e().contains(str)) {
            return true;
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList2 = P;
        if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.size() <= 0) {
            return false;
        }
        return P.contains(str) || P.contains("*");
    }

    public static void z1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-169221248")) {
            iSurgeon.surgeon$dispatch("-169221248", new Object[]{Boolean.valueOf(z10)});
        } else {
            O0 = z10;
        }
    }

    public static void z2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-232314298")) {
            iSurgeon.surgeon$dispatch("-232314298", new Object[]{Boolean.valueOf(z10)});
        } else {
            f3775k = z10;
        }
    }
}
