package com.aliexpress.android.aehome.page.repo;

import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.ShoppingCartFloatingModule;
import com.aliexpress.module.cart.dynamic_island.CartIslandViewModel;
import com.aliexpress.module.cart.dynamic_island.CartIslandViewModel$refresh$2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class w implements ym.b, yu1.g, com.facebook.internal.w.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f18197a;

    public /* synthetic */ w(Object obj) {
        this.f18197a = obj;
    }

    @Override // ym.b
    public EventStatus U(xm.a aVar) {
        return ShoppingCartFloatingModule.p((ShoppingCartFloatingModule) this.f18197a, aVar);
    }

    @Override // yu1.g
    public void accept(Object obj) {
        CartIslandViewModel.J1((CartIslandViewModel$refresh$2) this.f18197a, obj);
    }
}
