package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l extends b3 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.moduleaisku.viewmodel.b3
    @NotNull
    public final List<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-811509237") ? (List) iSurgeon.surgeon$dispatch("-811509237", new Object[]{this}) : kotlin.collections.q.b("galaxy_bottom_bar");
    }

    @Override // com.aliexpress.android.moduleaisku.viewmodel.b3
    @NotNull
    public final q0 c(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-114423601")) {
            return (q0) iSurgeon.surgeon$dispatch("-114423601", new Object[]{this, iGalaxyComponent, aISkuPanelViewModel, jSONObject});
        }
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVm");
        return new AISkuGalaxyBottomBarVMV2(iGalaxyComponent, aISkuPanelViewModel);
    }
}
