package com.braintreepayments.api;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v2 implements a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a3 f41270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y2 f41271b;

    public v2(y2 y2Var, a3 a3Var) {
        this.f41271b = y2Var;
        this.f41270a = a3Var;
    }

    @Override // com.braintreepayments.api.a3
    public final void a(@Nullable VenmoAccountNonce venmoAccountNonce, @Nullable Exception exc) {
        y2 y2Var = this.f41271b;
        if (venmoAccountNonce != null) {
            y2Var.f41316a.c("pay-with-venmo.vault.success", y2Var.f41321f, y2Var.f41322g, y2Var.f41323h.booleanValue());
        } else {
            y2Var.f41316a.c("pay-with-venmo.vault.failed", y2Var.f41321f, y2Var.f41322g, y2Var.f41323h.booleanValue());
        }
        this.f41270a.a(venmoAccountNonce, exc);
    }
}
