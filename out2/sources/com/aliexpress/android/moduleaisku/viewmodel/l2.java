package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l2 extends q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent d;

    @NotNull
    public final androidx.lifecycle.d0<SelectedShippingInfo> e;

    @NotNull
    public final androidx.lifecycle.d0<List<SelectedShippingInfo>> f;

    @Nullable
    public final JSONObject g;

    @Nullable
    public final String h;

    @Nullable
    public final String i;

    @Nullable
    public final String j;

    @NotNull
    public final ArrayList<Pair<String, String>> k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        super(iGalaxyComponent, aISkuPanelViewModel);
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuViewModel");
        this.d = iGalaxyComponent;
        this.e = aISkuPanelViewModel.B2();
        this.f = aISkuPanelViewModel.Z2();
        JSONObject fields = iGalaxyComponent.getFields();
        this.g = fields != null ? fields.getJSONObject("freightInfo") : null;
        JSONObject fields2 = iGalaxyComponent.getFields();
        this.h = fields2 != null ? fields2.getString("title") : null;
        JSONObject fields3 = iGalaxyComponent.getFields();
        this.i = fields3 != null ? fields3.getString(AEDetailRichTextBannerItem.TYPE_ICON) : null;
        JSONObject fields4 = iGalaxyComponent.getFields();
        if (fields4 != null) {
            fields4.getString("selectedDeliveryOptionCode");
        }
        JSONObject fields5 = iGalaxyComponent.getFields();
        this.j = fields5 != null ? fields5.getString("deliveryExt") : null;
        this.k = new ArrayList<>();
    }

    @Nullable
    public final String O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1353054736") ? (String) iSurgeon.surgeon$dispatch("-1353054736", new Object[]{this}) : this.j;
    }

    @Nullable
    public final JSONObject P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-666636212") ? (JSONObject) iSurgeon.surgeon$dispatch("-666636212", new Object[]{this}) : this.g;
    }

    @Nullable
    public final String S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1465718868") ? (String) iSurgeon.surgeon$dispatch("-1465718868", new Object[]{this}) : this.i;
    }

    @NotNull
    public final androidx.lifecycle.d0<SelectedShippingInfo> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-925540837") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("-925540837", new Object[]{this}) : this.e;
    }

    @NotNull
    public final androidx.lifecycle.d0<List<SelectedShippingInfo>> U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1276318452") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("1276318452", new Object[]{this}) : this.f;
    }

    public final boolean V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "667682457") ? ((Boolean) iSurgeon.surgeon$dispatch("667682457", new Object[]{this})).booleanValue() : N0().D2().Y();
    }

    public final void W0(@Nullable SelectedShippingInfo selectedShippingInfo) {
        String string;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "150277544")) {
            iSurgeon.surgeon$dispatch("150277544", new Object[]{this, selectedShippingInfo});
            return;
        }
        if (selectedShippingInfo != null) {
            Map<String, Object> bizDataMap = selectedShippingInfo.getBizDataMap();
            String string2 = (bizDataMap == null || (obj = bizDataMap.get("deliveryOptionCode")) == null) ? null : obj.toString();
            GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) N0().Q2().d();
            String strB = galaxySKUInfo != null ? com.aliexpress.android.moduleaisku.ui.t.b(galaxySKUInfo) : null;
            ArrayList<Pair<String, String>> arrayList = this.k;
            if (arrayList.contains(new Pair(strB, string2))) {
                return;
            }
            arrayList.add(new Pair<>(strB, string2));
            com.aliexpress.android.moduleaisku.util.q qVar = com.aliexpress.android.moduleaisku.util.q.a;
            String str = qVar.a(selectedShippingInfo) ? "sku_logistics_empty_exp_v2" : "sku_logistics_exp_v2";
            Integer num = (Integer) N0().T2().d();
            if (num == null || (string = num.toString()) == null) {
                string = "null";
            }
            qVar.c(selectedShippingInfo, str, 1, string, qVar.a(selectedShippingInfo));
        }
    }

    @NotNull
    public final IGalaxyComponent getComponent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-256986125") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("-256986125", new Object[]{this}) : this.d;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-841480901") ? (String) iSurgeon.surgeon$dispatch("-841480901", new Object[]{this}) : this.h;
    }
}
