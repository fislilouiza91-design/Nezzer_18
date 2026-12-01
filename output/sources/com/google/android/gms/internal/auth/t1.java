package com.google.android.gms.internal.auth;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t1 extends y0 implements RandomAccess, s2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f43726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f43727c;

    static {
        new t1(new int[0], 0, false);
    }

    public t1() {
        this(new int[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i12, Object obj) {
        int i13;
        int iIntValue = ((Integer) obj).intValue();
        a();
        if (i12 < 0 || i12 > (i13 = this.f43727c)) {
            throw new IndexOutOfBoundsException(androidx.emoji2.text.flatbuffer.d.a(i12, this.f43727c, "Index:", ", Size:"));
        }
        int[] iArr = this.f43726b;
        if (i13 < iArr.length) {
            System.arraycopy(iArr, i12, iArr, i12 + 1, i13 - i12);
        } else {
            int[] iArr2 = new int[com.alibaba.fastjson.serializer.b.a(i13, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i12);
            System.arraycopy(this.f43726b, i12, iArr2, i12 + 1, this.f43727c - i12);
            this.f43726b = iArr2;
        }
        this.f43726b[i12] = iIntValue;
        this.f43727c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = w1.f43746a;
        collection.getClass();
        if (!(collection instanceof t1)) {
            return super.addAll(collection);
        }
        t1 t1Var = (t1) collection;
        int i12 = t1Var.f43727c;
        if (i12 == 0) {
            return false;
        }
        int i13 = this.f43727c;
        if (Integer.MAX_VALUE - i13 < i12) {
            throw new OutOfMemoryError();
        }
        int i14 = i13 + i12;
        int[] iArr = this.f43726b;
        if (i14 > iArr.length) {
            this.f43726b = Arrays.copyOf(iArr, i14);
        }
        System.arraycopy(t1Var.f43726b, 0, this.f43726b, this.f43727c, t1Var.f43727c);
        this.f43727c = i14;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(int i12) {
        a();
        int i13 = this.f43727c;
        int[] iArr = this.f43726b;
        if (i13 == iArr.length) {
            int[] iArr2 = new int[com.alibaba.fastjson.serializer.b.a(i13, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i13);
            this.f43726b = iArr2;
        }
        int[] iArr3 = this.f43726b;
        int i14 = this.f43727c;
        this.f43727c = i14 + 1;
        iArr3[i14] = i12;
    }

    public final void c(int i12) {
        if (i12 < 0 || i12 >= this.f43727c) {
            throw new IndexOutOfBoundsException(androidx.emoji2.text.flatbuffer.d.a(i12, this.f43727c, "Index:", ", Size:"));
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
        if (!(obj instanceof t1)) {
            return super.equals(obj);
        }
        t1 t1Var = (t1) obj;
        if (this.f43727c != t1Var.f43727c) {
            return false;
        }
        int[] iArr = t1Var.f43726b;
        for (int i12 = 0; i12 < this.f43727c; i12++) {
            if (this.f43726b[i12] != iArr[i12]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i12) {
        c(i12);
        return Integer.valueOf(this.f43726b[i12]);
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i12 = 1;
        for (int i13 = 0; i13 < this.f43727c; i13++) {
            i12 = (i12 * 31) + this.f43726b[i13];
        }
        return i12;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i12 = this.f43727c;
        for (int i13 = 0; i13 < i12; i13++) {
            if (this.f43726b[i13] == iIntValue) {
                return i13;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i12) {
        a();
        c(i12);
        int[] iArr = this.f43726b;
        int i13 = iArr[i12];
        int i14 = this.f43727c;
        if (i12 < i14 - 1) {
            System.arraycopy(iArr, i12 + 1, iArr, i12, (i14 - i12) - 1);
        }
        this.f43727c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i13);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i12, int i13) {
        a();
        if (i13 < i12) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f43726b;
        System.arraycopy(iArr, i13, iArr, i12, this.f43727c - i13);
        this.f43727c -= i13 - i12;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i12, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        a();
        c(i12);
        int[] iArr = this.f43726b;
        int i13 = iArr[i12];
        iArr[i12] = iIntValue;
        return Integer.valueOf(i13);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43727c;
    }

    @Override // com.google.android.gms.internal.auth.v1
    public final /* bridge */ /* synthetic */ v1 zzd(int i12) {
        if (i12 >= this.f43727c) {
            return new t1(Arrays.copyOf(this.f43726b, i12), this.f43727c, true);
        }
        throw new IllegalArgumentException();
    }

    public t1(int[] iArr, int i12, boolean z12) {
        super(z12);
        this.f43726b = iArr;
        this.f43727c = i12;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        b(((Integer) obj).intValue());
        return true;
    }
}
