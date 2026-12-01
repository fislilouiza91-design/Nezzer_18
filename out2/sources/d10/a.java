package d10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.performance.PerformanceOptimizationModule$onCreate$1$1;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final PerformanceOptimizationModule$onCreate$1$1 a;

    public a(@NotNull PerformanceOptimizationModule$onCreate$1$1 performanceOptimizationModule$onCreate$1$1) {
        this.a = performanceOptimizationModule$onCreate$1$1;
    }

    @NotNull
    public final p<Integer, l<? super com.aliexpress.android.aesearch.srp.module.performance.a, kotlin.l>, kotlin.l> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1148821984") ? (p) iSurgeon.surgeon$dispatch("-1148821984", new Object[]{this}) : this.a;
    }
}
