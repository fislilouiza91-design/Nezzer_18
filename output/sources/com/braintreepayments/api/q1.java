package com.braintreepayments.api;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q1 implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f41210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r1 f41211b;

    public q1(r1 r1Var, m1 m1Var) {
        this.f41211b = r1Var;
        this.f41210a = m1Var;
    }

    @Override // com.braintreepayments.api.m1
    public final void a(@Nullable PayPalAccountNonce payPalAccountNonce, @Nullable Exception exc) {
        if (payPalAccountNonce != null && payPalAccountNonce.getCreditFinancing() != null) {
            r1 r1Var = this.f41211b;
            r1Var.f41220a.c("paypal.credit.accepted", r1Var.f41222c, null, r1Var.f41223d.booleanValue());
        }
        this.f41210a.a(payPalAccountNonce, exc);
    }
}
