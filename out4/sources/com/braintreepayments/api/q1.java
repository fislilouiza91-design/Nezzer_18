package com.braintreepayments.api;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q1 implements m1 {
    public final /* synthetic */ m1 a;
    public final /* synthetic */ r1 b;

    public q1(r1 r1Var, m1 m1Var) {
        this.b = r1Var;
        this.a = m1Var;
    }

    @Override // com.braintreepayments.api.m1
    public final void a(@Nullable PayPalAccountNonce payPalAccountNonce, @Nullable Exception exc) {
        if (payPalAccountNonce != null && payPalAccountNonce.getCreditFinancing() != null) {
            r1 r1Var = this.b;
            r1Var.a.c("paypal.credit.accepted", r1Var.c, null, r1Var.d.booleanValue());
        }
        this.a.a(payPalAccountNonce, exc);
    }
}
