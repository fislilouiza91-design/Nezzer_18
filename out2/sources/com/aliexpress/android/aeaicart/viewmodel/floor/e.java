package com.aliexpress.android.aeaicart.viewmodel.floor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends com.aliexpress.android.aeaicart.viewmodel.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public String f;

    @NotNull
    public String g;

    @NotNull
    public String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull lu.b bVar) {
        super(iGalaxyComponent, bVar);
        kotlin.jvm.internal.i.f(bVar, "sharedData");
        this.f = "app_local_placeholder_component";
        this.g = "native";
        this.h = InitSecurityBridge.BLANK_STRING;
    }

    @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1618496935") ? (String) iSurgeon.surgeon$dispatch("1618496935", new Object[]{this}) : this.f;
    }

    @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-793168682") ? (String) iSurgeon.surgeon$dispatch("-793168682", new Object[]{this}) : this.g;
    }

    @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1354653746") ? (String) iSurgeon.surgeon$dispatch("1354653746", new Object[]{this}) : this.h;
    }

    @Override // jt.b
    public final void setFloorName(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "963559855")) {
            iSurgeon.surgeon$dispatch("963559855", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "<set-?>");
            this.f = str;
        }
    }

    @Override // jt.b
    public final void setFloorType(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-783630240")) {
            iSurgeon.surgeon$dispatch("-783630240", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "<set-?>");
            this.g = str;
        }
    }

    @Override // jt.b
    public final void setFloorVersion(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-557525780")) {
            iSurgeon.surgeon$dispatch("-557525780", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "<set-?>");
            this.h = str;
        }
    }
}
