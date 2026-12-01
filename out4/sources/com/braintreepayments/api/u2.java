package com.braintreepayments.api;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u2 implements o {
    public final /* synthetic */ b3 a;
    public final /* synthetic */ y2 b;

    public u2(y2 y2Var, b3 b3Var) {
        this.b = y2Var;
        this.a = b3Var;
    }

    @Override // com.braintreepayments.api.o
    public final void a(@Nullable n nVar, @Nullable BraintreeException braintreeException) {
        y2 y2Var = this.b;
        if (nVar == null) {
            if (braintreeException != null) {
                y2Var.c(braintreeException);
                return;
            }
            return;
        }
        boolean z = nVar instanceof n0;
        b3 b3Var = this.a;
        String str = b3Var.b;
        if (str != null) {
            y2Var.b.a(str, new s2(this, z));
            return;
        }
        c3 c3Var = y2Var.c;
        Context context = y2Var.a.a;
        c3Var.getClass();
        Boolean boolValueOf = Boolean.valueOf(e0.a(context).a.getBoolean("com.braintreepayments.api.Venmo.VAULT_VENMO_KEY", false));
        y2Var.h = boolValueOf;
        boolean zBooleanValue = boolValueOf.booleanValue();
        String str2 = b3Var.c;
        if (zBooleanValue && z) {
            y2.a(y2Var, str2, new t2(this));
            return;
        }
        VenmoAccountNonce venmoAccountNonce = new VenmoAccountNonce(str2, b3Var.d, false);
        pk.b bVar = y2Var.e;
        if (bVar != null) {
            bVar.b(venmoAccountNonce);
        }
    }
}
