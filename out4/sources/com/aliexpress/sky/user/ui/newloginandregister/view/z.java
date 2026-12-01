package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.google.firebase.messaging.ImageDownload;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class z implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                SkyLoginOrRegisterFragment.a.a((SkyLoginOrRegisterFragment) this.b, (Object[]) this.c);
                break;
            default:
                ((ImageDownload) this.b).lambda$start$0((xi1.h) this.c);
                break;
        }
    }
}
