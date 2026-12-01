package f10;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Object f52583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f52584b;

    public e(@Nullable Object obj, @NotNull String str) {
        this.f52583a = obj;
        this.f52584b = str;
    }

    @Nullable
    public final Object a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-4390639") ? iSurgeon.surgeon$dispatch("-4390639", new Object[]{this}) : this.f52583a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1458285787") ? (String) iSurgeon.surgeon$dispatch("-1458285787", new Object[]{this}) : this.f52584b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1548707430")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1548707430", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return i.a(this.f52583a, eVar.f52583a) && i.a(this.f52584b, eVar.f52584b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "961603101")) {
            return ((Integer) iSurgeon.surgeon$dispatch("961603101", new Object[]{this})).intValue();
        }
        Object obj = this.f52583a;
        return this.f52584b.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1876966279")) {
            return (String) iSurgeon.surgeon$dispatch("1876966279", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("StreamChunkEvent(statisticData=");
        sb2.append(this.f52583a);
        sb2.append(", traceId=");
        return z0.b(sb2, this.f52584b, ')');
    }
}
