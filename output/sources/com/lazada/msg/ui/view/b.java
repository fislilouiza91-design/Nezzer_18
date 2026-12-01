package com.lazada.msg.ui.view;

import android.content.Context;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RequestParams f48357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f48358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageView f48359c;

    public /* synthetic */ b(RequestParams requestParams, Context context, ImageView imageView) {
        this.f48357a = requestParams;
        this.f48358b = context;
        this.f48359c = imageView;
    }

    @Override // com.lazada.msg.ui.view.j
    public final void b(int i12, int i13) {
        d.a(this.f48357a, this.f48358b, this.f48359c, i12, i13);
    }
}
