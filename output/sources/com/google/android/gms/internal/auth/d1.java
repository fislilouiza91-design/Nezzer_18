package com.google.android.gms.internal.auth;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43621a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f43622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zzef f43623c;

    public d1(zzef zzefVar) {
        this.f43623c = zzefVar;
        this.f43622b = zzefVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f43621a < this.f43622b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i12 = this.f43621a;
        if (i12 >= this.f43622b) {
            throw new NoSuchElementException();
        }
        this.f43621a = i12 + 1;
        return Byte.valueOf(this.f43623c.zzb(i12));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
