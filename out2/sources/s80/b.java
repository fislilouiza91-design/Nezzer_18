package s80;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.ui.floors.semiclearance.SemiClearanceViewModel;
import jt.c;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements c.InterfaceC0150c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // jt.c.InterfaceC0150c
    @Nullable
    public final jt.b a(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1349121238")) {
            return (jt.b) iSurgeon.surgeon$dispatch("1349121238", new Object[]{this, iGalaxyComponent});
        }
        if (i.a(iGalaxyComponent.getCompName(), "aeg_semi_clearance_content_std")) {
            return new SemiClearanceViewModel(iGalaxyComponent);
        }
        return null;
    }
}
