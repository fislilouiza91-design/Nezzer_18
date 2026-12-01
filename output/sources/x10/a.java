package x10;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f72631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f72632b;

    public a(@NotNull String query, @NotNull String productId) {
        i.f(query, "query");
        i.f(productId, "productId");
        this.f72631a = query;
        this.f72632b = productId;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "927810825") ? (String) iSurgeon.surgeon$dispatch("927810825", new Object[]{this}) : this.f72632b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1313917337") ? (String) iSurgeon.surgeon$dispatch("-1313917337", new Object[]{this}) : this.f72631a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-560301588")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-560301588", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f72631a, aVar.f72631a) && i.a(this.f72632b, aVar.f72632b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1179633059") ? ((Integer) iSurgeon.surgeon$dispatch("1179633059", new Object[]{this})).intValue() : this.f72632b.hashCode() + (this.f72631a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "922196161")) {
            return (String) iSurgeon.surgeon$dispatch("922196161", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ExposureRecord(query=");
        sb2.append(this.f72631a);
        sb2.append(", productId=");
        return z0.b(sb2, this.f72632b, ')');
    }
}
