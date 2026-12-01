package com.braintreepayments.api;

import android.net.Uri;
import androidx.annotation.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v1 implements q0 {
    public final /* synthetic */ n a;
    public final /* synthetic */ w1 b;

    public class a implements f1 {
        public final /* synthetic */ String a;
        public final /* synthetic */ o0 b;

        public a(String str, o0 o0Var) {
            this.a = str;
            this.b = o0Var;
        }

        @Override // com.braintreepayments.api.f1
        public final void b(String str, Exception exc) {
            v1 v1Var = v1.this;
            if (str == null) {
                v1Var.b.a.a(null, exc);
                return;
            }
            try {
                a2 a2Var = new a2(v1Var.b.b);
                a2Var.e = this.a;
                String str2 = z1.a(str).a;
                w1 w1Var = v1Var.b;
                if (str2 != null) {
                    Uri uri = Uri.parse(str2);
                    w1Var.d.getClass();
                    String queryParameter = uri.getQueryParameter("ba_token");
                    if (queryParameter == null) {
                        queryParameter = uri.getQueryParameter("token");
                    }
                    String riskCorrelationId = w1Var.b.getRiskCorrelationId();
                    if (riskCorrelationId == null) {
                        t1 t1Var = new t1(w1Var.b.hasUserLocationConsent());
                        t1Var.a = w1Var.d.b.b(w1Var.c);
                        if (queryParameter != null) {
                            t1Var.b = queryParameter.substring(0, Math.min(queryParameter.length(), 32));
                        }
                        riskCorrelationId = w1Var.d.b.a(w1Var.c, t1Var, this.b);
                    }
                    if (queryParameter != null) {
                        a2Var.c = queryParameter;
                    }
                    a2Var.b = riskCorrelationId;
                    a2Var.a = uri.toString();
                }
                w1Var.a.a(a2Var, null);
            } catch (JSONException e) {
                v1Var.b.a.a(null, e);
            }
        }
    }

    public v1(w1 w1Var, n nVar) {
        this.b = w1Var;
        this.a = nVar;
    }

    @Override // com.braintreepayments.api.q0
    public final void a(@Nullable o0 o0Var, @Nullable Exception exc) {
        w1 w1Var = this.b;
        if (o0Var == null) {
            w1Var.a.a(null, exc);
            return;
        }
        try {
            String strConcat = "/v1/".concat(w1Var.b instanceof PayPalVaultRequest ? "paypal_hermes/setup_billing_agreement" : "paypal_hermes/create_payment_resource");
            PayPalRequest payPalRequest = w1Var.b;
            boolean zIsAppLinkEnabled = payPalRequest.isAppLinkEnabled();
            y1 y1Var = w1Var.d;
            if (zIsAppLinkEnabled) {
                y1Var.a.getClass();
            }
            String str = y1Var.a.j + "://onetouch/v1/cancel";
            String str2 = y1Var.a.j + "://onetouch/v1/success";
            String strCreateRequestBody = payPalRequest.createRequestBody(o0Var, this.a, str2, str);
            z zVar = y1Var.a;
            a aVar = new a(str2, o0Var);
            zVar.getClass();
            kotlin.jvm.internal.i.f(strCreateRequestBody, "data");
            z.e(zVar, strConcat, strCreateRequestBody, aVar);
        } catch (JSONException e) {
            w1Var.a.a(null, e);
        }
    }
}
