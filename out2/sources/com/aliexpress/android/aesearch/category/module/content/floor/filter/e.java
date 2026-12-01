package com.aliexpress.android.aesearch.category.module.content.floor.filter;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.usecase.u;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aesearch/category/module/content/floor/filter/e;", "Lwx/a;", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class e extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final u e;

    @NotNull
    public final String f;

    @NotNull
    public hx.c g;
    public int h;

    @NotNull
    public final LinkedHashSet i;

    public e() {
        this(0);
    }

    @Override // wx.a
    public final void P0(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "571617505")) {
            iSurgeon.surgeon$dispatch("571617505", new Object[]{this, jSONObject});
        } else {
            i.f(jSONObject, "rawData");
            this.g = u.a(this.e, jSONObject);
        }
    }

    public final void T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1531532121")) {
            iSurgeon.surgeon$dispatch("1531532121", new Object[]{this});
        } else {
            this.h = -1;
        }
    }

    public final int U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2126778120") ? ((Integer) iSurgeon.surgeon$dispatch("2126778120", new Object[]{this})).intValue() : this.h;
    }

    @NotNull
    public final hx.c V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1837803611") ? (hx.c) iSurgeon.surgeon$dispatch("-1837803611", new Object[]{this}) : this.g;
    }

    public final boolean W0(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-804345907")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-804345907", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        return this.h == i;
    }

    public final boolean X0(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "857878160") ? ((Boolean) iSurgeon.surgeon$dispatch("857878160", new Object[]{this, Integer.valueOf(i)})).booleanValue() : this.i.add(Integer.valueOf(i));
    }

    public final void Y0(int i, @NotNull hx.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-819467640")) {
            iSurgeon.surgeon$dispatch("-819467640", new Object[]{this, Integer.valueOf(i), dVar});
            return;
        }
        i.f(dVar, "item");
        ArrayList arrayListJ0 = y.j0(this.g.b());
        if (i < 0 || i >= arrayListJ0.size()) {
            return;
        }
        arrayListJ0.set(i, dVar);
        this.g = hx.c.a(this.g, arrayListJ0);
    }

    public final boolean Z0(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1961305944")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1961305944", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        int i2 = this.h == i ? -1 : i;
        this.h = i2;
        return i2 == i;
    }

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1874105181") ? (String) iSurgeon.surgeon$dispatch("-1874105181", new Object[]{this}) : this.f;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-663704324")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-663704324", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return (aVar instanceof e) && i.a(((e) aVar).g, this.g);
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "446741926")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("446741926", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return aVar instanceof e;
    }

    public e(int i) {
        this.e = new u();
        this.f = "category_filter_tab";
        this.g = new hx.c(CommonSearchBar.STROKE_ALPHA_OPAQUE);
        this.h = -1;
        this.i = new LinkedHashSet();
    }
}
