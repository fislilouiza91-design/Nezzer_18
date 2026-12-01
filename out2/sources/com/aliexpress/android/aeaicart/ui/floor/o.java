package com.aliexpress.android.aeaicart.ui.floor;

import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.floor.price.MinPrice30DProvider;
import com.aliexpress.module.cart.anc.biz.components.summary.UniSummaryVH;
import com.aliexpress.module.cart.us.cart_summary.UniSummaryViewModel;
import com.aliexpress.module.cart.widget.TransactionCommonDialog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class o implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                SummaryTabComponent.SummaryTabVH.X((SummaryTabComponent.SummaryTabVH) this.b, (com.aliexpress.android.aeaicart.viewmodel.floor.j) this.c, view);
                break;
            case 1:
                MinPrice30DProvider.MinPrice30DHolder.X((MinPrice30DProvider.MinPrice30DHolder) this.b, (y60.a) this.c, view);
                break;
            case 2:
                com.aliexpress.module.cart.biz.components.uni_productitem.a.n1((com.aliexpress.module.cart.biz.components.uni_productitem.a) this.b, (TransactionCommonDialog) this.c, view);
                break;
            case 3:
                UniSummaryVH.AEGCartSummaryCheckoutViewHolder.Z((UniSummaryVH.AEGCartSummaryCheckoutViewHolder) this.b, (UniSummaryViewModel) this.c, view);
                break;
            default:
                ou.c.q((ou.c) this.b, (ou.f.a) this.c, view);
                break;
        }
    }
}
