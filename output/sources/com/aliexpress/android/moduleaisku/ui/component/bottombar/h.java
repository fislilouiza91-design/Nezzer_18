package com.aliexpress.android.moduleaisku.ui.component.bottombar;

import android.view.View;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22543b;

    public /* synthetic */ h(Object obj, int i12) {
        this.f22542a = i12;
        this.f22543b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f22542a) {
            case 0:
                AISkuSKUBottomBarView.h((AISkuSKUBottomBarView) this.f22543b, view);
                break;
            case 1:
                SkyLoginOrRegisterFragment.S2((SkyLoginOrRegisterFragment) this.f22543b, view);
                break;
            default:
                ou.f.a((ou.f) this.f22543b, view);
                break;
        }
    }
}
