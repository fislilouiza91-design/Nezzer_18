package com.aliexpress.android.aehome.page.repo;

import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiSearchImgResultCallback;
import com.aliexpress.module.cart.biz.data.CartRepositoryImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements d61.f.a, yu1.g {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public void accept(Object obj) {
        CartRepositoryImpl.G((CartRepositoryImpl.getNextPage.3) this.b, obj);
    }

    public Object run(d61.f.b bVar) {
        switch (this.a) {
            case 0:
                return b.a((HomeRepositoryImpl$executeCDNStream$3) this.b, (d61.f.e) bVar);
            default:
                return y30.b.e((IGlobalHouyiSearchImgResultCallback) this.b, (d61.f.e) bVar);
        }
    }
}
