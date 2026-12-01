package hc0;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.pojo.AreaSearchItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AreaSearchItem f54571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f54572b;

    public h(@NotNull AreaSearchItem searchItem, boolean z12) {
        kotlin.jvm.internal.i.g(searchItem, "searchItem");
        this.f54571a = searchItem;
        this.f54572b = z12;
    }

    @NotNull
    public final AreaSearchItem a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-201800048") ? (AreaSearchItem) iSurgeon.surgeon$dispatch("-201800048", new Object[]{this}) : this.f54571a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1769459037") ? ((Boolean) iSurgeon.surgeon$dispatch("1769459037", new Object[]{this})).booleanValue() : this.f54572b;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1044321055")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1044321055", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1098011720")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1098011720", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof h) {
                h hVar = (h) obj;
                hVar.getClass();
                if (!kotlin.jvm.internal.i.a(this.f54571a, hVar.f54571a) || this.f54572b != hVar.f54572b) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "444585983")) {
            return ((Integer) iSurgeon.surgeon$dispatch("444585983", new Object[]{this})).intValue();
        }
        AreaSearchItem areaSearchItem = this.f54571a;
        int iHashCode = (areaSearchItem != null ? areaSearchItem.hashCode() : 0) * 31;
        boolean z12 = this.f54572b;
        return iHashCode + (z12 ? 1 : z12);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "790301157")) {
            return (String) iSurgeon.surgeon$dispatch("790301157", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("AreaSearchItemWrapper(isOther=false, searchItem=");
        sb2.append(this.f54571a);
        sb2.append(", isHorizontal=");
        return z0.c(sb2, ")", this.f54572b);
    }
}
