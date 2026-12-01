package com.aliexpress.module.home.debug;

import android.view.View;
import com.aliexpress.module.cart.biz.components.cart_summary.data.ChosenCartLineItem;
import com.aliexpress.module.cart.biz.components.cart_summary.widget.BaseSummaryInfoLayout;
import com.aliexpress.module.shippingmethod.v2.ui.NewShippingFragment;
import com.aliexpress.sky.user.PasskeyDebugToolActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class f0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31228b;

    public /* synthetic */ f0(Object obj, int i12) {
        this.f31227a = i12;
        this.f31228b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f31227a) {
            case 0:
                HomeFloorDataDebugActivity.m((HomeFloorDataDebugActivity) this.f31228b, view);
                break;
            case 1:
                NewShippingFragment.E2((NewShippingFragment) this.f31228b, view);
                break;
            case 2:
                PasskeyDebugToolActivity.n((PasskeyDebugToolActivity) this.f31228b, view);
                break;
            default:
                BaseSummaryInfoLayout.g.T((ChosenCartLineItem) this.f31228b, view);
                break;
        }
    }
}
