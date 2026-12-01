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

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;
    public final boolean d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;
    public final boolean g;

    public b(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull String str4, @NotNull String str5, boolean z2) {
        i.f(str, "rawQuery");
        i.f(str2, "dispQ");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = str4;
        this.f = str5;
        this.g = z2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "765504468") ? (String) iSurgeon.surgeon$dispatch("765504468", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1517804657") ? (String) iSurgeon.surgeon$dispatch("1517804657", new Object[]{this}) : this.a;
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
        return i.a(this.a, bVar.a) && i.a(this.b, bVar.b) && i.a(this.c, bVar.c) && this.d == bVar.d && i.a(this.e, bVar.e) && i.a(this.f, bVar.f) && this.g == bVar.g;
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
        ?? r3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1756776477")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1756776477", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        boolean z = this.d;
        if (z) {
            r3 = z;
            r3 = 1;
        }
        r3 = z;
        int iA2 = d1.a(d1.a((iA + r3) * 31, 31, this.e), 31, this.f);
        boolean z2 = this.g;
        return iA2 + (z2 ? 1 : z2);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "799742343")) {
            return (String) iSurgeon.surgeon$dispatch("799742343", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SearchBarArgs(rawQuery=");
        sb.append(this.a);
        sb.append(", dispQ=");
        sb.append(this.b);
        sb.append(", osf=");
        sb.append(this.c);
        sb.append(", isMainSearch=");
        sb.append(this.d);
        sb.append(", companyId=");
        sb.append(this.e);
        sb.append(", sellerAdminSeq=");
        sb.append(this.f);
        sb.append(", fromAff=");
        return androidx.recyclerview.widget.c.c(sb, this.g, ')');
    }
}
