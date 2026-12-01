package com.aliexpress.module.cart.anc.biz;

import com.aliexpress.module.cart.engine.CartPersistenceService;
import com.aliexpress.module.cart.engine.CartPersistenceService$asyncCart$1$2;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class h implements yu1.g, zg0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f28817b;

    public /* synthetic */ h(Serializable serializable, int i12) {
        this.f28816a = i12;
        this.f28817b = serializable;
    }

    @Override // yu1.g
    public void accept(Object obj) {
        switch (this.f28816a) {
            case 0:
                ANCCartChoiceViewModel.L1((ANCCartChoiceViewModel$loadMore$2) this.f28817b, obj);
                break;
            default:
                CartPersistenceService.j((CartPersistenceService$asyncCart$1$2) this.f28817b, obj);
                break;
        }
    }

    @Override // zg0.c
    public void onConfigUpdate(String str, Map map) {
        za.a.b((String) this.f28817b, str, map);
    }
}
