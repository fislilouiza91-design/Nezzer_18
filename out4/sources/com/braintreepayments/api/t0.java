package com.braintreepayments.api;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t0 implements q0 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ v0 b;
    public final /* synthetic */ u0 c;

    public t0(u0 u0Var, Context context, w0 w0Var, v0 v0Var) {
        this.c = u0Var;
        this.a = context;
        this.b = v0Var;
    }

    @Override // com.braintreepayments.api.q0
    public final void a(@Nullable o0 o0Var, @Nullable Exception exc) {
        String strA;
        v0 v0Var = this.b;
        if (o0Var == null) {
            v0Var.b(null, exc);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            u0 u0Var = this.c;
            Context context = this.a;
            u0Var.getClass();
            try {
                s1 s1Var = u0Var.b;
                s1Var.getClass();
                t1 t1Var = new t1(false);
                t1Var.a = s1Var.b(context);
                strA = s1Var.a(context, t1Var, o0Var);
            } catch (NoClassDefFoundError unused) {
                strA = "";
            }
            if (!TextUtils.isEmpty(strA)) {
                jSONObject.put("correlation_id", strA);
            }
        } catch (JSONException unused2) {
        }
        v0Var.b(jSONObject.toString(), null);
    }
}
