package gv;

import android.view.FrameMetrics;
import android.view.View;
import android.view.Window;
import androidx.annotation.RequiresApi;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@RequiresApi(24)
public class u extends k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Window i;
    public long j;
    public long k;
    public long l;

    @NotNull
    public final g m;

    @NotNull
    public final s n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v3, types: [gv.s] */
    public u(@NotNull final i iVar, @NotNull View view, @NotNull Window window) {
        super(iVar, view);
        kotlin.jvm.internal.i.f(iVar, "jankStats");
        this.i = window;
        this.m = new g(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, false, g());
        this.n = new Window.OnFrameMetricsAvailableListener() { // from class: gv.s
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public final void onFrameMetricsAvailable(Window window2, FrameMetrics frameMetrics, int i) {
                u.j(this.a, iVar, window2, frameMetrics, i);
            }
        };
    }

    public static void i(boolean z, u uVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1527702424")) {
            iSurgeon.surgeon$dispatch("1527702424", new Object[]{Boolean.valueOf(z), uVar});
            return;
        }
        kotlin.jvm.internal.i.f(uVar, "this$0");
        c.a aVar = c.b;
        s sVar = uVar.n;
        Window window = uVar.i;
        if (!z) {
            aVar.b(window, sVar);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-52963401")) {
                iSurgeon2.surgeon$dispatch("-52963401", new Object[]{uVar, 0L});
                return;
            } else {
                uVar.k = 0L;
                return;
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if ((InstrumentAPI.support(iSurgeon3, "716965269") ? ((Long) iSurgeon3.surgeon$dispatch("716965269", new Object[]{uVar})).longValue() : uVar.k) == 0) {
            aVar.a(window, sVar);
            long jNanoTime = System.nanoTime();
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-52963401")) {
                iSurgeon4.surgeon$dispatch("-52963401", new Object[]{uVar, Long.valueOf(jNanoTime)});
            } else {
                uVar.k = jNanoTime;
            }
        }
    }

    public static void j(u uVar, i iVar, Window window, FrameMetrics frameMetrics, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1577358477")) {
            iSurgeon.surgeon$dispatch("-1577358477", new Object[]{uVar, iVar, window, frameMetrics, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(iVar, "$jankStats");
        kotlin.jvm.internal.i.e(frameMetrics, "frameMetrics");
        long jMax = Math.max(uVar.m(frameMetrics), uVar.n());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (jMax >= (InstrumentAPI.support(iSurgeon2, "716965269") ? ((Long) iSurgeon2.surgeon$dispatch("716965269", new Object[]{uVar})).longValue() : uVar.k)) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (jMax != (InstrumentAPI.support(iSurgeon3, "-1140734337") ? ((Long) iSurgeon3.surgeon$dispatch("-1140734337", new Object[]{uVar})).longValue() : uVar.j)) {
                iVar.b(uVar.l(jMax, (long) (iVar.a() * uVar.k(frameMetrics)), frameMetrics));
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1460529165")) {
                    iSurgeon4.surgeon$dispatch("1460529165", new Object[]{uVar, Long.valueOf(jMax)});
                } else {
                    uVar.j = jMax;
                }
            }
        }
    }

    @Override // gv.k
    public final void h(final boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "901884195")) {
            iSurgeon.surgeon$dispatch("901884195", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.i.getDecorView().post(new Runnable() { // from class: gv.t
                @Override // java.lang.Runnable
                public final void run() {
                    u.i(z, this);
                }
            });
        }
    }

    public long k(@NotNull FrameMetrics frameMetrics) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1015721692")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1015721692", new Object[]{this, frameMetrics})).longValue();
        }
        kotlin.jvm.internal.i.f(frameMetrics, "metrics");
        return c(b().get());
    }

    @NotNull
    public g l(long j, long j2, @NotNull FrameMetrics frameMetrics) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1472495697")) {
            return (g) iSurgeon.surgeon$dispatch("1472495697", new Object[]{this, Long.valueOf(j), Long.valueOf(j2), frameMetrics});
        }
        kotlin.jvm.internal.i.f(frameMetrics, "frameMetrics");
        long metric = frameMetrics.getMetric(5) + frameMetrics.getMetric(4) + frameMetrics.getMetric(3) + frameMetrics.getMetric(2) + frameMetrics.getMetric(1) + frameMetrics.getMetric(0);
        this.l = j + metric;
        a0 a0VarA = f().a();
        if (a0VarA != null) {
            a0VarA.c(j, this.l, g());
        }
        boolean z = metric > j2;
        long metric2 = frameMetrics.getMetric(8);
        g gVar = this.m;
        gVar.n(j, metric, metric2, frameMetrics.getMetric(3), frameMetrics.getMetric(4), frameMetrics.getMetric(1), frameMetrics.getMetric(2), frameMetrics.getMetric(0), z);
        return gVar;
    }

    public long m(@NotNull FrameMetrics frameMetrics) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-421302402")) {
            return ((Long) iSurgeon.surgeon$dispatch("-421302402", new Object[]{this, frameMetrics})).longValue();
        }
        kotlin.jvm.internal.i.f(frameMetrics, "frameMetrics");
        return e();
    }

    public final long n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "119853414") ? ((Long) iSurgeon.surgeon$dispatch("119853414", new Object[]{this})).longValue() : this.l;
    }

    public final void o(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1943750406")) {
            iSurgeon.surgeon$dispatch("1943750406", new Object[]{this, Long.valueOf(j)});
        } else {
            this.l = j;
        }
    }
}
