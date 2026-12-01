package lw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;
    public final long b;

    public d(long j, boolean z) {
        this.a = z;
        this.b = j;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "238541506") ? ((Boolean) iSurgeon.surgeon$dispatch("238541506", new Object[]{this})).booleanValue() : this.a;
    }

    public final boolean b(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1883427866")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1883427866", new Object[]{this, Long.valueOf(j)})).booleanValue();
        }
        return j >= this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1171730882")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1171730882", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && this.b == dVar.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "741534073")) {
            return ((Integer) iSurgeon.surgeon$dispatch("741534073", new Object[]{this})).intValue();
        }
        boolean z = this.a;
        ?? r0 = z ? 1 : z;
        long j = this.b;
        return (r0 * 31) + ((int) (j ^ (j >>> 32)));
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1219372117")) {
            return (String) iSurgeon.surgeon$dispatch("-1219372117", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("PigCacheInfo(showRedDot=");
        sb.append(this.a);
        sb.append(", expireTimestamp=");
        return androidx.appcompat.view.menu.a.b(sb, this.b, ')');
    }
}
