package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public final class n3 extends AbstractList implements RandomAccess, y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x1 f43673a;

    public n3(x1 x1Var) {
        this.f43673a = x1Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i12) {
        return this.f43673a.get(i12);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new m3(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i12) {
        return new l3(this, i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43673a.f43751b.size();
    }

    @Override // com.google.android.gms.internal.auth.y1
    public final y1 zze() {
        return this;
    }

    @Override // com.google.android.gms.internal.auth.y1
    public final List zzg() {
        return Collections.unmodifiableList(this.f43673a.f43751b);
    }
}
