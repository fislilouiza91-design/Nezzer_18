package com.braintreepayments.api;

import androidx.annotation.RestrictTo;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class b2 {

    @Nullable
    public String a;

    @Nullable
    public String b = "form";

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public b2() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Nullable
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        k1 k1Var = new k1();
        JSONObject jSONObject2 = k1Var.a;
        k1Var.b(this.a);
        try {
            jSONObject2.put("source", this.b);
        } catch (JSONException unused) {
        }
        k1Var.a("custom");
        jSONObject.put("_meta", jSONObject2);
        return jSONObject;
    }

    @Nullable
    public abstract String b();
}
