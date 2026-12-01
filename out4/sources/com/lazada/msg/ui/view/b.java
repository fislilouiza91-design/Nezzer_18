package com.lazada.msg.ui.view;

import android.content.Context;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class b implements j {
    public final /* synthetic */ RequestParams a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ImageView c;

    public /* synthetic */ b(RequestParams requestParams, Context context, ImageView imageView) {
        this.a = requestParams;
        this.b = context;
        this.c = imageView;
    }

    @Override // com.lazada.msg.ui.view.j
    public final void b(int i, int i2) {
        d.a(this.a, this.b, this.c, i, i2);
    }
}
