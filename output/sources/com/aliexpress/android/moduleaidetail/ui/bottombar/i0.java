package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.view.View;
import com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone;
import com.aliexpress.w.library.page.mobile.fragment.MobileNumberFragment;
import com.aliexpress.w.library.page.rebind.fragment.RebindVerifyFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class i0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21157b;

    public /* synthetic */ i0(Object obj, int i12) {
        this.f21156a = i12;
        this.f21157b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f21156a) {
            case 0:
                BottomBarView.o(view, (BottomBarView) this.f21157b);
                break;
            case 1:
                com.aliexpress.module.myae.anc.e0.f((com.aliexpress.module.myae.anc.e0) this.f21157b, view);
                break;
            case 2:
                SkyEditTextForEmailOrPhone.a((SkyEditTextForEmailOrPhone) this.f21157b, view);
                break;
            case 3:
                RebindVerifyFragment.n3((RebindVerifyFragment) this.f21157b, view);
                break;
            default:
                MobileNumberFragment.J2((MobileNumberFragment) this.f21157b, view);
                break;
        }
    }
}
