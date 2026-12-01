package com.braintreepayments.api;

import androidx.annotation.Nullable;
import com.alibaba.global.payment.paypal.PayPalCompatActivity;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p1 {
    public final /* synthetic */ PayPalRequest a;
    public final /* synthetic */ PayPalCompatActivity b;
    public final /* synthetic */ u1 c;
    public final /* synthetic */ r1 d;

    public p1(r1 r1Var, PayPalRequest payPalRequest, PayPalCompatActivity payPalCompatActivity, u1 u1Var) {
        this.d = r1Var;
        this.a = payPalRequest;
        this.b = payPalCompatActivity;
        this.c = u1Var;
    }

    public final void a(@Nullable a2 a2Var, @Nullable Exception exc) {
        u1 u1Var = this.c;
        if (a2Var == null) {
            u1Var.a(exc);
            return;
        }
        PayPalRequest payPalRequest = this.a;
        String str = payPalRequest instanceof PayPalVaultRequest ? "paypal.billing-agreement" : "paypal.single-payment";
        String str2 = a2Var.c;
        r1 r1Var = this.d;
        r1Var.c = str2;
        r1Var.a.c(str.concat(".browser-switch.started"), r1Var.c, null, r1Var.d.booleanValue());
        try {
            r1.a(r1Var, this.b, a2Var, payPalRequest.isAppLinkEnabled());
            u1Var.a(null);
        } catch (BrowserSwitchException | JSONException e) {
            u1Var.a(e);
        }
    }
}
