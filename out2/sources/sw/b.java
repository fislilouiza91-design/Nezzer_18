package sw;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final d a;

    @NotNull
    public final EmptyList b;

    @NotNull
    public final LinkedHashMap<String, com.aliexpress.android.aehome.modules.base.a> c;

    @NotNull
    public final LinkedHashMap<String, com.aliexpress.android.aehome.modules.base.b> d;

    @NotNull
    public final List<AHETemplateItem> e;

    @Nullable
    public final com.aliexpress.android.home.base.vm.b f;

    @NotNull
    public final List<lt.d> g;

    public b(@NotNull d dVar, @NotNull EmptyList emptyList, @NotNull LinkedHashMap linkedHashMap, @NotNull LinkedHashMap linkedHashMap2, @NotNull List list, @Nullable com.aliexpress.android.home.base.vm.b bVar, @NotNull List list2) {
        i.f(emptyList, "tabList");
        i.f(linkedHashMap, "appBarFloorModels");
        i.f(list, "aheTemplates");
        i.f(list2, "motionFloors");
        this.a = dVar;
        this.b = emptyList;
        this.c = linkedHashMap;
        this.d = linkedHashMap2;
        this.e = list;
        this.f = bVar;
        this.g = list2;
    }

    @NotNull
    public final List<AHETemplateItem> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "78881433") ? (List) iSurgeon.surgeon$dispatch("78881433", new Object[]{this}) : this.e;
    }

    @NotNull
    public final LinkedHashMap<String, com.aliexpress.android.aehome.modules.base.a> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1985650567") ? (LinkedHashMap) iSurgeon.surgeon$dispatch("-1985650567", new Object[]{this}) : this.c;
    }

    @Nullable
    public final com.aliexpress.android.home.base.vm.b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1363060520") ? (com.aliexpress.android.home.base.vm.b) iSurgeon.surgeon$dispatch("-1363060520", new Object[]{this}) : this.f;
    }

    @NotNull
    public final LinkedHashMap<String, com.aliexpress.android.aehome.modules.base.b> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "652610943") ? (LinkedHashMap) iSurgeon.surgeon$dispatch("652610943", new Object[]{this}) : this.d;
    }

    @NotNull
    public final List<lt.d> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "467149723") ? (List) iSurgeon.surgeon$dispatch("467149723", new Object[]{this}) : this.g;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1966639444")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1966639444", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (i.a(this.a, bVar.a) && i.a(this.b, bVar.b) && i.a(this.c, bVar.c) && i.a(this.d, bVar.d) && i.a(this.e, bVar.e) && i.a(this.f, bVar.f) && i.a(this.g, bVar.g)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1737376355")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1737376355", new Object[]{this})).intValue();
        }
        int iB = android.taobao.windvane.embed.a.b((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.e);
        com.aliexpress.android.home.base.vm.b bVar = this.f;
        return this.g.hashCode() + ((iB + (bVar != null ? bVar.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "275395585")) {
            return (String) iSurgeon.surgeon$dispatch("275395585", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("HomeParseResult(pageMeta=");
        sb.append(this.a);
        sb.append(", tabList=");
        sb.append(this.b);
        sb.append(", appBarFloorModels=");
        sb.append(this.c);
        sb.append(", extraFloorModels=");
        sb.append(this.d);
        sb.append(", aheTemplates=");
        sb.append(this.e);
        sb.append(", choiceTab=");
        sb.append(this.f);
        sb.append(", motionFloors=");
        return d20.c.a(sb, this.g, ')');
    }

    public b(d dVar, EmptyList emptyList, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, List list, int i) {
        this(dVar, emptyList, linkedHashMap, linkedHashMap2, list, null, EmptyList.INSTANCE);
    }
}
