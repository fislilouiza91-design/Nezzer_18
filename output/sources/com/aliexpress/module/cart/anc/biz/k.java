package com.aliexpress.module.cart.anc.biz;

import com.aliexpress.module.cart.engine.CartPersistenceService;
import com.aliexpress.module.cart.engine.CartPersistenceService$asyncCartForIsland$1$1$2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class k implements yu1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Lambda f28824b;

    public /* synthetic */ k(Lambda lambda, int i12) {
        this.f28823a = i12;
        this.f28824b = lambda;
    }

    @Override // yu1.g
    public final void accept(Object obj) {
        switch (this.f28823a) {
            case 0:
                ANCCartChoiceViewModel.K1((ANCCartChoiceViewModel.AnonymousClass2) this.f28824b, obj);
                break;
            default:
                CartPersistenceService.d((CartPersistenceService$asyncCartForIsland$1$1$2) this.f28824b, obj);
                break;
        }
    }
}
