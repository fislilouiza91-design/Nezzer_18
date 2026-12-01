package l10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f60431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f60432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f60433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Integer f60434d;

    public a() {
        this(15);
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "378745301") ? (String) iSurgeon.surgeon$dispatch("378745301", new Object[]{this}) : this.f60433c;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "313665508") ? ((Boolean) iSurgeon.surgeon$dispatch("313665508", new Object[]{this})).booleanValue() : this.f60432b;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-695667859") ? ((Boolean) iSurgeon.surgeon$dispatch("-695667859", new Object[]{this})).booleanValue() : this.f60431a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "240885606")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("240885606", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f60431a == aVar.f60431a && this.f60432b == aVar.f60432b && i.a(this.f60433c, aVar.f60433c) && i.a(this.f60434d, aVar.f60434d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final int hashCode() {
        ?? r6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "351215389")) {
            return ((Integer) iSurgeon.surgeon$dispatch("351215389", new Object[]{this})).intValue();
        }
        boolean z12 = this.f60431a;
        if (z12) {
            r6 = z12;
            r6 = 1;
        }
        r6 = z12;
        int i12 = r6 * 31;
        boolean z13 = this.f60432b;
        int i13 = (i12 + (z13 ? 1 : z13)) * 31;
        String str = this.f60433c;
        int iHashCode = (i13 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f60434d;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-10804601")) {
            return (String) iSurgeon.surgeon$dispatch("-10804601", new Object[]{this});
        }
        return "ShoppingCartFloatingState(visible=" + this.f60431a + ", badgeVisible=" + this.f60432b + ", badgeText=" + this.f60433c + ", count=" + this.f60434d + ')';
    }

    public /* synthetic */ a(int i12) {
        this(false, false, null, null);
    }

    public a(boolean z12, boolean z13, @Nullable String str, @Nullable Integer num) {
        this.f60431a = z12;
        this.f60432b = z13;
        this.f60433c = str;
        this.f60434d = num;
    }
}
