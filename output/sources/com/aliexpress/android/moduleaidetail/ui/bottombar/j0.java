package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.view.View;
import com.aliexpress.module.cart.anc.biz.ANCCartFragment$showInitGuide$1$customView$1;
import com.aliexpress.module.cart.us.header.BagsPopupManager;
import com.aliexpress.sky.user.ui.fragments.login.SkySMSLoginVerifyFragment;
import com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class j0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21159b;

    public /* synthetic */ j0(Object obj, int i12) {
        this.f21158a = i12;
        this.f21159b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f21158a) {
            case 0:
                BottomBarView.e(view, (BottomBarView) this.f21159b);
                break;
            case 1:
                BagsPopupManager.f((ANCCartFragment$showInitGuide$1$customView$1) this.f21159b, view);
                break;
            case 2:
                SkyEditTextForEmailOrPhone.d((SkyEditTextForEmailOrPhone) this.f21159b, view);
                break;
            default:
                SkySMSLoginVerifyFragment.O2((SkySMSLoginVerifyFragment) this.f21159b);
                break;
        }
    }
}
