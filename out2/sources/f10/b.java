package f10;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;
    public final long b;
    public final long c;
    public final int d;
    public final int e;

    @NotNull
    public final String f;

    public b(@NotNull String str, long j, long j2, int i, int i2, @NotNull String str2) {
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = i;
        this.e = i2;
        this.f = str2;
    }

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1773749256") ? ((Long) iSurgeon.surgeon$dispatch("1773749256", new Object[]{this})).longValue() : this.c;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-552438758") ? ((Integer) iSurgeon.surgeon$dispatch("-552438758", new Object[]{this})).intValue() : this.e;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "19049990") ? (String) iSurgeon.surgeon$dispatch("19049990", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1301471778") ? (String) iSurgeon.surgeon$dispatch("1301471778", new Object[]{this}) : "AHE";
    }

    public final long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1549798175") ? ((Long) iSurgeon.surgeon$dispatch("-1549798175", new Object[]{this})).longValue() : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-188924953")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-188924953", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.a.equals(bVar.a) && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d && this.e == bVar.e && this.f.equals(bVar.f)) {
                }
            }
            return false;
        }
        return true;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "354855783") ? (String) iSurgeon.surgeon$dispatch("354855783", new Object[]{this}) : this.f;
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2110764425") ? ((Integer) iSurgeon.surgeon$dispatch("2110764425", new Object[]{this})).intValue() : this.d;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-889987682")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-889987682", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        long j = this.b;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.c;
        return ((this.f.hashCode() + ((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.d) * 31) + this.e) * 31)) * 31) + 64766;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-450030042")) {
            return (String) iSurgeon.surgeon$dispatch("-450030042", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("ImageTraceEvent(imageUrl=");
        sb.append(this.a);
        sb.append(", startTime=");
        sb.append(this.b);
        sb.append(", endTime=");
        sb.append(this.c);
        sb.append(", width=");
        sb.append(this.d);
        sb.append(", height=");
        sb.append(this.e);
        sb.append(", threadName=");
        return a0.b(sb, this.f, ", renderType=AHE)");
    }
}
