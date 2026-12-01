package jt;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.GalaxyTemplate;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<b> f57179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<b> f57180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<b> f57181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final List<GalaxyTemplate> f57182d;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull List<? extends b> headerList, @NotNull List<? extends b> bodyList, @NotNull List<? extends b> footerList, @Nullable List<? extends GalaxyTemplate> list) {
        i.f(headerList, "headerList");
        i.f(bodyList, "bodyList");
        i.f(footerList, "footerList");
        this.f57179a = headerList;
        this.f57180b = bodyList;
        this.f57181c = footerList;
        this.f57182d = list;
    }

    @Nullable
    public final List<AHETemplateItem> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "194126458")) {
            return (List) iSurgeon.surgeon$dispatch("194126458", new Object[]{this});
        }
        List<GalaxyTemplate> list = this.f57182d;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (GalaxyTemplate galaxyTemplate : list) {
            AHETemplateItem aHETemplateItemA = i.a(galaxyTemplate.engineType, "ahe") ? d.f57188a.a(galaxyTemplate) : null;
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
        return InstrumentAPI.support(iSurgeon, "-163857792") ? (List) iSurgeon.surgeon$dispatch("-163857792", new Object[]{this}) : this.f57180b;
    }

    @NotNull
    public final List<b> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1330774585") ? (List) iSurgeon.surgeon$dispatch("1330774585", new Object[]{this}) : this.f57181c;
    }

    @NotNull
    public final List<b> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1763570261") ? (List) iSurgeon.surgeon$dispatch("-1763570261", new Object[]{this}) : this.f57179a;
    }

    @Nullable
    public final List<GalaxyTemplate> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1678177368") ? (List) iSurgeon.surgeon$dispatch("1678177368", new Object[]{this}) : this.f57182d;
    }
}
