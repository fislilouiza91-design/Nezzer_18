package com.aliexpress.module.smart.sku.ui.view;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FoldableTextViewUS f38492a;

    public h(FoldableTextViewUS foldableTextViewUS) {
        this.f38492a = foldableTextViewUS;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "693552047")) {
            iSurgeon.surgeon$dispatch("693552047", new Object[]{this, view});
            return;
        }
        FoldableTextViewUS foldableTextViewUS = this.f38492a;
        if (foldableTextViewUS.isExpanded()) {
            return;
        }
        foldableTextViewUS.toggle();
    }
}
