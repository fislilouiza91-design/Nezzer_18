package com.aliexpress.android.moduleaidetail.ui;

import com.aliexpress.android.moduleaidetail.ui.shipping.AICardShippingProvider;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g0 implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21487b;

    public /* synthetic */ g0(Object obj, int i12) {
        this.f21486a = i12;
        this.f21487b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f21486a) {
            case 0:
                AIProductDetailFragment.K2((AIProductDetailFragment) this.f21487b, (HashMap) obj);
                break;
            case 1:
                AICardShippingProvider.AICardShippingHolder.X((AICardShippingProvider.AICardShippingHolder) this.f21487b, (List) obj);
                break;
            default:
                com.aliexpress.module.home.homev3.view.manager.k.a((com.aliexpress.module.home.homev3.view.manager.k) this.f21487b, (String) obj);
                break;
        }
    }
}
