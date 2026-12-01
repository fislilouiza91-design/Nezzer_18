package com.aliexpress.android.aeaicart.ui.dialog;

import android.view.View;
import com.aliexpress.android.placeorder.ui.popup.remark.AEGProductRemarksEditDialogV2Fragment;
import com.aliexpress.module.smart.sku.ui.view.QuantityModifyView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16661b;

    public /* synthetic */ l(Object obj, int i12) {
        this.f16660a = i12;
        this.f16661b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f16660a) {
            case 0:
                CartManageDialog.E2((CartManageDialog) this.f16661b, view);
                break;
            case 1:
                QuantityModifyView.b((QuantityModifyView) this.f16661b);
                break;
            default:
                AEGProductRemarksEditDialogV2Fragment.Q2((AEGProductRemarksEditDialogV2Fragment) this.f16661b, view);
                break;
        }
    }
}
