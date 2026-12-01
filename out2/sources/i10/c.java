package i10;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;
    public final boolean b;
    public final boolean c;

    @NotNull
    public final String d;
    public final boolean e;
    public final boolean f;
    public final float g;

    public c(@NotNull String str, boolean z, boolean z2, @NotNull String str2, boolean z3, boolean z4, float f) {
        i.f(str, "displayQuery");
        i.f(str2, "bgdImageUrl");
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = str2;
        this.e = z3;
        this.f = z4;
        this.g = f;
    }

    public static c a(c cVar, String str, String str2, boolean z, boolean z2, float f, int i) {
        String str3 = (i & 1) != 0 ? cVar.a : str;
        boolean z3 = (i & 4) != 0 ? cVar.c : false;
        String str4 = (i & 8) != 0 ? cVar.d : str2;
        boolean z4 = (i & 16) != 0 ? cVar.e : z;
        boolean z5 = (i & 32) != 0 ? cVar.f : z2;
        float f2 = (i & 64) != 0 ? cVar.g : f;
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "1243845804");
        boolean z6 = cVar.b;
        if (zSupport) {
            return (c) iSurgeon.surgeon$dispatch("1243845804", new Object[]{cVar, str3, Boolean.valueOf(z6), Boolean.valueOf(z3), str4, Boolean.valueOf(z4), Boolean.valueOf(z5), Float.valueOf(f2)});
        }
        i.f(str3, "displayQuery");
        i.f(str4, "bgdImageUrl");
        return new c(str3, z6, z3, str4, z4, z5, f2);
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "950459976") ? (String) iSurgeon.surgeon$dispatch("950459976", new Object[]{this}) : this.d;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1960283178") ? ((Boolean) iSurgeon.surgeon$dispatch("-1960283178", new Object[]{this})).booleanValue() : this.f;
    }

    public final float d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "35588073") ? ((Float) iSurgeon.surgeon$dispatch("35588073", new Object[]{this})).floatValue() : this.g;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1925640921") ? (String) iSurgeon.surgeon$dispatch("-1925640921", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "273312630")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("273312630", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.a, cVar.a) && this.b == cVar.b && this.c == cVar.c && i.a(this.d, cVar.d) && this.e == cVar.e && this.f == cVar.f && Float.valueOf(this.g).equals(Float.valueOf(cVar.g));
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1892669565") ? ((Boolean) iSurgeon.surgeon$dispatch("-1892669565", new Object[]{this})).booleanValue() : this.c;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-607371894") ? ((Boolean) iSurgeon.surgeon$dispatch("-607371894", new Object[]{this})).booleanValue() : this.e;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "97172430") ? ((Boolean) iSurgeon.surgeon$dispatch("97172430", new Object[]{this})).booleanValue() : this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final int hashCode() {
        ?? r3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1013445843")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1013445843", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        if (z) {
            r3 = z;
            r3 = 1;
        }
        r3 = z;
        int i = (iHashCode + r3) * 31;
        boolean z2 = this.c;
        ?? r4 = z2;
        if (z2) {
            r4 = 1;
        }
        int iA = d1.a((i + r4) * 31, 31, this.d);
        boolean z3 = this.e;
        ?? r5 = z3;
        if (z3) {
            r5 = 1;
        }
        int i2 = (iA + r5) * 31;
        boolean z4 = this.f;
        return Float.floatToIntBits(this.g) + ((i2 + (z4 ? 1 : z4)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "994433143")) {
            return (String) iSurgeon.surgeon$dispatch("994433143", new Object[]{this});
        }
        return "SearchBarState(displayQuery=" + this.a + ", isMainSearch=" + this.b + ", showNewBadge=" + this.c + ", bgdImageUrl=" + this.d + ", isLightMode=" + this.e + ", brandZoneActive=" + this.f + ", brandZoneBgAlpha=" + this.g + ')';
    }
}
