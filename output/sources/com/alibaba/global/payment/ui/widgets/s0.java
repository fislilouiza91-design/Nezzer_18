package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import com.aliexpress.module.addon.anc.biz.ui.SearchFragment;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.sky.user.ui.passkey.MoreWaysToLoginDialog;
import com.aliexpress.w.library.page.open.fragment.UnifiedFailureFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class s0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14576b;

    public /* synthetic */ s0(Object obj, int i12) {
        this.f14575a = i12;
        this.f14576b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f14575a) {
            case 0:
                KrIdentityLayout.d((KrIdentityLayout) this.f14576b, view);
                break;
            case 1:
                com.aliexpress.android.aeaicart.ui.island.h.d((com.aliexpress.android.aeaicart.ui.island.h) this.f14576b, view);
                break;
            case 2:
                com.aliexpress.android.moduleaidetail.ui.toolbar.c.b((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this.f14576b, view);
                break;
            case 3:
                SearchFragment.F2((SearchFragment) this.f14576b, view);
                break;
            case 4:
                SkyLoginOrRegisterFragment.W2((SkyLoginOrRegisterFragment) this.f14576b, view);
                break;
            case 5:
                UnifiedFailureFragment.n3((UnifiedFailureFragment) this.f14576b, view);
                break;
            default:
                MoreWaysToLoginDialog.F2((MoreWaysToLoginDialog) this.f14576b, view);
                break;
        }
    }
}
