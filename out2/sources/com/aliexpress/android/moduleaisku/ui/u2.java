package com.aliexpress.android.moduleaisku.ui;

import android.view.View;
import com.aliexpress.android.moduleaisku.viewmodel.z2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class u2 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u2(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                AISkuUSVehicleProvider.AISkuAncVehicleVH.V((AISkuUSVehicleProvider.AISkuAncVehicleVH) this.b, (z2) this.c, view);
                break;
            default:
                com.aliexpress.android.order.ui.toolbar.a.a((com.aliexpress.android.order.ui.toolbar.a) this.b, (String) this.c, view);
                break;
        }
    }
}
