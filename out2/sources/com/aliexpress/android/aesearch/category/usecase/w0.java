package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final d1 a;

    @Nullable
    public String b;
    public boolean c;
    public long d;
    public long e;
    public long f;

    public w0() {
        this(0);
    }

    public static void a(w0 w0Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        w0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1748640759")) {
            iSurgeon.surgeon$dispatch("1748640759", new Object[]{w0Var, Long.valueOf(jCurrentTimeMillis)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "187090769")) {
            iSurgeon2.surgeon$dispatch("187090769", new Object[]{w0Var, "ChangeFromlv1Tab", Long.valueOf(jCurrentTimeMillis)});
            return;
        }
        w0Var.b = "ChangeFromlv1Tab";
        w0Var.c = false;
        w0Var.d = jCurrentTimeMillis;
        w0Var.e = 0L;
        w0Var.f = 0L;
    }

    public static void c(w0 w0Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        w0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1238051696")) {
            iSurgeon.surgeon$dispatch("-1238051696", new Object[]{w0Var, Long.valueOf(jCurrentTimeMillis)});
        } else {
            if (w0Var.c) {
                return;
            }
            w0Var.e = jCurrentTimeMillis;
        }
    }

    public static void d(w0 w0Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        w0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1180062843")) {
            iSurgeon.surgeon$dispatch("1180062843", new Object[]{w0Var, Long.valueOf(jCurrentTimeMillis)});
        } else {
            if (w0Var.c) {
                return;
            }
            w0Var.f = jCurrentTimeMillis;
        }
    }

    public final void b(@NotNull String str) {
        Map<String, String> mapH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "187434908")) {
            iSurgeon.surgeon$dispatch("187434908", new Object[]{this, str});
            return;
        }
        String str2 = this.b;
        if (str2 == null || this.c) {
            return;
        }
        this.c = true;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1976972052")) {
            mapH = (Map) iSurgeon2.surgeon$dispatch("-1976972052", new Object[]{this, str});
        } else {
            mapH = kotlin.collections.i0.h(new Pair[]{new Pair("result", str)});
            long j = this.d;
            if (j > 0) {
                long j2 = this.f;
                if (j2 > 0) {
                    mapH.put("totalTime", String.valueOf(j2 - j));
                    mapH.put("parseTime", String.valueOf(this.e - this.d));
                    mapH.put("renderTime", String.valueOf(this.f - this.e));
                }
            }
        }
        this.a.a(str2, mapH);
    }

    public w0(int i) {
        this.a = d1.a;
    }
}
