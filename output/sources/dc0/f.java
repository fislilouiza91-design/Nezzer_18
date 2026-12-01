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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f51197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f51198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f51199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f51200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f51201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f51202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final JSONArray f51203g;

    public f(boolean z12, int i12, int i13, int i14, int i15, double d12, @Nullable JSONArray jSONArray) {
        this.f51197a = z12;
        this.f51198b = i12;
        this.f51199c = i13;
        this.f51200d = i14;
        this.f51201e = i15;
        this.f51202f = d12;
        this.f51203g = jSONArray;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-853658470") ? ((Integer) iSurgeon.surgeon$dispatch("-853658470", new Object[]{this})).intValue() : this.f51199c;
    }

    @Nullable
    public final JSONArray b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2138992617") ? (JSONArray) iSurgeon.surgeon$dispatch("2138992617", new Object[]{this}) : this.f51203g;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-525671426") ? ((Integer) iSurgeon.surgeon$dispatch("-525671426", new Object[]{this})).intValue() : this.f51200d;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1584933160") ? ((Integer) iSurgeon.surgeon$dispatch("1584933160", new Object[]{this})).intValue() : this.f51198b;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1924193241") ? ((Integer) iSurgeon.surgeon$dispatch("-1924193241", new Object[]{this})).intValue() : this.f51201e;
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
        return this.f51197a == fVar.f51197a && this.f51198b == fVar.f51198b && this.f51199c == fVar.f51199c && this.f51200d == fVar.f51200d && this.f51201e == fVar.f51201e && Double.valueOf(this.f51202f).equals(Double.valueOf(fVar.f51202f)) && i.a(this.f51203g, fVar.f51203g);
    }

    public final double f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-298116003") ? ((Double) iSurgeon.surgeon$dispatch("-298116003", new Object[]{this})).doubleValue() : this.f51202f;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1436796483") ? ((Boolean) iSurgeon.surgeon$dispatch("-1436796483", new Object[]{this})).booleanValue() : this.f51197a;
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
        boolean z12 = this.f51197a;
        int i12 = (((((((((z12 ? 1 : z12) * 31) + this.f51198b) * 31) + this.f51199c) * 31) + this.f51200d) * 31) + this.f51201e) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.f51202f);
        int i13 = (i12 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        JSONArray jSONArray = this.f51203g;
        return i13 + (jSONArray != null ? jSONArray.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1854848361")) {
            return (String) iSurgeon.surgeon$dispatch("-1854848361", new Object[]{this});
        }
        return "TabConfig(showIndicator=" + this.f51197a + ", indicatorHeight=" + this.f51198b + ", bottomLineColor=" + this.f51199c + ", indicatorColor=" + this.f51200d + ", selectedIndex=" + this.f51201e + ", selectedItemScale=" + this.f51202f + ", data=" + this.f51203g + ')';
    }
}
