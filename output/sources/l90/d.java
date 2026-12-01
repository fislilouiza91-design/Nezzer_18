package l90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Boolean f60633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Boolean f60634b;

    public d() {
        this(3);
    }

    @Nullable
    public final Boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "152225642") ? (Boolean) iSurgeon.surgeon$dispatch("152225642", new Object[]{this}) : this.f60633a;
    }

    @Nullable
    public final Boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1235118050") ? (Boolean) iSurgeon.surgeon$dispatch("-1235118050", new Object[]{this}) : this.f60634b;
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
        return i.a(this.f60633a, dVar.f60633a) && i.a(this.f60634b, dVar.f60634b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1755318027")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1755318027", new Object[]{this})).intValue();
        }
        Boolean bool = this.f60633a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.f60634b;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "783168431")) {
            return (String) iSurgeon.surgeon$dispatch("783168431", new Object[]{this});
        }
        return "TrackingViewVisibility(errorVisible=" + this.f60633a + ", loadingVisible=" + this.f60634b + ')';
    }

    public /* synthetic */ d(int i12) {
        this(null, (i12 & 2) != 0 ? null : Boolean.TRUE);
    }

    public d(@Nullable Boolean bool, @Nullable Boolean bool2) {
        this.f60633a = bool;
        this.f60634b = bool2;
    }
}
