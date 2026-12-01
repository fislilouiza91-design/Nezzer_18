package v90;

import aa0.a1;
import aa0.n;
import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import android.util.Property;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.safemode.startup.StartupContext;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.utils.t;
import com.aliexpress.service.utils.u;
import com.google.android.play.core.splitinstall.internal.e0;
import com.google.android.play.core.splitinstall.internal.i0;
import com.ut.mini.extend.UTExtendSwitch;
import dh0.p;
import java.util.Arrays;
import java.util.HashSet;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lsposed.hiddenapibypass.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    public final void a(@NotNull BaseInitApplication baseInitApplication, @Nullable Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-130768683")) {
            iSurgeon.surgeon$dispatch("-130768683", new Object[]{this, baseInitApplication, message});
            return;
        }
        i.f(baseInitApplication, "context");
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            if (i <= 35) {
                String[] strArr = {InitSecurityBridge.BLANK_STRING};
                HashSet hashSet = k.f;
                hashSet.addAll(Arrays.asList(strArr));
                String[] strArr2 = new String[hashSet.size()];
                hashSet.toArray(strArr2);
                k.b(strArr2);
            } else if (StartupAB.G().l0()) {
                String[] strArr3 = {InitSecurityBridge.BLANK_STRING};
                Property property = org.lsposed.hiddenapibypass.b.a;
                HashSet hashSet2 = org.lsposed.hiddenapibypass.a.a;
                hashSet2.addAll(Arrays.asList(strArr3));
                String[] strArr4 = new String[hashSet2.size()];
                hashSet2.toArray(strArr4);
                org.lsposed.hiddenapibypass.b.b(strArr4);
                com.aliexpress.module.launcher.monitor.util.a.b("LaunchTaskMgr", "use AELSPass >= Android 16", new Object[0]);
            } else {
                String[] strArr5 = {InitSecurityBridge.BLANK_STRING};
                HashSet hashSet3 = k.f;
                hashSet3.addAll(Arrays.asList(strArr5));
                String[] strArr6 = new String[hashSet3.size()];
                hashSet3.toArray(strArr6);
                k.b(strArr6);
                com.aliexpress.module.launcher.monitor.util.a.b("LaunchTaskMgr", "use HiddenApiBypass >= Android 16", new Object[0]);
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        StartupContext startupContextD = ov.a.d(message);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        x90.b bVar = x90.b.a;
        bVar.k(startupContextD);
        kv.f.a.r(startupContextD);
        tr0.a.b bVar2 = tr0.a.a;
        bVar2.T();
        com.aliexpress.module.launcher.monitor.util.a.b("LaunchTaskMgr", "before invoke HiddenApiBypass, startup context: %s, cost: %s", new Object[]{startupContextD, Long.valueOf(jElapsedRealtime2)});
        com.aliexpress.app.optimize.startup.abtest.d dVar = com.aliexpress.app.optimize.startup.abtest.d.a;
        dVar.h(baseInitApplication);
        com.aliexpress.app.optimize.startup.abtest.a.c(baseInitApplication);
        if (dVar.a() && !StartupAB.G().e0() && u.a(baseInitApplication)) {
            y90.d.a.b();
        }
        dh0.a.b();
        bVar2.S(StartupAB.G());
        bVar2.L();
        String strC = wa0.b.c();
        int iB = wa0.b.b();
        com.aliexpress.service.utils.a.a = strC;
        com.aliexpress.service.utils.a.b = iB;
        t.a = StartupAB.G().U();
        t.b = StartupAB.G().m0();
        t.c = StartupAB.G().n0();
        t.h = StartupAB.G().f0();
        t.i = StartupAB.G().g0();
        t.m = true;
        StartupAB.G().V();
        com.alibaba.droid.ripper.d.f.getClass();
        x40.e eVar = x40.e.a;
        eVar.N0(StartupAB.G().A());
        eVar.E0(StartupAB.G().x());
        t.n = true;
        com.aliexpress.service.nav.c.c(StartupAB.G().y());
        eVar.R0(StartupAB.G().F("enable_terminate_async_bind_tab"));
        eVar.B0(StartupAB.G().F("enable_load_image_async_opt"));
        eVar.C0(StartupAB.G().F("enable_load_skeleton_opt"));
        eVar.S0(StartupAB.G().F("enable_unify_state_adapter"));
        eVar.F0(StartupAB.G().F("enable_navigation_async"));
        eVar.K0(StartupAB.G().F("enable_pre_init_home_fragment"));
        w90.a.a();
        g20.a.b();
        UTExtendSwitch.bTimeStampAdjust = false;
        if (!dVar.a() && u.a(baseInitApplication)) {
            aa0.f.a.init(baseInitApplication);
            a1.a.init(baseInitApplication);
        }
        if (u.a(baseInitApplication)) {
            j51.a.a = !bVar.f() && StartupAB.G().h0();
        }
        ib0.a.c().I(baseInitApplication);
        g61.k.a.a(baseInitApplication);
    }

    public final void b(@NotNull BaseInitApplication baseInitApplication) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2085103207")) {
            iSurgeon.surgeon$dispatch("-2085103207", new Object[]{this, baseInitApplication});
            return;
        }
        i.f(baseInitApplication, "context");
        if (u.a(baseInitApplication) && p.h()) {
            try {
                String[] strArrSplit = StartupAB.G().N().split("\\|");
                e0.e = "1".equals(strArrSplit[0]);
                e0.d = "1".equals(strArrSplit[1]);
                "1".equals(strArrSplit[2]);
                e0.b = "1".equals(strArrSplit[3]);
                e0.a = "1".equals(strArrSplit[4]);
                e0.c = "1".equals(strArrSplit[5]);
            } catch (Exception e) {
                e.printStackTrace();
            }
            try {
                String[] strArrSplit2 = StartupAB.G().O().split("\\|");
                i0.a = "1".equals(strArrSplit2[0]);
                i0.b = "1".equals(strArrSplit2[1]);
                "1".equals(strArrSplit2[2]);
                i0.e = "1".equals(strArrSplit2[3]);
                "1".equals(strArrSplit2[4]);
                i0.d = "1".equals(strArrSplit2[5]);
                i0.i = "1".equals(strArrSplit2[6]);
                i0.h = "1".equals(strArrSplit2[7]);
                i0.c = "1".equals(strArrSplit2[8]);
                i0.g = "1".equals(strArrSplit2[9]);
                "1".equals(strArrSplit2[10]);
                i0.f = "1".equals(strArrSplit2[11]);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            n.a.e(x90.b.a.a());
            if (com.aliexpress.app.optimize.startup.abtest.d.a.e()) {
                y90.c.a.g(baseInitApplication);
            }
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1563819521")) {
            iSurgeon.surgeon$dispatch("-1563819521", new Object[]{this});
        } else if (p.h()) {
            while (!xr0.a.a.a()) {
                try {
                    Thread.sleep(1L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
