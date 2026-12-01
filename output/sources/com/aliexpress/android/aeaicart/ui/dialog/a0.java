package com.aliexpress.android.aeaicart.ui.dialog;

import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.headerimage.VideoPageView;
import com.aliexpress.android.tracking.ui.dialog.CarrierInfoDialogItemView;
import com.aliexpress.module.placeorder.biz.components_half.summary_data.galaxy.SummaryLineItemVH$create$1;
import com.aliexpress.module.placeorder.biz.components_half.summary_data.galaxy.SummaryLineItemVH$create$1$bindExpand$onClick$1;
import com.aliexpress.w.library.page.home.fragment.RemoveCardDialogFragment;
import com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16612b;

    public /* synthetic */ a0(Object obj, int i12) {
        this.f16611a = i12;
        this.f16612b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f16611a) {
            case 0:
                CouponPriceDialog.F2((CouponPriceDialog) this.f16612b, view);
                break;
            case 1:
                com.aliexpress.android.aesearch.srp.module.appbar.aifilter.j.S((com.aliexpress.android.aesearch.srp.module.appbar.aifilter.j) this.f16612b, view);
                break;
            case 2:
                VideoPageView.a(view, (kv1.a) this.f16612b);
                break;
            case 3:
                CarrierInfoDialogItemView.a((CarrierInfoDialogItemView.a) this.f16612b, view);
                break;
            case 4:
                SummaryLineItemVH$create$1.X((SummaryLineItemVH$create$1$bindExpand$onClick$1) this.f16612b, view);
                break;
            case 5:
                OpenVerifyEmailFragment.r3((OpenVerifyEmailFragment) this.f16612b, view);
                break;
            default:
                RemoveCardDialogFragment.I2((RemoveCardDialogFragment) this.f16612b, view);
                break;
        }
    }
}
