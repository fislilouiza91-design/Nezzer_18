package com.braintreepayments.api;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t2 implements a3 {
    public final /* synthetic */ u2 a;

    public t2(u2 u2Var) {
        this.a = u2Var;
    }

    @Override // com.braintreepayments.api.a3
    public final void a(@Nullable VenmoAccountNonce venmoAccountNonce, @Nullable Exception exc) {
        u2 u2Var = this.a;
        if (venmoAccountNonce == null) {
            if (exc != null) {
                u2Var.b.c(exc);
            }
        } else {
            pk.b bVar = u2Var.b.e;
            if (bVar != null) {
                bVar.b(venmoAccountNonce);
            }
        }
    }
}
