package com.aliexpress.android.aeaicart.ui.dialog;

import android.view.View;
import com.aliexpress.android.placeorder.ui.popup.HtmlDialogFragment;
import com.aliexpress.module.cart.biz.components.cart_summary.widget.SummaryInfoLayout;
import com.aliexpress.module.home.debug.HomeQuickDebugActivity;
import com.aliexpress.module.shippingmethod.v2.ui.ShipTrackingFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16610b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f16609a = i12;
        this.f16610b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f16609a) {
            case 0:
                AEGCartOrderLocalizeFragment.E2((AEGCartOrderLocalizeFragment) this.f16610b, view);
                break;
            case 1:
                HtmlDialogFragment.Q2((HtmlDialogFragment) this.f16610b, view);
                break;
            case 2:
                HomeQuickDebugActivity.n((HomeQuickDebugActivity) this.f16610b, view);
                break;
            case 3:
                ShipTrackingFragment.E2((ShipTrackingFragment) this.f16610b, view);
                break;
            default:
                SummaryInfoLayout.a((SummaryInfoLayout) this.f16610b, view);
                break;
        }
    }
}
