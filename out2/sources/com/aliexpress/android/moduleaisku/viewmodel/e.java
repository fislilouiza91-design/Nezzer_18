package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends b3 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.moduleaisku.viewmodel.b3
    @NotNull
    public final List<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-548681826") ? (List) iSurgeon.surgeon$dispatch("-548681826", new Object[]{this}) : kotlin.collections.q.b("sku_buy_together");
    }

    @Override // com.aliexpress.android.moduleaisku.viewmodel.b3
    @Nullable
    public final q0 c(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "334773916")) {
            return (q0) iSurgeon.surgeon$dispatch("334773916", new Object[]{this, iGalaxyComponent, aISkuPanelViewModel, jSONObject});
        }
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVm");
        f fVar = new f(iGalaxyComponent, aISkuPanelViewModel);
        if (fVar.N0().z2() && !kotlin.jvm.internal.i.a(fVar.N0().j2().d(), Boolean.TRUE)) {
            JSONObject fields = iGalaxyComponent.getFields();
            if (!kotlin.jvm.internal.i.a(fields != null ? fields.getString("useClientData") : null, "true")) {
                JSONObject fields2 = iGalaxyComponent.getFields();
                if ((fields2 != null ? fields2.getString("randomId") : null) == null) {
                    androidx.lifecycle.d0<i70.a> d0VarC2 = fVar.N0().c2();
                    JSONObject fields3 = iGalaxyComponent.getFields();
                    d0VarC2.m(fields3 != null ? new i70.a(fields3, fVar.N0().J2()) : null);
                }
            }
        }
        return fVar;
    }
}
