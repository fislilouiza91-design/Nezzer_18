package f10;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f52559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f52560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f52561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f52562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f52563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f52564f;

    public b(@NotNull String str, long j12, long j13, int i12, int i13, @NotNull String str2) {
        this.f52559a = str;
        this.f52560b = j12;
        this.f52561c = j13;
        this.f52562d = i12;
        this.f52563e = i13;
        this.f52564f = str2;
    }

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1773749256") ? ((Long) iSurgeon.surgeon$dispatch("1773749256", new Object[]{this})).longValue() : this.f52561c;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-552438758") ? ((Integer) iSurgeon.surgeon$dispatch("-552438758", new Object[]{this})).intValue() : this.f52563e;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "19049990") ? (String) iSurgeon.surgeon$dispatch("19049990", new Object[]{this}) : this.f52559a;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1301471778") ? (String) iSurgeon.surgeon$dispatch("1301471778", new Object[]{this}) : "AHE";
    }

    public final long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1549798175") ? ((Long) iSurgeon.surgeon$dispatch("-1549798175", new Object[]{this})).longValue() : this.f52560b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-188924953")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-188924953", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f52559a.equals(bVar.f52559a) && this.f52560b == bVar.f52560b && this.f52561c == bVar.f52561c && this.f52562d == bVar.f52562d && this.f52563e == bVar.f52563e && this.f52564f.equals(bVar.f52564f)) {
                }
            }
            return false;
        }
        return true;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "354855783") ? (String) iSurgeon.surgeon$dispatch("354855783", new Object[]{this}) : this.f52564f;
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2110764425") ? ((Integer) iSurgeon.surgeon$dispatch("2110764425", new Object[]{this})).intValue() : this.f52562d;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-889987682")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-889987682", new Object[]{this})).intValue();
        }
        int iHashCode = this.f52559a.hashCode() * 31;
        long j12 = this.f52560b;
        int i12 = (iHashCode + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.f52561c;
        return ((this.f52564f.hashCode() + ((((((i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31) + this.f52562d) * 31) + this.f52563e) * 31)) * 31) + 64766;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-450030042")) {
            return (String) iSurgeon.surgeon$dispatch("-450030042", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ImageTraceEvent(imageUrl=");
        sb2.append(this.f52559a);
        sb2.append(", startTime=");
        sb2.append(this.f52560b);
        sb2.append(", endTime=");
        sb2.append(this.f52561c);
        sb2.append(", width=");
        sb2.append(this.f52562d);
        sb2.append(", height=");
        sb2.append(this.f52563e);
        sb2.append(", threadName=");
        return a0.b(sb2, this.f52564f, ", renderType=AHE)");
    }
}
