package com.aliexpress.android.aeaicart.ui.widget.combineorder;

import android.view.View;
import com.aliexpress.android.order.ui.widget.tip.OrderActionTipView;
import com.aliexpress.module.addon.anc.biz.components.pop_title.ANCPopupTitleVH;
import com.aliexpress.module.cart.cod.dialog.CODPaymentMethodDialog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17058b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f17057a = i12;
        this.f17058b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f17057a) {
            case 0:
                c.b((c) this.f17058b, view);
                break;
            case 1:
                ANCPopupTitleVH.VH.T((ji0.a) this.f17058b, view);
                break;
            case 2:
                CODPaymentMethodDialog.F2((CODPaymentMethodDialog) this.f17058b, view);
                break;
            default:
                OrderActionTipView.a((OrderActionTipView) this.f17058b, view);
                break;
        }
    }
}
