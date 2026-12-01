package z50;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f75174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f75175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f75176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f75177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f75178e;

    public f() {
        this(false, false, null, null, null);
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-871905892") ? (String) iSurgeon.surgeon$dispatch("-871905892", new Object[]{this}) : this.f75178e;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-138288491") ? ((Boolean) iSurgeon.surgeon$dispatch("-138288491", new Object[]{this})).booleanValue() : this.f75175b;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-366561993") ? (String) iSurgeon.surgeon$dispatch("-366561993", new Object[]{this}) : this.f75176c;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2060272040") ? ((Boolean) iSurgeon.surgeon$dispatch("-2060272040", new Object[]{this})).booleanValue() : this.f75174a;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "506305148") ? (String) iSurgeon.surgeon$dispatch("506305148", new Object[]{this}) : this.f75177d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1393385404")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1393385404", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f75174a == fVar.f75174a && this.f75175b == fVar.f75175b && i.a(this.f75176c, fVar.f75176c) && i.a(this.f75177d, fVar.f75177d) && i.a(this.f75178e, fVar.f75178e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    public final int hashCode() {
        ?? r6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-122708997")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-122708997", new Object[]{this})).intValue();
        }
        boolean z12 = this.f75174a;
        if (z12) {
            r6 = z12;
            r6 = 1;
        }
        r6 = z12;
        int i12 = r6 * 31;
        boolean z13 = this.f75175b;
        int i13 = (i12 + (z13 ? 1 : z13)) * 31;
        String str = this.f75176c;
        int iHashCode = (i13 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f75177d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f75178e;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866401641")) {
            return (String) iSurgeon.surgeon$dispatch("866401641", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("RemindMeInfo(remindMe=");
        sb2.append(this.f75174a);
        sb2.append(", disable=");
        sb2.append(this.f75175b);
        sb2.append(", disableTxt=");
        sb2.append(this.f75176c);
        sb2.append(", text=");
        sb2.append(this.f75177d);
        sb2.append(", backgroundColor=");
        return z0.b(sb2, this.f75178e, ')');
    }

    public f(boolean z12, boolean z13, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.f75174a = z12;
        this.f75175b = z13;
        this.f75176c = str;
        this.f75177d = str2;
        this.f75178e = str3;
    }
}
