package com.aliexpress.sky.user.ui.newloginandregister.view;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class n0 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n0(int i, SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, String str) {
        this.b = i;
        this.c = str;
        this.d = skyLoginOrRegisterFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                o0.b(this.b, (SkyLoginOrRegisterFragment) this.d, this.c);
                break;
            default:
                ur.b.a(this.c, this.b, (Map) this.d);
                break;
        }
    }

    public /* synthetic */ n0(String str, int i, Map map) {
        this.b = i;
        this.d = map;
        this.c = str;
    }
}
