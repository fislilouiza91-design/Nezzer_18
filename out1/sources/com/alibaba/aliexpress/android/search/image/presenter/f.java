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
    public final /* synthetic */ int f7252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7253b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f7252a = i10;
        this.f7253b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f7252a) {
            case 0:
                ImageSearchV3Presenter.a((ImageSearchV3Presenter) this.f7253b, view);
                break;
            case 1:
                l0.J2((l0) this.f7253b, view);
                break;
            case 2:
                com.aliexpress.android.aesearch.srp.module.buildin.e.a((com.aliexpress.android.aesearch.srp.module.buildin.e) this.f7253b, view);
                break;
            case 3:
                AISkuQuantityModifyView.b((AISkuQuantityModifyView) this.f7253b);
                break;
            case 4:
                OrderListToolbarManager.e((OrderListToolbarManager) this.f7253b, view);
                break;
            case 5:
                SkyLoginOrRegisterFragment.Z2((SkyLoginOrRegisterFragment) this.f7253b, view);
                break;
            case 6:
                TaxInfoDialog.F2((TaxInfoDialog) this.f7253b, view);
                break;
            case 7:
                AISkuNewPicViewFragment.E2((AISkuNewPicViewFragment) this.f7253b, view);
                break;
            default:
                QRGuideDialogFragment.H2((QRGuideDialogFragment) this.f7253b, view);
                break;
        }
    }
}
