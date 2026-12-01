package lt;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final List<d> a;

    @NotNull
    public final List<d> b;

    @NotNull
    public final List<d> c;

    @Nullable
    public final List<DynamicTemplate> d;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull List<? extends d> list, @NotNull List<? extends d> list2, @NotNull List<? extends d> list3, @Nullable List<? extends DynamicTemplate> list4) {
        i.f(list, "headerList");
        i.f(list2, "bodyList");
        i.f(list3, "footerList");
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
    }

    @Nullable
    public final List<AHETemplateItem> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1271002800")) {
            return (List) iSurgeon.surgeon$dispatch("1271002800", new Object[]{this});
        }
        List<DynamicTemplate> list = this.d;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DynamicTemplate dynamicTemplate : list) {
            AHETemplateItem aHETemplateItemA = i.a(dynamicTemplate.containerType, IGlobalHouyiService.Constant.TYPE_AHE) ? b.a.a(dynamicTemplate) : null;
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
        return InstrumentAPI.support(iSurgeon, "97260288") ? (List) iSurgeon.surgeon$dispatch("97260288", new Object[]{this}) : this.b;
    }

    @NotNull
    public final List<d> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1137820999") ? (List) iSurgeon.surgeon$dispatch("-1137820999", new Object[]{this}) : this.c;
    }

    @NotNull
    public final List<d> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "62801451") ? (List) iSurgeon.surgeon$dispatch("62801451", new Object[]{this}) : this.a;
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
        return i.a(this.a, cVar.a) && i.a(this.b, cVar.b) && i.a(this.c, cVar.c) && i.a(this.d, cVar.d);
    }

    @Nullable
    public final List<DynamicTemplate> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "179768536") ? (List) iSurgeon.surgeon$dispatch("179768536", new Object[]{this}) : this.d;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-24918299")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-24918299", new Object[]{this})).intValue();
        }
        int iB = android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        List<DynamicTemplate> list = this.d;
        return iB + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1396571201")) {
            return (String) iSurgeon.surgeon$dispatch("-1396571201", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("UltronData(headerList=");
        sb.append(this.a);
        sb.append(", bodyList=");
        sb.append(this.b);
        sb.append(", footerList=");
        sb.append(this.c);
        sb.append(", templateList=");
        return d20.c.a(sb, this.d, ')');
    }
}
