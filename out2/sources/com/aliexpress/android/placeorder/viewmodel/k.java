package com.aliexpress.android.placeorder.viewmodel;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final List<IAncItemModel> a;

    @NotNull
    public final List<IAncItemModel> b;

    @NotNull
    public final List<IAncItemModel> c;

    @Nullable
    public final List<AHETemplateItem> d;

    /* JADX WARN: Multi-variable type inference failed */
    public k(@NotNull List<? extends IAncItemModel> list, @NotNull List<? extends IAncItemModel> list2, @NotNull List<? extends IAncItemModel> list3, @Nullable List<? extends AHETemplateItem> list4) {
        kotlin.jvm.internal.i.f(list, "topSticky");
        kotlin.jvm.internal.i.f(list2, "floorList");
        kotlin.jvm.internal.i.f(list3, "bottomSticky");
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
    }

    @Nullable
    public final List<AHETemplateItem> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1379146008") ? (List) iSurgeon.surgeon$dispatch("1379146008", new Object[]{this}) : this.d;
    }

    @NotNull
    public final List<IAncItemModel> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "807222545") ? (List) iSurgeon.surgeon$dispatch("807222545", new Object[]{this}) : this.c;
    }

    @NotNull
    public final List<IAncItemModel> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1852843407") ? (List) iSurgeon.surgeon$dispatch("-1852843407", new Object[]{this}) : this.b;
    }

    @NotNull
    public final List<IAncItemModel> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-87542203") ? (List) iSurgeon.surgeon$dispatch("-87542203", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-981043093")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-981043093", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.i.a(this.a, kVar.a) && kotlin.jvm.internal.i.a(this.b, kVar.b) && kotlin.jvm.internal.i.a(this.c, kVar.c) && kotlin.jvm.internal.i.a(this.d, kVar.d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1439784414")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1439784414", new Object[]{this})).intValue();
        }
        int iB = android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        List<AHETemplateItem> list = this.d;
        return iB + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "764111394")) {
            return (String) iSurgeon.surgeon$dispatch("764111394", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("RenderOutput(topSticky=");
        sb.append(this.a);
        sb.append(", floorList=");
        sb.append(this.b);
        sb.append(", bottomSticky=");
        sb.append(this.c);
        sb.append(", aheTemplates=");
        return d20.c.a(sb, this.d, ')');
    }
}
