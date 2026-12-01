package gy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.types.SearchBoxStyle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1021334038")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1021334038", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @NotNull
    public final SearchBoxStyle b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "518800537")) {
            return (SearchBoxStyle) iSurgeon.surgeon$dispatch("518800537", new Object[]{this});
        }
        return null;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1833002340")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1833002340", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1703564764")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1703564764", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        ((b) obj).getClass();
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1026195053")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1026195053", new Object[]{this})).intValue();
        }
        throw null;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1912390959") ? (String) iSurgeon.surgeon$dispatch("-1912390959", new Object[]{this}) : "SearchBarAppearanceState(style=null, isLightMode=false, atmosphereVisible=false, backArrowWhite=false)";
    }
}
