package com.aliexpress.android.aeaicart.viewmodel.floor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends com.aliexpress.android.aeaicart.viewmodel.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public dt.d f;

    @NotNull
    public String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull lu.b bVar) {
        super(iGalaxyComponent, bVar);
        kotlin.jvm.internal.i.f(iGalaxyComponent, "component");
        kotlin.jvm.internal.i.f(bVar, "sharedData");
        this.f = new dt.d(true, 14);
        this.g = "app_local_sticky_group_title_component";
    }

    @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-883195114") ? (String) iSurgeon.surgeon$dispatch("-883195114", new Object[]{this}) : this.g;
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    @Nullable
    public final dt.d getStickyInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-607402810") ? (dt.d) iSurgeon.surgeon$dispatch("-607402810", new Object[]{this}) : this.f;
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1554426319") ? (String) iSurgeon.surgeon$dispatch("-1554426319", new Object[]{this}) : "native:app_local_sticky_group_title_component:";
    }

    @Override // jt.b
    public final void setFloorName(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "720517664")) {
            iSurgeon.surgeon$dispatch("720517664", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "<set-?>");
            this.g = str;
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final void setStickyInfo(@Nullable dt.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-299886008")) {
            iSurgeon.surgeon$dispatch("-299886008", new Object[]{this, dVar});
        } else {
            this.f = dVar;
        }
    }
}
