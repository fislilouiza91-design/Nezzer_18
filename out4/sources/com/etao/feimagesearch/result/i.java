package com.etao.feimagesearch.result;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements View.OnLayoutChangeListener {
    public final /* synthetic */ k a;

    public i(k kVar) {
        this.a = kVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i8 - i6 == i4 - i2) {
            return;
        }
        k kVar = this.a;
        if (kVar.m.getChildState() == 0) {
            ScrollInterceptView scrollInterceptView = kVar.m;
            scrollInterceptView.moveChildTo(scrollInterceptView.getDownStateOffset());
        }
    }
}
