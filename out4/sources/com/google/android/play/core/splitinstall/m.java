package com.google.android.play.core.splitinstall;

import com.google.android.play.core.splitinstall.internal.o0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m implements o0 {
    public final o0 a;

    public m(o0 o0Var) {
        this.a = o0Var;
    }

    @Override // com.google.android.play.core.splitinstall.internal.o0
    public final Object zza() {
        b0 b0Var = (b0) this.a.zza();
        if (b0Var != null) {
            return b0Var;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
