package com.aliexpress.android.moduleaisku.ui;

import com.aliexpress.android.order.ui.OrderListFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d2 implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22780b;

    public /* synthetic */ d2(Object obj, int i12) {
        this.f22779a = i12;
        this.f22780b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f22779a) {
            case 0:
                AISkuPanelFragment.X2((AISkuPanelFragment) this.f22780b, (String) obj);
                break;
            case 1:
                OrderListFragment.J2((OrderListFragment) this.f22780b, (Boolean) obj);
                break;
            default:
                com.aliexpress.module.home.homev3.view.manager.i.h((com.aliexpress.module.home.homev3.view.manager.i) this.f22780b, obj);
                break;
        }
    }
}
