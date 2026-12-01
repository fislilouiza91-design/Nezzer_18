package com.google.android.gms.internal.auth;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c1 extends y0 implements RandomAccess, s2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f43610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f43611c;

    static {
        new c1(new boolean[0], 0, false);
    }

    public c1() {
        this(new boolean[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i12, Object obj) {
        int i13;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        if (i12 < 0 || i12 > (i13 = this.f43611c)) {
            throw new IndexOutOfBoundsException(androidx.emoji2.text.flatbuffer.d.a(i12, this.f43611c, "Index:", ", Size:"));
        }
        boolean[] zArr = this.f43610b;
        if (i13 < zArr.length) {
            System.arraycopy(zArr, i12, zArr, i12 + 1, i13 - i12);
        } else {
            boolean[] zArr2 = new boolean[com.alibaba.fastjson.serializer.b.a(i13, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i12);
            System.arraycopy(this.f43610b, i12, zArr2, i12 + 1, this.f43611c - i12);
            this.f43610b = zArr2;
        }
        this.f43610b[i12] = zBooleanValue;
        this.f43611c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = w1.f43746a;
        collection.getClass();
        if (!(collection instanceof c1)) {
            return super.addAll(collection);
        }
        c1 c1Var = (c1) collection;
        int i12 = c1Var.f43611c;
        if (i12 == 0) {
            return false;
        }
        int i13 = this.f43611c;
        if (Integer.MAX_VALUE - i13 < i12) {
            throw new OutOfMemoryError();
        }
        int i14 = i13 + i12;
        boolean[] zArr = this.f43610b;
        if (i14 > zArr.length) {
            this.f43610b = Arrays.copyOf(zArr, i14);
        }
        System.arraycopy(c1Var.f43610b, 0, this.f43610b, this.f43611c, c1Var.f43611c);
        this.f43611c = i14;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(boolean z12) {
        a();
        int i12 = this.f43611c;
        boolean[] zArr = this.f43610b;
        if (i12 == zArr.length) {
            boolean[] zArr2 = new boolean[com.alibaba.fastjson.serializer.b.a(i12, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i12);
            this.f43610b = zArr2;
        }
        boolean[] zArr3 = this.f43610b;
        int i13 = this.f43611c;
        this.f43611c = i13 + 1;
        zArr3[i13] = z12;
    }

    public final void c(int i12) {
        if (i12 < 0 || i12 >= this.f43611c) {
            throw new IndexOutOfBoundsException(androidx.emoji2.text.flatbuffer.d.a(i12, this.f43611c, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return super.equals(obj);
        }
        c1 c1Var = (c1) obj;
        if (this.f43611c != c1Var.f43611c) {
            return false;
        }
        boolean[] zArr = c1Var.f43610b;
        for (int i12 = 0; i12 < this.f43611c; i12++) {
            if (this.f43610b[i12] != zArr[i12]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i12) {
        c(i12);
        return Boolean.valueOf(this.f43610b[i12]);
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i12 = 1;
        for (int i13 = 0; i13 < this.f43611c; i13++) {
            int i14 = i12 * 31;
            boolean z12 = this.f43610b[i13];
            Charset charset = w1.f43746a;
            i12 = i14 + (z12 ? 1231 : 1237);
        }
        return i12;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i12 = this.f43611c;
        for (int i13 = 0; i13 < i12; i13++) {
            if (this.f43610b[i13] == zBooleanValue) {
                return i13;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i12) {
        a();
        c(i12);
        boolean[] zArr = this.f43610b;
        boolean z12 = zArr[i12];
        int i13 = this.f43611c;
        if (i12 < i13 - 1) {
            System.arraycopy(zArr, i12 + 1, zArr, i12, (i13 - i12) - 1);
        }
        this.f43611c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z12);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i12, int i13) {
        a();
        if (i13 < i12) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f43610b;
        System.arraycopy(zArr, i13, zArr, i12, this.f43611c - i13);
        this.f43611c -= i13 - i12;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i12, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        c(i12);
        boolean[] zArr = this.f43610b;
        boolean z12 = zArr[i12];
        zArr[i12] = zBooleanValue;
        return Boolean.valueOf(z12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43611c;
    }

    @Override // com.google.android.gms.internal.auth.v1
    public final /* bridge */ /* synthetic */ v1 zzd(int i12) {
        if (i12 >= this.f43611c) {
            return new c1(Arrays.copyOf(this.f43610b, i12), this.f43611c, true);
        }
        throw new IllegalArgumentException();
    }

    public c1(boolean[] zArr, int i12, boolean z12) {
        super(z12);
        this.f43610b = zArr;
        this.f43611c = i12;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        b(((Boolean) obj).booleanValue());
        return true;
    }
}
