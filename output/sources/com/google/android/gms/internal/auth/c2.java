package com.google.android.gms.internal.auth;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c2 extends y0 implements RandomAccess, s2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f43612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f43613c;

    static {
        new c2(new long[0], 0, false);
    }

    public c2() {
        this(new long[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i12, Object obj) {
        int i13;
        long jLongValue = ((Long) obj).longValue();
        a();
        if (i12 < 0 || i12 > (i13 = this.f43613c)) {
            throw new IndexOutOfBoundsException(androidx.emoji2.text.flatbuffer.d.a(i12, this.f43613c, "Index:", ", Size:"));
        }
        long[] jArr = this.f43612b;
        if (i13 < jArr.length) {
            System.arraycopy(jArr, i12, jArr, i12 + 1, i13 - i12);
        } else {
            long[] jArr2 = new long[com.alibaba.fastjson.serializer.b.a(i13, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i12);
            System.arraycopy(this.f43612b, i12, jArr2, i12 + 1, this.f43613c - i12);
            this.f43612b = jArr2;
        }
        this.f43612b[i12] = jLongValue;
        this.f43613c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = w1.f43746a;
        collection.getClass();
        if (!(collection instanceof c2)) {
            return super.addAll(collection);
        }
        c2 c2Var = (c2) collection;
        int i12 = c2Var.f43613c;
        if (i12 == 0) {
            return false;
        }
        int i13 = this.f43613c;
        if (Integer.MAX_VALUE - i13 < i12) {
            throw new OutOfMemoryError();
        }
        int i14 = i13 + i12;
        long[] jArr = this.f43612b;
        if (i14 > jArr.length) {
            this.f43612b = Arrays.copyOf(jArr, i14);
        }
        System.arraycopy(c2Var.f43612b, 0, this.f43612b, this.f43613c, c2Var.f43613c);
        this.f43613c = i14;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(long j12) {
        a();
        int i12 = this.f43613c;
        long[] jArr = this.f43612b;
        if (i12 == jArr.length) {
            long[] jArr2 = new long[com.alibaba.fastjson.serializer.b.a(i12, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i12);
            this.f43612b = jArr2;
        }
        long[] jArr3 = this.f43612b;
        int i13 = this.f43613c;
        this.f43613c = i13 + 1;
        jArr3[i13] = j12;
    }

    public final void c(int i12) {
        if (i12 < 0 || i12 >= this.f43613c) {
            throw new IndexOutOfBoundsException(androidx.emoji2.text.flatbuffer.d.a(i12, this.f43613c, "Index:", ", Size:"));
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
        if (!(obj instanceof c2)) {
            return super.equals(obj);
        }
        c2 c2Var = (c2) obj;
        if (this.f43613c != c2Var.f43613c) {
            return false;
        }
        long[] jArr = c2Var.f43612b;
        for (int i12 = 0; i12 < this.f43613c; i12++) {
            if (this.f43612b[i12] != jArr[i12]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i12) {
        c(i12);
        return Long.valueOf(this.f43612b[i12]);
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i12 = 1;
        for (int i13 = 0; i13 < this.f43613c; i13++) {
            long j12 = this.f43612b[i13];
            Charset charset = w1.f43746a;
            i12 = (i12 * 31) + ((int) (j12 ^ (j12 >>> 32)));
        }
        return i12;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i12 = this.f43613c;
        for (int i13 = 0; i13 < i12; i13++) {
            if (this.f43612b[i13] == jLongValue) {
                return i13;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i12) {
        a();
        c(i12);
        long[] jArr = this.f43612b;
        long j12 = jArr[i12];
        int i13 = this.f43613c;
        if (i12 < i13 - 1) {
            System.arraycopy(jArr, i12 + 1, jArr, i12, (i13 - i12) - 1);
        }
        this.f43613c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j12);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i12, int i13) {
        a();
        if (i13 < i12) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f43612b;
        System.arraycopy(jArr, i13, jArr, i12, this.f43613c - i13);
        this.f43613c -= i13 - i12;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i12, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        a();
        c(i12);
        long[] jArr = this.f43612b;
        long j12 = jArr[i12];
        jArr[i12] = jLongValue;
        return Long.valueOf(j12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43613c;
    }

    @Override // com.google.android.gms.internal.auth.v1
    public final /* bridge */ /* synthetic */ v1 zzd(int i12) {
        if (i12 >= this.f43613c) {
            return new c2(Arrays.copyOf(this.f43612b, i12), this.f43613c, true);
        }
        throw new IllegalArgumentException();
    }

    public c2(long[] jArr, int i12, boolean z12) {
        super(z12);
        this.f43612b = jArr;
        this.f43613c = i12;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        b(((Long) obj).longValue());
        return true;
    }
}
