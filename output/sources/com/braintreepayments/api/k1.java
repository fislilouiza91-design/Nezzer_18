package com.braintreepayments.api;

import androidx.annotation.RestrictTo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final JSONObject f41160a;

    public k1() {
        JSONObject jSONObject = new JSONObject();
        this.f41160a = jSONObject;
        try {
            jSONObject.put("platform", "android");
        } catch (JSONException unused) {
        }
    }

    @NotNull
    public final void a(@Nullable String str) {
        try {
            this.f41160a.put("integration", str);
        } catch (JSONException unused) {
        }
    }

    @NotNull
    public final void b(@Nullable String str) {
        try {
            this.f41160a.put("sessionId", str);
        } catch (JSONException unused) {
        }
    }

    @NotNull
    public final void c() {
        try {
            this.f41160a.put("version", "4.47.0");
        } catch (JSONException unused) {
        }
    }

    @NotNull
    public final String toString() {
        String string = this.f41160a.toString();
        kotlin.jvm.internal.i.e(string, "json.toString()");
        return string;
    }
}
