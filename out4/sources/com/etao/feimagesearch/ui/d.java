package com.etao.feimagesearch.ui;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements View.OnLayoutChangeListener {
    public final /* synthetic */ DetectView a;

    public d(DetectView detectView) {
        this.a = detectView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.a.d();
    }
}
