package com.aliexpress.app.optimize.startup.abtest;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import ba0.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aeflash.safemode.startup.StartupContext;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.s;
import com.aliexpress.service.utils.t;
import com.aliexpress.service.utils.u;
import com.taobao.orange.util.OrangeUtils;
import dh0.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qr0.f;
import x40.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nLaunchGeneratorAB.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LaunchGeneratorAB.kt\ncom/aliexpress/app/optimize/startup/abtest/LaunchGeneratorAB\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,306:1\n1869#2,2:307\n216#3,2:309\n*S KotlinDebug\n*F\n+ 1 LaunchGeneratorAB.kt\ncom/aliexpress/app/optimize/startup/abtest/LaunchGeneratorAB\n*L\n207#1:307,2\n296#1:309,2\n*E\n"})
public final class d implements f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static Boolean b;
    public static boolean d;
    public static boolean e;

    @Nullable
    public static LaunchScene f;

    @NotNull
    public static final d a = new d();
    public static final boolean c = Log.isLoggable("disableLocalPerf", 2);

    public static void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1684881529")) {
            iSurgeon.surgeon$dispatch("1684881529", new Object[0]);
        } else {
            zg0.a.c("ae_launcher_config", new c(0));
        }
    }

    public static void d(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1883598823")) {
            iSurgeon.surgeon$dispatch("1883598823", new Object[]{str, map});
            return;
        }
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            if ("enable_nav_unify_override_transition".equalsIgnoreCase((String) entry.getKey())) {
                com.aliexpress.service.nav.c.c("true".equalsIgnoreCase((String) entry.getValue()));
            }
            StartupAB.G().p((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1509990433")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1509990433", new Object[]{this})).booleanValue();
        }
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "473334378") ? (String) iSurgeon.surgeon$dispatch("473334378", new Object[]{this}) : InitSecurityBridge.BLANK_STRING;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2097369882") ? ((Boolean) iSurgeon.surgeon$dispatch("-2097369882", new Object[]{this})).booleanValue() : d;
    }

    @Nullable
    public final LaunchScene f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-440164084") ? (LaunchScene) iSurgeon.surgeon$dispatch("-440164084", new Object[]{this}) : f;
    }

    @NotNull
    public final ArrayList<LaunchScene> g(@Nullable String str) {
        int i;
        int i2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "77285113")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("77285113", new Object[]{this, str});
        }
        ArrayList<LaunchScene> arrayList = new ArrayList<>();
        try {
            if (!TextUtils.isEmpty(str)) {
                List listM = str != null ? w.M(str, new String[]{"$$"}, 0, 6) : null;
                List list = listM;
                if (list != null && !list.isEmpty()) {
                    Iterator it = listM.iterator();
                    while (it.hasNext()) {
                        List listM2 = w.M((String) it.next(), new String[]{"|"}, 0, 6);
                        if (listM2.size() > 2) {
                            String str2 = (String) listM2.get(0);
                            String str3 = (String) listM2.get(1);
                            int size = listM2.size();
                            for (int i3 = 2; i3 < size; i3++) {
                                List listM3 = w.M((CharSequence) listM2.get(i3), new String[]{"_"}, 0, 6);
                                if (listM3.size() == 3) {
                                    if (s.a((String) listM3.get(0))) {
                                        Object obj = listM3.get(0);
                                        i.c(obj);
                                        i = Integer.parseInt((String) obj);
                                    } else {
                                        i = 0;
                                    }
                                    if (s.a((String) listM3.get(1))) {
                                        Object obj2 = listM3.get(1);
                                        i.c(obj2);
                                        i2 = Integer.parseInt((String) obj2);
                                    } else {
                                        i2 = 0;
                                    }
                                    arrayList.add(new LaunchScene(str2, str3, i, i2, listM3.get(2) != null && Boolean.parseBoolean((String) listM3.get(2))));
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return arrayList;
    }

    public final void h(@NotNull Application application) {
        LaunchScene launchScene;
        boolean zBooleanValue;
        boolean zIsNewLaunch;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "602412992")) {
            iSurgeon.surgeon$dispatch("602412992", new Object[]{this, application});
            return;
        }
        i.f(application, "context");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1511719757")) {
            iSurgeon2.surgeon$dispatch("-1511719757", new Object[]{this});
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new b(0), 5000L);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon3, "-2074990511");
        d dVar = a;
        if (zSupport) {
            zIsNewLaunch = ((Boolean) iSurgeon3.surgeon$dispatch("-2074990511", new Object[]{this, application})).booleanValue();
        } else {
            if (u.a(application)) {
                Boolean bool = b;
                if (bool != null) {
                    zIsNewLaunch = bool.booleanValue();
                } else if (!c) {
                    m.a aVar = m.a;
                    x90.b bVar = x90.b.a;
                    if (aVar.c(bVar.a())) {
                        zIsNewLaunch = true;
                    } else {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (!InstrumentAPI.support(iSurgeon4, "-763782503")) {
                            StartupContext startupContextA = bVar.a();
                            String string = startupContextA != null ? startupContextA.toString() : null;
                            List<LaunchScene> listJ = StartupAB.G().J();
                            if (listJ == null) {
                                launchScene = null;
                                break;
                            }
                            int iAbs = Math.abs(ne.a.c(com.aidc.immortal.a.a).hashCode());
                            Iterator<T> it = listJ.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    launchScene = null;
                                    break;
                                }
                                LaunchScene launchScene2 = (LaunchScene) it.next();
                                if (string != null) {
                                    String scene = launchScene2.getScene();
                                    i.e(scene, "getScene(...)");
                                    if (w.u(string, scene, false)) {
                                        int minHash = launchScene2.getMinHash();
                                        int maxHash = launchScene2.getMaxHash();
                                        ISurgeon iSurgeon5 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon5, "-2125262785")) {
                                            zBooleanValue = ((Boolean) iSurgeon5.surgeon$dispatch("-2125262785", new Object[]{dVar, Integer.valueOf(iAbs), Integer.valueOf(minHash), Integer.valueOf(maxHash)})).booleanValue();
                                        } else {
                                            int i = iAbs % 100;
                                            zBooleanValue = minHash <= i && i < maxHash;
                                        }
                                        if (zBooleanValue) {
                                            launchScene = launchScene2;
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        } else {
                            launchScene = (LaunchScene) iSurgeon4.surgeon$dispatch("-763782503", new Object[]{this});
                        }
                        if (launchScene != null) {
                            f = launchScene;
                            zIsNewLaunch = launchScene.isNewLaunch();
                        } else {
                            ISurgeon iSurgeon6 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon6, "-314164843")) {
                                ((Boolean) iSurgeon6.surgeon$dispatch("-314164843", new Object[]{this})).getClass();
                            } else {
                                try {
                                    StartupAB.G().K();
                                    long jHash = OrangeUtils.hash(ne.a.c(com.aidc.immortal.a.a)) % ((long) SecExceptionCode.SEC_ERROR_ATLAS_ENC);
                                } catch (Throwable th) {
                                    Throwable thA = s6.a.a(th);
                                    if (thA != null) {
                                        thA.printStackTrace();
                                    }
                                }
                            }
                            zIsNewLaunch = true;
                        }
                    }
                }
            } else {
                b = Boolean.FALSE;
            }
            zIsNewLaunch = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zIsNewLaunch);
        b = boolValueOf;
        if (boolValueOf.equals(Boolean.FALSE)) {
            return;
        }
        Boolean bool2 = b;
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        System.out.println((Object) androidx.work.impl.utils.d.a("PerfLogger useNewLaunchOptimize ", zBooleanValue2));
        p.A(zBooleanValue2);
        p.s(zBooleanValue2);
        p.x(zBooleanValue2);
        p.B(zBooleanValue2);
        p.D(zBooleanValue2);
        p.I(zBooleanValue2);
        p.L(zBooleanValue2);
        p.H(zBooleanValue2);
        p.q(zBooleanValue2);
        p.K(zBooleanValue2);
        p.t(zBooleanValue2);
        p.G(zBooleanValue2);
        p.r(zBooleanValue2);
        p.M(zBooleanValue2);
        p.P(zBooleanValue2);
        p.v(zBooleanValue2);
        p.o(zBooleanValue2);
        p.F(zBooleanValue2);
        p.E(zBooleanValue2);
        p.w(zBooleanValue2);
        p.J();
        p.l(zBooleanValue2);
        p.Q(zBooleanValue2);
        p.S(zBooleanValue2);
        p.V(zBooleanValue2);
        p.U(zBooleanValue2);
        p.T(zBooleanValue2);
        p.W();
        p.y(zBooleanValue2);
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "341331482")) {
            iSurgeon7.surgeon$dispatch("341331482", new Object[]{dVar, Boolean.valueOf(zBooleanValue2)});
        } else {
            d = zBooleanValue2;
        }
        p.p(zBooleanValue2);
        p.C(zBooleanValue2);
        p.n(zBooleanValue2);
        p.O();
        p.N(zBooleanValue2);
        p.k(zBooleanValue2);
        p.R(zBooleanValue2);
        p.b(zBooleanValue2);
        p.a(zBooleanValue2);
        p.c();
        p.u(zBooleanValue2);
        p.m();
        p.z(StartupAB.G().b0());
        y90.c.a.i();
        e = zBooleanValue2;
        w90.a.a = true;
        ph0.c.b = true;
        e eVar = e.a;
        Boolean bool3 = b;
        i.c(bool3);
        eVar.W0(bool3.booleanValue());
        eVar.y0();
        eVar.J0();
        eVar.t0();
        eVar.D0();
        eVar.Z0();
        eVar.u0();
        eVar.s0();
        eVar.M0();
        eVar.v0();
        eVar.H0();
        eVar.A0();
        eVar.Q0();
        eVar.w0();
        x40.d.a.u(StartupAB.G().a0());
        ar1.e.a = true;
        ar1.e.b = true;
        t.d = true;
        t.e = true;
        t.g = true;
        t.f = true;
        t.j = true;
        t.k = true;
        t.l = SecExceptionCode.SEC_ERROR_ORANGE;
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1444241695") ? ((Boolean) iSurgeon.surgeon$dispatch("1444241695", new Object[]{this})).booleanValue() : e;
    }
}
