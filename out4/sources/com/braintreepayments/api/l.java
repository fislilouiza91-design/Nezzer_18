package com.braintreepayments.api;

import androidx.annotation.RestrictTo;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class l {

    @NotNull
    public final z a;

    public l(@NotNull z zVar) {
        this.a = zVar;
    }

    public final void a(@NotNull b2 b2Var, @NotNull final j2 j2Var) {
        String strConcat = "payment_methods/".concat(b2Var.b());
        kotlin.jvm.internal.i.f(strConcat, "path");
        String strConcat2 = "/v1/".concat(strConcat);
        final z zVar = this.a;
        b2Var.a = zVar.c;
        z.d(zVar, "card.rest.tokenization.started");
        z.e(zVar, strConcat2, String.valueOf(b2Var.a()), new f1() { // from class: com.braintreepayments.api.k
            @Override // com.braintreepayments.api.f1
            public final void b(String str, Exception exc) {
                JSONObject jSONObject;
                kotlin.jvm.internal.i.f(this.a, "this$0");
                z zVar2 = zVar;
                j2 j2Var2 = j2Var;
                if (str != null) {
                    try {
                        jSONObject = new JSONObject(str);
                    } catch (JSONException unused) {
                        jSONObject = null;
                    }
                } else {
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    z.d(zVar2, "card.rest.tokenization.success");
                    j2Var2.a(jSONObject, null);
                } else if (exc != null) {
                    z.d(zVar2, "card.rest.tokenization.failure");
                    j2Var2.a(null, exc);
                }
            }
        });
    }
}
