package wt;

import androidx.appcompat.app.p;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import dh0.o;
import java.util.Map;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f72463a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f72464b = 8000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f72465c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f72466d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f72467e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f72468f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f72469g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f72470h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static double f72471i = 1.0d;

    static {
        o.f51336b.b(new tq0.e(1));
    }

    public static void a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1042187662")) {
            iSurgeon.surgeon$dispatch("-1042187662", new Object[]{str, map});
            return;
        }
        d dVar = f72463a;
        if (map != null) {
            String str2 = (String) map.get("removeProviderWhenNoHasMore");
            boolean z12 = str2 == null ? true : Boolean.parseBoolean(str2);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-490530190")) {
                iSurgeon2.surgeon$dispatch("-490530190", new Object[]{dVar, Boolean.valueOf(z12)});
            } else {
                f72466d = z12;
            }
            e eVar = e.f72472d;
            ISurgeon iSurgeon3 = $surgeonFlag;
            eVar.j("removeProviderWhenNoHasMore", InstrumentAPI.support(iSurgeon3, "1803967642") ? ((Boolean) iSurgeon3.surgeon$dispatch("1803967642", new Object[]{dVar})).booleanValue() : f72466d);
        }
        if (map != null) {
            String str3 = (String) map.get("retryWhenMeasureError");
            boolean z13 = str3 == null ? true : Boolean.parseBoolean(str3);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-407634945")) {
                iSurgeon4.surgeon$dispatch("-407634945", new Object[]{dVar, Boolean.valueOf(z13)});
            } else {
                f72467e = z13;
            }
            e.f72472d.j("retryWhenMeasureError", dVar.j());
        }
        if (map != null) {
            String str4 = (String) map.get("enableScrollTracker");
            boolean z14 = str4 == null ? true : Boolean.parseBoolean(str4);
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "324586363")) {
                iSurgeon5.surgeon$dispatch("324586363", new Object[]{dVar, Boolean.valueOf(z14)});
            } else {
                f72468f = z14;
            }
            e.f72472d.j("enableScrollTracker", dVar.h());
        }
        if (map != null) {
            String str5 = (String) map.get("closeGapStrategy_V2");
            boolean z15 = str5 == null ? true : Boolean.parseBoolean(str5);
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "2111107772")) {
                iSurgeon6.surgeon$dispatch("2111107772", new Object[]{dVar, Boolean.valueOf(z15)});
            } else {
                f72465c = z15;
            }
            e.f72472d.j("closeGapStrategy_V2", dVar.e());
        }
        if (map != null) {
            try {
                String str6 = (String) map.get("sampleParse");
                f72471i = str6 == null ? 1.0d : Double.parseDouble(str6);
                Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
            }
        }
    }

    public static void b(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-712421901")) {
            iSurgeon.surgeon$dispatch("-712421901", new Object[]{str, map});
            return;
        }
        if (map != null) {
            d dVar = f72463a;
            String str2 = (String) map.get("enable_search_touch_hold_optimize");
            boolean z12 = str2 == null ? true : Boolean.parseBoolean(str2);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "676897045")) {
                iSurgeon2.surgeon$dispatch("676897045", new Object[]{dVar, Boolean.valueOf(z12)});
            } else {
                f72470h = z12;
            }
            e.f72472d.j("enable_search_touch_hold_optimize", dVar.i());
        }
    }

    public static void c() {
        Throwable th2;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-657802099")) {
            iSurgeon.surgeon$dispatch("-657802099", new Object[0]);
            return;
        }
        d dVar = f72463a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "261366767")) {
            iSurgeon2.surgeon$dispatch("261366767", new Object[]{dVar});
            return;
        }
        f72464b = e.f72472d.e("snapshotCompensateSpTime", 8000L);
        if (h.f72475a.c()) {
            StringBuilder sb2 = new StringBuilder("AncSPMonitor-->: ");
            sb2.append("Snapshot Orange Local config: snapshotANCAddition:   compensateSpTime:" + dVar.f() + ' ');
            System.out.println((Object) sb2.toString());
        }
        zg0.a.c("ae_android_ahe_switch", new b());
        zg0.a.c("ae_anc_android_config", new c());
        zg0.a.c("ae_search_config", new p());
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1035059916")) {
            zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-1035059916", new Object[]{dVar})).booleanValue();
        } else {
            try {
                zBooleanValue = (com.aidc.immortal.a.f8351a.getSharedPreferences("safemode_native", 0).getInt("frame_scroll_opt", 0) & 2) != 0;
                try {
                    Result.m197constructorimpl(l.f58020a);
                } catch (Throwable th3) {
                    th2 = th3;
                    Result.m197constructorimpl(kotlin.g.a(th2));
                }
            } catch (Throwable th4) {
                th2 = th4;
                zBooleanValue = false;
            }
        }
        f72469g = zBooleanValue;
    }

    public static void d(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1701719184")) {
            iSurgeon.surgeon$dispatch("-1701719184", new Object[]{str, map});
            return;
        }
        if (map != null) {
            d dVar = f72463a;
            String str2 = (String) map.get("snapshotSkipCountDown");
            long j12 = str2 == null ? 8000L : Long.parseLong(str2);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1144958524")) {
                iSurgeon2.surgeon$dispatch("1144958524", new Object[]{dVar, Long.valueOf(j12)});
            } else {
                f72464b = j12;
            }
            e.f72472d.m("snapshotCompensateSpTime", dVar.f());
        }
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "971727784") ? ((Boolean) iSurgeon.surgeon$dispatch("971727784", new Object[]{this})).booleanValue() : f72465c;
    }

    public final long f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1771846152") ? ((Long) iSurgeon.surgeon$dispatch("1771846152", new Object[]{this})).longValue() : f72464b;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "243291633") ? ((Boolean) iSurgeon.surgeon$dispatch("243291633", new Object[]{this})).booleanValue() : f72469g;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1245387377") ? ((Boolean) iSurgeon.surgeon$dispatch("1245387377", new Object[]{this})).booleanValue() : f72468f;
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1672818327") ? ((Boolean) iSurgeon.surgeon$dispatch("1672818327", new Object[]{this})).booleanValue() : f72470h;
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1470930029") ? ((Boolean) iSurgeon.surgeon$dispatch("1470930029", new Object[]{this})).booleanValue() : f72467e;
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1572379323")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1572379323", new Object[]{this})).booleanValue();
        }
        return f72471i > Math.random();
    }
}
