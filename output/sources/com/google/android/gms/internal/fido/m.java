package com.google.android.gms.internal.fido;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f43800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f43801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zzaz f43802c;

    public m(zzaz zzazVar, int i12) {
        int size = zzazVar.size();
        if (i12 < 0 || i12 > size) {
            throw new IndexOutOfBoundsException(j.c(i12, size, "index"));
        }
        this.f43800a = size;
        this.f43801b = i12;
        this.f43802c = zzazVar;
    }

    public final Object b(int i12) {
        return this.f43802c.get(i12);
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f43801b < this.f43800a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f43801b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i12 = this.f43801b;
        this.f43801b = i12 + 1;
        return b(i12);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f43801b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i12 = this.f43801b - 1;
        this.f43801b = i12;
        return b(i12);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f43801b - 1;
    }
}
