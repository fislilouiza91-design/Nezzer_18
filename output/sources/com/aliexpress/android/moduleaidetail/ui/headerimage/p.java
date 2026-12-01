package com.aliexpress.android.moduleaidetail.ui.headerimage;

import android.view.View;
import com.aliexpress.android.placeorder.ui.popup.UsTaxDialogFragment;
import com.aliexpress.module.smart.sku.ui.view.QuantityModifyView;
import com.aliexpress.sky.user.ui.SkySetPasswordActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class p implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21638b;

    public /* synthetic */ p(Object obj, int i12) {
        this.f21637a = i12;
        this.f21638b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f21637a) {
            case 0:
                HeaderImageProvider.HeaderImageHolder.c0((HeaderImageProvider.HeaderImageHolder) this.f21638b, view);
                break;
            case 1:
                UsTaxDialogFragment.R2((UsTaxDialogFragment) this.f21638b, view);
                break;
            case 2:
                QuantityModifyView.a((QuantityModifyView) this.f21638b);
                break;
            default:
                SkySetPasswordActivity.k((SkySetPasswordActivity) this.f21638b, view);
                break;
        }
    }
}
