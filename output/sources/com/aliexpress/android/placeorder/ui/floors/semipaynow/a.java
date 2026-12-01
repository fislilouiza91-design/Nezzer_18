package com.aliexpress.android.placeorder.ui.floors.semipaynow;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f24448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24450c;

    public a(@NotNull String text, boolean z12, boolean z13) {
        i.f(text, "text");
        this.f24448a = text;
        this.f24449b = z12;
        this.f24450c = z13;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-62022362") ? ((Boolean) iSurgeon.surgeon$dispatch("-62022362", new Object[]{this})).booleanValue() : this.f24449b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1974455942") ? (String) iSurgeon.surgeon$dispatch("1974455942", new Object[]{this}) : this.f24448a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1185720692") ? ((Boolean) iSurgeon.surgeon$dispatch("1185720692", new Object[]{this})).booleanValue() : this.f24450c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "74765390")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("74765390", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f24448a, aVar.f24448a) && this.f24449b == aVar.f24449b && this.f24450c == aVar.f24450c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final int hashCode() {
        ?? r6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1449188347")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1449188347", new Object[]{this})).intValue();
        }
        int iHashCode = this.f24448a.hashCode() * 31;
        boolean z12 = this.f24449b;
        if (z12) {
            r6 = z12;
            r6 = 1;
        }
        r6 = z12;
        int i12 = (iHashCode + r6) * 31;
        boolean z13 = this.f24450c;
        return i12 + (z13 ? 1 : z13);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-865564001")) {
            return (String) iSurgeon.surgeon$dispatch("-865564001", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SemiPayNowButtonState(text=");
        sb2.append(this.f24448a);
        sb2.append(", enabled=");
        sb2.append(this.f24449b);
        sb2.append(", usStyle=");
        return androidx.recyclerview.widget.c.c(sb2, this.f24450c, ')');
    }
}
