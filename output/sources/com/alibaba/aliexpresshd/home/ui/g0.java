package com.alibaba.aliexpresshd.home.ui;

import com.aliexpress.module.cart.engine.CartPersistenceService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class g0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10618a;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10618a) {
            case 0:
                o0.c();
                break;
            default:
                CartPersistenceService.b();
                break;
        }
    }
}
