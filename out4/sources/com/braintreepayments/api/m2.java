package com.braintreepayments.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m2 extends e1.a<z2, b3> {
    @NonNull
    public final Intent a(@NonNull Context context, Object obj) {
        z2 z2Var = (z2) obj;
        Intent intentPutExtra = new Intent().setComponent(new ComponentName("com.venmo", "com.venmo.controller.SetupMerchantActivity")).putExtra("com.braintreepayments.api.MERCHANT_ID", z2Var.b);
        o0 o0Var = z2Var.a;
        Intent intentPutExtra2 = intentPutExtra.putExtra("com.braintreepayments.api.ACCESS_TOKEN", o0Var.j).putExtra("com.braintreepayments.api.ENVIRONMENT", o0Var.k);
        String str = z2Var.c;
        if (str != null) {
            intentPutExtra2.putExtra("com.braintreepayments.api.EXTRA_RESOURCE_ID", str);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            k1 k1Var = new k1();
            k1Var.b(z2Var.d);
            k1Var.a(z2Var.e);
            k1Var.c();
            jSONObject.put("_meta", k1Var.a);
            intentPutExtra2.putExtra("com.braintreepayments.api.EXTRA_BRAINTREE_DATA", jSONObject.toString());
        } catch (JSONException unused) {
        }
        return intentPutExtra2;
    }

    public final Object c(int i, @Nullable Intent intent) {
        if (i == -1) {
            return intent == null ? new b3(null, null, null, new BraintreeException("An unknown Android error occurred with the activity result API.")) : new b3(intent.getStringExtra("com.braintreepayments.api.EXTRA_RESOURCE_ID"), intent.getStringExtra("com.braintreepayments.api.EXTRA_PAYMENT_METHOD_NONCE"), intent.getStringExtra("com.braintreepayments.api.EXTRA_USER_NAME"), null);
        }
        if (i == 0) {
            return new b3(null, null, null, new UserCanceledException("User canceled Venmo."));
        }
        return null;
    }
}
