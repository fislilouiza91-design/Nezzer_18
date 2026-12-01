package lw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f61463b;

    public d(long j12, boolean z12) {
        this.f61462a = z12;
        this.f61463b = j12;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "238541506") ? ((Boolean) iSurgeon.surgeon$dispatch("238541506", new Object[]{this})).booleanValue() : this.f61462a;
    }

    public final boolean b(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1883427866")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1883427866", new Object[]{this, Long.valueOf(j12)})).booleanValue();
        }
        return j12 >= this.f61463b;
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
        return this.f61462a == dVar.f61462a && this.f61463b == dVar.f61463b;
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
        boolean z12 = this.f61462a;
        ?? r1 = z12 ? 1 : z12;
        long j12 = this.f61463b;
        return (r1 * 31) + ((int) (j12 ^ (j12 >>> 32)));
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1219372117")) {
            return (String) iSurgeon.surgeon$dispatch("-1219372117", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PigCacheInfo(showRedDot=");
        sb2.append(this.f61462a);
        sb2.append(", expireTimestamp=");
        return androidx.appcompat.view.menu.a.b(sb2, this.f61463b, ')');
    }
}
