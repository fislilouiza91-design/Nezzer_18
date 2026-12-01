package com.alibaba.aliexpress.masonry.touchtrace;

import android.util.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7861a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f7866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f7867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f7868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f7869i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f7870j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7871k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7873m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f7862b = new float[512];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f7863c = new float[512];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f7864d = new int[512];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7872l = true;

    public static String c(float f10, float f11, int i10) {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(Math.round(f10));
        sb2.append(",");
        sb2.append(Math.round(f11));
        sb2.append(",");
        return com.alibaba.fastjson.serializer.b.c(i10, ")", sb2);
    }

    public final void a(float f10, float f11, long j10) {
        float f12 = f10 - this.f7868h;
        float f13 = f11 - this.f7869i;
        float f14 = (f13 * f13) + (f12 * f12);
        if (f14 > this.f7870j) {
            this.f7870j = f14;
        }
        int i10 = (int) (j10 - this.f7866f);
        int i11 = this.f7865e;
        int[] iArr = this.f7864d;
        if (i11 > 1 && iArr[i11 - 1] >= i10) {
            if (Log.isLoggable("TouchTraceLog", 2)) {
                StringBuilder sb2 = new StringBuilder("drop POP ");
                sb2.append(iArr[this.f7865e - 1] == i10 ? "EQUAL" : "BACKWARD");
                sb2.append(" prev=");
                sb2.append(d(this.f7865e - 2));
                sb2.append(" popped=");
                sb2.append(d(this.f7865e - 1));
                sb2.append(" incoming=");
                sb2.append(c(f10, f11, i10));
                k.a.b("TouchTraceGesture", sb2.toString());
            }
            this.f7865e--;
            this.f7873m++;
        }
        int i12 = this.f7865e;
        if (i12 > 0 && i10 <= iArr[i12 - 1]) {
            if (Log.isLoggable("TouchTraceLog", 2)) {
                StringBuilder sb3 = new StringBuilder("drop DROP ");
                sb3.append(iArr[this.f7865e - 1] == i10 ? "EQUAL" : "BACKWARD");
                sb3.append(" prev=");
                sb3.append(d(this.f7865e - 1));
                sb3.append(" dropped=");
                sb3.append(c(f10, f11, i10));
                k.a.b("TouchTraceGesture", sb3.toString());
            }
            this.f7873m++;
            return;
        }
        float[] fArr = this.f7863c;
        float[] fArr2 = this.f7862b;
        if (i12 == 512) {
            int i13 = 1;
            for (int i14 = 2; i14 < this.f7865e; i14 += 2) {
                fArr2[i13] = fArr2[i14];
                fArr[i13] = fArr[i14];
                iArr[i13] = iArr[i14];
                i13++;
            }
            this.f7865e = i13;
        }
        int i15 = this.f7865e;
        fArr2[i15] = f10;
        fArr[i15] = f11;
        iArr[i15] = i10;
        this.f7865e = i15 + 1;
    }

    public final String b(int[] iArr, int i10) {
        StringBuilder sb2 = new StringBuilder(i10 * 16);
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append('|');
            }
            int i12 = iArr[i11];
            sb2.append(Math.round(this.f7862b[i12]));
            sb2.append(',');
            sb2.append(Math.round(this.f7863c[i12]));
            sb2.append(',');
            sb2.append(this.f7864d[i12]);
        }
        return sb2.toString();
    }

    public final String d(int i10) {
        return (i10 < 0 || i10 >= this.f7865e) ? "-" : c(this.f7862b[i10], this.f7863c[i10], this.f7864d[i10]);
    }
}
