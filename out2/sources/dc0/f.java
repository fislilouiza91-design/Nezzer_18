package dc0;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final double f;

    @Nullable
    public final JSONArray g;

    public f(boolean z, int i, int i2, int i3, int i4, double d, @Nullable JSONArray jSONArray) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = d;
        this.g = jSONArray;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-853658470") ? ((Integer) iSurgeon.surgeon$dispatch("-853658470", new Object[]{this})).intValue() : this.c;
    }

    @Nullable
    public final JSONArray b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2138992617") ? (JSONArray) iSurgeon.surgeon$dispatch("2138992617", new Object[]{this}) : this.g;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-525671426") ? ((Integer) iSurgeon.surgeon$dispatch("-525671426", new Object[]{this})).intValue() : this.d;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1584933160") ? ((Integer) iSurgeon.surgeon$dispatch("1584933160", new Object[]{this})).intValue() : this.b;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1924193241") ? ((Integer) iSurgeon.surgeon$dispatch("-1924193241", new Object[]{this})).intValue() : this.e;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1342620330")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1342620330", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a == fVar.a && this.b == fVar.b && this.c == fVar.c && this.d == fVar.d && this.e == fVar.e && Double.valueOf(this.f).equals(Double.valueOf(fVar.f)) && i.a(this.g, fVar.g);
    }

    public final double f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-298116003") ? ((Double) iSurgeon.surgeon$dispatch("-298116003", new Object[]{this})).doubleValue() : this.f;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1436796483") ? ((Boolean) iSurgeon.surgeon$dispatch("-1436796483", new Object[]{this})).booleanValue() : this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-202990323")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-202990323", new Object[]{this})).intValue();
        }
        boolean z = this.a;
        int i = (((((((((z ? 1 : z) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.f);
        int i2 = (i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        JSONArray jSONArray = this.g;
        return i2 + (jSONArray != null ? jSONArray.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1854848361")) {
            return (String) iSurgeon.surgeon$dispatch("-1854848361", new Object[]{this});
        }
        return "TabConfig(showIndicator=" + this.a + ", indicatorHeight=" + this.b + ", bottomLineColor=" + this.c + ", indicatorColor=" + this.d + ", selectedIndex=" + this.e + ", selectedItemScale=" + this.f + ", data=" + this.g + ')';
    }
}
