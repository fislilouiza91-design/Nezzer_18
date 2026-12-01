package com.aliexpress.android.aeaicart.ui.dialog;

import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.shipping.AICardShippingProvider;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e0(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                g0.G2((LinkedHashMap) this.b, (g0) this.c, view);
                break;
            default:
                AICardShippingProvider.AICardShippingHolder.Y((com.aliexpress.android.moduleaidetail.ui.shipping.e) this.b, (AICardShippingProvider.AICardShippingHolder) this.c, view);
                break;
        }
    }
}
