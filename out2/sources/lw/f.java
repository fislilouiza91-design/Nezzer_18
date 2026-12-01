package lw;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;

    @Nullable
    public final String b;

    @Nullable
    public final String c;
    public final boolean d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;

    public f(boolean z, @Nullable String str, @Nullable String str2, boolean z2, @Nullable String str3, @Nullable String str4) {
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = z2;
        this.e = str3;
        this.f = str4;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1143906749") ? (String) iSurgeon.surgeon$dispatch("1143906749", new Object[]{this}) : this.c;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1032691202") ? (String) iSurgeon.surgeon$dispatch("-1032691202", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1163640495") ? (String) iSurgeon.surgeon$dispatch("1163640495", new Object[]{this}) : this.f;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1015015395") ? ((Boolean) iSurgeon.surgeon$dispatch("-1015015395", new Object[]{this})).booleanValue() : this.d;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "265080654") ? ((Boolean) iSurgeon.surgeon$dispatch("265080654", new Object[]{this})).booleanValue() : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "68984199")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("68984199", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof f) {
                f fVar = (f) obj;
                if (this.a == fVar.a && kotlin.jvm.internal.i.a(this.b, fVar.b) && kotlin.jvm.internal.i.a(this.c, fVar.c) && this.d == fVar.d && kotlin.jvm.internal.i.a(this.e, fVar.e) && kotlin.jvm.internal.i.a(this.f, fVar.f)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    public final int hashCode() {
        ?? r2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2020966594")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2020966594", new Object[]{this})).intValue();
        }
        boolean z = this.a;
        if (z) {
            r2 = z;
            r2 = 1;
        }
        r2 = z;
        int i = r2 * 31;
        String str = this.b;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        boolean z2 = this.d;
        int i2 = (iHashCode2 + (z2 ? 1 : z2)) * 31;
        String str3 = this.e;
        int iHashCode3 = (i2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1044780922")) {
            return (String) iSurgeon.surgeon$dispatch("-1044780922", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("PigSubState(visible=");
        sb.append(this.a);
        sb.append(", imgUrl=");
        sb.append(this.b);
        sb.append(", actionUrl=");
        sb.append(this.c);
        sb.append(", showRedDot=");
        sb.append(this.d);
        sb.append(", pillBgColor=");
        sb.append(this.e);
        sb.append(", itemBgColor=");
        return z0.b(sb, this.f, ')');
    }
}
