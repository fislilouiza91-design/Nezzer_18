package k80;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements jt.c.InterfaceC0150c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // jt.c.InterfaceC0150c
    @Nullable
    public final jt.b a(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1020338868")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-1020338868", new Object[]{this, iGalaxyComponent});
        }
        String compName = iGalaxyComponent.getCompName();
        if (compName == null) {
            return null;
        }
        if (t.t(compName, "aeg_divider_section", false) || t.t(compName, "aeg_divider_rainbow_line", false) || t.t(compName, "aeg_divider_line", false)) {
            return new jt.b(iGalaxyComponent, null, null, null, 14, null);
        }
        return null;
    }
}
