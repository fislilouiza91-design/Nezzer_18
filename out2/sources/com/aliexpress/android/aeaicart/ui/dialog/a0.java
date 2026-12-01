package com.aliexpress.android.aeaicart.ui.dialog;

import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.headerimage.VideoPageView;
import com.aliexpress.android.tracking.ui.dialog.CarrierInfoDialogItemView;
import com.aliexpress.module.placeorder.biz.components_half.summary_data.galaxy.SummaryLineItemVH;
import com.aliexpress.w.library.page.home.fragment.RemoveCardDialogFragment;
import com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                CouponPriceDialog.F2((CouponPriceDialog) this.b, view);
                break;
            case 1:
                com.aliexpress.android.aesearch.srp.module.appbar.aifilter.j.S((com.aliexpress.android.aesearch.srp.module.appbar.aifilter.j) this.b, view);
                break;
            case 2:
                VideoPageView.a(view, (kv1.a) this.b);
                break;
            case 3:
                CarrierInfoDialogItemView.a((CarrierInfoDialogItemView.a) this.b, view);
                break;
            case 4:
                SummaryLineItemVH.create.1.X((SummaryLineItemVH.create.1.bindExpand.onClick.1) this.b, view);
                break;
            case 5:
                OpenVerifyEmailFragment.r3((OpenVerifyEmailFragment) this.b, view);
                break;
            default:
                RemoveCardDialogFragment.I2((RemoveCardDialogFragment) this.b, view);
                break;
        }
    }
}
