package com.aliexpress.android.placeorder.ui.popup;

import android.view.View;
import com.aliexpress.module.addon.anc.biz.components.checkout.ANCCheckoutVH;
import com.aliexpress.module.shippingmethod.v2.ui.view.CarrierInfoDialogItemView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24680b;

    public /* synthetic */ j(Object obj, int i12) {
        this.f24679a = i12;
        this.f24680b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f24679a) {
            case 0:
                PageErrorDialog.Q2((PageErrorDialog) this.f24680b, view);
                break;
            case 1:
                CarrierInfoDialogItemView.a((CarrierInfoDialogItemView.a) this.f24680b, view);
                break;
            default:
                ANCCheckoutVH.VH.W((fi0.b) this.f24680b, view);
                break;
        }
    }
}
