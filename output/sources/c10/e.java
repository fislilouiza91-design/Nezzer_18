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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f6279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<wx.a> f6280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final fy.a f6281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f6282d;

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull Context context, @NotNull List<? extends wx.a> cells, @Nullable fy.a aVar, boolean z12) {
        i.f(cells, "cells");
        this.f6279a = context;
        this.f6280b = cells;
        this.f6281c = aVar;
        this.f6282d = z12;
    }

    @NotNull
    public final Context a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-901073819") ? (Context) iSurgeon.surgeon$dispatch("-901073819", new Object[]{this}) : this.f6279a;
    }

    @NotNull
    public final List<wx.a> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1702893513") ? (List) iSurgeon.surgeon$dispatch("1702893513", new Object[]{this}) : this.f6280b;
    }

    @Nullable
    public final fy.a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1644200622") ? (fy.a) iSurgeon.surgeon$dispatch("1644200622", new Object[]{this}) : this.f6281c;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1829755200") ? ((Boolean) iSurgeon.surgeon$dispatch("-1829755200", new Object[]{this})).booleanValue() : this.f6282d;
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
        return i.a(this.f6279a, eVar.f6279a) && i.a(this.f6280b, eVar.f6280b) && i.a(this.f6281c, eVar.f6281c) && this.f6282d == eVar.f6282d;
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
        int iB = android.taobao.windvane.embed.a.b(this.f6279a.hashCode() * 31, 31, this.f6280b);
        fy.a aVar = this.f6281c;
        int iHashCode = (iB + (aVar != null ? aVar.hashCode() : 0)) * 31;
        boolean z12 = this.f6282d;
        return iHashCode + (z12 ? 1 : z12);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "68900851")) {
            return (String) iSurgeon.surgeon$dispatch("68900851", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PerformanceContext(appContext=");
        sb2.append(this.f6279a);
        sb2.append(", cells=");
        sb2.append(this.f6280b);
        sb2.append(", pageData=");
        sb2.append(this.f6281c);
        sb2.append(", isFirstPage=");
        return androidx.recyclerview.widget.c.c(sb2, this.f6282d, ')');
    }
}
