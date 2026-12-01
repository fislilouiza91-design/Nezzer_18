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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f55548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f55549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f55550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f55551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f55552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f55553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f55554g;

    public c(@NotNull String displayQuery, boolean z12, boolean z13, @NotNull String bgdImageUrl, boolean z14, boolean z15, float f12) {
        i.f(displayQuery, "displayQuery");
        i.f(bgdImageUrl, "bgdImageUrl");
        this.f55548a = displayQuery;
        this.f55549b = z12;
        this.f55550c = z13;
        this.f55551d = bgdImageUrl;
        this.f55552e = z14;
        this.f55553f = z15;
        this.f55554g = f12;
    }

    public static c a(c cVar, String str, String str2, boolean z12, boolean z13, float f12, int i12) {
        String displayQuery = (i12 & 1) != 0 ? cVar.f55548a : str;
        boolean z14 = (i12 & 4) != 0 ? cVar.f55550c : false;
        String bgdImageUrl = (i12 & 8) != 0 ? cVar.f55551d : str2;
        boolean z15 = (i12 & 16) != 0 ? cVar.f55552e : z12;
        boolean z16 = (i12 & 32) != 0 ? cVar.f55553f : z13;
        float f13 = (i12 & 64) != 0 ? cVar.f55554g : f12;
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "1243845804");
        boolean z17 = cVar.f55549b;
        if (zSupport) {
            return (c) iSurgeon.surgeon$dispatch("1243845804", new Object[]{cVar, displayQuery, Boolean.valueOf(z17), Boolean.valueOf(z14), bgdImageUrl, Boolean.valueOf(z15), Boolean.valueOf(z16), Float.valueOf(f13)});
        }
        i.f(displayQuery, "displayQuery");
        i.f(bgdImageUrl, "bgdImageUrl");
        return new c(displayQuery, z17, z14, bgdImageUrl, z15, z16, f13);
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "950459976") ? (String) iSurgeon.surgeon$dispatch("950459976", new Object[]{this}) : this.f55551d;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1960283178") ? ((Boolean) iSurgeon.surgeon$dispatch("-1960283178", new Object[]{this})).booleanValue() : this.f55553f;
    }

    public final float d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "35588073") ? ((Float) iSurgeon.surgeon$dispatch("35588073", new Object[]{this})).floatValue() : this.f55554g;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1925640921") ? (String) iSurgeon.surgeon$dispatch("-1925640921", new Object[]{this}) : this.f55548a;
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
        return i.a(this.f55548a, cVar.f55548a) && this.f55549b == cVar.f55549b && this.f55550c == cVar.f55550c && i.a(this.f55551d, cVar.f55551d) && this.f55552e == cVar.f55552e && this.f55553f == cVar.f55553f && Float.valueOf(this.f55554g).equals(Float.valueOf(cVar.f55554g));
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1892669565") ? ((Boolean) iSurgeon.surgeon$dispatch("-1892669565", new Object[]{this})).booleanValue() : this.f55550c;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-607371894") ? ((Boolean) iSurgeon.surgeon$dispatch("-607371894", new Object[]{this})).booleanValue() : this.f55552e;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "97172430") ? ((Boolean) iSurgeon.surgeon$dispatch("97172430", new Object[]{this})).booleanValue() : this.f55549b;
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
        ?? r6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1013445843")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1013445843", new Object[]{this})).intValue();
        }
        int iHashCode = this.f55548a.hashCode() * 31;
        boolean z12 = this.f55549b;
        if (z12) {
            r6 = z12;
            r6 = 1;
        }
        r6 = z12;
        int i12 = (iHashCode + r6) * 31;
        boolean z13 = this.f55550c;
        ?? r12 = z13;
        if (z13) {
            r12 = 1;
        }
        int iA = d1.a((i12 + r12) * 31, 31, this.f55551d);
        boolean z14 = this.f55552e;
        ?? r13 = z14;
        if (z14) {
            r13 = 1;
        }
        int i13 = (iA + r13) * 31;
        boolean z15 = this.f55553f;
        return Float.floatToIntBits(this.f55554g) + ((i13 + (z15 ? 1 : z15)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "994433143")) {
            return (String) iSurgeon.surgeon$dispatch("994433143", new Object[]{this});
        }
        return "SearchBarState(displayQuery=" + this.f55548a + ", isMainSearch=" + this.f55549b + ", showNewBadge=" + this.f55550c + ", bgdImageUrl=" + this.f55551d + ", isLightMode=" + this.f55552e + ", brandZoneActive=" + this.f55553f + ", brandZoneBgAlpha=" + this.f55554g + ')';
    }
}
