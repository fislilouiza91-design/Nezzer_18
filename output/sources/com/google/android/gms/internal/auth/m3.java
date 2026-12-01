package com.google.android.gms.internal.auth;

import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m3 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f43668a;

    public m3(n3 n3Var) {
        this.f43668a = n3Var.f43673a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f43668a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f43668a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
