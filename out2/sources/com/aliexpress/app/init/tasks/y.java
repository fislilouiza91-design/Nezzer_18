package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.aliexpress.module.cart.anc.biz.ANCCartChoiceViewModel;
import com.aliexpress.module.cart.engine.CartPersistenceService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class y implements d61.f.a, yu1.g, uu1.n {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public void accept(Object obj) {
        switch (this.a) {
            case 1:
                ANCCartChoiceViewModel.J1((ANCCartChoiceViewModel.refreshInner.1) this.b, obj);
                break;
            default:
                CartPersistenceService.k((CartPersistenceService.refreshAll.disposable.2) this.b, obj);
                break;
        }
    }

    public Object run(d61.f.b bVar) {
        return InitWindVaneBeforeActivity.doInit$lambda$2$lambda$1((Application) this.b, (d61.f.e) bVar);
    }

    public void subscribe(uu1.m mVar) {
        com.aliexpress.module.global.payment.test.p.K2((com.aliexpress.module.global.payment.test.b.b) this.b, mVar);
    }
}
