package com.alibaba.global.payment.ui.fragments;

import android.view.View;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.global.payment.ui.viewholder2.PaymentNavToolbarViewHolder$setToolBar$1$1;
import com.alibaba.global.payment.ui.widgets.RadioItemView;
import com.aliexpress.android.aeaicart.ui.widget.AddonUniProgressBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11277c;

    public /* synthetic */ j(Object obj, Object obj2, int i10) {
        this.f11275a = i10;
        this.f11276b = obj;
        this.f11277c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f11275a) {
            case 0:
                PaymentContainerFragment.G2((PaymentNavToolbarViewHolder$setToolBar$1$1) this.f11276b, (PaymentContainerFragment) this.f11277c, view);
                break;
            case 1:
                RadioItemView.a((RadioItem) this.f11276b, (RadioItemView) this.f11277c, view);
                break;
            default:
                AddonUniProgressBar.d(view, (AddonUniProgressBar) this.f11276b, (String) this.f11277c);
                break;
        }
    }
}
