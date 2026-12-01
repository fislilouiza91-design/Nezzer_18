package com.alibaba.global.payment.ui.viewholder2;

import android.view.View;
import com.aliexpress.android.aeaicart.types.summary.SummaryLineItem;
import com.aliexpress.android.aeaicart.ui.widget.summary.BaseSummaryInfoLayout;
import com.aliexpress.module.placeorder.biz.ui.one_click.PlaceOrderOneClickActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class s0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13761c;

    public /* synthetic */ s0(Object obj, Object obj2, int i12) {
        this.f13759a = i12;
        this.f13760b = obj;
        this.f13761c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f13759a) {
            case 0:
                PaymentShowMoreViewHolder.U((PaymentShowMoreViewHolder.b) this.f13760b, (PaymentShowMoreViewHolder) this.f13761c, view);
                break;
            case 1:
                PlaceOrderOneClickActivity.q((Integer) this.f13760b, (PlaceOrderOneClickActivity) this.f13761c, view);
                break;
            default:
                BaseSummaryInfoLayout.f.T((SummaryLineItem) this.f13760b, (BaseSummaryInfoLayout.f) this.f13761c, view);
                break;
        }
    }
}
