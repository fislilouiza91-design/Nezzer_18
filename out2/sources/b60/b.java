package b60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "443257418")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("443257418", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1993087216")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1993087216", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Nullable
    public final a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1656224638")) {
            return (a) iSurgeon.surgeon$dispatch("-1656224638", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final a d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2066470658")) {
            return (a) iSurgeon.surgeon$dispatch("2066470658", new Object[]{this});
        }
        return null;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1045583309")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1045583309", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            ((b) obj).getClass();
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "30770052")) {
            return ((Integer) iSurgeon.surgeon$dispatch("30770052", new Object[]{this})).intValue();
        }
        return 0;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-834979584") ? (String) iSurgeon.surgeon$dispatch("-834979584", new Object[]{this}) : "InstallmentForm(hasInterestFee=false, installmentTerm=0, termAmount=null, termTotalAmount=null, termTotalInterestFee=null)";
    }
}
