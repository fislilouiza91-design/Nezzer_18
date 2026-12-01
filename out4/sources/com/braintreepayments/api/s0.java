package com.braintreepayments.api;

import java.util.Arrays;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s0 implements f1 {
    public final /* synthetic */ r0 a;
    public final /* synthetic */ n b;
    public final /* synthetic */ String c;
    public final /* synthetic */ androidx.fragment.app.a1 d;

    public s0(r0 r0Var, n nVar, String str, androidx.fragment.app.a1 a1Var) {
        this.a = r0Var;
        this.b = nVar;
        this.c = str;
        this.d = a1Var;
    }

    @Override // com.braintreepayments.api.f1
    public final void b(@Nullable String str, @Nullable Exception exc) {
        androidx.fragment.app.a1 a1Var = this.d;
        if (str == null) {
            if (exc != null) {
                a1Var.a((o0) null, new ConfigurationException(String.format("Request for configuration has failed: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1)), exc));
                return;
            }
            return;
        }
        r0 r0Var = this.a;
        n nVar = this.b;
        String str2 = this.c;
        try {
            o0 o0Var = new o0(str);
            r0Var.getClass();
            String strA = r0.a.a(nVar, str2);
            p0 p0Var = r0Var.b;
            p0Var.getClass();
            p0Var.a.a.edit().putString(strA, str).putLong(strA.concat("_timestamp"), System.currentTimeMillis()).apply();
            a1Var.a(o0Var, (Exception) null);
        } catch (JSONException e) {
            a1Var.a((o0) null, e);
        }
    }
}
