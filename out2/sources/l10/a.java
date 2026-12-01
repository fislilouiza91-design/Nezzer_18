package l10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;
    public final boolean b;

    @Nullable
    public final String c;

    @Nullable
    public final Integer d;

    public a() {
        this(15);
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "378745301") ? (String) iSurgeon.surgeon$dispatch("378745301", new Object[]{this}) : this.c;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "313665508") ? ((Boolean) iSurgeon.surgeon$dispatch("313665508", new Object[]{this})).booleanValue() : this.b;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-695667859") ? ((Boolean) iSurgeon.surgeon$dispatch("-695667859", new Object[]{this})).booleanValue() : this.a;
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
        return this.a == aVar.a && this.b == aVar.b && i.a(this.c, aVar.c) && i.a(this.d, aVar.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final int hashCode() {
        ?? r2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "351215389")) {
            return ((Integer) iSurgeon.surgeon$dispatch("351215389", new Object[]{this})).intValue();
        }
        boolean z = this.a;
        if (z) {
            r2 = z;
            r2 = 1;
        }
        r2 = z;
        int i = r2 * 31;
        boolean z2 = this.b;
        int i2 = (i + (z2 ? 1 : z2)) * 31;
        String str = this.c;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.d;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-10804601")) {
            return (String) iSurgeon.surgeon$dispatch("-10804601", new Object[]{this});
        }
        return "ShoppingCartFloatingState(visible=" + this.a + ", badgeVisible=" + this.b + ", badgeText=" + this.c + ", count=" + this.d + ')';
    }

    public /* synthetic */ a(int i) {
        this(false, false, null, null);
    }

    public a(boolean z, boolean z2, @Nullable String str, @Nullable Integer num) {
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = num;
    }
}
