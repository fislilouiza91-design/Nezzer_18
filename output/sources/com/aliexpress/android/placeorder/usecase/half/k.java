package com.aliexpress.android.placeorder.usecase.half;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f24832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f24835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f24836e;

    public k(@NotNull String str, int i12, boolean z12, boolean z13, boolean z14) {
        this.f24832a = str;
        this.f24833b = i12;
        this.f24834c = z12;
        this.f24835d = z13;
        this.f24836e = z14;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1192879896") ? ((Boolean) iSurgeon.surgeon$dispatch("1192879896", new Object[]{this})).booleanValue() : this.f24834c;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "371914994") ? (String) iSurgeon.surgeon$dispatch("371914994", new Object[]{this}) : this.f24832a;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "388145852") ? ((Integer) iSurgeon.surgeon$dispatch("388145852", new Object[]{this})).intValue() : this.f24833b;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1957561346") ? ((Boolean) iSurgeon.surgeon$dispatch("1957561346", new Object[]{this})).booleanValue() : this.f24835d;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1377762789") ? ((Boolean) iSurgeon.surgeon$dispatch("1377762789", new Object[]{this})).booleanValue() : this.f24836e;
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
        return kotlin.jvm.internal.i.a(this.f24832a, kVar.f24832a) && this.f24833b == kVar.f24833b && this.f24834c == kVar.f24834c && this.f24835d == kVar.f24835d && this.f24836e == kVar.f24836e;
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
        ?? r6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "615657523")) {
            return ((Integer) iSurgeon.surgeon$dispatch("615657523", new Object[]{this})).intValue();
        }
        int iHashCode = ((this.f24832a.hashCode() * 31) + this.f24833b) * 31;
        boolean z12 = this.f24834c;
        if (z12) {
            r6 = z12;
            r6 = 1;
        }
        r6 = z12;
        int i12 = (iHashCode + r6) * 31;
        boolean z13 = this.f24835d;
        ?? r12 = z13;
        if (z13) {
            r12 = 1;
        }
        int i13 = (i12 + r12) * 31;
        boolean z14 = this.f24836e;
        return i13 + (z14 ? 1 : z14);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1568301007")) {
            return (String) iSurgeon.surgeon$dispatch("-1568301007", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SummaryTextStyle(color=");
        sb2.append(this.f24832a);
        sb2.append(", fontSize=");
        sb2.append(this.f24833b);
        sb2.append(", bold=");
        sb2.append(this.f24834c);
        sb2.append(", strikethrough=");
        sb2.append(this.f24835d);
        sb2.append(", useRichText=");
        return androidx.recyclerview.widget.c.c(sb2, this.f24836e, ')');
    }
}
