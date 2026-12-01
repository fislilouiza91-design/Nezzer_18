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
    public final long a;

    @NotNull
    public final String b;
    public final boolean c;

    public c(long j, @NotNull String str, boolean z) {
        i.f(str, "traceId");
        this.a = j;
        this.b = str;
        this.c = z;
    }

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1518851146") ? ((Long) iSurgeon.surgeon$dispatch("1518851146", new Object[]{this})).longValue() : this.a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2097595526") ? (String) iSurgeon.surgeon$dispatch("-2097595526", new Object[]{this}) : this.b;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1695319650") ? ((Boolean) iSurgeon.surgeon$dispatch("-1695319650", new Object[]{this})).booleanValue() : this.c;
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
        return this.a == cVar.a && i.a(this.b, cVar.b) && this.c == cVar.c;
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
        long j = this.a;
        int iA = d1.a(((int) (j ^ (j >>> 32))) * 31, 31, this.b);
        boolean z = this.c;
        return iA + (z ? 1 : z);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1524812516")) {
            return (String) iSurgeon.surgeon$dispatch("-1524812516", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SearchDataReceivedEvent(receiveTime=");
        sb.append(this.a);
        sb.append(", traceId=");
        sb.append(this.b);
        sb.append(", isEmptyResult=");
        return androidx.recyclerview.widget.c.c(sb, this.c, ')');
    }
}
