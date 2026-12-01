package com.aidc.netdetect;

import com.aliexpress.module.cart.anc.biz.components.bottom_carousel.UniBottomCarouselVH;
import com.aliexpress.module.cart.us.bottom_atmosphere.UniBottomCarouselVM;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8489c;

    public /* synthetic */ p(Object obj, Object obj2, int i12) {
        this.f8487a = i12;
        this.f8488b = obj;
        this.f8489c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8487a) {
            case 0:
                NetDetectInner.h hVar = (NetDetectInner.h) this.f8489c;
                ReentrantLock reentrantLock = (ReentrantLock) this.f8488b;
                reentrantLock.lock();
                try {
                    hVar.run();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            default:
                UniBottomCarouselVH.VH.X((UniBottomCarouselVH.VH) this.f8488b, (UniBottomCarouselVM) this.f8489c);
                return;
        }
    }
}
