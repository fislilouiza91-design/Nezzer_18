package com.braintreepayments.api;

import androidx.annotation.RestrictTo;
import com.facebook.AuthenticationTokenClaims;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l2 extends b2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f41167c;

    @Override // com.braintreepayments.api.b2
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectA = super.a();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AuthenticationTokenClaims.JSON_KEY_NONCE, this.f41167c);
        jSONObjectA.put("venmoAccount", jSONObject);
        return jSONObjectA;
    }

    @Override // com.braintreepayments.api.b2
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final String b() {
        return "venmo_accounts";
    }
}
