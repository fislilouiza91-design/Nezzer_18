package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import com.aliexpress.android.aeaicart.ui.dialog.TaxInfoDialog;
import com.aliexpress.android.aehome.page.HomeBenefitSheetFragment;
import com.aliexpress.android.home.base.SaasComplianceDialog;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.android.tracking.ui.tracking.TrackingFragment;
import com.aliexpress.sky.user.ui.newloginandregister.view.ForgetPasswordV2Fragment;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$adapter$2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class q implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14566b;

    public /* synthetic */ q(Object obj, int i12) {
        this.f14565a = i12;
        this.f14566b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f14565a) {
            case 0:
                BottomSectionView.b((BottomSectionView) this.f14566b, view);
                break;
            case 1:
                TaxInfoDialog.F2((TaxInfoDialog) this.f14566b, view);
                break;
            case 2:
                HomeBenefitSheetFragment.E2((HomeBenefitSheetFragment) this.f14566b, view);
                break;
            case 3:
                AISkuPanelFragment.J2((AISkuPanelFragment) this.f14566b, view);
                break;
            case 4:
                TrackingFragment.K2((TrackingFragment) this.f14566b, view);
                break;
            case 5:
                ForgetPasswordV2Fragment.F2((ForgetPasswordV2Fragment) this.f14566b, view);
                break;
            case 6:
                SaasComplianceDialog.E2((SaasComplianceDialog) this.f14566b, view);
                break;
            default:
                me1.c.S((OpenSetAddressFragment$adapter$2) this.f14566b, view);
                break;
        }
    }
}
