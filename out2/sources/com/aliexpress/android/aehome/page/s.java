package com.aliexpress.android.aehome.page;

import android.content.Intent;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.aidlManager.PopAidlService;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class s implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                NewHomeFragment.I2((NewHomeFragment) this.b);
                break;
            case 1:
                ha0.b bVar = (ha0.b) this.b;
                bVar.a().b("ERROR_BE_ABANDONED", null, Integer.valueOf(bVar.e().a.get()), bVar.c());
                break;
            default:
                y20.a aVar = (y20.a) this.b;
                aVar.getClass();
                t30.f.f("PopAidlInfoManager.bind.", new Object[0]);
                aVar.c = new CountDownLatch(1);
                PopLayer.m().c().bindService(new Intent(PopLayer.m().c(), (Class<?>) PopAidlService.class), aVar.e, 1);
                try {
                    aVar.c.await(20L, TimeUnit.SECONDS);
                    aVar.a.incrementAndGet();
                } catch (Throwable th) {
                    t30.f.h("PopAidlInfoManager.bind.await.error.", th);
                }
                aVar.b.set(false);
                break;
        }
    }
}
