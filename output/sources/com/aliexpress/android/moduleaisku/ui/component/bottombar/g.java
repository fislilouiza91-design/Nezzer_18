package com.aliexpress.android.moduleaisku.ui.component.bottombar;

import android.view.View;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22541b;

    public /* synthetic */ g(Object obj, int i12) {
        this.f22540a = i12;
        this.f22541b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f22540a) {
            case 0:
                AISkuSKUBottomBarView.f((AISkuSKUBottomBarView) this.f22541b, view);
                break;
            default:
                SkyLoginOrRegisterFragment.d3((SkyLoginOrRegisterFragment) this.f22541b, view);
                break;
        }
    }
}
