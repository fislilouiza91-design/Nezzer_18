package com.alibaba.global.payment.ui.viewholder2;

import com.alibaba.global.payment.ui.pojo.OperationButtonGroupData;
import com.alibaba.global.payment.ui.widgets.OperationContentLayout;
import com.aliexpress.android.aesearch.category.usecase.CategoryPreRequestManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class l0 implements OperationContentLayout.c, gx.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f11618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11619b;

    public /* synthetic */ l0(Object obj, Object obj2) {
        this.f11618a = obj;
        this.f11619b = obj2;
    }

    @Override // com.alibaba.global.payment.ui.widgets.OperationContentLayout.c
    public void a(OperationButtonGroupData.ButtonItemData buttonItemData) {
        PaymentResultContentOperationViewHolder.U((OperationButtonGroupData.ButtonItemData) this.f11618a, (PaymentResultContentOperationViewHolder.b) this.f11619b, buttonItemData);
    }

    public void c(gx.g gVar) {
        com.aliexpress.android.aesearch.category.usecase.b1.a((CategoryPreRequestManager.startPreloadRequest.1) this.f11618a, (com.aliexpress.android.aesearch.category.usecase.b1) this.f11619b, gVar);
    }
}
