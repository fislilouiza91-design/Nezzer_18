package v00;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f71150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f71151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f71152c;

    public c(long j12, @NotNull String traceId, boolean z12) {
        i.f(traceId, "traceId");
        this.f71150a = j12;
        this.f71151b = traceId;
        this.f71152c = z12;
    }

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1518851146") ? ((Long) iSurgeon.surgeon$dispatch("1518851146", new Object[]{this})).longValue() : this.f71150a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2097595526") ? (String) iSurgeon.surgeon$dispatch("-2097595526", new Object[]{this}) : this.f71151b;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1695319650") ? ((Boolean) iSurgeon.surgeon$dispatch("-1695319650", new Object[]{this})).booleanValue() : this.f71152c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "192046641")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("192046641", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f71150a == cVar.f71150a && i.a(this.f71151b, cVar.f71151b) && this.f71152c == cVar.f71152c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1917508584")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1917508584", new Object[]{this})).intValue();
        }
        long j12 = this.f71150a;
        int iA = d1.a(((int) (j12 ^ (j12 >>> 32))) * 31, 31, this.f71151b);
        boolean z12 = this.f71152c;
        return iA + (z12 ? 1 : z12);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1524812516")) {
            return (String) iSurgeon.surgeon$dispatch("-1524812516", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SearchDataReceivedEvent(receiveTime=");
        sb2.append(this.f71150a);
        sb2.append(", traceId=");
        sb2.append(this.f71151b);
        sb2.append(", isEmptyResult=");
        return androidx.recyclerview.widget.c.c(sb2, this.f71152c, ')');
    }
}
