package y21;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f implements he0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // he0.a
    public final void a(@NotNull SelectedShippingInfo selectedShippingInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1651568072")) {
            iSurgeon.surgeon$dispatch("-1651568072", new Object[]{this, selectedShippingInfo});
        } else {
            i.f(selectedShippingInfo, "selectedShippingInfo");
        }
    }
}
