package com.aliexpress.android.aeaicart.ui.floor;

import android.view.View;
import com.aliexpress.android.aeaicart.viewmodel.floor.CartSummaryModel;
import com.aliexpress.android.order.ui.OrderListFragment$initToolbar$1;
import com.aliexpress.android.order.ui.toolbar.OrderListToolbarManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class j implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                CartSummaryComponent.SummaryVH.Z((CartSummaryComponent.SummaryVH) this.b, (CartSummaryModel) this.c, view);
                break;
            default:
                OrderListToolbarManager.c((OrderListToolbarManager) this.b, (OrderListFragment$initToolbar$1) this.c, view);
                break;
        }
    }
}
