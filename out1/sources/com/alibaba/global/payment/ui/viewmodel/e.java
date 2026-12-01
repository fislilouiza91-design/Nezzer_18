package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.global.payment.sdk.viewmodel.base.page.BasePageViewModel$Companion$excuteCollect$1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PaymentAddCardViewModel f11744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BasePageViewModel$Companion$excuteCollect$1 f11745c;

    public /* synthetic */ e(String str, PaymentAddCardViewModel paymentAddCardViewModel, BasePageViewModel$Companion$excuteCollect$1 basePageViewModel$Companion$excuteCollect$1) {
        this.f11743a = str;
        this.f11744b = paymentAddCardViewModel;
        this.f11745c = basePageViewModel$Companion$excuteCollect$1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PaymentAddCardViewModel.d1(this.f11743a, this.f11744b, this.f11745c);
    }
}
