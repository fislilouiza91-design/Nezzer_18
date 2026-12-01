package com.braintreepayments.api;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p2 implements j2 {
    public final /* synthetic */ v2 a;

    public p2(v2 v2Var) {
        this.a = v2Var;
    }

    @Override // com.braintreepayments.api.j2
    public final void a(JSONObject jSONObject, Exception exc) {
        v2 v2Var = this.a;
        if (jSONObject == null) {
            v2Var.a(null, exc);
            return;
        }
        try {
            v2Var.a(VenmoAccountNonce.fromJSON(jSONObject), null);
        } catch (JSONException e) {
            v2Var.a(null, e);
        }
    }
}
