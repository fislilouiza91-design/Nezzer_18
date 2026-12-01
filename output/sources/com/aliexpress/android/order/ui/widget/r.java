package com.aliexpress.android.order.ui.widget;

import android.app.Activity;
import android.app.AlertDialog;
import android.view.View;
import com.aliexpress.android.order.types.ConfirmReceiptGoodsInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class r implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f23951d;

    public /* synthetic */ r(int i12, Object obj, Object obj2, Object obj3) {
        this.f23948a = i12;
        this.f23949b = obj;
        this.f23950c = obj2;
        this.f23951d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f23948a) {
            case 0:
                OrderConfirmReceiptGoodsDialog.b.p((OrderConfirmReceiptGoodsDialog) this.f23949b, (ConfirmReceiptGoodsInfo.SubOrderItem) this.f23950c, (OrderConfirmReceiptGoodsDialog.b) this.f23951d, view);
                break;
            default:
                p00.d.q((p00.d) this.f23949b, (Activity) this.f23950c, (AlertDialog) this.f23951d, view);
                break;
        }
    }
}
