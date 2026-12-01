package gy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a;

    @Nullable
    public final String b;

    @Nullable
    public final j c;

    @Nullable
    public final k d;
    public final boolean e;
    public final boolean f;

    public h(@Nullable String str, @Nullable String str2, @Nullable j jVar, @Nullable k kVar, boolean z, boolean z2) {
        this.a = str;
        this.b = str2;
        this.c = jVar;
        this.d = kVar;
        this.e = z;
        this.f = z2;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1456696248") ? ((Boolean) iSurgeon.surgeon$dispatch("-1456696248", new Object[]{this})).booleanValue() : this.e;
    }

    @Nullable
    public final j b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "292774838") ? (j) iSurgeon.surgeon$dispatch("292774838", new Object[]{this}) : this.c;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-266743123") ? (String) iSurgeon.surgeon$dispatch("-266743123", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2065905438") ? (String) iSurgeon.surgeon$dispatch("2065905438", new Object[]{this}) : this.a;
    }

    @Nullable
    public final k e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "11317460") ? (k) iSurgeon.surgeon$dispatch("11317460", new Object[]{this}) : this.d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "166214886")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("166214886", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof h) {
                h hVar = (h) obj;
                if (kotlin.jvm.internal.i.a(this.a, hVar.a) && kotlin.jvm.internal.i.a(this.b, hVar.b) && kotlin.jvm.internal.i.a(this.c, hVar.c) && kotlin.jvm.internal.i.a(this.d, hVar.d) && this.e == hVar.e && this.f == hVar.f) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1769699075") ? ((Boolean) iSurgeon.surgeon$dispatch("-1769699075", new Object[]{this})).booleanValue() : this.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1550236829")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1550236829", new Object[]{this})).intValue();
        }
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        j jVar = this.c;
        int iHashCode3 = (iHashCode2 + (jVar == null ? 0 : jVar.hashCode())) * 31;
        k kVar = this.d;
        int iHashCode4 = (iHashCode3 + (kVar != null ? kVar.hashCode() : 0)) * 31;
        boolean z = this.e;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = (iHashCode4 + r0) * 31;
        boolean z2 = this.f;
        return i + (z2 ? 1 : z2);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1969370375")) {
            return (String) iSurgeon.surgeon$dispatch("1969370375", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("ShadingDisplay(text=");
        sb.append(this.a);
        sb.append(", query=");
        sb.append(this.b);
        sb.append(", image=");
        sb.append(this.c);
        sb.append(", traceInfo=");
        sb.append(this.d);
        sb.append(", fromMemoryCache=");
        sb.append(this.e);
        sb.append(", isFallback=");
        return androidx.recyclerview.widget.c.c(sb, this.f, ')');
    }
}
