package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import com.alibaba.aliexpress.android.search.image.viewmore.ImageSearchViewMoreBean;
import com.alibaba.aliexpress.android.search.image.viewmore.ImageSearchViewMoreDelegate;
import com.alibaba.global.payment.ui.pojo.PaymentInstallmentFieldData;
import com.aliexpress.android.aeaicart.types.island.IslandAtmos;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class x0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12495c;

    public /* synthetic */ x0(Object obj, Object obj2, int i10) {
        this.f12493a = i10;
        this.f12494b = obj;
        this.f12495c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f12493a) {
            case 0:
                PaymentInstallmentEntryView.a((PaymentInstallmentEntryView) this.f12494b, (PaymentInstallmentFieldData) this.f12495c, view);
                break;
            case 1:
                com.aliexpress.android.aeaicart.ui.island.j.w((IslandAtmos) this.f12494b, (com.aliexpress.android.aeaicart.ui.island.j) this.f12495c, view);
                break;
            default:
                ImageSearchViewMoreDelegate.ISViewMoreHolder.S((ImageSearchViewMoreDelegate.ISViewMoreHolder) this.f12494b, (ImageSearchViewMoreBean) this.f12495c, view);
                break;
        }
    }
}
