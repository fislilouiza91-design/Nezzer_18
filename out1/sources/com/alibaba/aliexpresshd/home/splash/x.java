package com.alibaba.aliexpresshd.home.splash;

import android.view.View;
import com.aliexpress.android.aeaicart.ui.dialog.TaxInfoDialog;
import com.aliexpress.android.aehome.page.HomeBenefitSheetFragment;
import com.aliexpress.android.home.base.SaasComplianceDialog;
import com.aliexpress.android.order.ui.OrderMergePaymentHolder;
import com.aliexpress.android.order.viewmodel.OrderMergePaymentFloorViewModel;
import com.aliexpress.android.tracking.ui.tracking.TrackingFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletBindPhoneFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class x implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8466b;

    public /* synthetic */ x(Object obj, int i10) {
        this.f8465a = i10;
        this.f8466b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f8465a) {
            case 0:
                a0.w((a0) this.f8466b, view);
                break;
            case 1:
                com.alibaba.global.payment.ui.widgets.p.I2((com.alibaba.global.payment.ui.widgets.p) this.f8466b, view);
                break;
            case 2:
                TaxInfoDialog.G2((TaxInfoDialog) this.f8466b, view);
                break;
            case 3:
                HomeBenefitSheetFragment.F2((HomeBenefitSheetFragment) this.f8466b, view);
                break;
            case 4:
                OrderMergePaymentHolder.T((OrderMergePaymentFloorViewModel) this.f8466b, view);
                break;
            case 5:
                TrackingFragment.I2((TrackingFragment) this.f8466b, view);
                break;
            case 6:
                com.aliexpress.module.addon.anc.biz.components.pop_rec.a.A((com.aliexpress.module.addon.anc.biz.components.pop_rec.a) this.f8466b, view);
                break;
            case 7:
                OpenWalletBindPhoneFragment.o3((OpenWalletBindPhoneFragment) this.f8466b, view);
                break;
            default:
                SaasComplianceDialog.G2((SaasComplianceDialog) this.f8466b, view);
                break;
        }
    }
}
