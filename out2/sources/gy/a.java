package gy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;
    public final boolean b;
    public final boolean c;
    public final float d;

    public a() {
        this(15, null, false);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "538817217") ? (String) iSurgeon.surgeon$dispatch("538817217", new Object[]{this}) : this.a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1597296317") ? ((Boolean) iSurgeon.surgeon$dispatch("1597296317", new Object[]{this})).booleanValue() : this.c;
    }

    public final float c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1348597278") ? ((Float) iSurgeon.surgeon$dispatch("-1348597278", new Object[]{this})).floatValue() : this.d;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1332037763") ? ((Boolean) iSurgeon.surgeon$dispatch("1332037763", new Object[]{this})).booleanValue() : this.b;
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
        return kotlin.jvm.internal.i.a(this.a, aVar.a) && this.b == aVar.b && this.c == aVar.c && Float.valueOf(this.d).equals(Float.valueOf(aVar.d));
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
        ?? r2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1128696532")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1128696532", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        if (z) {
            r2 = z;
            r2 = 1;
        }
        r2 = z;
        int i = (iHashCode + r2) * 31;
        boolean z2 = this.c;
        return Float.floatToIntBits(this.d) + ((i + (z2 ? 1 : z2)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-407913552")) {
            return (String) iSurgeon.surgeon$dispatch("-407913552", new Object[]{this});
        }
        return "SearchBarAppearance(bgdImageUrl=" + this.a + ", isLightMode=" + this.b + ", brandZoneActive=" + this.c + ", brandZoneBgAlpha=" + this.d + ')';
    }

    public a(float f, @NotNull String str, boolean z, boolean z2) {
        kotlin.jvm.internal.i.f(str, "bgdImageUrl");
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = f;
    }

    public /* synthetic */ a(int i, String str, boolean z) {
        this(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, (i & 1) != 0 ? InitSecurityBridge.BLANK_STRING : str, false, (i & 4) != 0 ? false : z);
    }
}
