package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import com.alibaba.aliexpress.android.search.image.viewmore.ImageSearchViewMoreBean;
import com.alibaba.aliexpress.android.search.image.viewmore.ImageSearchViewMoreDelegate;
import com.alibaba.global.payment.ui.pojo.PaymentInstallmentFieldData;
import com.aliexpress.android.aeaicart.types.island.IslandAtmos;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class x0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14612c;

    public /* synthetic */ x0(Object obj, Object obj2, int i12) {
        this.f14610a = i12;
        this.f14611b = obj;
        this.f14612c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f14610a) {
            case 0:
                PaymentInstallmentEntryView.a((PaymentInstallmentEntryView) this.f14611b, (PaymentInstallmentFieldData) this.f14612c, view);
                break;
            case 1:
                com.aliexpress.android.aeaicart.ui.island.j.w((IslandAtmos) this.f14611b, (com.aliexpress.android.aeaicart.ui.island.j) this.f14612c, view);
                break;
            default:
                ImageSearchViewMoreDelegate.ISViewMoreHolder.S((ImageSearchViewMoreDelegate.ISViewMoreHolder) this.f14611b, (ImageSearchViewMoreBean) this.f14612c, view);
                break;
        }
    }
}
