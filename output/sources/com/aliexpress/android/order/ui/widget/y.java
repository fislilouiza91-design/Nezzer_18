package com.aliexpress.android.order.ui.widget;

import android.view.View;
import com.aliexpress.module.cart.cod.dialog.CODCapDialog;
import com.aliexpress.module.global.payment.test.AEGlobalPaymentCopyTestActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class y implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23988b;

    public /* synthetic */ y(Object obj, int i12) {
        this.f23987a = i12;
        this.f23988b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f23987a) {
            case 0:
                OrderUsTaxDialogFragment.a.a((OrderUsTaxDialogFragment$getCustomView$2) this.f23988b, view);
                break;
            case 1:
                AEGlobalPaymentCopyTestActivity.o((AEGlobalPaymentCopyTestActivity) this.f23988b, view);
                break;
            default:
                CODCapDialog.H2((CODCapDialog) this.f23988b, view);
                break;
        }
    }
}
