package b20;

import androidx.credentials.d1;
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
    public final Object a;

    @Nullable
    public final fy.a b;
    public final int c;

    @NotNull
    public final String d;
    public final boolean e;
    public final boolean f;

    public c(@NotNull List<? extends wx.a> list, @Nullable fy.a aVar, int i, @NotNull String str, boolean z, boolean z2) {
        i.f(list, "floors");
        i.f(str, "traceId");
        this.a = list;
        this.b = aVar;
        this.c = i;
        this.d = str;
        this.e = z;
        this.f = z2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<wx.a>] */
    @NotNull
    public final List<wx.a> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1676603413") ? (List) iSurgeon.surgeon$dispatch("-1676603413", new Object[]{this}) : this.a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1413099292") ? ((Boolean) iSurgeon.surgeon$dispatch("1413099292", new Object[]{this})).booleanValue() : this.e;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "790613344") ? ((Integer) iSurgeon.surgeon$dispatch("790613344", new Object[]{this})).intValue() : this.c;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1804259783") ? (String) iSurgeon.surgeon$dispatch("-1804259783", new Object[]{this}) : this.d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "636388306")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("636388306", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (i.a(this.a, cVar.a) && i.a(this.b, cVar.b) && this.c == cVar.c && i.a(this.d, cVar.d) && this.e == cVar.e && this.f == cVar.f) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "919624585")) {
            return ((Integer) iSurgeon.surgeon$dispatch("919624585", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        fy.a aVar = this.b;
        int iA = d1.a((((iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31) + this.c) * 31, 31, this.d);
        boolean z = this.e;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iA + r2) * 31;
        boolean z2 = this.f;
        return i + (z2 ? 1 : z2);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-635122789")) {
            return (String) iSurgeon.surgeon$dispatch("-635122789", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SearchListParseResult(floors=");
        sb.append(this.a);
        sb.append(", pageData=");
        sb.append(this.b);
        sb.append(", renderedCount=");
        sb.append(this.c);
        sb.append(", traceId=");
        sb.append(this.d);
        sb.append(", hasMore=");
        sb.append(this.e);
        sb.append(", isEmpty=");
        return androidx.recyclerview.widget.c.c(sb, this.f, ')');
    }
}
