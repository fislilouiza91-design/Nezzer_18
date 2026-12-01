package lt;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<d> f61360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<d> f61361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<d> f61362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final List<DynamicTemplate> f61363d;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull List<? extends d> headerList, @NotNull List<? extends d> bodyList, @NotNull List<? extends d> footerList, @Nullable List<? extends DynamicTemplate> list) {
        i.f(headerList, "headerList");
        i.f(bodyList, "bodyList");
        i.f(footerList, "footerList");
        this.f61360a = headerList;
        this.f61361b = bodyList;
        this.f61362c = footerList;
        this.f61363d = list;
    }

    @Nullable
    public final List<AHETemplateItem> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1271002800")) {
            return (List) iSurgeon.surgeon$dispatch("1271002800", new Object[]{this});
        }
        List<DynamicTemplate> list = this.f61363d;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DynamicTemplate dynamicTemplate : list) {
            AHETemplateItem aHETemplateItemA = i.a(dynamicTemplate.containerType, "ahe") ? b.f61359a.a(dynamicTemplate) : null;
            if (aHETemplateItemA != null) {
                arrayList.add(aHETemplateItemA);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<d> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1023953629")) {
            return (List) iSurgeon.surgeon$dispatch("-1023953629", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(e());
        arrayList.addAll(c());
        arrayList.addAll(d());
        return arrayList;
    }

    @NotNull
    public final List<d> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "97260288") ? (List) iSurgeon.surgeon$dispatch("97260288", new Object[]{this}) : this.f61361b;
    }

    @NotNull
    public final List<d> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1137820999") ? (List) iSurgeon.surgeon$dispatch("-1137820999", new Object[]{this}) : this.f61362c;
    }

    @NotNull
    public final List<d> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "62801451") ? (List) iSurgeon.surgeon$dispatch("62801451", new Object[]{this}) : this.f61360a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "611825454")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("611825454", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.f61360a, cVar.f61360a) && i.a(this.f61361b, cVar.f61361b) && i.a(this.f61362c, cVar.f61362c) && i.a(this.f61363d, cVar.f61363d);
    }

    @Nullable
    public final List<DynamicTemplate> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "179768536") ? (List) iSurgeon.surgeon$dispatch("179768536", new Object[]{this}) : this.f61363d;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-24918299")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-24918299", new Object[]{this})).intValue();
        }
        int iB = android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(this.f61360a.hashCode() * 31, 31, this.f61361b), 31, this.f61362c);
        List<DynamicTemplate> list = this.f61363d;
        return iB + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1396571201")) {
            return (String) iSurgeon.surgeon$dispatch("-1396571201", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("UltronData(headerList=");
        sb2.append(this.f61360a);
        sb2.append(", bodyList=");
        sb2.append(this.f61361b);
        sb2.append(", footerList=");
        sb2.append(this.f61362c);
        sb2.append(", templateList=");
        return d20.c.a(sb2, this.f61363d, ')');
    }
}
