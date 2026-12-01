package com.braintreepayments.api;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p2 implements j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v2 f41209a;

    public p2(v2 v2Var) {
        this.f41209a = v2Var;
    }

    @Override // com.braintreepayments.api.j2
    public final void a(JSONObject jSONObject, Exception exc) {
        v2 v2Var = this.f41209a;
        if (jSONObject == null) {
            v2Var.a(null, exc);
            return;
        }
        try {
            v2Var.a(VenmoAccountNonce.fromJSON(jSONObject), null);
        } catch (JSONException e12) {
            v2Var.a(null, e12);
        }
    }
}
