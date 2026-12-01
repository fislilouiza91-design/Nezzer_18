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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<String> f67584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<String> f67585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f67586c;

    public e(@NotNull List<String> modules, @NotNull List<String> names, @NotNull Map<String, String> defineJsModelMap) {
        kotlin.jvm.internal.i.f(modules, "modules");
        kotlin.jvm.internal.i.f(names, "names");
        kotlin.jvm.internal.i.f(defineJsModelMap, "defineJsModelMap");
        this.f67584a = modules;
        this.f67585b = names;
        this.f67586c = defineJsModelMap;
    }

    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-259950446") ? (Map) iSurgeon.surgeon$dispatch("-259950446", new Object[]{this}) : this.f67586c;
    }

    @NotNull
    public final List<String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-179690056") ? (List) iSurgeon.surgeon$dispatch("-179690056", new Object[]{this}) : this.f67584a;
    }

    @NotNull
    public final List<String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1040536839") ? (List) iSurgeon.surgeon$dispatch("-1040536839", new Object[]{this}) : this.f67585b;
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
        return kotlin.jvm.internal.i.a(this.f67584a, eVar.f67584a) && kotlin.jvm.internal.i.a(this.f67585b, eVar.f67585b) && kotlin.jvm.internal.i.a(this.f67586c, eVar.f67586c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1123185240") ? ((Integer) iSurgeon.surgeon$dispatch("1123185240", new Object[]{this})).intValue() : this.f67586c.hashCode() + android.taobao.windvane.embed.a.b(this.f67584a.hashCode() * 31, 31, this.f67585b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-777565012")) {
            return (String) iSurgeon.surgeon$dispatch("-777565012", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("JSServiceInfoBean(modules=");
        sb2.append(this.f67584a);
        sb2.append(", names=");
        sb2.append(this.f67585b);
        sb2.append(", defineJsModelMap=");
        return m.b(sb2, this.f67586c, ')');
    }
}
