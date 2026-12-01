package com.aliexpress.android.aeaicart.viewmodel.floor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends com.aliexpress.android.aeaicart.viewmodel.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public String f;

    @NotNull
    public String g;

    @NotNull
    public String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull lu.b bVar) {
        super(iGalaxyComponent, bVar);
        kotlin.jvm.internal.i.f(iGalaxyComponent, "component");
        kotlin.jvm.internal.i.f(bVar, "sharedData");
        this.f = "loading_footer";
        this.g = "native";
        this.h = InitSecurityBridge.BLANK_STRING;
    }

    @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-107276048") ? (String) iSurgeon.surgeon$dispatch("-107276048", new Object[]{this}) : this.f;
    }

    @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1776025631") ? (String) iSurgeon.surgeon$dispatch("1776025631", new Object[]{this}) : this.g;
    }

    @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-389749687") ? (String) iSurgeon.surgeon$dispatch("-389749687", new Object[]{this}) : this.h;
    }

    @Override // jt.b
    public final void setFloorName(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-995795066")) {
            iSurgeon.surgeon$dispatch("-995795066", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "<set-?>");
            this.f = str;
        }
    }

    @Override // jt.b
    public final void setFloorType(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1551982135")) {
            iSurgeon.surgeon$dispatch("1551982135", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "<set-?>");
            this.g = str;
        }
    }

    @Override // jt.b
    public final void setFloorVersion(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1200542645")) {
            iSurgeon.surgeon$dispatch("1200542645", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "<set-?>");
            this.h = str;
        }
    }
}
