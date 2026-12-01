package com.aliexpress.android.moduleaisku.ui.component.bottombar;

import android.view.View;
import com.aliexpress.android.order.ui.widget.OrderConfirmDialog;
import com.aliexpress.android.placeorder.ui.floors.ordertotal.OrderTotalHolder;
import com.aliexpress.module.placeorder.biz.components_v2.shipping_method2.galaxy.ShippingMethodVH;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyBindActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class j implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                AISkuSKUBottomBarView.d((AISkuSKUBottomBarView) this.b, view);
                break;
            case 1:
                OrderConfirmDialog.a((OrderConfirmDialog) this.b, view);
                break;
            case 2:
                OrderTotalHolder.X((o80.e) this.b, view);
                break;
            case 3:
                ShippingMethodVH.create.1.W((ow0.b) this.b, view);
                break;
            default:
                SkyPasskeyBindActivity.l((SkyPasskeyBindActivity) this.b, view);
                break;
        }
    }
}
