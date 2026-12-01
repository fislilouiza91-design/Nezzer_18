package com.braintreepayments.api;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x1 implements j2 {
    public final /* synthetic */ q1 a;

    public x1(q1 q1Var) {
        this.a = q1Var;
    }

    @Override // com.braintreepayments.api.j2
    public final void a(JSONObject jSONObject, Exception exc) {
        q1 q1Var = this.a;
        if (jSONObject == null) {
            q1Var.a(null, exc);
            return;
        }
        try {
            q1Var.a(PayPalAccountNonce.fromJSON(jSONObject), null);
        } catch (JSONException e) {
            q1Var.a(null, e);
        }
    }
}
