package com.aliexpress.app.launch;

import aa0.t0;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alibaba.aliexpresshd.home.ui.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.service.utils.u;
import com.aliexpress.turtle.Tshell;
import com.aliexpress.turtle.base.util.TraceTime;
import com.taobao.monitor.impl.data.GlobalStats;
import dh0.o;
import dh0.p;
import ed0.d;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t90.h;
import v90.e;
import v90.f;
import v90.g;
import y90.c;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final Handler b = new Handler(Looper.getMainLooper());

    @NotNull
    public static final AtomicBoolean c = new AtomicBoolean(false);

    @NotNull
    public static final AtomicBoolean d = new AtomicBoolean(false);

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1968904523")) {
            iSurgeon.surgeon$dispatch("1968904523", new Object[0]);
        } else {
            d.a.a();
        }
    }

    public static void b(AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-723256879")) {
            iSurgeon.surgeon$dispatch("-723256879", new Object[]{aEApp});
        } else {
            g.a.b(aEApp);
        }
    }

    public static void c(AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-702919504")) {
            iSurgeon.surgeon$dispatch("-702919504", new Object[]{aEApp});
        } else {
            AESreFlash.f.b(aEApp);
        }
    }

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
    public final void d(@NotNull AEApp aEApp, @Nullable Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1373684440")) {
            iSurgeon.surgeon$dispatch("1373684440", new Object[]{this, aEApp, message});
            return;
        }
        i.f(aEApp, "application");
        AtomicBoolean atomicBoolean = c;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        TraceTime.TimeRecord timeRecordA = TraceTime.a("attachInternal");
        f fVar = f.a;
        fVar.a(aEApp, message);
        g gVar = g.a;
        gVar.d(aEApp);
        o.b.b(new m(1));
        e eVar = e.a;
        TraceTime.TimeRecord timeRecordG = eVar.g();
        fVar.b(aEApp);
        TraceTime.b(timeRecordG);
        String strC = u.c(aEApp);
        if (!TextUtils.isEmpty(strC)) {
            i.c(strC);
            if (w.u(strC, ":channel", false)) {
                Process.setThreadPriority(19);
            }
        }
        Tshell.initialize(aEApp, new HashMap());
        if (StartupAB.G().r0()) {
            z51.a.b(1);
        } else {
            z51.a.b(((za0.g) k.d(za0.g.class)).v() ? 1 : 4);
        }
        long startTime = aEApp.getStartTime();
        h hVar = h.a;
        hVar.o(aEApp, startTime);
        if (!com.aliexpress.app.optimize.startup.abtest.d.a.i()) {
            wj1.a.e(aEApp, false);
        }
        TraceTime.TimeRecord timeRecordD = eVar.d();
        hVar.m();
        TraceTime.b(timeRecordD);
        if (!p.h()) {
            t0.a.init(aEApp);
            s90.e.a.init(aEApp);
            com.aliexpress.app.util.d.a.init(aEApp);
        }
        gVar.c(aEApp);
        AEApp.setKotlinCoroutinesIoLimit();
        TraceTime.b(timeRecordA);
        eVar.j("attachInternal", timeRecordA);
    }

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
    public final void e(@NotNull AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1329172846")) {
            iSurgeon.surgeon$dispatch("1329172846", new Object[]{this, aEApp});
            return;
        }
        i.f(aEApp, "application");
        AtomicBoolean atomicBoolean = d;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        TraceTime.TimeRecord timeRecordA = TraceTime.a("createInternal");
        if (!ib0.a.c().t()) {
            ib0.a.c().I(aEApp);
        }
        o.b.b(new com.aliexpress.w.library.page.open.fragment.i(aEApp, 2));
        Handler handler = b;
        handler.postDelayed(new sm0.b(aEApp, 1), 5000L);
        kb0.a.c().b(aEApp);
        if (u.a(aEApp) && p.h()) {
            c.a.h();
        }
        e eVar = e.a;
        TraceTime.TimeRecord timeRecordB = eVar.b();
        h hVar = h.a;
        hVar.t(aEApp);
        TraceTime.b(timeRecordB);
        TraceTime.TimeRecord timeRecordC = eVar.c();
        hVar.s(aEApp);
        TraceTime.b(timeRecordC);
        aa0.m.c(aEApp);
        hVar.q(aEApp);
        v90.b.a.b(aEApp, handler);
        v90.h.a.b(aEApp, handler);
        da0.b.a.b(aEApp);
        f.a.c();
        if (u.a(aEApp)) {
            x90.b bVar = x90.b.a;
            if (bVar.i(bVar.a())) {
                GlobalStats.launcherSysType = "launchSysTypeIcon";
            }
        }
        kb0.b bVar2 = kb0.b.c;
        bVar2.c(StartupAB.G().v());
        ke.i.k = bVar2;
        eVar.i(aEApp, handler, SystemClock.uptimeMillis());
        TraceTime.b(timeRecordA);
        eVar.j("createInternal", timeRecordA);
        eVar.h();
        b.a.c();
        eVar.k(aEApp, aEApp.getApplicationInitTime());
        Tshell tshell = Tshell.getInstance();
        tshell.setApplicationInitTime(aEApp.getApplicationInitTime());
        tshell.setApplicationAttachContextStartTime(aEApp.getApplicationAttachContextStartTime());
        tshell.setApplicationAttachContextEndTime(aEApp.getApplicationAttachContextEndTime());
        tshell.setApplicationOnCreateStartTime(aEApp.getApplicationCreateStartTime());
        tshell.setApplicationOnCreateEndTime(SystemClock.uptimeMillis());
        aEApp.onInitializedAfterLaunch();
    }
}
