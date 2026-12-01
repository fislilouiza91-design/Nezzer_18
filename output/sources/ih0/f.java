package ih0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f55975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f55976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<e> f55977c;

    /* JADX WARN: Multi-variable type inference failed */
    public f(@NotNull String str, int i12, @NotNull List<? extends e> marks) {
        i.f(marks, "marks");
        this.f55975a = str;
        this.f55976b = i12;
        this.f55977c = marks;
    }

    @NotNull
    public final List<e> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1509548462") ? (List) iSurgeon.surgeon$dispatch("-1509548462", new Object[]{this}) : this.f55977c;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2006575794") ? ((Integer) iSurgeon.surgeon$dispatch("2006575794", new Object[]{this})).intValue() : this.f55976b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-840604694") ? (String) iSurgeon.surgeon$dispatch("-840604694", new Object[]{this}) : this.f55975a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "766590246")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("766590246", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return i.a(this.f55975a, fVar.f55975a) && this.f55976b == fVar.f55976b && i.a(this.f55977c, fVar.f55977c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "683162845") ? ((Integer) iSurgeon.surgeon$dispatch("683162845", new Object[]{this})).intValue() : this.f55977c.hashCode() + (((this.f55975a.hashCode() * 31) + this.f55976b) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-893829945")) {
            return (String) iSurgeon.surgeon$dispatch("-893829945", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("TagStackEntry(tagName=");
        sb2.append(this.f55975a);
        sb2.append(", startIndex=");
        sb2.append(this.f55976b);
        sb2.append(", marks=");
        return d20.c.a(sb2, this.f55977c, ')');
    }
}
