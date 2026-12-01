package com.aliexpress.android.aeflash.monitor;

import com.aliexpress.android.aesearch.recommend.module.pager.PagerFloorHolder;
import com.aliexpress.module.navigation.HttpDispatcherActivity;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;
import com.taobao.tao.log.logger.ILogger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c.a((c) this.b);
                break;
            case 1:
                PagerFloorHolder.AnonymousClass2.AnonymousClass1.m427invokeSuspend$lambda0((PagerFloorHolder) this.b);
                break;
            case 2:
                HttpDispatcherActivity.n((HttpDispatcherActivity) this.b);
                break;
            case 3:
                SkyCreatePasskeyActivity.n((SkyCreatePasskeyActivity) this.b);
                break;
            default:
                ((ILogger) this.b).log();
                break;
        }
    }
}
