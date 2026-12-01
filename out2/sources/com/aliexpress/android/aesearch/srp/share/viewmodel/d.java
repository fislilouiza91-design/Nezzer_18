package com.aliexpress.android.aesearch.srp.share.viewmodel;

import com.aliexpress.app.init.tasks.InitUserGrowthLifeCycleListener;
import z10.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d(SearchListViewModel searchListViewModel, n nVar, boolean z) {
        this.c = searchListViewModel;
        this.d = nVar;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                SearchListViewModel$dispatchRequest$1$started$1.m600invoke$lambda1((SearchListViewModel) this.c, (n) this.d, this.b);
                break;
            default:
                InitUserGrowthLifeCycleListener.b.a((String) this.c, (String) this.d, this.b);
                break;
        }
    }

    public /* synthetic */ d(String str, boolean z, String str2) {
        this.c = str;
        this.b = z;
        this.d = str2;
    }
}
