package l90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final Boolean a;

    @Nullable
    public final Boolean b;

    public d() {
        this(3);
    }

    @Nullable
    public final Boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "152225642") ? (Boolean) iSurgeon.surgeon$dispatch("152225642", new Object[]{this}) : this.a;
    }

    @Nullable
    public final Boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1235118050") ? (Boolean) iSurgeon.surgeon$dispatch("-1235118050", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1118975682")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1118975682", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return i.a(this.a, dVar.a) && i.a(this.b, dVar.b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1755318027")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1755318027", new Object[]{this})).intValue();
        }
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.b;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "783168431")) {
            return (String) iSurgeon.surgeon$dispatch("783168431", new Object[]{this});
        }
        return "TrackingViewVisibility(errorVisible=" + this.a + ", loadingVisible=" + this.b + ')';
    }

    public /* synthetic */ d(int i) {
        this(null, (i & 2) != 0 ? null : Boolean.TRUE);
    }

    public d(@Nullable Boolean bool, @Nullable Boolean bool2) {
        this.a = bool;
        this.b = bool2;
    }
}
