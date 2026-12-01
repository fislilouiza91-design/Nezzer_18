package com.alibaba.global.payment.ui.viewholder2;

import com.alibaba.global.verifysdk.VerifyEntryActivity;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.module.placeorder.engine.data.PODialogData;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class v implements androidx.p002lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11652b;

    public /* synthetic */ v(Object obj, int i10) {
        this.f11651a = i10;
        this.f11652b = obj;
    }

    @Override // androidx.p002lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f11651a) {
            case 0:
                PaymentKlarnaViewHolder.b0((PaymentKlarnaViewHolder) this.f11652b, (Boolean) obj);
                break;
            case 1:
                VerifyEntryActivity.l((VerifyEntryActivity) this.f11652b, (com.alibaba.global.verifysdk.base.e.a) obj);
                break;
            case 2:
                PlaceOrderActivity.n((PlaceOrderActivity) this.f11652b, (DialogData) obj);
                break;
            default:
                com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity.y((com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity) this.f11652b, (PODialogData) obj);
                break;
        }
    }
}
