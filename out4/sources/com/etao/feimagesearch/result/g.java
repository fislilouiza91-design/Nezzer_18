package com.etao.feimagesearch.result;

import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements ScrollInterceptView.c {
    public final /* synthetic */ k a;

    public g(k kVar) {
        this.a = kVar;
    }

    public final void a(int i, int i2, int i3) {
        if (i > i3) {
            i = i3;
        }
        if (i < 0) {
            i = 0;
        }
        float f = i;
        float f2 = i2;
        float f3 = f > f2 ? f2 : f;
        k kVar = this.a;
        kVar.b.v.getClass();
        kVar.b.q((int) (((f3 / f2) * (-70.0f)) + 70.0f));
        com.aliexpress.module.imagesearch.irp.a aVar = kVar.v;
        if (aVar != null) {
            aVar.b(i);
        }
        if (i >= i2) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) kVar.c.getLayoutParams();
            marginLayoutParams.bottomMargin = (int) (((kVar.m.getHeight() - kVar.m.getDownStateOffset()) - com.google.android.play.core.splitinstall.internal.p.b(43.0f)) * ((i3 - i) / (i3 - f2)));
            kVar.c.setLayoutParams(marginLayoutParams);
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) kVar.c.getLayoutParams();
            marginLayoutParams2.bottomMargin = (int) (((1.0f - (f / f2)) * com.google.android.play.core.splitinstall.internal.p.b(144.0f)) + ((kVar.m.getHeight() - kVar.m.getDownStateOffset()) - com.google.android.play.core.splitinstall.internal.p.b(43.0f)));
            kVar.c.setLayoutParams(marginLayoutParams2);
        }
    }
}
