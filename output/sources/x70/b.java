package x70;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.types.CheckBoxState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f72846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CheckBoxState f72847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f72848c;

    public b(@NotNull String orderId, @NotNull CheckBoxState state, @Nullable String str) {
        kotlin.jvm.internal.i.f(orderId, "orderId");
        kotlin.jvm.internal.i.f(state, "state");
        this.f72846a = orderId;
        this.f72847b = state;
        this.f72848c = str;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1044452370") ? (String) iSurgeon.surgeon$dispatch("1044452370", new Object[]{this}) : this.f72846a;
    }

    @NotNull
    public final CheckBoxState b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-999220265") ? (CheckBoxState) iSurgeon.surgeon$dispatch("-999220265", new Object[]{this}) : this.f72847b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1686118078")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1686118078", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.i.a(this.f72846a, bVar.f72846a) && this.f72847b == bVar.f72847b && kotlin.jvm.internal.i.a(this.f72848c, bVar.f72848c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-601188103")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-601188103", new Object[]{this})).intValue();
        }
        int iHashCode = (this.f72847b.hashCode() + (this.f72846a.hashCode() * 31)) * 31;
        String str = this.f72848c;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "381623339")) {
            return (String) iSurgeon.surgeon$dispatch("381623339", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CheckBoxResult(orderId=");
        sb2.append(this.f72846a);
        sb2.append(", state=");
        sb2.append(this.f72847b);
        sb2.append(", disableReason=");
        return z0.b(sb2, this.f72848c, ')');
    }
}
