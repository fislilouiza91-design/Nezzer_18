package com.aliexpress.android.order.ui.widget;

import android.app.Activity;
import android.app.AlertDialog;
import android.view.View;
import com.aliexpress.android.order.types.ConfirmReceiptGoodsInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class r implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                OrderConfirmReceiptGoodsDialog.b.p((OrderConfirmReceiptGoodsDialog) this.b, (ConfirmReceiptGoodsInfo.SubOrderItem) this.c, (OrderConfirmReceiptGoodsDialog.b) this.d, view);
                break;
            default:
                p00.d.q((p00.d) this.b, (Activity) this.c, (AlertDialog) this.d, view);
                break;
        }
    }
}
