package com.aliexpress.android.aehome.page;

import android.view.View;
import com.aliexpress.android.aesearch.srp.module.appbar.filter.FilterEntranceViewHolder;
import com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterBarView$setData$newAdapter$1;
import com.aliexpress.android.home.base.SaasComplianceDialog;
import com.aliexpress.module.view.im.ConvListClearTipDialogFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletBindPhoneFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                HomeBenefitSheetActivity.n((HomeBenefitSheetActivity) this.b, view);
                break;
            case 1:
                FilterEntranceViewHolder.S((RapidFilterBarView$setData$newAdapter$1) this.b, view);
                break;
            case 2:
                ConvListClearTipDialogFragment.G2((ConvListClearTipDialogFragment) this.b, view);
                break;
            case 3:
                OpenWalletBindPhoneFragment.p3((OpenWalletBindPhoneFragment) this.b, view);
                break;
            default:
                SaasComplianceDialog.F2((SaasComplianceDialog) this.b, view);
                break;
        }
    }
}
