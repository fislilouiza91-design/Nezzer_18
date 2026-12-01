package gy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    @NotNull
    public static final h a(@NotNull l lVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-167487689")) {
            return (h) iSurgeon.surgeon$dispatch("-167487689", new Object[]{lVar, Boolean.valueOf(z)});
        }
        String strD = lVar.d();
        if (strD == null) {
            strD = lVar.e();
        } else {
            if (w.E(strD)) {
                strD = null;
            }
            if (strD == null) {
                strD = lVar.e();
            }
        }
        return new h(strD, lVar.e(), lVar.c(), lVar.f(), z, false);
    }
}
