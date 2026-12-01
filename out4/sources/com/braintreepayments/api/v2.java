package com.braintreepayments.api;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v2 implements a3 {
    public final /* synthetic */ a3 a;
    public final /* synthetic */ y2 b;

    public v2(y2 y2Var, a3 a3Var) {
        this.b = y2Var;
        this.a = a3Var;
    }

    @Override // com.braintreepayments.api.a3
    public final void a(@Nullable VenmoAccountNonce venmoAccountNonce, @Nullable Exception exc) {
        y2 y2Var = this.b;
        if (venmoAccountNonce != null) {
            y2Var.a.c("pay-with-venmo.vault.success", y2Var.f, y2Var.g, y2Var.h.booleanValue());
        } else {
            y2Var.a.c("pay-with-venmo.vault.failed", y2Var.f, y2Var.g, y2Var.h.booleanValue());
        }
        this.a.a(venmoAccountNonce, exc);
    }
}
