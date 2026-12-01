package com.aliexpress.android.moduleaisku.viewmodel;

import com.aliexpress.module.global.payment.AEPaymentValidateFragment2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class m2 implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23468c;

    public /* synthetic */ m2(Object obj, Object obj2, int i12) {
        this.f23466a = i12;
        this.f23467b = obj;
        this.f23468c = obj2;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f23466a) {
            case 0:
                n2.n((n2) this.f23467b, (androidx.p004lifecycle.f0) this.f23468c, obj);
                break;
            default:
                AEPaymentValidateFragment2.E2((hk.a) this.f23467b, (AEPaymentValidateFragment2) this.f23468c, (com.alibaba.arch.i) obj);
                break;
        }
    }
}
