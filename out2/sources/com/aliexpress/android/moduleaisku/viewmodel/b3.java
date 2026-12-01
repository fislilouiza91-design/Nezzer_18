package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class b3 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public abstract List<String> a();

    @NotNull
    public List b(@NotNull a3 a3Var, @NotNull AISkuPanelViewModel aISkuPanelViewModel, @NotNull GalaxyComponent galaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1163098409")) {
            return (List) iSurgeon.surgeon$dispatch("-1163098409", new Object[]{this, a3Var, aISkuPanelViewModel, galaxyComponent});
        }
        kotlin.jvm.internal.i.f(a3Var, "vmFactory");
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVm");
        return EmptyList.INSTANCE;
    }

    @Nullable
    public abstract q0 c(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel, @Nullable JSONObject jSONObject);
}
