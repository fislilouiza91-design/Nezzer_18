package com.aliexpress.android.moduleaidetail.ui.headerimage;

import android.view.View;
import com.aliexpress.android.placeorder.ui.popup.UsTaxDialogFragment;
import com.aliexpress.module.smart.sku.ui.view.QuantityModifyView;
import com.aliexpress.sky.user.ui.SkySetPasswordActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class p implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                HeaderImageProvider.HeaderImageHolder.c0((HeaderImageProvider.HeaderImageHolder) this.b, view);
                break;
            case 1:
                UsTaxDialogFragment.R2((UsTaxDialogFragment) this.b, view);
                break;
            case 2:
                QuantityModifyView.a((QuantityModifyView) this.b);
                break;
            default:
                SkySetPasswordActivity.k((SkySetPasswordActivity) this.b, view);
                break;
        }
    }
}
