package com.aliexpress.android.aeaicart.ui.dialog;

import android.view.View;
import com.aliexpress.android.placeorder.ui.popup.HtmlDialogFragment;
import com.aliexpress.module.cart.biz.components.cart_summary.widget.SummaryInfoLayout;
import com.aliexpress.module.home.debug.HomeQuickDebugActivity;
import com.aliexpress.module.shippingmethod.v2.ui.ShipTrackingFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                AEGCartOrderLocalizeFragment.E2((AEGCartOrderLocalizeFragment) this.b, view);
                break;
            case 1:
                HtmlDialogFragment.Q2((HtmlDialogFragment) this.b, view);
                break;
            case 2:
                HomeQuickDebugActivity.n((HomeQuickDebugActivity) this.b, view);
                break;
            case 3:
                ShipTrackingFragment.E2((ShipTrackingFragment) this.b, view);
                break;
            default:
                SummaryInfoLayout.a((SummaryInfoLayout) this.b, view);
                break;
        }
    }
}
