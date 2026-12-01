package com.aliexpress.android.moduleaisku.ui;

import com.aliexpress.android.order.ui.OrderListFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d2 implements androidx.lifecycle.f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                AISkuPanelFragment.X2((AISkuPanelFragment) this.b, (String) obj);
                break;
            case 1:
                OrderListFragment.J2((OrderListFragment) this.b, (Boolean) obj);
                break;
            default:
                com.aliexpress.module.home.homev3.view.manager.i.h((com.aliexpress.module.home.homev3.view.manager.i) this.b, obj);
                break;
        }
    }
}
