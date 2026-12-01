package com.braintreepayments.api;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s2 implements a3 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ u2 b;

    public class a implements a3 {
        public a() {
        }

        @Override // com.braintreepayments.api.a3
        public final void a(@Nullable VenmoAccountNonce venmoAccountNonce, @Nullable Exception exc) {
            s2 s2Var = s2.this;
            if (venmoAccountNonce == null) {
                if (exc != null) {
                    s2Var.b.b.c(exc);
                }
            } else {
                pk.b bVar = s2Var.b.b.e;
                if (bVar != null) {
                    bVar.b(venmoAccountNonce);
                }
            }
        }
    }

    public s2(u2 u2Var, boolean z) {
        this.b = u2Var;
        this.a = z;
    }

    @Override // com.braintreepayments.api.a3
    public final void a(@Nullable VenmoAccountNonce venmoAccountNonce, @Nullable Exception exc) {
        u2 u2Var = this.b;
        if (venmoAccountNonce == null) {
            y2 y2Var = u2Var.b;
            z zVar = y2Var.a;
            String str = y2Var.f;
            String str2 = y2Var.g;
            boolean zBooleanValue = y2Var.h.booleanValue();
            zVar.getClass();
            com.aliexpress.framework.base.a.b(zVar, "pay-with-venmo.app-switch.failure", str, str2, zBooleanValue);
            u2Var.b.c(exc);
            return;
        }
        y2 y2Var2 = u2Var.b;
        c3 c3Var = y2Var2.c;
        Context context = y2Var2.a.a;
        c3Var.getClass();
        y2Var2.h = Boolean.valueOf(e0.a(context).a.getBoolean("com.braintreepayments.api.Venmo.VAULT_VENMO_KEY", false));
        y2 y2Var3 = u2Var.b;
        if (y2Var3.h.booleanValue() && this.a) {
            y2.a(y2Var3, venmoAccountNonce.getString(), new a());
            return;
        }
        z zVar2 = y2Var3.a;
        String str3 = y2Var3.f;
        String str4 = y2Var3.g;
        boolean zBooleanValue2 = y2Var3.h.booleanValue();
        zVar2.getClass();
        com.aliexpress.framework.base.a.b(zVar2, "pay-with-venmo.app-switch.failure", str3, str4, zBooleanValue2);
        pk.b bVar = y2Var3.e;
        if (bVar != null) {
            bVar.b(venmoAccountNonce);
        }
    }
}
