package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements com.google.android.gms.common.api.h.a {
    public final /* synthetic */ com.google.android.gms.auth.api.signin.internal.i a;
    public final /* synthetic */ s b;

    public q(s sVar, com.google.android.gms.auth.api.signin.internal.i iVar) {
        this.b = sVar;
        this.a = iVar;
    }

    @Override // com.google.android.gms.common.api.h.a
    public final void a(Status status) {
        this.b.a.remove(this.a);
    }
}
