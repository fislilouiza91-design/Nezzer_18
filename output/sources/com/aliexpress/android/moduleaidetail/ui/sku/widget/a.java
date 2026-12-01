package com.aliexpress.android.moduleaidetail.ui.sku.widget;

import android.view.View;
import com.aliexpress.android.order.ui.toolbar.OrderListToolbarManager;
import com.aliexpress.component.countrypickerv3.HalfScreenAddressCountrySelectActivity;
import com.aliexpress.module.cart.biz.components.uni_productitem.PriceReductionDialog;
import com.aliexpress.module.qrcode.guide.QRGuideDialogFragment;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginSnsFragment;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletResultFragment;
import z0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21987b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f21986a = i12;
        this.f21987b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f21987b;
        switch (this.f21986a) {
            case 0:
                SkuImageItemView.a((SkuImageItemView) obj, view);
                break;
            case 1:
                OrderListToolbarManager.a((OrderListToolbarManager) obj, view);
                break;
            case 2:
                SkyLoginOrRegisterFragment.Q2((SkyLoginOrRegisterFragment) obj, view);
                break;
            case 3:
                OpenWalletResultFragment.p3((OpenWalletResultFragment) obj, view);
                break;
            case 4:
                String str = HalfScreenAddressCountrySelectActivity.ARG_TYPE;
                ((HalfScreenAddressCountrySelectActivity) obj).o();
                break;
            case 5:
                PriceReductionDialog.F2((PriceReductionDialog) obj, view);
                break;
            case 6:
                QRGuideDialogFragment.E2((QRGuideDialogFragment) obj, view);
                break;
            default:
                SkyReloginSnsFragment skyReloginSnsFragment = (SkyReloginSnsFragment) obj;
                skyReloginSnsFragment.getClass();
                d.c().f(skyReloginSnsFragment.f39731o);
                skyReloginSnsFragment.Q2(view, true, skyReloginSnsFragment.f39730n.snsType);
                break;
        }
    }
}
