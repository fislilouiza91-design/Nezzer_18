package com.google.android.play.core.splitinstall;

import com.google.android.play.core.splitinstall.internal.o0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f46327a;

    public l(i iVar) {
        this.f46327a = iVar;
    }

    @Override // com.google.android.play.core.splitinstall.internal.o0
    public final Object zza() {
        l0 l0VarD = l0.d(this.f46327a.f46227a);
        if (l0VarD != null) {
            return l0VarD;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
