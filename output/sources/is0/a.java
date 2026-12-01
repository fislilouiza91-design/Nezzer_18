package is0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f56554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f56555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f56556c;

    public a(long j12, long j13, float f12) {
        this.f56554a = j12;
        this.f56555b = j13;
        this.f56556c = f12;
    }

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1477354387") ? ((Long) iSurgeon.surgeon$dispatch("-1477354387", new Object[]{this})).longValue() : this.f56555b;
    }

    public final float b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-437485184") ? ((Float) iSurgeon.surgeon$dispatch("-437485184", new Object[]{this})).floatValue() : this.f56556c;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1649143912") ? ((Long) iSurgeon.surgeon$dispatch("-1649143912", new Object[]{this})).longValue() : this.f56554a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "124509226")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("124509226", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f56554a == aVar.f56554a && this.f56555b == aVar.f56555b && Float.valueOf(this.f56556c).equals(Float.valueOf(aVar.f56556c));
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2131139615")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2131139615", new Object[]{this})).intValue();
        }
        long j12 = this.f56554a;
        long j13 = this.f56555b;
        return Float.floatToIntBits(this.f56556c) + (((((int) (j12 ^ (j12 >>> 32))) * 31) + ((int) (j13 ^ (j13 >>> 32)))) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "676494915")) {
            return (String) iSurgeon.surgeon$dispatch("676494915", new Object[]{this});
        }
        return "AvailableMem(maxKb=" + this.f56554a + ", availKb=" + this.f56555b + ", availRate=" + this.f56556c + ')';
    }
}
