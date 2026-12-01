package com.google.android.gms.internal.common;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f43776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f43777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zzag f43778c;

    public b(zzag zzagVar, int i12) {
        int size = zzagVar.size();
        if (i12 < 0 || i12 > size) {
            throw new IndexOutOfBoundsException(i.c(i12, size, "index"));
        }
        this.f43776a = size;
        this.f43777b = i12;
        this.f43778c = zzagVar;
    }

    public final Object b(int i12) {
        return this.f43778c.get(i12);
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f43777b < this.f43776a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f43777b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i12 = this.f43777b;
        this.f43777b = i12 + 1;
        return b(i12);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f43777b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i12 = this.f43777b - 1;
        this.f43777b = i12;
        return b(i12);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f43777b - 1;
    }
}
