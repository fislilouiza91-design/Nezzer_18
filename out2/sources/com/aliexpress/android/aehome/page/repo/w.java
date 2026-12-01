package com.aliexpress.android.aehome.page.repo;

import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.ShoppingCartFloatingModule;
import com.aliexpress.module.cart.dynamic_island.CartIslandViewModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class w implements ym.b, yu1.g, com.facebook.internal.w.a {
    public final /* synthetic */ Object a;

    public /* synthetic */ w(Object obj) {
        this.a = obj;
    }

    @Override // ym.b
    public EventStatus U(xm.a aVar) {
        return ShoppingCartFloatingModule.p((ShoppingCartFloatingModule) this.a, aVar);
    }

    public void accept(Object obj) {
        CartIslandViewModel.J1((CartIslandViewModel.refresh.2) this.a, obj);
    }
}
