package dc0;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;
    public final boolean b;

    @NotNull
    public final String c;

    @Nullable
    public final String d;
    public final int e;
    public final float f;
    public final int g;
    public final float h;

    public d(@NotNull String str, boolean z, @NotNull String str2, @Nullable String str3, int i, float f, int i2, float f2) {
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = str3;
        this.e = i;
        this.f = f;
        this.g = i2;
        this.h = f2;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-797370873") ? (String) iSurgeon.surgeon$dispatch("-797370873", new Object[]{this}) : this.d;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "582376654") ? ((Integer) iSurgeon.surgeon$dispatch("582376654", new Object[]{this})).intValue() : this.g;
    }

    public final float c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1319123205") ? ((Float) iSurgeon.surgeon$dispatch("-1319123205", new Object[]{this})).floatValue() : this.h;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1041473067") ? ((Boolean) iSurgeon.surgeon$dispatch("-1041473067", new Object[]{this})).booleanValue() : this.b;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1150465434") ? ((Integer) iSurgeon.surgeon$dispatch("1150465434", new Object[]{this})).intValue() : this.e;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-238957464")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-238957464", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return i.a(this.a, dVar.a) && this.b == dVar.b && i.a(this.c, dVar.c) && i.a(this.d, dVar.d) && this.e == dVar.e && Float.valueOf(this.f).equals(Float.valueOf(dVar.f)) && this.g == dVar.g && Float.valueOf(this.h).equals(Float.valueOf(dVar.h));
    }

    public final float f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1854987089") ? ((Float) iSurgeon.surgeon$dispatch("-1854987089", new Object[]{this})).floatValue() : this.f;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1574554133") ? (String) iSurgeon.surgeon$dispatch("-1574554133", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-171780869") ? (String) iSurgeon.surgeon$dispatch("-171780869", new Object[]{this}) : this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "67342367")) {
            return ((Integer) iSurgeon.surgeon$dispatch("67342367", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        int iA = d1.a((iHashCode + (z ? 1 : z)) * 31, 31, this.c);
        String str = this.d;
        return Float.floatToIntBits(this.h) + ((((Float.floatToIntBits(this.f) + ((((iA + (str != null ? str.hashCode() : 0)) * 31) + this.e) * 31)) * 31) + this.g) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2001037883")) {
            return (String) iSurgeon.surgeon$dispatch("-2001037883", new Object[]{this});
        }
        return "TabBean(title=" + this.a + ", select=" + this.b + ", subTitle=" + this.c + ", imageUrl=" + ((Object) this.d) + ", selectedTitleColor=" + this.e + ", selectedTitleSize=" + this.f + ", normalTitleColor=" + this.g + ", normalTitleSize=" + this.h + ')';
    }
}
