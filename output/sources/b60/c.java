package b60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-222197179")) {
            return (String) iSurgeon.surgeon$dispatch("-222197179", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "776786659")) {
            return (String) iSurgeon.surgeon$dispatch("776786659", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final List<b> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1140964490")) {
            return (List) iSurgeon.surgeon$dispatch("1140964490", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1930826981")) {
            return (String) iSurgeon.surgeon$dispatch("1930826981", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1063480540")) {
            return (String) iSurgeon.surgeon$dispatch("-1063480540", new Object[]{this});
        }
        return null;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "907623971")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("907623971", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            ((c) obj).getClass();
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1615603750")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1615603750", new Object[]{this})).intValue();
        }
        return 0;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-816751766") ? (String) iSurgeon.surgeon$dispatch("-816751766", new Object[]{this}) : "InstallmentInfo(checkDetailText=null, costEveryMonthText=null, defaultInstallmentForm=null, freeTagText=null, icon=null, installmentFormList=null, interestTagText=null, interestText=null, monthText=null, originalAmount=null, planText=null, rangePrice=false, priceTagText=null, amountTextPrefix=null)";
    }
}
