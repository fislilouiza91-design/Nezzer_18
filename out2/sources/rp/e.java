package rp;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final List<String> a;

    @NotNull
    public final List<String> b;

    @NotNull
    public final Map<String, String> c;

    public e(@NotNull List<String> list, @NotNull List<String> list2, @NotNull Map<String, String> map) {
        kotlin.jvm.internal.i.f(list, "modules");
        kotlin.jvm.internal.i.f(list2, "names");
        kotlin.jvm.internal.i.f(map, "defineJsModelMap");
        this.a = list;
        this.b = list2;
        this.c = map;
    }

    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-259950446") ? (Map) iSurgeon.surgeon$dispatch("-259950446", new Object[]{this}) : this.c;
    }

    @NotNull
    public final List<String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-179690056") ? (List) iSurgeon.surgeon$dispatch("-179690056", new Object[]{this}) : this.a;
    }

    @NotNull
    public final List<String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1040536839") ? (List) iSurgeon.surgeon$dispatch("-1040536839", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2139153247")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2139153247", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.i.a(this.a, eVar.a) && kotlin.jvm.internal.i.a(this.b, eVar.b) && kotlin.jvm.internal.i.a(this.c, eVar.c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1123185240") ? ((Integer) iSurgeon.surgeon$dispatch("1123185240", new Object[]{this})).intValue() : this.c.hashCode() + android.taobao.windvane.embed.a.b(this.a.hashCode() * 31, 31, this.b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-777565012")) {
            return (String) iSurgeon.surgeon$dispatch("-777565012", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("JSServiceInfoBean(modules=");
        sb.append(this.a);
        sb.append(", names=");
        sb.append(this.b);
        sb.append(", defineJsModelMap=");
        return m.b(sb, this.c, ')');
    }
}
