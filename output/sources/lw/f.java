package lw;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f61468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f61469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f61470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f61471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f61472f;

    public f(boolean z12, @Nullable String str, @Nullable String str2, boolean z13, @Nullable String str3, @Nullable String str4) {
        this.f61467a = z12;
        this.f61468b = str;
        this.f61469c = str2;
        this.f61470d = z13;
        this.f61471e = str3;
        this.f61472f = str4;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1143906749") ? (String) iSurgeon.surgeon$dispatch("1143906749", new Object[]{this}) : this.f61469c;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1032691202") ? (String) iSurgeon.surgeon$dispatch("-1032691202", new Object[]{this}) : this.f61468b;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1163640495") ? (String) iSurgeon.surgeon$dispatch("1163640495", new Object[]{this}) : this.f61472f;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1015015395") ? ((Boolean) iSurgeon.surgeon$dispatch("-1015015395", new Object[]{this})).booleanValue() : this.f61470d;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "265080654") ? ((Boolean) iSurgeon.surgeon$dispatch("265080654", new Object[]{this})).booleanValue() : this.f61467a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "68984199")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("68984199", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof f) {
                f fVar = (f) obj;
                if (this.f61467a == fVar.f61467a && kotlin.jvm.internal.i.a(this.f61468b, fVar.f61468b) && kotlin.jvm.internal.i.a(this.f61469c, fVar.f61469c) && this.f61470d == fVar.f61470d && kotlin.jvm.internal.i.a(this.f61471e, fVar.f61471e) && kotlin.jvm.internal.i.a(this.f61472f, fVar.f61472f)) {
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
        ?? r6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2020966594")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2020966594", new Object[]{this})).intValue();
        }
        boolean z12 = this.f61467a;
        if (z12) {
            r6 = z12;
            r6 = 1;
        }
        r6 = z12;
        int i12 = r6 * 31;
        String str = this.f61468b;
        int iHashCode = (i12 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f61469c;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        boolean z13 = this.f61470d;
        int i13 = (iHashCode2 + (z13 ? 1 : z13)) * 31;
        String str3 = this.f61471e;
        int iHashCode3 = (i13 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f61472f;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1044780922")) {
            return (String) iSurgeon.surgeon$dispatch("-1044780922", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PigSubState(visible=");
        sb2.append(this.f61467a);
        sb2.append(", imgUrl=");
        sb2.append(this.f61468b);
        sb2.append(", actionUrl=");
        sb2.append(this.f61469c);
        sb2.append(", showRedDot=");
        sb2.append(this.f61470d);
        sb2.append(", pillBgColor=");
        sb2.append(this.f61471e);
        sb2.append(", itemBgColor=");
        return z0.b(sb2, this.f61472f, ')');
    }
}
