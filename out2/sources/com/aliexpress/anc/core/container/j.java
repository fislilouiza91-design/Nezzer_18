package com.aliexpress.anc.core.container;

import android.view.View;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.component.ahe.view.AHEAELocalPriceTextWidgetNode;
import com.aliexpress.module.home.debug.HomeDebugFeedbackDialog;
import com.aliexpress.module.home.debug.x;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class j implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                k.a((ANCContainerView) this.b, (AbstractANCViewHolder) this.c);
                break;
            case 1:
                AHEAELocalPriceTextWidgetNode.m962onRenderView$lambda1((View) this.b, (AHEAELocalPriceTextWidgetNode) this.c);
                break;
            default:
                com.aliexpress.module.home.debug.d.a((HomeDebugFeedbackDialog.show.4.1) this.b, (x) this.c);
                break;
        }
    }
}
