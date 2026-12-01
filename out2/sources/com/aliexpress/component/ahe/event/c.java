package com.aliexpress.component.ahe.event;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterModule$openWebView$1;
import com.aliexpress.android.aesearch.srp.module.buildin.repo.BuildInFilterRepo;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(int i, Serializable serializable, Object obj) {
        this.a = i;
        this.b = serializable;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AHEAecmdEventHandler.m958handleEvent$lambda2$lambda1((String) this.b, (AHERuntimeContext) this.c);
                break;
            default:
                BuildInFilterRepo.e((BuildInFilterModule$openWebView$1) this.b, (n00.b) this.c);
                break;
        }
    }
}
