package com.aliexpress.sky.user.ui;

import com.aliexpress.service.eventcenter.EventBean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39519b;

    public /* synthetic */ d(Object obj, int i12) {
        this.f39518a = i12;
        this.f39519b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f39518a) {
            case 0:
                SkyCreatePasskeyActivity.p((SkyCreatePasskeyActivity) this.f39519b);
                break;
            default:
                rq.d.e((EventBean) this.f39519b);
                break;
        }
    }
}
