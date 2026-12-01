package com.aliexpress.adc.monitor;

import as.m;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Serializable d;

    public /* synthetic */ f(int i, Serializable serializable, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                g.b((g) this.b, (m) this.c, this.d);
                break;
            default:
                ha0.b bVar = (ha0.b) this.b;
                bVar.a().b((String) this.c, (String) this.d, Integer.valueOf(bVar.e().a.get()), bVar.c());
                break;
        }
    }
}
