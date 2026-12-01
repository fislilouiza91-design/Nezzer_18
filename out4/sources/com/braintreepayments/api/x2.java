package com.braintreepayments.api;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x2 implements o {
    public final /* synthetic */ String a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ y2.a c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ y2 f;

    public x2(y2 y2Var, String str, Context context, y2.a aVar, String str2, String str3) {
        this.f = y2Var;
        this.a = str;
        this.b = context;
        this.c = aVar;
        this.d = str2;
        this.e = str3;
    }

    @Override // com.braintreepayments.api.o
    public final void a(@Nullable n nVar, @Nullable BraintreeException braintreeException) {
        String str;
        y2.a aVar = this.c;
        y2 y2Var = this.f;
        if (nVar == null) {
            if (braintreeException != null) {
                z zVar = y2Var.a;
                String str2 = y2Var.f;
                String str3 = y2Var.g;
                boolean zBooleanValue = y2Var.h.booleanValue();
                zVar.getClass();
                com.aliexpress.framework.base.a.b(zVar, "pay-with-venmo.app-links.failure", str2, str3, zBooleanValue);
                aVar.a(null, braintreeException);
                return;
            }
            return;
        }
        boolean z = nVar instanceof n0;
        String str4 = this.a;
        if (str4 != null) {
            y2Var.b.a(str4, new w2(this, z));
            return;
        }
        String str5 = this.d;
        if (str5 == null || (str = this.e) == null) {
            return;
        }
        y2Var.c.getClass();
        Boolean boolValueOf = Boolean.valueOf(e0.a(this.b).a.getBoolean("com.braintreepayments.api.Venmo.VAULT_VENMO_KEY", false));
        y2Var.h = boolValueOf;
        boolean zBooleanValue2 = boolValueOf.booleanValue();
        z zVar2 = y2Var.a;
        String str6 = "pay-with-venmo.app-links.success";
        if (zBooleanValue2 && z) {
            String str7 = y2Var.f;
            String str8 = y2Var.g;
            boolean zBooleanValue3 = y2Var.h.booleanValue();
            zVar2.getClass();
            com.aliexpress.framework.base.a.b(zVar2, "pay-with-venmo.app-links.success", str7, str8, zBooleanValue3);
            y2.a(y2Var, str5, aVar);
            return;
        }
        String str9 = y2Var.f;
        String str10 = y2Var.g;
        boolean zBooleanValue4 = y2Var.h.booleanValue();
        zVar2.getClass();
        zVar2.b(new r(zVar2, str6, str9, str10, zBooleanValue4));
        aVar.a(new VenmoAccountNonce(str5, str, false), null);
    }
}
