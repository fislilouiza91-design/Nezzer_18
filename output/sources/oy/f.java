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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ArrayList f65259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ArrayList f65260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f65261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<String, AHETemplateItem> f65262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<AHETemplateItem> f65263e;

    public f(@NotNull ArrayList arrayList, @NotNull ArrayList arrayList2, boolean z12, @NotNull Map aheTemplates, @NotNull List forceUpdateTemplates) {
        kotlin.jvm.internal.i.f(aheTemplates, "aheTemplates");
        kotlin.jvm.internal.i.f(forceUpdateTemplates, "forceUpdateTemplates");
        this.f65259a = arrayList;
        this.f65260b = arrayList2;
        this.f65261c = z12;
        this.f65262d = aheTemplates;
        this.f65263e = forceUpdateTemplates;
    }

    @NotNull
    public final Map<String, AHETemplateItem> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1503997785") ? (Map) iSurgeon.surgeon$dispatch("-1503997785", new Object[]{this}) : this.f65262d;
    }

    @NotNull
    public final List<AHETemplateItem> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-513505825") ? (List) iSurgeon.surgeon$dispatch("-513505825", new Object[]{this}) : this.f65263e;
    }

    @NotNull
    public final List<IAncItemModel> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1894714736") ? (List) iSurgeon.surgeon$dispatch("-1894714736", new Object[]{this}) : this.f65260b;
    }

    @NotNull
    public final List<List<IAncItemModel>> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-544697912")) {
            return (List) iSurgeon.surgeon$dispatch("-544697912", new Object[]{this});
        }
        ListBuilder listBuilderA = q.a();
        ArrayList arrayList = this.f65259a;
        if (!arrayList.isEmpty()) {
            listBuilderA.add(arrayList);
        }
        ArrayList arrayList2 = this.f65260b;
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
                if (this.f65259a.equals(fVar.f65259a) && this.f65260b.equals(fVar.f65260b) && this.f65261c == fVar.f65261c && kotlin.jvm.internal.i.a(this.f65262d, fVar.f65262d) && kotlin.jvm.internal.i.a(this.f65263e, fVar.f65263e)) {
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
        int iHashCode = (this.f65260b.hashCode() + (this.f65259a.hashCode() * 31)) * 31;
        boolean z12 = this.f65261c;
        return this.f65263e.hashCode() + com.alibaba.aliexpresshd.home.ui.j.b((iHashCode + (z12 ? 1 : z12)) * 31, 31, this.f65262d);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-687458555")) {
            return (String) iSurgeon.surgeon$dispatch("-687458555", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CommonRecommendRenderedPage(titleSection=");
        sb2.append(this.f65259a);
        sb2.append(", productSection=");
        sb2.append(this.f65260b);
        sb2.append(", hasMore=");
        sb2.append(this.f65261c);
        sb2.append(", aheTemplates=");
        sb2.append(this.f65262d);
        sb2.append(", forceUpdateTemplates=");
        return d20.c.a(sb2, this.f65263e, ')');
    }
}
