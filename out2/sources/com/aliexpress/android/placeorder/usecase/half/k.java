package com.aliexpress.android.placeorder.usecase.half;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public k(@NotNull String str, int i, boolean z, boolean z2, boolean z3) {
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1192879896") ? ((Boolean) iSurgeon.surgeon$dispatch("1192879896", new Object[]{this})).booleanValue() : this.c;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "371914994") ? (String) iSurgeon.surgeon$dispatch("371914994", new Object[]{this}) : this.a;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "388145852") ? ((Integer) iSurgeon.surgeon$dispatch("388145852", new Object[]{this})).intValue() : this.b;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1957561346") ? ((Boolean) iSurgeon.surgeon$dispatch("1957561346", new Object[]{this})).booleanValue() : this.d;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1377762789") ? ((Boolean) iSurgeon.surgeon$dispatch("1377762789", new Object[]{this})).booleanValue() : this.e;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1853211772")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1853211772", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.i.a(this.a, kVar.a) && this.b == kVar.b && this.c == kVar.c && this.d == kVar.d && this.e == kVar.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final int hashCode() {
        ?? r2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "615657523")) {
            return ((Integer) iSurgeon.surgeon$dispatch("615657523", new Object[]{this})).intValue();
        }
        int iHashCode = ((this.a.hashCode() * 31) + this.b) * 31;
        boolean z = this.c;
        if (z) {
            r2 = z;
            r2 = 1;
        }
        r2 = z;
        int i = (iHashCode + r2) * 31;
        boolean z2 = this.d;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        int i2 = (i + r3) * 31;
        boolean z3 = this.e;
        return i2 + (z3 ? 1 : z3);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1568301007")) {
            return (String) iSurgeon.surgeon$dispatch("-1568301007", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SummaryTextStyle(color=");
        sb.append(this.a);
        sb.append(", fontSize=");
        sb.append(this.b);
        sb.append(", bold=");
        sb.append(this.c);
        sb.append(", strikethrough=");
        sb.append(this.d);
        sb.append(", useRichText=");
        return androidx.recyclerview.widget.c.c(sb, this.e, ')');
    }
}
