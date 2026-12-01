package com.braintreepayments.api;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w2 implements a3 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ x2 b;

    public w2(x2 x2Var, boolean z) {
        this.b = x2Var;
        this.a = z;
    }

    @Override // com.braintreepayments.api.a3
    public final void a(@Nullable VenmoAccountNonce venmoAccountNonce, @Nullable Exception exc) {
        x2 x2Var = this.b;
        if (venmoAccountNonce == null) {
            y2 y2Var = x2Var.f;
            z zVar = y2Var.a;
            String str = y2Var.f;
            String str2 = y2Var.g;
            boolean zBooleanValue = y2Var.h.booleanValue();
            zVar.getClass();
            com.aliexpress.framework.base.a.b(zVar, "pay-with-venmo.app-links.failure", str, str2, zBooleanValue);
            x2Var.c.a(null, exc);
            return;
        }
        y2 y2Var2 = x2Var.f;
        y2Var2.c.getClass();
        y2Var2.h = Boolean.valueOf(e0.a(x2Var.b).a.getBoolean("com.braintreepayments.api.Venmo.VAULT_VENMO_KEY", false));
        y2 y2Var3 = x2Var.f;
        boolean zBooleanValue2 = y2Var3.h.booleanValue();
        y2.a aVar = x2Var.c;
        if (zBooleanValue2 && this.a) {
            z zVar2 = y2Var3.a;
            String str3 = y2Var3.f;
            String str4 = y2Var3.g;
            boolean zBooleanValue3 = y2Var3.h.booleanValue();
            zVar2.getClass();
            com.aliexpress.framework.base.a.b(zVar2, "pay-with-venmo.app-links.success", str3, str4, zBooleanValue3);
            y2.a(y2Var3, venmoAccountNonce.getString(), aVar);
            return;
        }
        z zVar3 = y2Var3.a;
        String str5 = y2Var3.f;
        String str6 = y2Var3.g;
        boolean zBooleanValue4 = y2Var3.h.booleanValue();
        zVar3.getClass();
        com.aliexpress.framework.base.a.b(zVar3, "pay-with-venmo.app-links.success", str5, str6, zBooleanValue4);
        aVar.a(venmoAccountNonce, null);
    }
}
