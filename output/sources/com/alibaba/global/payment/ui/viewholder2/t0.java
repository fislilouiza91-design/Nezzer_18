package com.alibaba.global.payment.ui.viewholder2;

import com.alibaba.global.payment.ui.widgets.SingleSelectSingleItemContainer;
import com.alibaba.global.verifysdk.card.CardViewModel;
import com.alibaba.global.verifysdk.card.CardViewModel$handleConfirm$5;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class t0 implements SingleSelectSingleItemContainer.a, yu1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f13764a;

    public /* synthetic */ t0(Object obj) {
        this.f13764a = obj;
    }

    @Override // yu1.g
    public void accept(Object obj) {
        CardViewModel.N0((CardViewModel$handleConfirm$5) this.f13764a, obj);
    }
}
