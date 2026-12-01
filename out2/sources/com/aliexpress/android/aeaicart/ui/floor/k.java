package com.aliexpress.android.aeaicart.ui.floor;

import android.view.View;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.android.moduleaisku.ui.picview.AISkuNewPicViewFragment;
import com.aliexpress.android.order.ui.toolbar.OrderListToolbarManager;
import com.aliexpress.module.cart.biz.components.uni_productitem.TaxInfoDialog;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class k implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                CartSummaryComponent.SummaryVH.a0((CartSummaryComponent.SummaryVH) this.b, view);
                break;
            case 1:
                AIProductDetailFragment.f3((ANCContainerView) this.b, view);
                break;
            case 2:
                com.aliexpress.android.moduleaidetail.ui.toolbar.c.c((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this.b, view);
                break;
            case 3:
                OrderListToolbarManager.d((OrderListToolbarManager) this.b, view);
                break;
            case 4:
                SkyLoginOrRegisterFragment.T2((SkyLoginOrRegisterFragment) this.b, view);
                break;
            case 5:
                OpenWalletVerifySMSCodeFragment.p3((OpenWalletVerifySMSCodeFragment) this.b, view);
                break;
            case 6:
                TaxInfoDialog.H2((TaxInfoDialog) this.b, view);
                break;
            default:
                AISkuNewPicViewFragment.G2((AISkuNewPicViewFragment) this.b, view);
                break;
        }
    }
}
