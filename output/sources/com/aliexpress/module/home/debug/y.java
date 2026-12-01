package com.aliexpress.module.home.debug;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class y {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public String f31290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public String f31291b;

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1464887228") ? (String) iSurgeon.surgeon$dispatch("1464887228", new Object[]{this}) : this.f31290a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1574436736") ? (String) iSurgeon.surgeon$dispatch("1574436736", new Object[]{this}) : this.f31291b;
    }

    @NotNull
    public final String c(@NotNull String extra) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2125480298")) {
            return (String) iSurgeon.surgeon$dispatch("-2125480298", new Object[]{this, extra});
        }
        kotlin.jvm.internal.i.f(extra, "extra");
        StringBuilder sb2 = new StringBuilder("目标楼层：");
        sb2.append(this.f31290a);
        sb2.append("\n问题类型：");
        sb2.append(this.f31291b);
        if (extra.length() > 0) {
            sb2.append("\n补充说明：");
            sb2.append(extra);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.i.e(string, "builder.toString()");
        return string;
    }

    public final void d(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "658231354")) {
            iSurgeon.surgeon$dispatch("658231354", new Object[]{this, str});
        } else {
            this.f31290a = str;
        }
    }

    public final void e(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1270141790")) {
            iSurgeon.surgeon$dispatch("1270141790", new Object[]{this, str});
        } else {
            this.f31291b = str;
        }
    }
}
