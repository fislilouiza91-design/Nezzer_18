package db;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2008272921")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2008272921", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-71230806")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-71230806", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        ((a) obj).getClass();
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2137283999")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2137283999", new Object[]{this})).intValue();
        }
        return 1;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1096478781") ? (String) iSurgeon.surgeon$dispatch("-1096478781", new Object[]{this}) : "BeforeRequestEvent(isNewSearch=true)";
    }
}
