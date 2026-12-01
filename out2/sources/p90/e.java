package p90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a(@NotNull l90.b bVar, @NotNull String str, @Nullable String str2) {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2113952860")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2113952860", new Object[]{this, bVar, str, str2})).booleanValue();
        }
        i.f(bVar, "param");
        i.f(str, "currentSelectedPackage");
        if (str.length() != 0 && str.equals(str2)) {
            z = false;
        }
        if (z) {
            bVar.c(str2);
        }
        return z;
    }
}
