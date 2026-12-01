package com.aliexpress.android.aesearch.srp.module.shoppingcartfloating;

import android.view.View;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView;
import com.aliexpress.component.countrypickerv3.SelectCountryFragmentV2;
import com.aliexpress.module.addon.anc.ANCAddOnFragment;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.sky.user.ui.passkey.MoreWaysToLoginDialog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19970b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f19969a = i12;
        this.f19970b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f19969a) {
            case 0:
                ShoppingCartFloatingButtonView.c((ShoppingCartFloatingButtonView) this.f19970b, view);
                break;
            case 1:
                com.aliexpress.android.moduleaidetail.ui.toolbar.c.f((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this.f19970b, view);
                break;
            case 2:
                AISkuSKUBottomBarView.m((AISkuSKUBottomBarView) this.f19970b, view);
                break;
            case 3:
                SkyLoginOrRegisterFragment.Y2((SkyLoginOrRegisterFragment) this.f19970b, view);
                break;
            case 4:
                ANCAddOnFragment.G2((ANCAddOnFragment) this.f19970b, view);
                break;
            case 5:
                SelectCountryFragmentV2.F2((SelectCountryFragmentV2) this.f19970b);
                break;
            default:
                MoreWaysToLoginDialog.E2((MoreWaysToLoginDialog) this.f19970b, view);
                break;
        }
    }
}
