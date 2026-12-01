package com.aliexpress.android.aeflash.monitor;

import com.aliexpress.android.aesearch.recommend.module.pager.PagerFloorHolder;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;
import com.taobao.tao.log.logger.ILogger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17567b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f17566a = i12;
        this.f17567b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17566a) {
            case 0:
                c.a((c) this.f17567b);
                break;
            case 1:
                PagerFloorHolder.AnonymousClass2.AnonymousClass1.m38invokeSuspend$lambda0((PagerFloorHolder) this.f17567b);
                break;
            case 2:
                super/*com.aliexpress.framework.AlgBaseActivity*/.finish();
                break;
            case 3:
                SkyCreatePasskeyActivity.n((SkyCreatePasskeyActivity) this.f17567b);
                break;
            default:
                ((ILogger) this.f17567b).log();
                break;
        }
    }
}
