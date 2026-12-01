package com.braintreepayments.api;

import androidx.annotation.Nullable;
import com.alibaba.global.payment.paypal.PayPalCompatActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n1 implements q0 {
    public final /* synthetic */ u1 a;
    public final /* synthetic */ PayPalCompatActivity b;
    public final /* synthetic */ PayPalCheckoutRequest c;
    public final /* synthetic */ r1 d;

    public n1(r1 r1Var, u1 u1Var, PayPalCompatActivity payPalCompatActivity, PayPalCheckoutRequest payPalCheckoutRequest) {
        this.d = r1Var;
        this.a = u1Var;
        this.b = payPalCompatActivity;
        this.c = payPalCheckoutRequest;
    }

    @Override // com.braintreepayments.api.q0
    public final void a(@Nullable o0 o0Var, @Nullable Exception exc) {
        PayPalCompatActivity payPalCompatActivity = this.b;
        r1 r1Var = this.d;
        u1 u1Var = this.a;
        if (exc != null) {
            u1Var.a(exc);
            return;
        }
        if (o0Var == null || !o0Var.c) {
            u1Var.a(new BraintreeException("PayPal is not enabled. See https://developer.paypal.com/braintree/docs/guides/paypal/overview/android/v4 for more information."));
            return;
        }
        try {
            r1.b(r1Var, payPalCompatActivity);
            PayPalCheckoutRequest payPalCheckoutRequest = this.c;
            p1 p1Var = new p1(r1Var, payPalCheckoutRequest, payPalCompatActivity, u1Var);
            y1 y1Var = r1Var.b;
            y1Var.getClass();
            y1Var.a.b(new w1(y1Var, p1Var, payPalCheckoutRequest, payPalCompatActivity));
        } catch (BrowserSwitchException e) {
            z zVar = r1Var.a;
            String str = r1Var.c;
            boolean zBooleanValue = r1Var.d.booleanValue();
            zVar.getClass();
            zVar.b(new r(zVar, "paypal.invalid-manifest", str, null, zBooleanValue));
            u1Var.a(new BraintreeException("AndroidManifest.xml is incorrectly configured or another app defines the same browser switch url as this app. See https://developer.paypal.com/braintree/docs/guides/client-sdk/setup/android/v4#browser-switch-setup for the correct configuration: " + e.getMessage()));
        }
    }
}
