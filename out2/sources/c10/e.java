package c10;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public final List<wx.a> b;

    @Nullable
    public final fy.a c;
    public final boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull Context context, @NotNull List<? extends wx.a> list, @Nullable fy.a aVar, boolean z) {
        i.f(list, "cells");
        this.a = context;
        this.b = list;
        this.c = aVar;
        this.d = z;
    }

    @NotNull
    public final Context a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-901073819") ? (Context) iSurgeon.surgeon$dispatch("-901073819", new Object[]{this}) : this.a;
    }

    @NotNull
    public final List<wx.a> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1702893513") ? (List) iSurgeon.surgeon$dispatch("1702893513", new Object[]{this}) : this.b;
    }

    @Nullable
    public final fy.a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1644200622") ? (fy.a) iSurgeon.surgeon$dispatch("1644200622", new Object[]{this}) : this.c;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1829755200") ? ((Boolean) iSurgeon.surgeon$dispatch("-1829755200", new Object[]{this})).booleanValue() : this.d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "659098746")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("659098746", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return i.a(this.a, eVar.a) && i.a(this.b, eVar.b) && i.a(this.c, eVar.c) && this.d == eVar.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "358691889")) {
            return ((Integer) iSurgeon.surgeon$dispatch("358691889", new Object[]{this})).intValue();
        }
        int iB = android.taobao.windvane.embed.a.b(this.a.hashCode() * 31, 31, this.b);
        fy.a aVar = this.c;
        int iHashCode = (iB + (aVar != null ? aVar.hashCode() : 0)) * 31;
        boolean z = this.d;
        return iHashCode + (z ? 1 : z);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "68900851")) {
            return (String) iSurgeon.surgeon$dispatch("68900851", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("PerformanceContext(appContext=");
        sb.append(this.a);
        sb.append(", cells=");
        sb.append(this.b);
        sb.append(", pageData=");
        sb.append(this.c);
        sb.append(", isFirstPage=");
        return androidx.recyclerview.widget.c.c(sb, this.d, ')');
    }
}
