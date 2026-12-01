package com.google.android.gms.internal.auth;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h1 extends y0 implements RandomAccess, s2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f43651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f43652c;

    static {
        new h1(new double[0], 0, false);
    }

    public h1() {
        this(new double[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i12, Object obj) {
        int i13;
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        if (i12 < 0 || i12 > (i13 = this.f43652c)) {
            throw new IndexOutOfBoundsException(androidx.emoji2.text.flatbuffer.d.a(i12, this.f43652c, "Index:", ", Size:"));
        }
        double[] dArr = this.f43651b;
        if (i13 < dArr.length) {
            System.arraycopy(dArr, i12, dArr, i12 + 1, i13 - i12);
        } else {
            double[] dArr2 = new double[com.alibaba.fastjson.serializer.b.a(i13, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i12);
            System.arraycopy(this.f43651b, i12, dArr2, i12 + 1, this.f43652c - i12);
            this.f43651b = dArr2;
        }
        this.f43651b[i12] = dDoubleValue;
        this.f43652c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = w1.f43746a;
        collection.getClass();
        if (!(collection instanceof h1)) {
            return super.addAll(collection);
        }
        h1 h1Var = (h1) collection;
        int i12 = h1Var.f43652c;
        if (i12 == 0) {
            return false;
        }
        int i13 = this.f43652c;
        if (Integer.MAX_VALUE - i13 < i12) {
            throw new OutOfMemoryError();
        }
        int i14 = i13 + i12;
        double[] dArr = this.f43651b;
        if (i14 > dArr.length) {
            this.f43651b = Arrays.copyOf(dArr, i14);
        }
        System.arraycopy(h1Var.f43651b, 0, this.f43651b, this.f43652c, h1Var.f43652c);
        this.f43652c = i14;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(double d12) {
        a();
        int i12 = this.f43652c;
        double[] dArr = this.f43651b;
        if (i12 == dArr.length) {
            double[] dArr2 = new double[com.alibaba.fastjson.serializer.b.a(i12, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i12);
            this.f43651b = dArr2;
        }
        double[] dArr3 = this.f43651b;
        int i13 = this.f43652c;
        this.f43652c = i13 + 1;
        dArr3[i13] = d12;
    }

    public final void c(int i12) {
        if (i12 < 0 || i12 >= this.f43652c) {
            throw new IndexOutOfBoundsException(androidx.emoji2.text.flatbuffer.d.a(i12, this.f43652c, "Index:", ", Size:"));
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
        if (!(obj instanceof h1)) {
            return super.equals(obj);
        }
        h1 h1Var = (h1) obj;
        if (this.f43652c != h1Var.f43652c) {
            return false;
        }
        double[] dArr = h1Var.f43651b;
        for (int i12 = 0; i12 < this.f43652c; i12++) {
            if (Double.doubleToLongBits(this.f43651b[i12]) != Double.doubleToLongBits(dArr[i12])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i12) {
        c(i12);
        return Double.valueOf(this.f43651b[i12]);
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i12 = 1;
        for (int i13 = 0; i13 < this.f43652c; i13++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.f43651b[i13]);
            Charset charset = w1.f43746a;
            i12 = (i12 * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        }
        return i12;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i12 = this.f43652c;
        for (int i13 = 0; i13 < i12; i13++) {
            if (this.f43651b[i13] == dDoubleValue) {
                return i13;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i12) {
        a();
        c(i12);
        double[] dArr = this.f43651b;
        double d12 = dArr[i12];
        int i13 = this.f43652c;
        if (i12 < i13 - 1) {
            System.arraycopy(dArr, i12 + 1, dArr, i12, (i13 - i12) - 1);
        }
        this.f43652c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d12);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i12, int i13) {
        a();
        if (i13 < i12) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f43651b;
        System.arraycopy(dArr, i13, dArr, i12, this.f43652c - i13);
        this.f43652c -= i13 - i12;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i12, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        c(i12);
        double[] dArr = this.f43651b;
        double d12 = dArr[i12];
        dArr[i12] = dDoubleValue;
        return Double.valueOf(d12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43652c;
    }

    @Override // com.google.android.gms.internal.auth.v1
    public final /* bridge */ /* synthetic */ v1 zzd(int i12) {
        if (i12 >= this.f43652c) {
            return new h1(Arrays.copyOf(this.f43651b, i12), this.f43652c, true);
        }
        throw new IllegalArgumentException();
    }

    public h1(double[] dArr, int i12, boolean z12) {
        super(z12);
        this.f43651b = dArr;
        this.f43652c = i12;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        b(((Double) obj).doubleValue());
        return true;
    }
}
