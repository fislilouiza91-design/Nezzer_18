package com.etao.feimagesearch.result;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements View.OnLayoutChangeListener {
    public final /* synthetic */ k a;

    public h(k kVar) {
        this.a = kVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        k kVar = this.a;
        if (kVar.t != -1) {
            int i9 = i8 - i4;
            if (kVar.q.a.getVisibility() == 0) {
                Rect rect = k.w;
                kVar.c(rect);
                if (kVar.q.a.getHeight() >= rect.height()) {
                    kVar.c.setCenter(true);
                } else {
                    kVar.c.setCenter(false);
                    FirstChildOffsetView firstChildOffsetView = kVar.c;
                    firstChildOffsetView.moveChildTo(firstChildOffsetView.getOffset() - i9);
                }
            }
        } else if (kVar.q.a.getVisibility() == 0) {
            kVar.s.getClass();
        }
        Rect rect2 = k.w;
        kVar.c(rect2);
        kVar.q.a.setImageViewRect(rect2);
    }
}
