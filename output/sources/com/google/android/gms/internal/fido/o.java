package com.google.android.gms.internal.fido;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f43806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f43807b;

    public o(Object obj) {
        this.f43807b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f43806a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f43806a) {
            throw new NoSuchElementException();
        }
        this.f43806a = true;
        return this.f43807b;
    }
}
