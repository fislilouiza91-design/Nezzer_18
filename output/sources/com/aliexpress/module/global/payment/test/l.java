package com.aliexpress.module.global.payment.test;

import android.view.View;
import com.alibaba.global.payment.ui.pojo.OperationButtonGroupData;
import com.aliexpress.module.global.payment.floor.viewhoder2.PaymentOrderInfoViewHolder;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31008c;

    public /* synthetic */ l(Object obj, Object obj2, int i12) {
        this.f31006a = i12;
        this.f31007b = obj;
        this.f31008c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f31006a) {
            case 0:
                AEGlobalPaymentWebviewTestActivity.o((AEGlobalPaymentWebviewTestActivity) this.f31007b, (Ref$ObjectRef) this.f31008c, view);
                break;
            default:
                PaymentOrderInfoViewHolder.U((PaymentOrderInfoViewHolder.b) this.f31007b, (OperationButtonGroupData.ButtonItemData) this.f31008c, view);
                break;
        }
    }
}
