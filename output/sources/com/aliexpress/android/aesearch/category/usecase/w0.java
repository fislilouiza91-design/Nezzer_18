package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.datamodel.util.TimeTrace;
import com.taobao.phenix.request.ImageStatistics;
import java.util.Map;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final d1 f18606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public String f18607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f18609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f18610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f18611f;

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
        w0Var.f18607b = "ChangeFromlv1Tab";
        w0Var.f18608c = false;
        w0Var.f18609d = jCurrentTimeMillis;
        w0Var.f18610e = 0L;
        w0Var.f18611f = 0L;
    }

    public static void c(w0 w0Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        w0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1238051696")) {
            iSurgeon.surgeon$dispatch("-1238051696", new Object[]{w0Var, Long.valueOf(jCurrentTimeMillis)});
        } else {
            if (w0Var.f18608c) {
                return;
            }
            w0Var.f18610e = jCurrentTimeMillis;
        }
    }

    public static void d(w0 w0Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        w0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1180062843")) {
            iSurgeon.surgeon$dispatch("1180062843", new Object[]{w0Var, Long.valueOf(jCurrentTimeMillis)});
        } else {
            if (w0Var.f18608c) {
                return;
            }
            w0Var.f18611f = jCurrentTimeMillis;
        }
    }

    public final void b(@NotNull String str) {
        Map<String, String> mapH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "187434908")) {
            iSurgeon.surgeon$dispatch("187434908", new Object[]{this, str});
            return;
        }
        String str2 = this.f18607b;
        if (str2 == null || this.f18608c) {
            return;
        }
        this.f18608c = true;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1976972052")) {
            mapH = (Map) iSurgeon2.surgeon$dispatch("-1976972052", new Object[]{this, str});
        } else {
            mapH = kotlin.collections.i0.h(new Pair("result", str));
            long j12 = this.f18609d;
            if (j12 > 0) {
                long j13 = this.f18611f;
                if (j13 > 0) {
                    mapH.put(ImageStatistics.KEY_TOTAL_TIME, String.valueOf(j13 - j12));
                    mapH.put("parseTime", String.valueOf(this.f18610e - this.f18609d));
                    mapH.put(TimeTrace.STAGE_RENDER, String.valueOf(this.f18611f - this.f18610e));
                }
            }
        }
        this.f18606a.a(str2, mapH);
    }

    public w0(int i12) {
        this.f18606a = d1.f18563a;
    }
}
