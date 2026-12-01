package com.aliexpress.module.smart.sku.ui.view;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FoldableTextView f38489a;

    public f(FoldableTextView foldableTextView) {
        this.f38489a = foldableTextView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1960272845")) {
            iSurgeon.surgeon$dispatch("1960272845", new Object[]{this, view});
            return;
        }
        FoldableTextView foldableTextView = this.f38489a;
        if (foldableTextView.isExpanded()) {
            return;
        }
        foldableTextView.toggle();
    }
}
