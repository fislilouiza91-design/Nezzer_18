package com.google.android.play.core.splitinstall;

import com.google.android.play.core.splitinstall.internal.o0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f46332a;

    public m(o0 o0Var) {
        this.f46332a = o0Var;
    }

    @Override // com.google.android.play.core.splitinstall.internal.o0
    public final Object zza() {
        b0 b0Var = (b0) this.f46332a.zza();
        if (b0Var != null) {
            return b0Var;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
