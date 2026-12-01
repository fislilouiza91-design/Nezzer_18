package com.aliexpress.android.moduleaisku.ui.component.bottombar;

import android.view.View;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class h implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                AISkuSKUBottomBarView.h((AISkuSKUBottomBarView) this.b, view);
                break;
            case 1:
                SkyLoginOrRegisterFragment.S2((SkyLoginOrRegisterFragment) this.b, view);
                break;
            default:
                ou.f.a((ou.f) this.b, view);
                break;
        }
    }
}
