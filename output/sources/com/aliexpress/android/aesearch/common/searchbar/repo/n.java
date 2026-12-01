package com.aliexpress.android.aesearch.common.searchbar.repo;

import com.aliexpress.android.moduleaisku.ui.AISkuNPANCQuantityVH;
import com.aliexpress.sky.user.manager.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18825b;

    public /* synthetic */ n(Object obj, int i12) {
        this.f18824a = i12;
        this.f18825b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18824a) {
            case 0:
                ShadingRepositoryKt.a((kv1.a) this.f18825b);
                break;
            case 1:
                AISkuNPANCQuantityVH.V((AISkuNPANCQuantityVH) this.f18825b);
                break;
            case 2:
                r.e((m61.i) this.f18825b);
                break;
            default:
                yl0.l.b((yl0.l) this.f18825b);
                break;
        }
    }
}
