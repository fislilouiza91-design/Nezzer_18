package x70;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f72888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f72889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f72890c;

    public m(@NotNull String str, @NotNull String str2, boolean z12) {
        this.f72888a = str;
        this.f72889b = str2;
        this.f72890c = z12;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1902362378") ? (String) iSurgeon.surgeon$dispatch("1902362378", new Object[]{this}) : this.f72889b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-720872980") ? ((Boolean) iSurgeon.surgeon$dispatch("-720872980", new Object[]{this})).booleanValue() : this.f72890c;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2030619062") ? (String) iSurgeon.surgeon$dispatch("-2030619062", new Object[]{this}) : this.f72888a;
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
        return kotlin.jvm.internal.i.a(this.f72888a, mVar.f72888a) && kotlin.jvm.internal.i.a(this.f72889b, mVar.f72889b) && this.f72890c == mVar.f72890c;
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
        int iA = d1.a(this.f72888a.hashCode() * 31, 31, this.f72889b);
        boolean z12 = this.f72890c;
        return iA + (z12 ? 1 : z12);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-468837541")) {
            return (String) iSurgeon.surgeon$dispatch("-468837541", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("StatusTabItem(text=");
        sb2.append(this.f72888a);
        sb2.append(", code=");
        sb2.append(this.f72889b);
        sb2.append(", selected=");
        return androidx.recyclerview.widget.c.c(sb2, this.f72890c, ')');
    }
}
