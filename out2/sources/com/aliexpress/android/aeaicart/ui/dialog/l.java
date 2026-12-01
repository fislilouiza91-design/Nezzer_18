package com.aliexpress.android.aeaicart.ui.dialog;

import android.view.View;
import com.aliexpress.android.placeorder.ui.popup.remark.AEGProductRemarksEditDialogV2Fragment;
import com.aliexpress.module.smart.sku.ui.view.QuantityModifyView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class l implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                CartManageDialog.E2((CartManageDialog) this.b, view);
                break;
            case 1:
                QuantityModifyView.b((QuantityModifyView) this.b);
                break;
            default:
                AEGProductRemarksEditDialogV2Fragment.Q2((AEGProductRemarksEditDialogV2Fragment) this.b, view);
                break;
        }
    }
}
