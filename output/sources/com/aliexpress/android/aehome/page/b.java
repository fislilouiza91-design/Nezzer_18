package com.aliexpress.android.aehome.page;

import android.view.View;
import com.aliexpress.android.aesearch.srp.module.appbar.filter.FilterEntranceViewHolder;
import com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterBarView$setData$newAdapter$1;
import com.aliexpress.android.home.base.SaasComplianceDialog;
import com.aliexpress.module.view.im.ConvListClearTipDialogFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletBindPhoneFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18031b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f18030a = i12;
        this.f18031b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f18030a) {
            case 0:
                HomeBenefitSheetActivity.n((HomeBenefitSheetActivity) this.f18031b, view);
                break;
            case 1:
                FilterEntranceViewHolder.S((RapidFilterBarView$setData$newAdapter$1) this.f18031b, view);
                break;
            case 2:
                ConvListClearTipDialogFragment.G2((ConvListClearTipDialogFragment) this.f18031b, view);
                break;
            case 3:
                OpenWalletBindPhoneFragment.p3((OpenWalletBindPhoneFragment) this.f18031b, view);
                break;
            default:
                SaasComplianceDialog.F2((SaasComplianceDialog) this.f18031b, view);
                break;
        }
    }
}
