package com.aliexpress.adc.ssr.chunk;

import com.aliexpress.sky.user.ui.passkey.SkyPasskeyCreateAccountFragment;
import java.io.Serializable;
import java.util.LinkedHashMap;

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
                d.a((String) this.b, (String) this.c);
                break;
            case 1:
                eq.a.b((LinkedHashMap) this.b, (eq.a) this.c);
                break;
            default:
                SkyPasskeyCreateAccountFragment.a.a((SkyPasskeyCreateAccountFragment) this.c, (String) this.b);
                break;
        }
    }
}
