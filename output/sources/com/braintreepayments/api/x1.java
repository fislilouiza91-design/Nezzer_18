package com.braintreepayments.api;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x1 implements j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q1 f41290a;

    public x1(q1 q1Var) {
        this.f41290a = q1Var;
    }

    @Override // com.braintreepayments.api.j2
    public final void a(JSONObject jSONObject, Exception exc) {
        q1 q1Var = this.f41290a;
        if (jSONObject == null) {
            q1Var.a(null, exc);
            return;
        }
        try {
            q1Var.a(PayPalAccountNonce.fromJSON(jSONObject), null);
        } catch (JSONException e12) {
            q1Var.a(null, e12);
        }
    }
}
