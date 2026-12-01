package com.braintreepayments.api;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class s implements o {
    public final /* synthetic */ z a;
    public final /* synthetic */ f1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ s(z zVar, f1 f1Var, String str) {
        this.a = zVar;
        this.b = f1Var;
        this.c = str;
    }

    @Override // com.braintreepayments.api.o
    public final void a(final n nVar, BraintreeException braintreeException) {
        final z zVar = this.a;
        kotlin.jvm.internal.i.f(zVar, "this$0");
        final f1 f1Var = this.b;
        if (nVar == null) {
            f1Var.b(null, braintreeException);
        } else {
            final String str = this.c;
            zVar.b(new u(zVar, new q0() { // from class: com.braintreepayments.api.x
                @Override // com.braintreepayments.api.q0
                public final void a(o0 o0Var, Exception exc) {
                    z zVar2 = zVar;
                    kotlin.jvm.internal.i.f(zVar2, "this$0");
                    f1 f1Var2 = f1Var;
                    if (o0Var == null) {
                        f1Var2.b(null, exc);
                        return;
                    }
                    a0 a0Var = zVar2.g;
                    a0Var.getClass();
                    n nVar2 = nVar;
                    kotlin.jvm.internal.i.f(nVar2, "authorization");
                    if (nVar2 instanceof h1) {
                        f1Var2.b(null, new BraintreeException(((h1) nVar2).b, null, 2, null));
                        return;
                    }
                    e1 e1Var = new e1();
                    e1Var.d = "POST";
                    e1Var.a = "";
                    e1Var.c = str.getBytes(StandardCharsets.UTF_8);
                    e1Var.b = o0Var.f;
                    e1Var.a("User-Agent", "braintree/android/4.47.0");
                    e1Var.a("Authorization", String.format(Locale.US, "Bearer %s", Arrays.copyOf(new Object[]{nVar2.a()}, 1)));
                    e1Var.a("Braintree-Version", "2018-03-06");
                    a0Var.a.a(e1Var, 0, f1Var2);
                }
            }));
        }
    }
}
