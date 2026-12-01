package com.aliexpress.android.moduleaisku.ui.component.bottombar;

import android.view.View;
import com.aliexpress.module.placeorder.biz.ui.AmountSummaryDialogFragment;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyBindActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22551b;

    public /* synthetic */ l(Object obj, int i12) {
        this.f22550a = i12;
        this.f22551b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f22550a) {
            case 0:
                AISkuSKUBottomBarView.k((AISkuSKUBottomBarView) this.f22551b, view);
                break;
            case 1:
                AmountSummaryDialogFragment.I2((AmountSummaryDialogFragment) this.f22551b, view);
                break;
            default:
                SkyPasskeyBindActivity.m((SkyPasskeyBindActivity) this.f22551b, view);
                break;
        }
    }
}
