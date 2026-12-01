package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.view.View;
import com.aliexpress.android.moduleaisku.ui.view.AISkuFoldableTextViewUSReal;
import com.aliexpress.module.cart.us.header.BagsPopupManager;
import com.aliexpress.module.global.wallet.ae.AEWalletBindCardPopupActivity;
import com.aliexpress.module.placeorder.biz.ui.UsTaxDialogFragment;
import com.aliexpress.sky.user.ui.fragments.login.SkySMSLoginVerifyFragment;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginFrameFragment;
import com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone;
import com.aliexpress.w.library.page.rebind.fragment.RebindVerifyFragment;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class k0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                BottomBarView.b(view, (BottomBarView) this.b);
                break;
            case 1:
                AISkuFoldableTextViewUSReal.a((AISkuFoldableTextViewUSReal) this.b, view);
                break;
            case 2:
                BagsPopupManager.b(view, (Lambda) this.b);
                break;
            case 3:
                AEWalletBindCardPopupActivity.p((AEWalletBindCardPopupActivity) this.b, view);
                break;
            case 4:
                UsTaxDialogFragment.J2((UsTaxDialogFragment) this.b, view);
                break;
            case 5:
                SkyEditTextForEmailOrPhone.f((SkyEditTextForEmailOrPhone) this.b, view);
                break;
            case 6:
                RebindVerifyFragment.o3((RebindVerifyFragment) this.b, view);
                break;
            default:
                SkyReloginFrameFragment skyReloginFrameFragment = ((SkySMSLoginVerifyFragment) this.b).x;
                if (skyReloginFrameFragment != null) {
                    skyReloginFrameFragment.X2();
                }
                break;
        }
    }

    public /* synthetic */ k0(kv1.a aVar) {
        this.a = 2;
        this.b = (Lambda) aVar;
    }
}
