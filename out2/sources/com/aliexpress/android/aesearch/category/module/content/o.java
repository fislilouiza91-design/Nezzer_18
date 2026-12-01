package com.aliexpress.android.aesearch.category.module.content;

import com.aliexpress.module.widget.api.IWidgetService;
import com.aliexpress.module.widget.service.api.WidgetServiceImpl;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class o implements gx.h, d61.f.a {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o(Object obj, Serializable serializable, Object obj2) {
        this.a = obj;
        this.b = serializable;
        this.c = obj2;
    }

    @Override // gx.h
    public void c(gx.g gVar) {
        CategorySubPageViewModel.P0((CategorySubPageViewModel) this.a, (CategoryFeedFragment$onLoadMore$1) this.b, (CategoryFeedFragment$onLoadMore$2) this.c, gVar);
    }

    public Object run(d61.f.b bVar) {
        return WidgetServiceImpl.a((String) this.a, (String) this.b, (IWidgetService.a) this.c, (d61.f.e) bVar);
    }
}
