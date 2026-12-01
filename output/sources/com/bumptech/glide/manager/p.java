package com.bumptech.glide.manager;

import aa0.z0;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<com.bumptech.glide.request.d> f41804a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f41805b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f41806c;

    public final boolean a(@Nullable com.bumptech.glide.request.d dVar) {
        boolean z12 = true;
        if (dVar == null) {
            return true;
        }
        boolean zRemove = this.f41804a.remove(dVar);
        if (!this.f41805b.remove(dVar) && !zRemove) {
            z12 = false;
        }
        if (z12) {
            dVar.j();
        }
        return z12;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{numRequests=");
        sb2.append(this.f41804a.size());
        sb2.append(", isPaused=");
        return z0.c(sb2, "}", this.f41806c);
    }
}
