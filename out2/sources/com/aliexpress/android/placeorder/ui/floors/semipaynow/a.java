package com.aliexpress.android.placeorder.ui.floors.semipaynow;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;
    public final boolean b;
    public final boolean c;

    public a(@NotNull String str, boolean z, boolean z2) {
        i.f(str, AEDetailRichTextBannerItem.TYPE_TEXT);
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-62022362") ? ((Boolean) iSurgeon.surgeon$dispatch("-62022362", new Object[]{this})).booleanValue() : this.b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1974455942") ? (String) iSurgeon.surgeon$dispatch("1974455942", new Object[]{this}) : this.a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1185720692") ? ((Boolean) iSurgeon.surgeon$dispatch("1185720692", new Object[]{this})).booleanValue() : this.c;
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
        return i.a(this.a, aVar.a) && this.b == aVar.b && this.c == aVar.c;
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
        ?? r2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1449188347")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1449188347", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        if (z) {
            r2 = z;
            r2 = 1;
        }
        r2 = z;
        int i = (iHashCode + r2) * 31;
        boolean z2 = this.c;
        return i + (z2 ? 1 : z2);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-865564001")) {
            return (String) iSurgeon.surgeon$dispatch("-865564001", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SemiPayNowButtonState(text=");
        sb.append(this.a);
        sb.append(", enabled=");
        sb.append(this.b);
        sb.append(", usStyle=");
        return androidx.recyclerview.widget.c.c(sb, this.c, ')');
    }
}
