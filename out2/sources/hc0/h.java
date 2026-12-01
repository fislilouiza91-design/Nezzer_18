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

    @NotNull
    public final AreaSearchItem a;
    public final boolean b;

    public h(@NotNull AreaSearchItem areaSearchItem, boolean z) {
        kotlin.jvm.internal.i.g(areaSearchItem, "searchItem");
        this.a = areaSearchItem;
        this.b = z;
    }

    @NotNull
    public final AreaSearchItem a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-201800048") ? (AreaSearchItem) iSurgeon.surgeon$dispatch("-201800048", new Object[]{this}) : this.a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1769459037") ? ((Boolean) iSurgeon.surgeon$dispatch("1769459037", new Object[]{this})).booleanValue() : this.b;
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
                if (!kotlin.jvm.internal.i.a(this.a, hVar.a) || this.b != hVar.b) {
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
        AreaSearchItem areaSearchItem = this.a;
        int iHashCode = (areaSearchItem != null ? areaSearchItem.hashCode() : 0) * 31;
        boolean z = this.b;
        return iHashCode + (z ? 1 : z);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "790301157")) {
            return (String) iSurgeon.surgeon$dispatch("790301157", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AreaSearchItemWrapper(isOther=false, searchItem=");
        sb.append(this.a);
        sb.append(", isHorizontal=");
        return z0.c(sb, ")", this.b);
    }
}
