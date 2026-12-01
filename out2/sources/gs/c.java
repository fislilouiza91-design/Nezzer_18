package gs;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Comparator;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DetectAlgorithm.kt\ncom/aliexpress/adc/white/DetectAlgorithm\n*L\n1#1,328:1\n486#2:329\n*E\n"})
public final class c<T> implements Comparator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1815225913") ? ((Integer) iSurgeon.surgeon$dispatch("1815225913", new Object[]{this, t, t2})).intValue() : fv1.a.a((Integer) ((Pair) t).getFirst(), (Integer) ((Pair) t2).getFirst());
    }
}
