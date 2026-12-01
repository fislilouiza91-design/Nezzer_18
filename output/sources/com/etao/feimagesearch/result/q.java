package com.etao.feimagesearch.result;

import android.widget.HorizontalScrollView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f42036a;

    public q(o oVar) {
        this.f42036a = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f42036a;
        try {
            if (oVar.f42020c.getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
                int width = oVar.f42020c.getWidth();
                HorizontalScrollView horizontalScrollView = oVar.f42019b;
                if (width > horizontalScrollView.getWidth()) {
                    horizontalScrollView.fullScroll(66);
                }
            }
        } catch (Exception unused) {
        }
    }
}
