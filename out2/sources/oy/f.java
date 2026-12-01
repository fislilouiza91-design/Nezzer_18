package oy;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList a;

    @NotNull
    public final ArrayList b;
    public final boolean c;

    @NotNull
    public final Map<String, AHETemplateItem> d;

    @NotNull
    public final List<AHETemplateItem> e;

    public f(@NotNull ArrayList arrayList, @NotNull ArrayList arrayList2, boolean z, @NotNull Map map, @NotNull List list) {
        kotlin.jvm.internal.i.f(map, "aheTemplates");
        kotlin.jvm.internal.i.f(list, "forceUpdateTemplates");
        this.a = arrayList;
        this.b = arrayList2;
        this.c = z;
        this.d = map;
        this.e = list;
    }

    @NotNull
    public final Map<String, AHETemplateItem> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1503997785") ? (Map) iSurgeon.surgeon$dispatch("-1503997785", new Object[]{this}) : this.d;
    }

    @NotNull
    public final List<AHETemplateItem> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-513505825") ? (List) iSurgeon.surgeon$dispatch("-513505825", new Object[]{this}) : this.e;
    }

    @NotNull
    public final List<IAncItemModel> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1894714736") ? (List) iSurgeon.surgeon$dispatch("-1894714736", new Object[]{this}) : this.b;
    }

    @NotNull
    public final List<List<IAncItemModel>> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-544697912")) {
            return (List) iSurgeon.surgeon$dispatch("-544697912", new Object[]{this});
        }
        ListBuilder listBuilderA = q.a();
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            listBuilderA.add(arrayList);
        }
        ArrayList arrayList2 = this.b;
        if (!arrayList2.isEmpty()) {
            listBuilderA.add(arrayList2);
        }
        return listBuilderA.build();
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1188889384")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1188889384", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof f) {
                f fVar = (f) obj;
                if (this.a.equals(fVar.a) && this.b.equals(fVar.b) && this.c == fVar.c && kotlin.jvm.internal.i.a(this.d, fVar.d) && kotlin.jvm.internal.i.a(this.e, fVar.e)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-706459937")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-706459937", new Object[]{this})).intValue();
        }
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        boolean z = this.c;
        return this.e.hashCode() + com.alibaba.aliexpresshd.home.ui.j.b((iHashCode + (z ? 1 : z)) * 31, 31, this.d);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-687458555")) {
            return (String) iSurgeon.surgeon$dispatch("-687458555", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CommonRecommendRenderedPage(titleSection=");
        sb.append(this.a);
        sb.append(", productSection=");
        sb.append(this.b);
        sb.append(", hasMore=");
        sb.append(this.c);
        sb.append(", aheTemplates=");
        sb.append(this.d);
        sb.append(", forceUpdateTemplates=");
        return d20.c.a(sb, this.e, ')');
    }
}
