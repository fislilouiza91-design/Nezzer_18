package com.alibaba.global.payment.ui.fragments;

import android.view.View;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.global.payment.ui.viewholder2.PaymentNavToolbarViewHolder$setToolBar$1$1;
import com.alibaba.global.payment.ui.widgets.RadioItemView;
import com.aliexpress.android.aeaicart.ui.widget.AddonUniProgressBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13388c;

    public /* synthetic */ j(Object obj, Object obj2, int i12) {
        this.f13386a = i12;
        this.f13387b = obj;
        this.f13388c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f13386a) {
            case 0:
                PaymentContainerFragment.G2((PaymentNavToolbarViewHolder$setToolBar$1$1) this.f13387b, (PaymentContainerFragment) this.f13388c, view);
                break;
            case 1:
                RadioItemView.a((RadioItem) this.f13387b, (RadioItemView) this.f13388c, view);
                break;
            default:
                AddonUniProgressBar.d(view, (AddonUniProgressBar) this.f13387b, (String) this.f13388c);
                break;
        }
    }
}
