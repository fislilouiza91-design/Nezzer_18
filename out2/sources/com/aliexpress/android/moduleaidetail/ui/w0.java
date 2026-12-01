package com.aliexpress.android.moduleaidetail.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w0 implements bg0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AIProductDetailFragment a;
    public final /* synthetic */ String b;

    public w0(AIProductDetailFragment aIProductDetailFragment, String str) {
        this.a = aIProductDetailFragment;
        this.b = str;
    }

    public final void onLoginCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1580087460")) {
            iSurgeon.surgeon$dispatch("-1580087460", new Object[]{this});
        }
    }

    public final void onLoginSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-64051183")) {
            iSurgeon.surgeon$dispatch("-64051183", new Object[]{this});
            return;
        }
        AIProductDetailFragment aIProductDetailFragment = this.a;
        if (aIProductDetailFragment.isAdded()) {
            AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
            if (aIProductDetailViewModel != null) {
                aIProductDetailViewModel.x1(this.b);
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }
}
