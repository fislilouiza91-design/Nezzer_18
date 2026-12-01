package iw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements com.aliexpress.android.aehome.modules.base.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final List<zv.b> a;

    public a() {
        this(3, null);
    }

    @NotNull
    public final List<zv.b> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2141987771") ? (List) iSurgeon.surgeon$dispatch("-2141987771", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "171003948")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("171003948", new Object[]{this, obj})).booleanValue();
        }
        return this == obj || ((obj instanceof a) && i.a(this.a, ((a) obj).a));
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1394926621") ? ((Integer) iSurgeon.surgeon$dispatch("-1394926621", new Object[]{this})).intValue() : this.a.hashCode() * 31;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2117831297")) {
            return (String) iSurgeon.surgeon$dispatch("2117831297", new Object[]{this});
        }
        return "SearchBarData(floors=" + this.a + ", slice=null)";
    }

    public a(int i, List list) {
        list = (i & 1) != 0 ? EmptyList.INSTANCE : list;
        i.f(list, "floors");
        this.a = list;
    }
}
