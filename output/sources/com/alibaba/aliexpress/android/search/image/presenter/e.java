package com.alibaba.aliexpress.android.search.image.presenter;

import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.sku.widget.SkuTextItemView;
import com.aliexpress.android.moduleaisku.ui.component.AISkuQuantityModifyView;
import com.aliexpress.android.order.ui.toolbar.OrderListToolbarManager;
import com.aliexpress.component.countrypickerv3.HalfScreenAddressCountrySelectActivity;
import com.aliexpress.module.cart.biz.components.uni_productitem.PriceReductionDialog;
import com.aliexpress.module.qrcode.guide.QRGuideDialogFragment;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletValueFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9356b;

    public /* synthetic */ e(Object obj, int i12) {
        this.f9355a = i12;
        this.f9356b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f9355a) {
            case 0:
                ImageSearchV3Presenter.c((ImageSearchV3Presenter) this.f9356b, view);
                break;
            case 1:
                com.aliexpress.android.aesearch.srp.module.buildin.e.b((com.aliexpress.android.aesearch.srp.module.buildin.e) this.f9356b, view);
                break;
            case 2:
                SkuTextItemView.a((SkuTextItemView) this.f9356b, view);
                break;
            case 3:
                AISkuQuantityModifyView.a((AISkuQuantityModifyView) this.f9356b);
                break;
            case 4:
                OrderListToolbarManager.b((OrderListToolbarManager) this.f9356b, view);
                break;
            case 5:
                SkyLoginOrRegisterFragment.O2((SkyLoginOrRegisterFragment) this.f9356b, view);
                break;
            case 6:
                OpenWalletValueFragment.n3((OpenWalletValueFragment) this.f9356b, view);
                break;
            case 7:
                HalfScreenAddressCountrySelectActivity.n((HalfScreenAddressCountrySelectActivity) this.f9356b);
                break;
            case 8:
                PriceReductionDialog.G2((PriceReductionDialog) this.f9356b, view);
                break;
            default:
                QRGuideDialogFragment.G2((QRGuideDialogFragment) this.f9356b, view);
                break;
        }
    }
}
