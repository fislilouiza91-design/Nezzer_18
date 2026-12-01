package gv;

import android.view.FrameMetrics;
import android.view.View;
import android.view.Window;
import androidx.annotation.RequiresApi;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@RequiresApi(31)
public final class x extends w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final h o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(@NotNull i iVar, @NotNull View view, @NotNull Window window) {
        super(iVar, view, window);
        kotlin.jvm.internal.i.f(iVar, "jankStats");
        this.o = new h(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, false, g());
    }

    @Override // gv.u
    public final long k(@NotNull FrameMetrics frameMetrics) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "676519744")) {
            return ((Long) iSurgeon.surgeon$dispatch("676519744", new Object[]{this, frameMetrics})).longValue();
        }
        kotlin.jvm.internal.i.f(frameMetrics, "metrics");
        return frameMetrics.getMetric(13);
    }

    @Override // gv.u
    public final g l(long j, long j2, FrameMetrics frameMetrics) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2034562095")) {
            return (h) iSurgeon.surgeon$dispatch("-2034562095", new Object[]{this, Long.valueOf(j), Long.valueOf(j2), frameMetrics});
        }
        kotlin.jvm.internal.i.f(frameMetrics, "frameMetrics");
        long metric = frameMetrics.getMetric(5) + frameMetrics.getMetric(4) + frameMetrics.getMetric(3) + frameMetrics.getMetric(2) + frameMetrics.getMetric(1) + frameMetrics.getMetric(0);
        o(j + metric);
        a0 a0VarA = f().a();
        if (a0VarA != null) {
            a0VarA.c(j, n(), g());
        }
        boolean z = metric > j2;
        long metric2 = frameMetrics.getMetric(8);
        this.o.p(j, metric, com.taobao.zcache.core.a.b(frameMetrics) + (metric2 - frameMetrics.getMetric(12)), metric2, metric2 - frameMetrics.getMetric(13), frameMetrics.getMetric(3), frameMetrics.getMetric(4), frameMetrics.getMetric(1), frameMetrics.getMetric(2), frameMetrics.getMetric(0), z);
        return this.o;
    }
}
