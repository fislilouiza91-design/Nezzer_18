package gy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f54094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f54095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f54096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f54097d;

    public a() {
        this(15, null, false);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "538817217") ? (String) iSurgeon.surgeon$dispatch("538817217", new Object[]{this}) : this.f54094a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1597296317") ? ((Boolean) iSurgeon.surgeon$dispatch("1597296317", new Object[]{this})).booleanValue() : this.f54096c;
    }

    public final float c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1348597278") ? ((Float) iSurgeon.surgeon$dispatch("-1348597278", new Object[]{this})).floatValue() : this.f54097d;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1332037763") ? ((Boolean) iSurgeon.surgeon$dispatch("1332037763", new Object[]{this})).booleanValue() : this.f54095b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1475001629")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1475001629", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.i.a(this.f54094a, aVar.f54094a) && this.f54095b == aVar.f54095b && this.f54096c == aVar.f54096c && Float.valueOf(this.f54097d).equals(Float.valueOf(aVar.f54097d));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final int hashCode() {
        ?? r6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1128696532")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1128696532", new Object[]{this})).intValue();
        }
        int iHashCode = this.f54094a.hashCode() * 31;
        boolean z12 = this.f54095b;
        if (z12) {
            r6 = z12;
            r6 = 1;
        }
        r6 = z12;
        int i12 = (iHashCode + r6) * 31;
        boolean z13 = this.f54096c;
        return Float.floatToIntBits(this.f54097d) + ((i12 + (z13 ? 1 : z13)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-407913552")) {
            return (String) iSurgeon.surgeon$dispatch("-407913552", new Object[]{this});
        }
        return "SearchBarAppearance(bgdImageUrl=" + this.f54094a + ", isLightMode=" + this.f54095b + ", brandZoneActive=" + this.f54096c + ", brandZoneBgAlpha=" + this.f54097d + ')';
    }

    public a(float f12, @NotNull String bgdImageUrl, boolean z12, boolean z13) {
        kotlin.jvm.internal.i.f(bgdImageUrl, "bgdImageUrl");
        this.f54094a = bgdImageUrl;
        this.f54095b = z12;
        this.f54096c = z13;
        this.f54097d = f12;
    }

    public /* synthetic */ a(int i12, String str, boolean z12) {
        this(0.0f, (i12 & 1) != 0 ? "" : str, false, (i12 & 4) != 0 ? false : z12);
    }
}
