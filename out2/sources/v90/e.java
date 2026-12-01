package v90;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Handler;
import android.os.SystemClock;
import androidx.fragment.app.g0;
import ba0.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.safemode.startup.StartupContext;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.optimize.startup.abtest.LaunchScene;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.utils.u;
import com.aliexpress.turtle.base.util.TraceTime;
import com.ut.mini.UTAnalytics;
import dh0.p;
import dh0.q;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();

    @Nullable
    public static TraceTime.TimeRecord b;

    @Nullable
    public static TraceTime.TimeRecord c;

    @Nullable
    public static TraceTime.TimeRecord d;

    @Nullable
    public static TraceTime.TimeRecord e;

    @Nullable
    public static TraceTime.TimeRecord f;

    @Nullable
    public static TraceTime.TimeRecord g;

    public static void a(BaseInitApplication baseInitApplication, Handler handler, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1125236987")) {
            iSurgeon.surgeon$dispatch("1125236987", new Object[]{baseInitApplication, handler, Long.valueOf(j)});
        } else {
            a.i(baseInitApplication, handler, j);
        }
    }

    @NotNull
    public final TraceTime.TimeRecord b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "226008646")) {
            return (TraceTime.TimeRecord) iSurgeon.surgeon$dispatch("226008646", new Object[]{this});
        }
        if (f == null) {
            f = TraceTime.a("appCreateBeginLaunchStage");
        }
        TraceTime.TimeRecord timeRecord = f;
        i.c(timeRecord);
        return timeRecord;
    }

    @NotNull
    public final TraceTime.TimeRecord c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1357789147")) {
            return (TraceTime.TimeRecord) iSurgeon.surgeon$dispatch("1357789147", new Object[]{this});
        }
        if (g == null) {
            g = TraceTime.a("appCreateLaunchStage");
        }
        TraceTime.TimeRecord timeRecord = g;
        i.c(timeRecord);
        return timeRecord;
    }

    @NotNull
    public final TraceTime.TimeRecord d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "818428685")) {
            return (TraceTime.TimeRecord) iSurgeon.surgeon$dispatch("818428685", new Object[]{this});
        }
        if (e == null) {
            e = TraceTime.a("attachLaunchStage");
        }
        TraceTime.TimeRecord timeRecord = e;
        i.c(timeRecord);
        return timeRecord;
    }

    @NotNull
    public final TraceTime.TimeRecord e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "706704018")) {
            return (TraceTime.TimeRecord) iSurgeon.surgeon$dispatch("706704018", new Object[]{this});
        }
        if (b == null) {
            b = TraceTime.a("appAttach");
        }
        TraceTime.TimeRecord timeRecord = b;
        i.c(timeRecord);
        return timeRecord;
    }

    @NotNull
    public final TraceTime.TimeRecord f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1542135607")) {
            return (TraceTime.TimeRecord) iSurgeon.surgeon$dispatch("-1542135607", new Object[]{this});
        }
        if (c == null) {
            c = TraceTime.a("appCreate");
        }
        TraceTime.TimeRecord timeRecord = c;
        i.c(timeRecord);
        return timeRecord;
    }

    @NotNull
    public final TraceTime.TimeRecord g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "580051864")) {
            return (TraceTime.TimeRecord) iSurgeon.surgeon$dispatch("580051864", new Object[]{this});
        }
        if (d == null) {
            d = TraceTime.a("highPriorityStage");
        }
        TraceTime.TimeRecord timeRecord = d;
        i.c(timeRecord);
        return timeRecord;
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1959073466")) {
            iSurgeon.surgeon$dispatch("-1959073466", new Object[]{this});
            return;
        }
        ed0.g.a.b("isAHEOptimize", StartupAB.G().V() ? "1" : "0");
        q qVar = q.b;
        qVar.b(StartupAB.G().V() ? "1" : "0", "isAHEOptimize");
        qVar.b(p.h() ? "1" : "0", "isNewLaunch");
        j("highPriorityStage", d);
        j("attachLaunchStage", e);
        j("appCreateBeginLaunchStage", f);
        j("appCreateLaunchStage", g);
        AEApp aEApp = com.aidc.immortal.a.a;
        long applicationInitTime = g0.b(aEApp) ? aEApp.getApplicationInitTime() : 0L;
        qVar.b(Long.valueOf(applicationInitTime - android.taobao.windvane.connect.b.j), "forkProcessCost");
        qVar.c(applicationInitTime, SystemClock.uptimeMillis(), "application");
    }

    public final void i(@NotNull final BaseInitApplication baseInitApplication, @NotNull final Handler handler, final long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-738593342")) {
            iSurgeon.surgeon$dispatch("-738593342", new Object[]{this, baseInitApplication, handler, Long.valueOf(j)});
            return;
        }
        i.f(baseInitApplication, "context");
        i.f(handler, "mainHandler");
        if (u.a(baseInitApplication)) {
            UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("launchEndDuration", String.valueOf(SystemClock.uptimeMillis() - j));
            handler.postDelayed(new Runnable() { // from class: v90.d
                @Override // java.lang.Runnable
                public final void run() {
                    e.a(baseInitApplication, handler, j);
                }
            }, 1000L);
        }
    }

    public final void j(@NotNull String str, @Nullable TraceTime.TimeRecord timeRecord) {
        long start;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "13398516")) {
            iSurgeon.surgeon$dispatch("13398516", new Object[]{this, str, timeRecord});
            return;
        }
        q qVar = q.b;
        ISurgeon iSurgeon2 = $surgeonFlag;
        long end = 0;
        if (InstrumentAPI.support(iSurgeon2, "1180929814")) {
            start = ((Long) iSurgeon2.surgeon$dispatch("1180929814", new Object[]{this, timeRecord})).longValue();
        } else {
            start = timeRecord != null ? timeRecord.getStart() : 0L;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1525192061")) {
            end = ((Long) iSurgeon3.surgeon$dispatch("1525192061", new Object[]{this, timeRecord})).longValue();
        } else if (timeRecord != null) {
            end = timeRecord.getEnd();
        }
        qVar.c(start, end, str);
    }

    public final void k(@NotNull BaseInitApplication baseInitApplication, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1257631969")) {
            iSurgeon.surgeon$dispatch("1257631969", new Object[]{this, baseInitApplication, Long.valueOf(j)});
            return;
        }
        i.f(baseInitApplication, "context");
        if (u.a(baseInitApplication)) {
            try {
                HashMap map = new HashMap();
                map.put("newGenerator", String.valueOf(p.h()));
                map.put("isMainProcess", String.valueOf(u.a(com.aidc.immortal.a.a)));
                map.put("launchCost", String.valueOf(SystemClock.uptimeMillis() - j));
                StartupContext startupContextJ = kv.f.a.j();
                if (startupContextJ != null) {
                    map.put("whyLaunch", startupContextJ.toString());
                    map.put("isColdStart", startupContextJ.isLaunchFromActivity() ? "1" : "0");
                    Intent intent = startupContextJ.intent;
                    if (intent != null && intent.getComponent() != null) {
                        ComponentName component = startupContextJ.intent.getComponent();
                        i.c(component);
                        map.put("targetActivity", component.getClassName());
                    }
                }
                map.put("isOpenMainActivity", String.valueOf(m.a.b(startupContextJ)));
                map.put("isSystemDarkMode", dh0.f.i() ? "1" : "0");
                ke.i.u("Application_Launch_Cost", map);
                LaunchScene launchSceneF = com.aliexpress.app.optimize.startup.abtest.d.a.f();
                if (launchSceneF != null) {
                    UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("_launchScene", launchSceneF.getLaunchIdentify());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
