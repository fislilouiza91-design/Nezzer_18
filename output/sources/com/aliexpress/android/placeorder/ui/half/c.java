package com.aliexpress.android.placeorder.ui.half;

import android.view.View;
import com.aliexpress.module.placeorder.biz.ui.dialog.PageErrorDialog;
import com.aliexpress.sky.user.ui.fragments.SkyRuBanLoginDialogFragment;
import com.aliexpress.sky.user.ui.fragments.base.SkySnsFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24528b;

    public /* synthetic */ c(Object obj, int i12) {
        this.f24527a = i12;
        this.f24528b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f24527a) {
            case 0:
                PlaceOrderHalfScreenActivity.o((PlaceOrderHalfScreenActivity) this.f24528b, view);
                break;
            case 1:
                SkyRuBanLoginDialogFragment.E2((SkyRuBanLoginDialogFragment) this.f24528b, view);
                break;
            case 2:
                SkySnsFragment.O2((SkySnsFragment) this.f24528b, view);
                break;
            default:
                PageErrorDialog.I2((PageErrorDialog) this.f24528b, view);
                break;
        }
    }
}
