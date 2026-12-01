package com.aliexpress.android.aeflash.monitor.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;
    public int b;
    public int c;
    public boolean d;

    @NotNull
    public final ArrayList<UIAnalyzerError> e = new ArrayList<>();
    public boolean f;
    public long g;

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1358578123") ? ((Integer) iSurgeon.surgeon$dispatch("-1358578123", new Object[]{this})).intValue() : this.c;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1280160070") ? ((Boolean) iSurgeon.surgeon$dispatch("-1280160070", new Object[]{this})).booleanValue() : this.d;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-904913487") ? ((Long) iSurgeon.surgeon$dispatch("-904913487", new Object[]{this})).longValue() : this.g;
    }

    @NotNull
    public final ArrayList<UIAnalyzerError> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "409067225") ? (ArrayList) iSurgeon.surgeon$dispatch("409067225", new Object[]{this}) : this.e;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1642320343") ? ((Integer) iSurgeon.surgeon$dispatch("-1642320343", new Object[]{this})).intValue() : this.b;
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-940903921") ? ((Integer) iSurgeon.surgeon$dispatch("-940903921", new Object[]{this})).intValue() : this.a;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1424027315") ? ((Boolean) iSurgeon.surgeon$dispatch("1424027315", new Object[]{this})).booleanValue() : this.f;
    }

    public final void h(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2146256363")) {
            iSurgeon.surgeon$dispatch("-2146256363", new Object[]{this, Long.valueOf(j)});
        }
    }

    public final void i(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-924975347")) {
            iSurgeon.surgeon$dispatch("-924975347", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.c = i;
        }
    }

    public final void j(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-119458326")) {
            iSurgeon.surgeon$dispatch("-119458326", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.d = z;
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

    public final void l(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1401560347")) {
            iSurgeon.surgeon$dispatch("1401560347", new Object[]{this, Long.valueOf(j)});
        } else {
            this.g = j;
        }
    }

    public final void m(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1131049575")) {
            iSurgeon.surgeon$dispatch("-1131049575", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.b = i;
        }
    }

    public final void n(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-934663461")) {
            iSurgeon.surgeon$dispatch("-934663461", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.a = i;
        }
    }

    public final void o(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1961944841")) {
            iSurgeon.surgeon$dispatch("-1961944841", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.f = z;
        }
    }
}
