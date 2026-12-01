package com.aliexpress.android.moduleaidetail.ui;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class y0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AIProductDetailFragment a;

    public y0(AIProductDetailFragment aIProductDetailFragment) {
        this.a = aIProductDetailFragment;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "661116009")) {
            iSurgeon.surgeon$dispatch("661116009", new Object[]{this});
            return;
        }
        FragmentActivity activity = this.a.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "693779620")) {
            iSurgeon.surgeon$dispatch("693779620", new Object[]{this});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.A4();
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }
}
