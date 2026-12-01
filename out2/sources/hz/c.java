package hz;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final List<wx.a> a;

    @NotNull
    public final List<wx.a> b;

    @Nullable
    public final fy.a c;

    @Nullable
    public final b d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public /* synthetic */ c(List list, List list2, fy.a aVar, b bVar, boolean z, boolean z2, int i) {
        this((List<? extends wx.a>) list, (List<? extends wx.a>) list2, aVar, bVar, false, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2);
    }

    public static c a(c cVar, List list) {
        List<wx.a> list2 = cVar.b;
        fy.a aVar = cVar.c;
        b bVar = cVar.d;
        boolean z = cVar.f;
        boolean z2 = cVar.g;
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2062851383")) {
            return (c) iSurgeon.surgeon$dispatch("-2062851383", new Object[]{cVar, list, list2, aVar, bVar, true, Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        i.f(list, "cells");
        i.f(list2, "listHeaderCells");
        return new c((List<? extends wx.a>) list, (List<? extends wx.a>) list2, aVar, bVar, true, z, z2);
    }

    @NotNull
    public final List<wx.a> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-57559169") ? (List) iSurgeon.surgeon$dispatch("-57559169", new Object[]{this}) : this.a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "641662090") ? ((Boolean) iSurgeon.surgeon$dispatch("641662090", new Object[]{this})).booleanValue() : this.f;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-169571940") ? ((Boolean) iSurgeon.surgeon$dispatch("-169571940", new Object[]{this})).booleanValue() : this.g;
    }

    @NotNull
    public final List<wx.a> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1112559820") ? (List) iSurgeon.surgeon$dispatch("-1112559820", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1919640452")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1919640452", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (i.a(this.a, cVar.a) && i.a(this.b, cVar.b) && i.a(this.c, cVar.c) && i.a(this.d, cVar.d) && this.e == cVar.e && this.f == cVar.f && this.g == cVar.g) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final fy.a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "874520292") ? (fy.a) iSurgeon.surgeon$dispatch("874520292", new Object[]{this}) : this.c;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1975241153") ? ((Boolean) iSurgeon.surgeon$dispatch("-1975241153", new Object[]{this})).booleanValue() : this.e;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-934427310")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-934427310", new Object[]{this})).booleanValue();
        }
        return this.d == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-862527685")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-862527685", new Object[]{this})).intValue();
        }
        int iB = android.taobao.windvane.embed.a.b(this.a.hashCode() * 31, 31, this.b);
        fy.a aVar = this.c;
        int iHashCode = (iB + (aVar == null ? 0 : aVar.hashCode())) * 31;
        b bVar = this.d;
        int iHashCode2 = (iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
        boolean z = this.e;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = (iHashCode2 + r0) * 31;
        boolean z2 = this.f;
        ?? r1 = z2;
        if (z2) {
            r1 = 1;
        }
        int i2 = (i + r1) * 31;
        boolean z3 = this.g;
        return i2 + (z3 ? 1 : z3);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "490988073")) {
            return (String) iSurgeon.surgeon$dispatch("490988073", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("RcmdTabPageParseResult(cells=");
        sb.append(this.a);
        sb.append(", listHeaderCells=");
        sb.append(this.b);
        sb.append(", pageData=");
        sb.append(this.c);
        sb.append(", error=");
        sb.append(this.d);
        sb.append(", triggeredAntiAddiction=");
        sb.append(this.e);
        sb.append(", hasCategoryNav=");
        sb.append(this.f);
        sb.append(", hasMarketingFloorChoice=");
        return androidx.recyclerview.widget.c.c(sb, this.g, ')');
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull List<? extends wx.a> list, @NotNull List<? extends wx.a> list2, @Nullable fy.a aVar, @Nullable b bVar, boolean z, boolean z2, boolean z3) {
        i.f(list, "cells");
        i.f(list2, "listHeaderCells");
        this.a = list;
        this.b = list2;
        this.c = aVar;
        this.d = bVar;
        this.e = z;
        this.f = z2;
        this.g = z3;
    }
}
