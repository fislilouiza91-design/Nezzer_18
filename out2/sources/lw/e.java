package lw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;
    public final boolean b;

    @Nullable
    public final Integer c;

    public e(boolean z, boolean z2, @Nullable Integer num) {
        this.a = z;
        this.b = z2;
        this.c = num;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1133992865") ? ((Boolean) iSurgeon.surgeon$dispatch("1133992865", new Object[]{this})).booleanValue() : this.b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1941706009") ? ((Boolean) iSurgeon.surgeon$dispatch("1941706009", new Object[]{this})).booleanValue() : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-712589437")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-712589437", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && this.b == eVar.b && kotlin.jvm.internal.i.a(this.c, eVar.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final int hashCode() {
        ?? r2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "370153786")) {
            return ((Integer) iSurgeon.surgeon$dispatch("370153786", new Object[]{this})).intValue();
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
        Integer num = this.c;
        return i2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "496240138")) {
            return (String) iSurgeon.surgeon$dispatch("496240138", new Object[]{this});
        }
        return "PigRedDotResult(success=" + this.a + ", showRedDot=" + this.b + ", redDotCount=" + this.c + ')';
    }
}
