package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends b3 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.moduleaisku.viewmodel.b3
    @NotNull
    public final List<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-834394107") ? (List) iSurgeon.surgeon$dispatch("-834394107", new Object[]{this}) : kotlin.collections.q.b("galaxy_main_monthly_lowest_price");
    }

    @Override // com.aliexpress.android.moduleaisku.viewmodel.b3
    @NotNull
    public final q0 c(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-541100011")) {
            return (q0) iSurgeon.surgeon$dispatch("-541100011", new Object[]{this, iGalaxyComponent, aISkuPanelViewModel, jSONObject});
        }
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVm");
        return new h(iGalaxyComponent, aISkuPanelViewModel);
    }
}
