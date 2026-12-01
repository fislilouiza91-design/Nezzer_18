package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b extends jt.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AISkuPanelViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull AISkuPanelViewModel aISkuPanelViewModel, @NotNull IGalaxyComponent iGalaxyComponent, @NotNull String str, @NotNull String str2) {
        super(iGalaxyComponent, str, str2, null, 8, null);
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVM");
        kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
        kotlin.jvm.internal.i.f(str2, "floorName");
        this.a = aISkuPanelViewModel;
    }

    @NotNull
    public final AISkuPanelViewModel N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1570659723") ? (AISkuPanelViewModel) iSurgeon.surgeon$dispatch("1570659723", new Object[]{this}) : this.a;
    }
}
