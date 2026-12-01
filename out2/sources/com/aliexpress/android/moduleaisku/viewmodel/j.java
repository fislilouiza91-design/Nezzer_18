package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j extends q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;

    @Nullable
    public final String g;

    @Nullable
    public final Boolean h;
    public final JSONObject i;

    @Nullable
    public final JSONObject j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        JSONObject jSONObject;
        super(iGalaxyComponent, aISkuPanelViewModel);
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuViewModel");
        this.d = iGalaxyComponent;
        JSONObject fields = iGalaxyComponent.getFields();
        if (fields != null) {
            fields.getString("dxName");
        }
        JSONObject fields2 = iGalaxyComponent.getFields();
        if (fields2 != null) {
            fields2.getString("dxUrl");
        }
        JSONObject fields3 = iGalaxyComponent.getFields();
        if (fields3 != null) {
            fields3.getString("dxVersion");
        }
        JSONObject fields4 = iGalaxyComponent.getFields();
        JSONObject jSONObject2 = null;
        this.e = fields4 != null ? fields4.getString("aheName") : null;
        JSONObject fields5 = iGalaxyComponent.getFields();
        this.f = fields5 != null ? fields5.getString("aheUrl") : null;
        JSONObject fields6 = iGalaxyComponent.getFields();
        this.g = fields6 != null ? fields6.getString("aheVersion") : null;
        JSONObject fields7 = iGalaxyComponent.getFields();
        this.h = fields7 != null ? fields7.getBoolean("degrade") : null;
        this.i = iGalaxyComponent.getFields();
        JSONObject jSONObject3 = (JSONObject) aISkuPanelViewModel.o2().d();
        if (jSONObject3 != null && (jSONObject = jSONObject3.getJSONObject("localSyncInfo")) != null) {
            jSONObject2 = jSONObject.getJSONObject("skuPriceMap");
        }
        this.j = jSONObject2;
    }

    public final JSONObject O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-448629270") ? (JSONObject) iSurgeon.surgeon$dispatch("-448629270", new Object[]{this}) : this.i;
    }

    @Nullable
    public final JSONObject P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "285986358") ? (JSONObject) iSurgeon.surgeon$dispatch("285986358", new Object[]{this}) : this.j;
    }

    @Nullable
    public final Boolean getAheDegrade() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "391676463") ? (Boolean) iSurgeon.surgeon$dispatch("391676463", new Object[]{this}) : this.h;
    }

    @Nullable
    public final String getAheName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1439840521") ? (String) iSurgeon.surgeon$dispatch("1439840521", new Object[]{this}) : this.e;
    }

    @Nullable
    public final String getAheUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-938141913") ? (String) iSurgeon.surgeon$dispatch("-938141913", new Object[]{this}) : this.f;
    }

    @Nullable
    public final String getAheVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "465904016") ? (String) iSurgeon.surgeon$dispatch("465904016", new Object[]{this}) : this.g;
    }

    @NotNull
    public final IGalaxyComponent getComponent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "718201142") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("718201142", new Object[]{this}) : this.d;
    }
}
