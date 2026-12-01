package com.aliexpress.android.order.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l0 extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a extends s {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.order.viewmodel.s
        public final boolean c(@NotNull IGalaxyComponent iGalaxyComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "646650789")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("646650789", new Object[]{this, iGalaxyComponent})).booleanValue();
            }
            return kotlin.jvm.internal.i.a(iGalaxyComponent.getEngineType(), IGlobalHouyiService.Constant.TYPE_AHE) && kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), "app_omd_smart_card");
        }

        @Override // com.aliexpress.android.order.viewmodel.s
        @NotNull
        public final jt.b d(@NotNull IGalaxyComponent iGalaxyComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1798993208") ? (jt.b) iSurgeon.surgeon$dispatch("1798993208", new Object[]{this, iGalaxyComponent}) : new l0(iGalaxyComponent);
        }
    }

    public final void U0() {
        r rVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "677290980")) {
            iSurgeon.surgeon$dispatch("677290980", new Object[]{this});
            return;
        }
        g gVarN0 = N0();
        if (gVarN0 == null || (rVarB = gVarN0.b()) == null) {
            return;
        }
        rVarB.d(x70.e.a.a);
    }
}
