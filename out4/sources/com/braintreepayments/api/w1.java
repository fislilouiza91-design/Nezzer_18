package com.braintreepayments.api;

import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w1 implements o {
    public final /* synthetic */ p1 a;
    public final /* synthetic */ PayPalRequest b;
    public final /* synthetic */ FragmentActivity c;
    public final /* synthetic */ y1 d;

    public w1(y1 y1Var, p1 p1Var, PayPalRequest payPalRequest, FragmentActivity fragmentActivity) {
        this.d = y1Var;
        this.a = p1Var;
        this.b = payPalRequest;
        this.c = fragmentActivity;
    }

    @Override // com.braintreepayments.api.o
    public final void a(@Nullable n nVar, @Nullable BraintreeException braintreeException) {
        if (nVar == null) {
            this.a.a(null, braintreeException);
            return;
        }
        z zVar = this.d.a;
        v1 v1Var = new v1(this, nVar);
        zVar.getClass();
        zVar.b(new u(zVar, v1Var));
    }
}
