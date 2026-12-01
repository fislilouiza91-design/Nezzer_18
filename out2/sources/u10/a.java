package u10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "805704125")) {
            return (String) iSurgeon.surgeon$dispatch("805704125", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-694107689")) {
            return (String) iSurgeon.surgeon$dispatch("-694107689", new Object[]{this});
        }
        return null;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "913025316")) {
            return ((Integer) iSurgeon.surgeon$dispatch("913025316", new Object[]{this})).intValue();
        }
        return 0;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "919121163")) {
            return (String) iSurgeon.surgeon$dispatch("919121163", new Object[]{this});
        }
        return null;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-185204517")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-185204517", new Object[]{this, obj})).booleanValue();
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
        if (InstrumentAPI.support(iSurgeon, "689769106")) {
            return ((Integer) iSurgeon.surgeon$dispatch("689769106", new Object[]{this})).intValue();
        }
        throw null;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-334696526") ? (String) iSurgeon.surgeon$dispatch("-334696526", new Object[]{this}) : "CardRenderFailedEvent(message=null, position=0, templateName=null, bizType=null)";
    }
}
