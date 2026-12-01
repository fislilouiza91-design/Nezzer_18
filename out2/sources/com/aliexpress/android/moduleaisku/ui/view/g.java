package com.aliexpress.android.moduleaisku.ui.view;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements ViewTreeObserver.OnGlobalLayoutListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AISkuFoldableTextViewUSReal a;
    public final /* synthetic */ CharSequence b;

    public g(AISkuFoldableTextViewUSReal aISkuFoldableTextViewUSReal, CharSequence charSequence) {
        this.a = aISkuFoldableTextViewUSReal;
        this.b = charSequence;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        CharSequence charSequence;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-66429824")) {
            iSurgeon.surgeon$dispatch("-66429824", new Object[]{this});
            return;
        }
        AISkuFoldableTextViewUSReal aISkuFoldableTextViewUSReal = this.a;
        int i = com.aliexpress.service.utils.a.i(aISkuFoldableTextViewUSReal.getContext()) - com.aliexpress.service.utils.a.a(aISkuFoldableTextViewUSReal.getContext(), 32.0f);
        if (i - com.aliexpress.service.utils.a.a(aISkuFoldableTextViewUSReal.getContext(), 16.0f) > 0) {
            ViewGroup.LayoutParams layoutParams = aISkuFoldableTextViewUSReal.a.getLayoutParams();
            if (!aISkuFoldableTextViewUSReal.f || aISkuFoldableTextViewUSReal.isExpanded() || (charSequence = this.b) == null || charSequence.length() == 0) {
                layoutParams.width = i;
            } else {
                layoutParams.width = i - com.aliexpress.service.utils.a.a(aISkuFoldableTextViewUSReal.getContext(), 16.0f);
            }
            aISkuFoldableTextViewUSReal.a.setLayoutParams(layoutParams);
        }
        aISkuFoldableTextViewUSReal.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
