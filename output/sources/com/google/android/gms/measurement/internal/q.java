package com.google.android.gms.measurement.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f44421a;

    public q(zzas zzasVar) {
        this.f44421a = zzasVar.zza.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f44421a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (String) this.f44421a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
