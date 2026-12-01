package eq;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // eq.a, eq.c.a
    public final void a(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-263617962")) {
            iSurgeon.surgeon$dispatch("-263617962", new Object[]{this, map});
            return;
        }
        i.f(map, AHEWrapperView.DATA);
        super.a(map);
        com.aliexpress.adc.config.c.d.o(map);
    }
}
