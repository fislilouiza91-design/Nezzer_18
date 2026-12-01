package com.aliexpress.android.aeflash.monitor.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final ArrayList<UIAnalyzerError> f17623e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17625g;

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1358578123") ? ((Integer) iSurgeon.surgeon$dispatch("-1358578123", new Object[]{this})).intValue() : this.f17621c;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1280160070") ? ((Boolean) iSurgeon.surgeon$dispatch("-1280160070", new Object[]{this})).booleanValue() : this.f17622d;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-904913487") ? ((Long) iSurgeon.surgeon$dispatch("-904913487", new Object[]{this})).longValue() : this.f17625g;
    }

    @NotNull
    public final ArrayList<UIAnalyzerError> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "409067225") ? (ArrayList) iSurgeon.surgeon$dispatch("409067225", new Object[]{this}) : this.f17623e;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1642320343") ? ((Integer) iSurgeon.surgeon$dispatch("-1642320343", new Object[]{this})).intValue() : this.f17620b;
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-940903921") ? ((Integer) iSurgeon.surgeon$dispatch("-940903921", new Object[]{this})).intValue() : this.f17619a;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1424027315") ? ((Boolean) iSurgeon.surgeon$dispatch("1424027315", new Object[]{this})).booleanValue() : this.f17624f;
    }

    public final void h(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2146256363")) {
            iSurgeon.surgeon$dispatch("-2146256363", new Object[]{this, Long.valueOf(j12)});
        }
    }

    public final void i(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-924975347")) {
            iSurgeon.surgeon$dispatch("-924975347", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f17621c = i12;
        }
    }

    public final void j(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-119458326")) {
            iSurgeon.surgeon$dispatch("-119458326", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f17622d = z12;
        }
    }

    public final void k(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-385312517")) {
            iSurgeon.surgeon$dispatch("-385312517", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
        }
    }

    public final void l(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1401560347")) {
            iSurgeon.surgeon$dispatch("1401560347", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f17625g = j12;
        }
    }

    public final void m(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1131049575")) {
            iSurgeon.surgeon$dispatch("-1131049575", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f17620b = i12;
        }
    }

    public final void n(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-934663461")) {
            iSurgeon.surgeon$dispatch("-934663461", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f17619a = i12;
        }
    }

    public final void o(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1961944841")) {
            iSurgeon.surgeon$dispatch("-1961944841", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f17624f = z12;
        }
    }
}
