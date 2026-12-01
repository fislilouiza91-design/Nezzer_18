package a60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f232b;

    public f(long j12, boolean z12) {
        this.f231a = z12;
        this.f232b = j12;
    }

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "135243502") ? ((Long) iSurgeon.surgeon$dispatch("135243502", new Object[]{this})).longValue() : this.f232b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1481116225") ? ((Boolean) iSurgeon.surgeon$dispatch("1481116225", new Object[]{this})).booleanValue() : this.f231a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1521496890")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1521496890", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f231a == fVar.f231a && this.f232b == fVar.f232b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "997055217")) {
            return ((Integer) iSurgeon.surgeon$dispatch("997055217", new Object[]{this})).intValue();
        }
        boolean z12 = this.f231a;
        ?? r1 = z12 ? 1 : z12;
        long j12 = this.f232b;
        return (r1 * 31) + ((int) (j12 ^ (j12 >>> 32)));
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1033439539")) {
            return (String) iSurgeon.surgeon$dispatch("1033439539", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SearchBarVisibilityTrigger(visible=");
        sb2.append(this.f231a);
        sb2.append(", nanoTime=");
        return androidx.appcompat.view.menu.a.b(sb2, this.f232b, ')');
    }
}
