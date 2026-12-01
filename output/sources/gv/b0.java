package gv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    static {
        new LinkedHashMap();
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1070635467")) {
            return (String) iSurgeon.surgeon$dispatch("-1070635467", new Object[]{this});
        }
        return null;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1293277717")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1293277717", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!b0.class.equals(obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.android.aeflash.health.rendering.metrics.StateInfo");
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "91920332")) {
            return ((Integer) iSurgeon.surgeon$dispatch("91920332", new Object[]{this})).intValue();
        }
        throw null;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1746387528") ? (String) iSurgeon.surgeon$dispatch("-1746387528", new Object[]{this}) : "null: null";
    }
}
