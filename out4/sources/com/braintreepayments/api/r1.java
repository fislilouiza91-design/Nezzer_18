package com.braintreepayments.api;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.global.payment.paypal.PayPalCompatActivity;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.hms.support.api.entity.core.CommonCode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r1 {
    public final z a;
    public final y1 b;
    public String c;
    public Boolean d;

    public r1(@NonNull z zVar) {
        y1 y1Var = new y1(zVar);
        this.c = null;
        this.d = Boolean.FALSE;
        this.a = zVar;
        this.b = y1Var;
    }

    public static void a(r1 r1Var, PayPalCompatActivity payPalCompatActivity, a2 a2Var, boolean z) throws BrowserSwitchException, JSONException {
        r1Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("approval-url", a2Var.a);
        jSONObject.put("success-url", a2Var.e);
        PayPalRequest payPalRequest = a2Var.d;
        jSONObject.put("payment-type", payPalRequest instanceof PayPalVaultRequest ? "billing-agreement" : "single-payment");
        jSONObject.put("client-metadata-id", a2Var.b);
        jSONObject.put("merchant-account-id", payPalRequest.getMerchantAccountId());
        jSONObject.put("source", "paypal-browser");
        jSONObject.put(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, payPalRequest instanceof PayPalCheckoutRequest ? ((PayPalCheckoutRequest) payPalRequest).getIntent() : null);
        h0 h0Var = new h0();
        h0Var.b = BraintreeRequestCodes.PAYPAL;
        h0Var.c = Uri.parse(a2Var.a);
        z zVar = r1Var.a;
        h0Var.d = zVar.j;
        h0Var.a = jSONObject;
        zVar.f(payPalCompatActivity, h0Var);
    }

    public static void b(r1 r1Var, PayPalCompatActivity payPalCompatActivity) throws BrowserSwitchException {
        z zVar = r1Var.a;
        zVar.getClass();
        Uri uri = Uri.parse("https://braintreepayments.com");
        h0 h0Var = new h0();
        h0Var.c = uri;
        h0Var.d = zVar.j;
        h0Var.b = BraintreeRequestCodes.PAYPAL;
        zVar.h.a(payPalCompatActivity, h0Var);
    }

    public static JSONObject c(Uri uri, String str, String str2, String str3) throws JSONException, PayPalBrowserSwitchException, UserCanceledException {
        if (!Uri.parse(str).getLastPathSegment().equals(uri.getLastPathSegment())) {
            throw new UserCanceledException("User canceled PayPal.", true);
        }
        String queryParameter = Uri.parse(str2).getQueryParameter(str3);
        String queryParameter2 = uri.getQueryParameter(str3);
        if (queryParameter2 == null || !TextUtils.equals(queryParameter, queryParameter2)) {
            throw new PayPalBrowserSwitchException("The response contained inconsistent data.");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("environment", (Object) null);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("client", jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("webURL", uri.toString());
        jSONObject2.put("response", jSONObject3);
        jSONObject2.put(CommonConstant.ReqAccessTokenParam.RESPONSE_TYPE, "web");
        return jSONObject2;
    }

    @Deprecated
    public final void d(@NonNull PayPalCompatActivity payPalCompatActivity, @NonNull PayPalRequest payPalRequest, @NonNull u1 u1Var) {
        boolean z = payPalRequest instanceof PayPalCheckoutRequest;
        z zVar = this.a;
        if (z) {
            this.d = Boolean.FALSE;
            PayPalCheckoutRequest payPalCheckoutRequest = (PayPalCheckoutRequest) payPalRequest;
            String str = this.c;
            zVar.getClass();
            com.aliexpress.framework.base.a.b(zVar, "paypal.single-payment.selected", str, (String) null, false);
            if (payPalCheckoutRequest.getShouldOfferPayLater()) {
                com.aliexpress.framework.base.a.b(zVar, "paypal.single-payment.paylater.offered", this.c, (String) null, this.d.booleanValue());
            }
            zVar.b(new u(zVar, new n1(this, u1Var, payPalCompatActivity, payPalCheckoutRequest)));
            return;
        }
        if (payPalRequest instanceof PayPalVaultRequest) {
            this.d = Boolean.TRUE;
            PayPalVaultRequest payPalVaultRequest = (PayPalVaultRequest) payPalRequest;
            String str2 = this.c;
            zVar.getClass();
            com.aliexpress.framework.base.a.b(zVar, "paypal.billing-agreement.selected", str2, (String) null, true);
            if (payPalVaultRequest.getShouldOfferCredit()) {
                com.aliexpress.framework.base.a.b(zVar, "paypal.billing-agreement.credit.offered", this.c, (String) null, this.d.booleanValue());
            }
            zVar.b(new u(zVar, new o1(this, u1Var, payPalCompatActivity, payPalVaultRequest)));
        }
    }
}
