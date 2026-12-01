package com.alibaba.aliexpress.android.search.image.presenter;

import android.view.View;
import com.alibaba.global.payment.ui.widgets.l0;
import com.aliexpress.android.moduleaisku.ui.component.AISkuQuantityModifyView;
import com.aliexpress.android.moduleaisku.ui.picview.AISkuNewPicViewFragment;
import com.aliexpress.android.order.ui.toolbar.OrderListToolbarManager;
import com.aliexpress.module.cart.biz.components.uni_productitem.TaxInfoDialog;
import com.aliexpress.module.qrcode.guide.QRGuideDialogFragment;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9358b;

    public /* synthetic */ f(Object obj, int i12) {
        this.f9357a = i12;
        this.f9358b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f9357a) {
            case 0:
                ImageSearchV3Presenter.a((ImageSearchV3Presenter) this.f9358b, view);
                break;
            case 1:
                l0.J2((l0) this.f9358b, view);
                break;
            case 2:
                com.aliexpress.android.aesearch.srp.module.buildin.e.a((com.aliexpress.android.aesearch.srp.module.buildin.e) this.f9358b, view);
                break;
            case 3:
                AISkuQuantityModifyView.b((AISkuQuantityModifyView) this.f9358b);
                break;
            case 4:
                OrderListToolbarManager.e((OrderListToolbarManager) this.f9358b, view);
                break;
            case 5:
                SkyLoginOrRegisterFragment.Z2((SkyLoginOrRegisterFragment) this.f9358b, view);
                break;
            case 6:
                TaxInfoDialog.F2((TaxInfoDialog) this.f9358b, view);
                break;
            case 7:
                AISkuNewPicViewFragment.E2((AISkuNewPicViewFragment) this.f9358b, view);
                break;
            default:
                QRGuideDialogFragment.H2((QRGuideDialogFragment) this.f9358b, view);
                break;
        }
    }
}
