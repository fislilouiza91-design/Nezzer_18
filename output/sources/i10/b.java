package i10;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f55541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f55542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f55543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f55544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f55545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f55546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f55547g;

    public b(@NotNull String rawQuery, @NotNull String dispQ, @NotNull String str, boolean z12, @NotNull String str2, @NotNull String str3, boolean z13) {
        i.f(rawQuery, "rawQuery");
        i.f(dispQ, "dispQ");
        this.f55541a = rawQuery;
        this.f55542b = dispQ;
        this.f55543c = str;
        this.f55544d = z12;
        this.f55545e = str2;
        this.f55546f = str3;
        this.f55547g = z13;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "765504468") ? (String) iSurgeon.surgeon$dispatch("765504468", new Object[]{this}) : this.f55542b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1517804657") ? (String) iSurgeon.surgeon$dispatch("1517804657", new Object[]{this}) : this.f55541a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "682674278")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("682674278", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return i.a(this.f55541a, bVar.f55541a) && i.a(this.f55542b, bVar.f55542b) && i.a(this.f55543c, bVar.f55543c) && this.f55544d == bVar.f55544d && i.a(this.f55545e, bVar.f55545e) && i.a(this.f55546f, bVar.f55546f) && this.f55547g == bVar.f55547g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public final int hashCode() {
        ?? r6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1756776477")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1756776477", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(this.f55541a.hashCode() * 31, 31, this.f55542b), 31, this.f55543c);
        boolean z12 = this.f55544d;
        if (z12) {
            r6 = z12;
            r6 = 1;
        }
        r6 = z12;
        int iA2 = d1.a(d1.a((iA + r6) * 31, 31, this.f55545e), 31, this.f55546f);
        boolean z13 = this.f55547g;
        return iA2 + (z13 ? 1 : z13);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "799742343")) {
            return (String) iSurgeon.surgeon$dispatch("799742343", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SearchBarArgs(rawQuery=");
        sb2.append(this.f55541a);
        sb2.append(", dispQ=");
        sb2.append(this.f55542b);
        sb2.append(", osf=");
        sb2.append(this.f55543c);
        sb2.append(", isMainSearch=");
        sb2.append(this.f55544d);
        sb2.append(", companyId=");
        sb2.append(this.f55545e);
        sb2.append(", sellerAdminSeq=");
        sb2.append(this.f55546f);
        sb2.append(", fromAff=");
        return androidx.recyclerview.widget.c.c(sb2, this.f55547g, ')');
    }
}
