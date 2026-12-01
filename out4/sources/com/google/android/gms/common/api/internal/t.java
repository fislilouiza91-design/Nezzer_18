package com.google.android.gms.common.api.internal;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t extends b1 {
    public final androidx.collection.c f;
    public final g g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @VisibleForTesting
    public t(i iVar, g gVar) {
        super(iVar);
        Object obj = com.google.android.gms.common.h.c;
        this.f = new androidx.collection.c();
        this.g = gVar;
        iVar.v("ConnectionlessLifecycleHelper", this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void e() {
        if (this.f.isEmpty()) {
            return;
        }
        this.g.b(this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void g() {
        this.b = true;
        if (this.f.isEmpty()) {
            return;
        }
        this.g.b(this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void h() {
        this.b = false;
        g gVar = this.g;
        gVar.getClass();
        synchronized (g.r) {
            try {
                if (gVar.k == this) {
                    gVar.k = null;
                    gVar.l.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
