package com.aliexpress.android.order.ui;

import com.aliexpress.module.cart.anc.engine.ANCCartEngine;
import com.aliexpress.module.cart.engine.data.RenderData;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class j implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23750b;

    public /* synthetic */ j(Object obj, int i12) {
        this.f23749a = i12;
        this.f23750b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f23749a) {
            case 0:
                OrderDetailFragment.F2((OrderDetailFragment) this.f23750b, (com.aliexpress.android.order.viewmodel.q) obj);
                break;
            default:
                ANCCartEngine.h((ANCCartEngine) this.f23750b, (RenderData.PageConfig) obj);
                break;
        }
    }
}
