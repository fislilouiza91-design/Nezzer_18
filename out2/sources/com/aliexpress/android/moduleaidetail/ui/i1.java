package com.aliexpress.android.moduleaidetail.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface i1 extends j1 {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static jt.b a(@NotNull com.aliexpress.android.moduleaidetail.ui.description.m mVar, @NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull GalaxyComponent galaxyComponent, @NotNull RenderDataType renderDataType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-529441097")) {
                return (jt.b) iSurgeon.surgeon$dispatch("-529441097", new Object[]{mVar, aIProductDetailViewModel, galaxyComponent, renderDataType});
            }
            kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
            kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
            return new c0(aIProductDetailViewModel, galaxyComponent, renderDataType);
        }
    }

    @NotNull
    List b(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull GalaxyComponent galaxyComponent, @NotNull a0 a0Var, @NotNull RenderDataType renderDataType);
}
