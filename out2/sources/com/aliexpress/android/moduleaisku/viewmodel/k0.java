package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k0 extends q0 {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        super(iGalaxyComponent, aISkuPanelViewModel);
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuViewModel");
        this.d = iGalaxyComponent;
        JSONObject fields = iGalaxyComponent.getFields();
        this.e = fields != null ? fields.getString("aheName") : null;
        JSONObject fields2 = iGalaxyComponent.getFields();
        this.f = fields2 != null ? fields2.getString("aheUrl") : null;
        JSONObject fields3 = iGalaxyComponent.getFields();
        this.g = fields3 != null ? fields3.getString("aheVersion") : null;
        JSONObject fields4 = iGalaxyComponent.getFields();
        this.h = fields4 != null ? fields4.getBoolean("degrade") : null;
    }

    @Nullable
    public final Boolean getAheDegrade() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1519141853") ? (Boolean) iSurgeon.surgeon$dispatch("-1519141853", new Object[]{this}) : this.h;
    }

    @Nullable
    public final String getAheName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-69169923") ? (String) iSurgeon.surgeon$dispatch("-69169923", new Object[]{this}) : this.e;
    }

    @Nullable
    public final String getAheUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-709725005") ? (String) iSurgeon.surgeon$dispatch("-709725005", new Object[]{this}) : this.f;
    }

    @Nullable
    public final String getAheVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "958454044") ? (String) iSurgeon.surgeon$dispatch("958454044", new Object[]{this}) : this.g;
    }

    @NotNull
    public final IGalaxyComponent getComponent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1939969598") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("-1939969598", new Object[]{this}) : this.d;
    }

    public final void updateServiceInfoForPdp(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1023361641")) {
            iSurgeon.surgeon$dispatch("1023361641", new Object[]{this, jSONObject});
        } else {
            N0().Q3(jSONObject);
        }
    }
}
