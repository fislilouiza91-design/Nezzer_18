package com.alibaba.global.payment.ui.widgets;

import com.aliexpress.module.cart.anc.engine.ANCCartMainViewModel;
import com.aliexpress.module.widget.widget.AEDeals2x2NormalWidget;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class i implements CardNumberLayout.g, yu1.g, d61.f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f12354a;

    public /* synthetic */ i(Object obj) {
        this.f12354a = obj;
    }

    @Override // com.alibaba.global.payment.ui.widgets.CardNumberLayout.g
    public void a(String str) {
        AddCardView.c((AddCardView) this.f12354a, str);
    }

    public void accept(Object obj) {
        ANCCartMainViewModel.J1((ANCCartMainViewModel.loadMore.2) this.f12354a, obj);
    }

    public Object run(d61.f.b bVar) {
        return AEDeals2x2NormalWidget.a((AEDeals2x2NormalWidget) this.f12354a, (d61.f.e) bVar);
    }
}
