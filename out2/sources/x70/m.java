package x70;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;
    public final boolean c;

    public m(@NotNull String str, @NotNull String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1902362378") ? (String) iSurgeon.surgeon$dispatch("1902362378", new Object[]{this}) : this.b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-720872980") ? ((Boolean) iSurgeon.surgeon$dispatch("-720872980", new Object[]{this})).booleanValue() : this.c;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2030619062") ? (String) iSurgeon.surgeon$dispatch("-2030619062", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "364657682")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("364657682", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.i.a(this.a, mVar.a) && kotlin.jvm.internal.i.a(this.b, mVar.b) && this.c == mVar.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "529961929")) {
            return ((Integer) iSurgeon.surgeon$dispatch("529961929", new Object[]{this})).intValue();
        }
        int iA = d1.a(this.a.hashCode() * 31, 31, this.b);
        boolean z = this.c;
        return iA + (z ? 1 : z);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-468837541")) {
            return (String) iSurgeon.surgeon$dispatch("-468837541", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("StatusTabItem(text=");
        sb.append(this.a);
        sb.append(", code=");
        sb.append(this.b);
        sb.append(", selected=");
        return androidx.recyclerview.widget.c.c(sb, this.c, ')');
    }
}
