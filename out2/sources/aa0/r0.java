package aa0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final Set<String> a = kotlin.collections.o.A(new String[]{"com.aliexpress.detailbase.ui.ProductDetailActivity", "com.aliexpress.android.moduleaidetail.ui.AIProductDetailActivity"});

    @NotNull
    public static final Set<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-235540129") ? (Set) iSurgeon.surgeon$dispatch("-235540129", new Object[0]) : a;
    }
}
