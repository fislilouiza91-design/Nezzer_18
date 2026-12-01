package com.aliexpress.android.aesearch.common.searchbar.repo;

import com.aliexpress.android.moduleaisku.ui.AISkuNPANCQuantityVH;
import com.aliexpress.sky.user.manager.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class n implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ShadingRepositoryKt.a((kv1.a) this.b);
                break;
            case 1:
                AISkuNPANCQuantityVH.V((AISkuNPANCQuantityVH) this.b);
                break;
            case 2:
                r.e((m61.i) this.b);
                break;
            default:
                yl0.l.b((yl0.l) this.b);
                break;
        }
    }
}
