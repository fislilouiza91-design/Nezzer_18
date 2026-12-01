package com.aliexpress.android.aesearch.srp.module.waterfall;

import android.view.View;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView;
import com.aliexpress.android.order.ui.widget.OrderConfirmDialog;
import com.aliexpress.module.qrcode.view.QRCodeImageSearchActivity;
import com.aliexpress.w.library.page.cpf.fragment.CPFFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20017b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f20016a = i12;
        this.f20017b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f20016a) {
            case 0:
                ItemListModule.r((ItemListModule) this.f20017b, view);
                break;
            case 1:
                AISkuSKUBottomBarView.g((AISkuSKUBottomBarView) this.f20017b, view);
                break;
            case 2:
                OrderConfirmDialog.b((OrderConfirmDialog) this.f20017b, view);
                break;
            case 3:
                QRCodeImageSearchActivity.p((QRCodeImageSearchActivity) this.f20017b);
                break;
            default:
                CPFFragment.I2((CPFFragment) this.f20017b, view);
                break;
        }
    }
}
