package com.aliexpress.android.aeaicart.ui.widget.combineorder;

import android.view.View;
import com.aliexpress.android.order.ui.widget.tip.OrderActionTipView;
import com.aliexpress.module.addon.anc.biz.components.pop_title.ANCPopupTitleVH;
import com.aliexpress.module.cart.cod.dialog.CODPaymentMethodDialog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                c.b((c) this.b, view);
                break;
            case 1:
                ANCPopupTitleVH.VH.T((ji0.a) this.b, view);
                break;
            case 2:
                CODPaymentMethodDialog.F2((CODPaymentMethodDialog) this.b, view);
                break;
            default:
                OrderActionTipView.a((OrderActionTipView) this.b, view);
                break;
        }
    }
}
