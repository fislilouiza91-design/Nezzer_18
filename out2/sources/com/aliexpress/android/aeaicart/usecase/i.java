package com.aliexpress.android.aeaicart.usecase;

import com.aliexpress.anc.adapter.BaseAdapter;
import com.aliexpress.anc.core.container.source.DataSourceCallbackManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                CartChoiceBarManager.c((CartChoiceBarManager) this.b);
                break;
            case 1:
                BaseAdapter.q((DataSourceCallbackManager) this.b);
                break;
            default:
                ((com.aliexpress.module.navigation.l) this.b).D();
                break;
        }
    }
}
