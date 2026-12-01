package com.aliexpress.component.ahe.ext;

import android.annotation.SuppressLint;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.ObservableTimer;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a;

    public d(@Nullable String str) {
        this.a = str;
    }

    public static void a(d dVar, com.aliexpress.anc.core.container.d dVar2, Long l) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "494267578")) {
            iSurgeon.surgeon$dispatch("494267578", new Object[]{dVar, dVar2, l});
            return;
        }
        i.f(dVar, "this$0");
        dVar.c();
        dVar2.run();
        ISurgeon iSurgeon2 = $surgeonFlag;
        l.a(InstrumentAPI.support(iSurgeon2, "1227968610") ? (String) iSurgeon2.surgeon$dispatch("1227968610", new Object[]{dVar}) : "DXFloorExtSafeGuard", "cache render success, set env safe", new Object[0]);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-945135086") ? ((Boolean) iSurgeon.surgeon$dispatch("-945135086", new Object[]{this})).booleanValue() : ib0.a.c().a(this.a, false);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1271523717")) {
            iSurgeon.surgeon$dispatch("-1271523717", new Object[]{this});
        } else {
            ib0.a.c().u(this.a, true);
        }
    }

    public final void d(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1538175660")) {
            iSurgeon.surgeon$dispatch("1538175660", new Object[]{this, Boolean.valueOf(z)});
        }
    }

    @SuppressLint({"CheckResult"})
    public final void e(@Nullable com.aliexpress.anc.core.container.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1809160006")) {
            iSurgeon.surgeon$dispatch("-1809160006", new Object[]{this, dVar});
            return;
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        r rVar = cv1.a.a;
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        new ObservableTimer(Math.max(5L, 0L), rVar).i(new aq0.f(this, dVar), Functions.e, Functions.c);
    }
}
