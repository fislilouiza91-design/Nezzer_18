package lw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f61465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Integer f61466c;

    public e(boolean z12, boolean z13, @Nullable Integer num) {
        this.f61464a = z12;
        this.f61465b = z13;
        this.f61466c = num;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1133992865") ? ((Boolean) iSurgeon.surgeon$dispatch("1133992865", new Object[]{this})).booleanValue() : this.f61465b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1941706009") ? ((Boolean) iSurgeon.surgeon$dispatch("1941706009", new Object[]{this})).booleanValue() : this.f61464a;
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
        return this.f61464a == eVar.f61464a && this.f61465b == eVar.f61465b && kotlin.jvm.internal.i.a(this.f61466c, eVar.f61466c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final int hashCode() {
        ?? r6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "370153786")) {
            return ((Integer) iSurgeon.surgeon$dispatch("370153786", new Object[]{this})).intValue();
        }
        boolean z12 = this.f61464a;
        if (z12) {
            r6 = z12;
            r6 = 1;
        }
        r6 = z12;
        int i12 = r6 * 31;
        boolean z13 = this.f61465b;
        int i13 = (i12 + (z13 ? 1 : z13)) * 31;
        Integer num = this.f61466c;
        return i13 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "496240138")) {
            return (String) iSurgeon.surgeon$dispatch("496240138", new Object[]{this});
        }
        return "PigRedDotResult(success=" + this.f61464a + ", showRedDot=" + this.f61465b + ", redDotCount=" + this.f61466c + ')';
    }
}
