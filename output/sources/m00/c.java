package m00;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Comparator;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n*L\n1#1,328:1\n*E\n"})
public final class c<T> implements Comparator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // java.util.Comparator
    public final int compare(T t7, T t12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "242929585") ? ((Integer) iSurgeon.surgeon$dispatch("242929585", new Object[]{this, t7, t12})).intValue() : fv1.a.a((String) ((Map.Entry) t7).getKey(), (String) ((Map.Entry) t12).getKey());
    }
}
