package p90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a(@NotNull l90.b param, @NotNull String currentSelectedPackage, @Nullable String str) {
        boolean z12 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2113952860")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2113952860", new Object[]{this, param, currentSelectedPackage, str})).booleanValue();
        }
        i.f(param, "param");
        i.f(currentSelectedPackage, "currentSelectedPackage");
        if (currentSelectedPackage.length() != 0 && currentSelectedPackage.equals(str)) {
            z12 = false;
        }
        if (z12) {
            param.c(str);
        }
        return z12;
    }
}
