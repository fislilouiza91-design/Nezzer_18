package com.aliexpress.anc.core.container;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.view.ParentRecyclerView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l implements ut.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ANCContainerView a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ANCContainerView a;

        public a(ANCContainerView aNCContainerView) {
            this.a = aNCContainerView;
        }

        public final void a(boolean z) {
            ParentRecyclerView parentRecyclerView;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "447168870")) {
                iSurgeon.surgeon$dispatch("447168870", new Object[]{this, Boolean.valueOf(z)});
            } else {
                if (!z || (parentRecyclerView = this.a.E) == null) {
                    return;
                }
                parentRecyclerView.startLoadMore();
            }
        }
    }

    public l(ANCContainerView aNCContainerView) {
        this.a = aNCContainerView;
    }

    @Override // ut.d
    public final void a(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "149780540")) {
            iSurgeon.surgeon$dispatch("149780540", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ANCContainerView aNCContainerView = this.a;
        com.aliexpress.anc.core.container.vm.o oVar = aNCContainerView.D;
        if (oVar == null) {
            return;
        }
        oVar.A(new a(aNCContainerView));
    }
}
