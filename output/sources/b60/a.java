package b60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-200020831")) {
            return (String) iSurgeon.surgeon$dispatch("-200020831", new Object[]{this});
        }
        return null;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-56765112")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-56765112", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                ((a) obj).getClass();
                if (!Double.valueOf(0.0d).equals(Double.valueOf(0.0d))) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1993169151")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1993169151", new Object[]{this})).intValue();
        }
        long jDoubleToLongBits = Double.doubleToLongBits(0.0d);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-648042267") ? (String) iSurgeon.surgeon$dispatch("-648042267", new Object[]{this}) : "Amount(currency=null, formatedAmount=null, value=0.0)";
    }
}
