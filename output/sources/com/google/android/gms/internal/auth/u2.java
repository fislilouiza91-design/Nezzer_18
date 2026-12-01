package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u2 extends y0 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u2 f43738d = new u2(new Object[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f43739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f43740c;

    public u2(Object[] objArr, int i12, boolean z12) {
        super(z12);
        this.f43739b = objArr;
        this.f43740c = i12;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i12, Object obj) {
        int i13;
        a();
        if (i12 < 0 || i12 > (i13 = this.f43740c)) {
            throw new IndexOutOfBoundsException(androidx.emoji2.text.flatbuffer.d.a(i12, this.f43740c, "Index:", ", Size:"));
        }
        Object[] objArr = this.f43739b;
        if (i13 < objArr.length) {
            System.arraycopy(objArr, i12, objArr, i12 + 1, i13 - i12);
        } else {
            Object[] objArr2 = new Object[com.alibaba.fastjson.serializer.b.a(i13, 3, 2, 1)];
            System.arraycopy(objArr, 0, objArr2, 0, i12);
            System.arraycopy(this.f43739b, i12, objArr2, i12 + 1, this.f43740c - i12);
            this.f43739b = objArr2;
        }
        this.f43739b[i12] = obj;
        this.f43740c++;
        ((AbstractList) this).modCount++;
    }

    public final void b(int i12) {
        if (i12 < 0 || i12 >= this.f43740c) {
            throw new IndexOutOfBoundsException(androidx.emoji2.text.flatbuffer.d.a(i12, this.f43740c, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i12) {
        b(i12);
        return this.f43739b[i12];
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.List
    public final Object remove(int i12) {
        a();
        b(i12);
        Object[] objArr = this.f43739b;
        Object obj = objArr[i12];
        int i13 = this.f43740c;
        if (i12 < i13 - 1) {
            System.arraycopy(objArr, i12 + 1, objArr, i12, (i13 - i12) - 1);
        }
        this.f43740c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i12, Object obj) {
        a();
        b(i12);
        Object[] objArr = this.f43739b;
        Object obj2 = objArr[i12];
        objArr[i12] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43740c;
    }

    @Override // com.google.android.gms.internal.auth.v1
    public final /* bridge */ /* synthetic */ v1 zzd(int i12) {
        if (i12 >= this.f43740c) {
            return new u2(Arrays.copyOf(this.f43739b, i12), this.f43740c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i12 = this.f43740c;
        Object[] objArr = this.f43739b;
        if (i12 == objArr.length) {
            this.f43739b = Arrays.copyOf(objArr, ((i12 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f43739b;
        int i13 = this.f43740c;
        this.f43740c = i13 + 1;
        objArr2[i13] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
