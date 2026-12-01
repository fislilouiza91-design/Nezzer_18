package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.google.firebase.messaging.ImageDownload;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f40083c;

    public /* synthetic */ z(Object obj, Object obj2, int i12) {
        this.f40081a = i12;
        this.f40082b = obj;
        this.f40083c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f40081a) {
            case 0:
                SkyLoginOrRegisterFragment.a.a((SkyLoginOrRegisterFragment) this.f40082b, (Object[]) this.f40083c);
                break;
            default:
                ((ImageDownload) this.f40082b).lambda$start$0((xi1.h) this.f40083c);
                break;
        }
    }
}
