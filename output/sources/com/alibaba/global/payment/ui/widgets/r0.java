package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import android.widget.EditText;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView;
import com.aliexpress.module.addon.anc.biz.ui.SearchFragment;
import com.aliexpress.module.myae.MyAEProfileActivity;
import com.aliexpress.module.qrcode.view.QRCodeImageSearchActivity;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.sky.user.ui.passkey.MoreWaysToLoginDialog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class r0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14572b;

    public /* synthetic */ r0(Object obj, int i12) {
        this.f14571a = i12;
        this.f14572b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f14571a) {
            case 0:
                KrIdentityLayout.e((KrIdentityLayout) this.f14572b, view);
                break;
            case 1:
                AISkuSKUBottomBarView.c((AISkuSKUBottomBarView) this.f14572b, view);
                break;
            case 2:
                SearchFragment.E2(view, (EditText) this.f14572b);
                break;
            case 3:
                MyAEProfileActivity.o((MyAEProfileActivity) this.f14572b, view);
                break;
            case 4:
                QRCodeImageSearchActivity.n((QRCodeImageSearchActivity) this.f14572b);
                break;
            case 5:
                SkyLoginOrRegisterFragment.b3((SkyLoginOrRegisterFragment) this.f14572b, view);
                break;
            default:
                MoreWaysToLoginDialog.G2((MoreWaysToLoginDialog) this.f14572b, view);
                break;
        }
    }
}
