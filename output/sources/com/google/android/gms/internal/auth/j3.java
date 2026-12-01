package com.google.android.gms.internal.auth;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j3 f43660e = new j3(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f43662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f43663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f43664d;

    public j3(int i12, int[] iArr, Object[] objArr, boolean z12) {
        this.f43661a = i12;
        this.f43662b = iArr;
        this.f43663c = objArr;
        this.f43664d = z12;
    }

    public static j3 a() {
        return new j3(0, new int[8], new Object[8], true);
    }

    public final void b(int i12, Object obj) {
        if (!this.f43664d) {
            throw new UnsupportedOperationException();
        }
        c(this.f43661a + 1);
        int[] iArr = this.f43662b;
        int i13 = this.f43661a;
        iArr[i13] = i12;
        this.f43663c[i13] = obj;
        this.f43661a = i13 + 1;
    }

    public final void c(int i12) {
        int[] iArr = this.f43662b;
        if (i12 > iArr.length) {
            int i13 = this.f43661a;
            int i14 = (i13 / 2) + i13;
            if (i14 >= i12) {
                i12 = i14;
            }
            if (i12 < 8) {
                i12 = 8;
            }
            this.f43662b = Arrays.copyOf(iArr, i12);
            this.f43663c = Arrays.copyOf(this.f43663c, i12);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j3)) {
            return false;
        }
        j3 j3Var = (j3) obj;
        int i12 = this.f43661a;
        if (i12 == j3Var.f43661a) {
            int[] iArr = this.f43662b;
            int[] iArr2 = j3Var.f43662b;
            for (int i13 = 0; i13 < i12; i13++) {
                if (iArr[i13] == iArr2[i13]) {
                }
            }
            Object[] objArr = this.f43663c;
            Object[] objArr2 = j3Var.f43663c;
            int i14 = this.f43661a;
            for (int i15 = 0; i15 < i14; i15++) {
                if (objArr[i15].equals(objArr2[i15])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i12 = this.f43661a;
        int i13 = i12 + 527;
        int[] iArr = this.f43662b;
        int iHashCode = 17;
        int i14 = 17;
        for (int i15 = 0; i15 < i12; i15++) {
            i14 = (i14 * 31) + iArr[i15];
        }
        int i16 = (i13 * 31) + i14;
        Object[] objArr = this.f43663c;
        int i17 = this.f43661a;
        for (int i18 = 0; i18 < i17; i18++) {
            iHashCode = (iHashCode * 31) + objArr[i18].hashCode();
        }
        return (i16 * 31) + iHashCode;
    }

    public j3() {
        this(0, new int[8], new Object[8], true);
    }
}
