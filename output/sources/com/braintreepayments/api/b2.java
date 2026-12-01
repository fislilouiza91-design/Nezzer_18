package com.braintreepayments.api;

import androidx.annotation.RestrictTo;
import io.reactivex.annotations.SchedulerSupport;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f41098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public String f41099b = "form";

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public b2() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Nullable
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        k1 k1Var = new k1();
        JSONObject jSONObject2 = k1Var.f41160a;
        k1Var.b(this.f41098a);
        try {
            jSONObject2.put("source", this.f41099b);
        } catch (JSONException unused) {
        }
        k1Var.a(SchedulerSupport.CUSTOM);
        jSONObject.put("_meta", jSONObject2);
        return jSONObject;
    }

    @Nullable
    public abstract String b();
}
