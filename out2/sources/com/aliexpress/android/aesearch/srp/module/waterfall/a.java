package com.aliexpress.android.aesearch.srp.module.waterfall;

import android.view.View;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView;
import com.aliexpress.android.order.ui.widget.OrderConfirmDialog;
import com.aliexpress.module.qrcode.view.QRCodeImageSearchActivity;
import com.aliexpress.w.library.page.cpf.fragment.CPFFragment;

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
                ItemListModule.r((ItemListModule) this.b, view);
                break;
            case 1:
                AISkuSKUBottomBarView.g((AISkuSKUBottomBarView) this.b, view);
                break;
            case 2:
                OrderConfirmDialog.b((OrderConfirmDialog) this.b, view);
                break;
            case 3:
                QRCodeImageSearchActivity.p((QRCodeImageSearchActivity) this.b);
                break;
            default:
                CPFFragment.I2((CPFFragment) this.b, view);
                break;
        }
    }
}
