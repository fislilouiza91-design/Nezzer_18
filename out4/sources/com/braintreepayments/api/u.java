package com.braintreepayments.api;

import android.content.SharedPreferences;
import android.net.Uri;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class u implements o {
    public final /* synthetic */ z a;
    public final /* synthetic */ q0 b;

    public /* synthetic */ u(z zVar, q0 q0Var) {
        this.a = zVar;
        this.b = q0Var;
    }

    @Override // com.braintreepayments.api.o
    public final void a(n nVar, BraintreeException braintreeException) {
        o0 o0Var;
        kotlin.l lVar;
        z zVar = this.a;
        kotlin.jvm.internal.i.f(zVar, "this$0");
        q0 q0Var = this.b;
        if (nVar == null) {
            q0Var.a(null, braintreeException);
            return;
        }
        androidx.fragment.app.a1 a1Var = new androidx.fragment.app.a1(q0Var);
        r0 r0Var = zVar.i;
        r0Var.getClass();
        boolean z = nVar instanceof h1;
        if (z) {
            a1Var.a((o0) null, new BraintreeException(((h1) nVar).b, null, 2, null));
            return;
        }
        String string = Uri.parse(nVar.b()).buildUpon().appendQueryParameter("configVersion", "3").build().toString();
        kotlin.jvm.internal.i.e(string, "parse(authorization.conf…)\n            .toString()");
        String strA = r0.a.a(nVar, string);
        p0 p0Var = r0Var.b;
        p0Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strConcat = strA.concat("_timestamp");
        SharedPreferences sharedPreferences = p0Var.a.a;
        try {
            o0Var = new o0((!sharedPreferences.contains(strConcat) || jCurrentTimeMillis - sharedPreferences.getLong(strConcat, 0L) >= p0.c) ? null : sharedPreferences.getString(strA, ""));
        } catch (JSONException unused) {
            o0Var = null;
        }
        if (o0Var != null) {
            a1Var.a(o0Var, (Exception) null);
            lVar = kotlin.l.a;
        } else {
            lVar = null;
        }
        if (lVar == null) {
            s0 s0Var = new s0(r0Var, nVar, string, a1Var);
            c0 c0Var = r0Var.a;
            c0Var.getClass();
            if (z) {
                s0Var.b(null, new BraintreeException(((h1) nVar).b, null, 2, null));
                return;
            }
            if (!kotlin.text.t.t(string, "http", false)) {
                s0Var.b(null, new BraintreeException("Braintree HTTP GET request without configuration cannot have a relative path.", null, 2, null));
                return;
            }
            if (nVar instanceof n0) {
                string = Uri.parse(string).buildUpon().appendQueryParameter("authorizationFingerprint", ((n0) nVar).c).toString();
            }
            kotlin.jvm.internal.i.e(string, "if (authorization is Cli…           path\n        }");
            e1 e1Var = new e1();
            e1Var.d = "GET";
            e1Var.a = string;
            e1Var.a("User-Agent", "braintree/android/4.47.0");
            if (nVar instanceof i2) {
                e1Var.a("Client-Key", ((i2) nVar).c);
            }
            c0Var.a.a(e1Var, 1, s0Var);
        }
    }
}
