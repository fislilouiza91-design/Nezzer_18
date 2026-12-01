package com.alibaba.global.payment.ui.viewmodel;

import com.aliexpress.android.placeorder.ui.popup.AHEPageDialogFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13874b;

    public /* synthetic */ h(Object obj, int i12) {
        this.f13873a = i12;
        this.f13874b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13873a) {
            case 0:
                PaymentAddCardViewModel.a1((PaymentAddCardViewModel) this.f13874b);
                break;
            case 1:
                AHEPageDialogFragment.L2((AHEPageDialogFragment) this.f13874b);
                break;
            case 2:
                com.aliexpress.module.navigation.s.a((com.aliexpress.module.navigation.s) this.f13874b);
                break;
            default:
                o61.g0.z((m61.g) this.f13874b);
                break;
        }
    }
}
