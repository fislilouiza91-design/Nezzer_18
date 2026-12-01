package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x1 extends y0 implements RandomAccess, y1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f43751b;

    static {
        new x1((Object) null);
    }

    public x1(int i12) {
        ArrayList arrayList = new ArrayList(i12);
        super(true);
        this.f43751b = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i12, Object obj) {
        a();
        this.f43751b.add(i12, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.List
    public final boolean addAll(int i12, Collection collection) {
        a();
        if (collection instanceof y1) {
            collection = ((y1) collection).zzg();
        }
        boolean zAddAll = this.f43751b.addAll(i12, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String get(int i12) {
        List list = this.f43751b;
        Object obj = list.get(i12);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzef) {
            zzef zzefVar = (zzef) obj;
            String strZzl = zzefVar.zzl(w1.f43746a);
            if (zzefVar.zzh()) {
                list.set(i12, strZzl);
            }
            return strZzl;
        }
        byte[] bArr = (byte[]) obj;
        String str = new String(bArr, w1.f43746a);
        v3 v3Var = w3.f43748a;
        int length = bArr.length;
        v3Var.getClass();
        if (u3.a(bArr, 0, length)) {
            list.set(i12, str);
        }
        return str;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        a();
        this.f43751b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.List
    public final Object remove(int i12) {
        a();
        Object objRemove = this.f43751b.remove(i12);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        return objRemove instanceof zzef ? ((zzef) objRemove).zzl(w1.f43746a) : new String((byte[]) objRemove, w1.f43746a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i12, Object obj) {
        a();
        Object obj2 = this.f43751b.set(i12, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        return obj2 instanceof zzef ? ((zzef) obj2).zzl(w1.f43746a) : new String((byte[]) obj2, w1.f43746a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43751b.size();
    }

    @Override // com.google.android.gms.internal.auth.v1
    public final v1 zzd(int i12) {
        List list = this.f43751b;
        if (i12 < list.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i12);
        arrayList.addAll(list);
        return new x1(arrayList);
    }

    @Override // com.google.android.gms.internal.auth.y1
    public final y1 zze() {
        return this.f43756a ? new n3(this) : this;
    }

    @Override // com.google.android.gms.internal.auth.y1
    public final List zzg() {
        return Collections.unmodifiableList(this.f43751b);
    }

    public x1(ArrayList arrayList) {
        super(true);
        this.f43751b = arrayList;
    }

    public x1(Object obj) {
        super(false);
        this.f43751b = Collections.EMPTY_LIST;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f43751b.size(), collection);
    }
}
