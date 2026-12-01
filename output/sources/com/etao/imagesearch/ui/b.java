package com.etao.imagesearch.ui;

import android.graphics.Bitmap;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.etao.feimagesearch.ui.b f42250a;

    public b(com.etao.feimagesearch.ui.b bVar, fg1.a aVar) {
        this.f42250a = bVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.etao.feimagesearch.ui.b bVar = this.f42250a;
        bVar.f42248b.dismiss();
        Bitmap bitmap = bVar.f42251d;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        bVar.f42251d.recycle();
        bVar.f42251d = null;
    }
}
