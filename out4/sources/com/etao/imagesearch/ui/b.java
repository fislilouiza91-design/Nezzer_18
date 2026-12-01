package com.etao.imagesearch.ui;

import android.graphics.Bitmap;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements View.OnClickListener {
    public final /* synthetic */ com.etao.feimagesearch.ui.b a;

    public b(com.etao.feimagesearch.ui.b bVar, fg1.a aVar) {
        this.a = bVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.etao.feimagesearch.ui.b bVar = this.a;
        bVar.b.dismiss();
        Bitmap bitmap = bVar.d;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        bVar.d.recycle();
        bVar.d = null;
    }
}
