package f10;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f52553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f52554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f52555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f52556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f52557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f52558f;

    public a(@NotNull String imageURL, @NotNull String renderType, int i12, long j12, long j13, long j14) {
        i.f(imageURL, "imageURL");
        i.f(renderType, "renderType");
        this.f52553a = imageURL;
        this.f52554b = j12;
        this.f52555c = j13;
        this.f52556d = j14;
        this.f52557e = renderType;
        this.f52558f = i12;
    }

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1871692394") ? ((Long) iSurgeon.surgeon$dispatch("1871692394", new Object[]{this})).longValue() : this.f52556d;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1829742628") ? ((Long) iSurgeon.surgeon$dispatch("1829742628", new Object[]{this})).longValue() : this.f52555c;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "299684292") ? (String) iSurgeon.surgeon$dispatch("299684292", new Object[]{this}) : this.f52553a;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-248954437") ? ((Integer) iSurgeon.surgeon$dispatch("-248954437", new Object[]{this})).intValue() : this.f52558f;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-558362016") ? (String) iSurgeon.surgeon$dispatch("-558362016", new Object[]{this}) : this.f52557e;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-727518555")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-727518555", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f52553a, aVar.f52553a) && this.f52554b == aVar.f52554b && this.f52555c == aVar.f52555c && this.f52556d == aVar.f52556d && i.a(this.f52557e, aVar.f52557e) && this.f52558f == aVar.f52558f;
    }

    public final long f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "792942751") ? ((Long) iSurgeon.surgeon$dispatch("792942751", new Object[]{this})).longValue() : this.f52554b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-454373284")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-454373284", new Object[]{this})).intValue();
        }
        int iHashCode = this.f52553a.hashCode() * 31;
        long j12 = this.f52554b;
        int i12 = (iHashCode + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.f52555c;
        int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
        long j14 = this.f52556d;
        return d1.a((i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31, 31, this.f52557e) + this.f52558f;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "33437480")) {
            return (String) iSurgeon.surgeon$dispatch("33437480", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ImageLoadDetail(imageURL=");
        sb2.append(this.f52553a);
        sb2.append(", startTime=");
        sb2.append(this.f52554b);
        sb2.append(", finishTime=");
        sb2.append(this.f52555c);
        sb2.append(", costTime=");
        sb2.append(this.f52556d);
        sb2.append(", renderType=");
        sb2.append(this.f52557e);
        sb2.append(", index=");
        return android.taobao.windvane.webview.c.a(sb2, this.f52558f, ')');
    }
}
