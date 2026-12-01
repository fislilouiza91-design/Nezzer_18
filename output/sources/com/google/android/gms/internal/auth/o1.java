package com.google.android.gms.internal.auth;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o1 extends y0 implements RandomAccess, s2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f43676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f43677c;

    static {
        new o1(new float[0], 0, false);
    }

    public o1() {
        this(new float[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i12, Object obj) {
        int i13;
        float fFloatValue = ((Float) obj).floatValue();
        a();
        if (i12 < 0 || i12 > (i13 = this.f43677c)) {
            throw new IndexOutOfBoundsException(androidx.emoji2.text.flatbuffer.d.a(i12, this.f43677c, "Index:", ", Size:"));
        }
        float[] fArr = this.f43676b;
        if (i13 < fArr.length) {
            System.arraycopy(fArr, i12, fArr, i12 + 1, i13 - i12);
        } else {
            float[] fArr2 = new float[com.alibaba.fastjson.serializer.b.a(i13, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i12);
            System.arraycopy(this.f43676b, i12, fArr2, i12 + 1, this.f43677c - i12);
            this.f43676b = fArr2;
        }
        this.f43676b[i12] = fFloatValue;
        this.f43677c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = w1.f43746a;
        collection.getClass();
        if (!(collection instanceof o1)) {
            return super.addAll(collection);
        }
        o1 o1Var = (o1) collection;
        int i12 = o1Var.f43677c;
        if (i12 == 0) {
            return false;
        }
        int i13 = this.f43677c;
        if (Integer.MAX_VALUE - i13 < i12) {
            throw new OutOfMemoryError();
        }
        int i14 = i13 + i12;
        float[] fArr = this.f43676b;
        if (i14 > fArr.length) {
            this.f43676b = Arrays.copyOf(fArr, i14);
        }
        System.arraycopy(o1Var.f43676b, 0, this.f43676b, this.f43677c, o1Var.f43677c);
        this.f43677c = i14;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(float f12) {
        a();
        int i12 = this.f43677c;
        float[] fArr = this.f43676b;
        if (i12 == fArr.length) {
            float[] fArr2 = new float[com.alibaba.fastjson.serializer.b.a(i12, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i12);
            this.f43676b = fArr2;
        }
        float[] fArr3 = this.f43676b;
        int i13 = this.f43677c;
        this.f43677c = i13 + 1;
        fArr3[i13] = f12;
    }

    public final void c(int i12) {
        if (i12 < 0 || i12 >= this.f43677c) {
            throw new IndexOutOfBoundsException(androidx.emoji2.text.flatbuffer.d.a(i12, this.f43677c, "Index:", ", Size:"));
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
        if (!(obj instanceof o1)) {
            return super.equals(obj);
        }
        o1 o1Var = (o1) obj;
        if (this.f43677c != o1Var.f43677c) {
            return false;
        }
        float[] fArr = o1Var.f43676b;
        for (int i12 = 0; i12 < this.f43677c; i12++) {
            if (Float.floatToIntBits(this.f43676b[i12]) != Float.floatToIntBits(fArr[i12])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i12) {
        c(i12);
        return Float.valueOf(this.f43676b[i12]);
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i12 = 0; i12 < this.f43677c; i12++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f43676b[i12]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i12 = this.f43677c;
        for (int i13 = 0; i13 < i12; i13++) {
            if (this.f43676b[i13] == fFloatValue) {
                return i13;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i12) {
        a();
        c(i12);
        float[] fArr = this.f43676b;
        float f12 = fArr[i12];
        int i13 = this.f43677c;
        if (i12 < i13 - 1) {
            System.arraycopy(fArr, i12 + 1, fArr, i12, (i13 - i12) - 1);
        }
        this.f43677c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f12);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i12, int i13) {
        a();
        if (i13 < i12) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f43676b;
        System.arraycopy(fArr, i13, fArr, i12, this.f43677c - i13);
        this.f43677c -= i13 - i12;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i12, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        a();
        c(i12);
        float[] fArr = this.f43676b;
        float f12 = fArr[i12];
        fArr[i12] = fFloatValue;
        return Float.valueOf(f12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43677c;
    }

    @Override // com.google.android.gms.internal.auth.v1
    public final /* bridge */ /* synthetic */ v1 zzd(int i12) {
        if (i12 >= this.f43677c) {
            return new o1(Arrays.copyOf(this.f43676b, i12), this.f43677c, true);
        }
        throw new IllegalArgumentException();
    }

    public o1(float[] fArr, int i12, boolean z12) {
        super(z12);
        this.f43676b = fArr;
        this.f43677c = i12;
    }

    @Override // com.google.android.gms.internal.auth.y0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        b(((Float) obj).floatValue());
        return true;
    }
}
