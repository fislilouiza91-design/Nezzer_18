package com.aliexpress.android.moduleaisku.ui;

import android.view.View;
import com.aliexpress.android.moduleaisku.viewmodel.z2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class u2 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22924c;

    public /* synthetic */ u2(Object obj, Object obj2, int i12) {
        this.f22922a = i12;
        this.f22923b = obj;
        this.f22924c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f22922a) {
            case 0:
                AISkuUSVehicleProvider.AISkuAncVehicleVH.V((AISkuUSVehicleProvider.AISkuAncVehicleVH) this.f22923b, (z2) this.f22924c, view);
                break;
            default:
                com.aliexpress.android.order.ui.toolbar.a.a((com.aliexpress.android.order.ui.toolbar.a) this.f22923b, (String) this.f22924c, view);
                break;
        }
    }
}
