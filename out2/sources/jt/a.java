package jt;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.GalaxyTemplate;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final List<b> a;

    @NotNull
    public final List<b> b;

    @NotNull
    public final List<b> c;

    @Nullable
    public final List<GalaxyTemplate> d;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull List<? extends b> list, @NotNull List<? extends b> list2, @NotNull List<? extends b> list3, @Nullable List<? extends GalaxyTemplate> list4) {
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
        if (InstrumentAPI.support(iSurgeon, "194126458")) {
            return (List) iSurgeon.surgeon$dispatch("194126458", new Object[]{this});
        }
        List<GalaxyTemplate> list = this.d;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (GalaxyTemplate galaxyTemplate : list) {
            AHETemplateItem aHETemplateItemA = i.a(galaxyTemplate.engineType, IGlobalHouyiService.Constant.TYPE_AHE) ? d.a.a(galaxyTemplate) : null;
            if (aHETemplateItemA != null) {
                arrayList.add(aHETemplateItemA);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<b> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1170924125")) {
            return (List) iSurgeon.surgeon$dispatch("-1170924125", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(e());
        arrayList.addAll(c());
        arrayList.addAll(d());
        return arrayList;
    }

    @NotNull
    public final List<b> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-163857792") ? (List) iSurgeon.surgeon$dispatch("-163857792", new Object[]{this}) : this.b;
    }

    @NotNull
    public final List<b> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1330774585") ? (List) iSurgeon.surgeon$dispatch("1330774585", new Object[]{this}) : this.c;
    }

    @NotNull
    public final List<b> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1763570261") ? (List) iSurgeon.surgeon$dispatch("-1763570261", new Object[]{this}) : this.a;
    }

    @Nullable
    public final List<GalaxyTemplate> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1678177368") ? (List) iSurgeon.surgeon$dispatch("1678177368", new Object[]{this}) : this.d;
    }
}
