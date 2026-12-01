package com.aliexpress.android.aesearch.recommend.module.pager;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/pager/d;", "Lwx/a;", "<init>", "()V", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class d extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public JSONObject f;
    public float h;
    public boolean i;
    public boolean j;

    @Nullable
    public JSONObject k;

    @NotNull
    public final String e = "recommendPager";

    @NotNull
    public String g = InitSecurityBridge.BLANK_STRING;
    public final boolean l = true;

    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    @Override // wx.a
    public final void P0(@NotNull JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-452297868")) {
            iSurgeon.surgeon$dispatch("-452297868", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "rawData");
        JSONObject jSONObject3 = jSONObject.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        if (jSONObject3 == null || (jSONArray = jSONObject3.getJSONArray(AHEWrapperView.DATA)) == null) {
            jSONObject2 = null;
        } else {
            if (jSONArray.size() <= 0) {
                jSONArray = null;
            }
            if (jSONArray != null) {
                jSONObject2 = jSONArray.getJSONObject(0);
            } else {
                jSONObject2 = null;
            }
        }
        this.f = jSONObject2;
        String string = jSONObject.getString("snapshotDataTag");
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        this.g = string;
        this.h = jSONObject3 != null ? jSONObject3.getFloatValue("cardHeightRatio") : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "265411083")) {
            jSONObject3 = (JSONObject) iSurgeon2.surgeon$dispatch("265411083", new Object[]{this, jSONObject3});
        } else {
            String string2 = jSONObject3 != null ? jSONObject3.getString("templateName") : null;
            if (string2 == null || string2.length() == 0 || !t.t(string2, IGlobalHouyiService.Constant.TYPE_AHE, false)) {
                jSONObject3 = null;
            }
        }
        this.k = jSONObject3;
    }

    @Nullable
    public final JSONObject T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1576699568") ? (JSONObject) iSurgeon.surgeon$dispatch("-1576699568", new Object[]{this}) : this.k;
    }

    public final float U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1369659131") ? ((Float) iSurgeon.surgeon$dispatch("1369659131", new Object[]{this})).floatValue() : this.h;
    }

    @Nullable
    public final JSONObject V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1881015107") ? (JSONObject) iSurgeon.surgeon$dispatch("-1881015107", new Object[]{this}) : this.f;
    }

    public final boolean W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-649749043") ? ((Boolean) iSurgeon.surgeon$dispatch("-649749043", new Object[]{this})).booleanValue() : this.j;
    }

    @NotNull
    public final String X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "25722086") ? (String) iSurgeon.surgeon$dispatch("25722086", new Object[]{this}) : this.g;
    }

    public final boolean Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1093994330") ? ((Boolean) iSurgeon.surgeon$dispatch("-1093994330", new Object[]{this})).booleanValue() : this.i;
    }

    public final void Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-224399964")) {
            iSurgeon.surgeon$dispatch("-224399964", new Object[]{this, Boolean.TRUE});
        } else {
            this.i = true;
        }
    }

    public final void a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2119013833")) {
            iSurgeon.surgeon$dispatch("-2119013833", new Object[]{this, Boolean.TRUE});
        } else {
            this.j = true;
        }
    }

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "724001910") ? (String) iSurgeon.surgeon$dispatch("724001910", new Object[]{this}) : this.e;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final boolean isScrollable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-412884509") ? ((Boolean) iSurgeon.surgeon$dispatch("-412884509", new Object[]{this})).booleanValue() : this.l;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-817358711")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-817358711", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return (aVar instanceof d) && aVar.equals(this);
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1358611769")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1358611769", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return aVar instanceof d;
    }
}
