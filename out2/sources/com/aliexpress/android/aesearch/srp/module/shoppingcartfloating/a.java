package com.aliexpress.android.aesearch.srp.module.shoppingcartfloating;

import android.view.View;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView;
import com.aliexpress.component.countrypickerv3.SelectCountryFragmentV2;
import com.aliexpress.module.addon.anc.ANCAddOnFragment;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.sky.user.ui.passkey.MoreWaysToLoginDialog;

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
                ShoppingCartFloatingButtonView.c((ShoppingCartFloatingButtonView) this.b, view);
                break;
            case 1:
                com.aliexpress.android.moduleaidetail.ui.toolbar.c.f((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this.b, view);
                break;
            case 2:
                AISkuSKUBottomBarView.m((AISkuSKUBottomBarView) this.b, view);
                break;
            case 3:
                SkyLoginOrRegisterFragment.Y2((SkyLoginOrRegisterFragment) this.b, view);
                break;
            case 4:
                ANCAddOnFragment.G2((ANCAddOnFragment) this.b, view);
                break;
            case 5:
                SelectCountryFragmentV2.F2((SelectCountryFragmentV2) this.b);
                break;
            default:
                MoreWaysToLoginDialog.E2((MoreWaysToLoginDialog) this.b, view);
                break;
        }
    }
}
