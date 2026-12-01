package com.alibaba.aliexpresshd.home.ui;

import com.alibaba.global.payment.ui.fragments.BasePaymentFragment2;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiFacadeService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class o implements androidx.p002lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8536c;

    public /* synthetic */ o(Object obj, Object obj2, int i10) {
        this.f8534a = i10;
        this.f8535b = obj;
        this.f8536c = obj2;
    }

    @Override // androidx.p002lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f8534a) {
            case 0:
                MainActivity.r((IGlobalHouyiFacadeService) this.f8535b, (MainActivity) this.f8536c, (Boolean) obj);
                break;
            default:
                BasePaymentFragment2 basePaymentFragment2 = (BasePaymentFragment2) this.f8535b;
                BasePaymentFragment2.G2((hk.a) this.f8536c, basePaymentFragment2, (com.alibaba.arch.i) obj);
                break;
        }
    }
}
