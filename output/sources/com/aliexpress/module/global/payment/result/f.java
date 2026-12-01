package com.aliexpress.module.global.payment.result;

import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.floor.sku.VehicleProvider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f30930c;

    public /* synthetic */ f(Object obj, Object obj2, int i12) {
        this.f30928a = i12;
        this.f30929b = obj;
        this.f30930c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f30928a) {
            case 0:
                AEGlobalPaymentResultActivity.n((kv1.a) this.f30929b, (AEGlobalPaymentResultActivity) this.f30930c, view);
                break;
            default:
                VehicleProvider.VehicleHolder.X((VehicleProvider.VehicleHolder) this.f30929b, (b70.b) this.f30930c, view);
                break;
        }
    }
}
