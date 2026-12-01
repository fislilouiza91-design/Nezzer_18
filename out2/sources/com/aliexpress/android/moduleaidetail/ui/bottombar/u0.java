package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.aliexpress.module.home.v4.source.HomeSourceV4;
import com.aliexpress.module.myae.floors.elitepopup.ANCElitePopupView;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class u0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                v0.a((Lambda) this.b);
                break;
            case 1:
                com.aliexpress.module.home.v4.source.i.a((HomeSourceV4) this.b);
                break;
            default:
                ANCElitePopupView.b.d((ANCElitePopupView) this.b);
                break;
        }
    }

    public /* synthetic */ u0(kv1.a aVar) {
        this.a = 0;
        this.b = (Lambda) aVar;
    }
}
