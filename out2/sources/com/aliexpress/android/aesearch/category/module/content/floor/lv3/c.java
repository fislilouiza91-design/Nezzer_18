package com.aliexpress.android.aesearch.category.module.content.floor.lv3;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.usecase.y;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aesearch/category/module/content/floor/lv3/c;", "Lwx/a;", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class c extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final y e;

    @NotNull
    public final String f;

    @NotNull
    public hx.f g;
    public boolean h;
    public boolean i;

    public c() {
        this(0);
    }

    @Override // wx.a
    public final void P0(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1528121497")) {
            iSurgeon.surgeon$dispatch("-1528121497", new Object[]{this, jSONObject});
        } else {
            i.f(jSONObject, "rawData");
            this.g = this.e.b(jSONObject);
        }
    }

    @NotNull
    public final hx.f T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "862325564") ? (hx.f) iSurgeon.surgeon$dispatch("862325564", new Object[]{this}) : this.g;
    }

    public final boolean U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1478811004") ? ((Boolean) iSurgeon.surgeon$dispatch("-1478811004", new Object[]{this})).booleanValue() : this.h;
    }

    public final boolean V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1646028769")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1646028769", new Object[]{this})).booleanValue();
        }
        if (this.i) {
            return false;
        }
        this.i = true;
        return true;
    }

    public final boolean W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1943451602")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1943451602", new Object[]{this})).booleanValue();
        }
        boolean z = this.h;
        this.h = true ^ z;
        return z;
    }

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1775449513") ? (String) iSurgeon.surgeon$dispatch("1775449513", new Object[]{this}) : this.f;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1574635850")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1574635850", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return (aVar instanceof c) && i.a(((c) aVar).g, this.g);
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1285202388")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1285202388", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return aVar instanceof c;
    }

    public c(int i) {
        this.e = new y();
        this.f = "category_lv3_recommend";
        this.g = new hx.f(0);
        this.h = true;
    }
}
