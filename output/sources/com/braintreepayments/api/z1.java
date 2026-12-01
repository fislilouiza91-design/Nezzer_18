package com.braintreepayments.api;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f41344a;

    public static z1 a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        z1 z1Var = new z1();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("paymentResource");
        if (jSONObjectOptJSONObject != null) {
            z1Var.f41344a = i1.a("redirectUrl", "", jSONObjectOptJSONObject);
            return z1Var;
        }
        z1Var.f41344a = i1.a("approvalUrl", "", jSONObject.optJSONObject("agreementSetup"));
        return z1Var;
    }
}
