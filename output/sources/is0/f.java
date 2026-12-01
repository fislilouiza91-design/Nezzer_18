package is0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f56577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f56578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f56579c;

    public f(float f12, float f13, float f14) {
        this.f56577a = f12;
        this.f56578b = f13;
        this.f56579c = f14;
    }

    public final float a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1365567412") ? ((Float) iSurgeon.surgeon$dispatch("1365567412", new Object[]{this})).floatValue() : this.f56577a;
    }

    public final float b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-572624253") ? ((Float) iSurgeon.surgeon$dispatch("-572624253", new Object[]{this})).floatValue() : this.f56578b;
    }

    public final float c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "598128592") ? ((Float) iSurgeon.surgeon$dispatch("598128592", new Object[]{this})).floatValue() : this.f56579c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1798510258")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1798510258", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.valueOf(this.f56577a).equals(Float.valueOf(fVar.f56577a)) && Float.valueOf(this.f56578b).equals(Float.valueOf(fVar.f56578b)) && Float.valueOf(this.f56579c).equals(Float.valueOf(fVar.f56579c));
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1247194729") ? ((Integer) iSurgeon.surgeon$dispatch("1247194729", new Object[]{this})).intValue() : Float.floatToIntBits(this.f56579c) + ((Float.floatToIntBits(this.f56578b) + (Float.floatToIntBits(this.f56577a) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1030919355")) {
            return (String) iSurgeon.surgeon$dispatch("1030919355", new Object[]{this});
        }
        return "MemStatusThreshold(critical=" + this.f56577a + ", low=" + this.f56578b + ", moderate=" + this.f56579c + ')';
    }
}
