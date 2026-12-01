package sv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import ke.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    public final void a(@NotNull HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-520102050")) {
            iSurgeon.surgeon$dispatch("-520102050", new Object[]{this, "AHEHomeCouponGetRequestFail", map});
        } else {
            i.u("AHEHomeCouponGetRequestFail", map);
        }
    }
}
