package com.aliexpress.anc.adapter.multitype;

import com.aliexpress.android.aesearch.category.page.CategoryPageViewModel$startRequest$1;
import com.aliexpress.android.aesearch.category.page.m;
import com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterModule$openWebView$1;
import com.aliexpress.android.aesearch.srp.module.buildin.repo.BuildInFilterRepo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                h.m66preInitHolder$lambda0((h) this.b, this.c);
                break;
            case 1:
                m.h((CategoryPageViewModel$startRequest$1) this.b, (hx.b) this.c);
                break;
            default:
                BuildInFilterRepo.c((BuildInFilterModule$openWebView$1) this.b, (n00.b) this.c);
                break;
        }
    }
}
