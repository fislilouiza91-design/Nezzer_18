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

    @NotNull
    public final String a;

    @NotNull
    public final CheckBoxState b;

    @Nullable
    public final String c;

    public b(@NotNull String str, @NotNull CheckBoxState checkBoxState, @Nullable String str2) {
        kotlin.jvm.internal.i.f(str, "orderId");
        kotlin.jvm.internal.i.f(checkBoxState, "state");
        this.a = str;
        this.b = checkBoxState;
        this.c = str2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1044452370") ? (String) iSurgeon.surgeon$dispatch("1044452370", new Object[]{this}) : this.a;
    }

    @NotNull
    public final CheckBoxState b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-999220265") ? (CheckBoxState) iSurgeon.surgeon$dispatch("-999220265", new Object[]{this}) : this.b;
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
        return kotlin.jvm.internal.i.a(this.a, bVar.a) && this.b == bVar.b && kotlin.jvm.internal.i.a(this.c, bVar.c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-601188103")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-601188103", new Object[]{this})).intValue();
        }
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "381623339")) {
            return (String) iSurgeon.surgeon$dispatch("381623339", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CheckBoxResult(orderId=");
        sb.append(this.a);
        sb.append(", state=");
        sb.append(this.b);
        sb.append(", disableReason=");
        return z0.b(sb, this.c, ')');
    }
}
