package com.google.android.gms.internal.fido;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43794a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f43795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zzcz f43796c;

    public g0(zzcz zzczVar) {
        this.f43796c = zzczVar;
        this.f43795b = zzczVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f43794a < this.f43795b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i12 = this.f43794a;
        if (i12 >= this.f43795b) {
            throw new NoSuchElementException();
        }
        this.f43794a = i12 + 1;
        return Byte.valueOf(this.f43796c.zzb(i12));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
