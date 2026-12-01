package hx;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final List<e> a;

    @NotNull
    public final List<e> b;

    public h() {
        this(0);
    }

    @NotNull
    public final List<e> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1979120599") ? (List) iSurgeon.surgeon$dispatch("-1979120599", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1083363262")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1083363262", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.i.a(this.a, hVar.a) && kotlin.jvm.internal.i.a(this.b, hVar.b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1317142389") ? ((Integer) iSurgeon.surgeon$dispatch("1317142389", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "336198959")) {
            return (String) iSurgeon.surgeon$dispatch("336198959", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryPageSection(stickySection=");
        sb.append(this.a);
        sb.append(", floorSection=");
        return d20.c.a(sb, this.b, ')');
    }

    public h(@NotNull List<e> list, @NotNull List<e> list2) {
        kotlin.jvm.internal.i.f(list, "stickySection");
        kotlin.jvm.internal.i.f(list2, "floorSection");
        this.a = list;
        this.b = list2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(int i) {
        EmptyList emptyList = EmptyList.INSTANCE;
        this(emptyList, emptyList);
    }
}
