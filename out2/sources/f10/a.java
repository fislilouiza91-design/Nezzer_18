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

    @NotNull
    public final String a;
    public final long b;
    public final long c;
    public final long d;

    @NotNull
    public final String e;
    public final int f;

    public a(@NotNull String str, @NotNull String str2, int i, long j, long j2, long j3) {
        i.f(str, "imageURL");
        i.f(str2, "renderType");
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = str2;
        this.f = i;
    }

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1871692394") ? ((Long) iSurgeon.surgeon$dispatch("1871692394", new Object[]{this})).longValue() : this.d;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1829742628") ? ((Long) iSurgeon.surgeon$dispatch("1829742628", new Object[]{this})).longValue() : this.c;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "299684292") ? (String) iSurgeon.surgeon$dispatch("299684292", new Object[]{this}) : this.a;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-248954437") ? ((Integer) iSurgeon.surgeon$dispatch("-248954437", new Object[]{this})).intValue() : this.f;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-558362016") ? (String) iSurgeon.surgeon$dispatch("-558362016", new Object[]{this}) : this.e;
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
        return i.a(this.a, aVar.a) && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && i.a(this.e, aVar.e) && this.f == aVar.f;
    }

    public final long f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "792942751") ? ((Long) iSurgeon.surgeon$dispatch("792942751", new Object[]{this})).longValue() : this.b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-454373284")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-454373284", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        long j = this.b;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.c;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.d;
        return d1.a((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31, 31, this.e) + this.f;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "33437480")) {
            return (String) iSurgeon.surgeon$dispatch("33437480", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("ImageLoadDetail(imageURL=");
        sb.append(this.a);
        sb.append(", startTime=");
        sb.append(this.b);
        sb.append(", finishTime=");
        sb.append(this.c);
        sb.append(", costTime=");
        sb.append(this.d);
        sb.append(", renderType=");
        sb.append(this.e);
        sb.append(", index=");
        return android.taobao.windvane.webview.c.a(sb, this.f, ')');
    }
}
