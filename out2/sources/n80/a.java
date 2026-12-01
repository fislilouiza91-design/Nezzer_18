package n80;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import jt.c;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements c.InterfaceC0150c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // jt.c.InterfaceC0150c
    @Nullable
    public final jt.b a(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "531219828")) {
            return (jt.b) iSurgeon.surgeon$dispatch("531219828", new Object[]{this, iGalaxyComponent});
        }
        if (!i.a(iGalaxyComponent.getCompName(), "aeg_invoice_checkout_std")) {
            return null;
        }
        if (i.a(iGalaxyComponent.getEngineType(), "native") && iGalaxyComponent.getExtension() == null) {
            return null;
        }
        return new b(iGalaxyComponent);
    }
}
