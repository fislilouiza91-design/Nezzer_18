package com.etao.feimagesearch.result;

import android.widget.HorizontalScrollView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements Runnable {
    public final /* synthetic */ o a;

    public q(o oVar) {
        this.a = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.a;
        try {
            if (oVar.c.getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
                int width = oVar.c.getWidth();
                HorizontalScrollView horizontalScrollView = oVar.b;
                if (width > horizontalScrollView.getWidth()) {
                    horizontalScrollView.fullScroll(66);
                }
            }
        } catch (Exception unused) {
        }
    }
}
