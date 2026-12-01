package com.alibaba.aliexpress.masonry.touchtrace;

import android.util.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9968a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9976i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9977j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9978k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9980m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f9969b = new float[512];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f9970c = new float[512];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f9971d = new int[512];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f9979l = true;

    public static String c(float f12, float f13, int i12) {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(Math.round(f12));
        sb2.append(",");
        sb2.append(Math.round(f13));
        sb2.append(",");
        return com.alibaba.fastjson.serializer.b.c(i12, ")", sb2);
    }

    public final void a(float f12, float f13, long j12) {
        float f14 = f12 - this.f9975h;
        float f15 = f13 - this.f9976i;
        float f16 = (f15 * f15) + (f14 * f14);
        if (f16 > this.f9977j) {
            this.f9977j = f16;
        }
        int i12 = (int) (j12 - this.f9973f);
        int i13 = this.f9972e;
        int[] iArr = this.f9971d;
        if (i13 > 1 && iArr[i13 - 1] >= i12) {
            if (Log.isLoggable("TouchTraceLog", 2)) {
                StringBuilder sb2 = new StringBuilder("drop POP ");
                sb2.append(iArr[this.f9972e - 1] == i12 ? "EQUAL" : "BACKWARD");
                sb2.append(" prev=");
                sb2.append(d(this.f9972e - 2));
                sb2.append(" popped=");
                sb2.append(d(this.f9972e - 1));
                sb2.append(" incoming=");
                sb2.append(c(f12, f13, i12));
                k.a.b("TouchTraceGesture", sb2.toString());
            }
            this.f9972e--;
            this.f9980m++;
        }
        int i14 = this.f9972e;
        if (i14 > 0 && i12 <= iArr[i14 - 1]) {
            if (Log.isLoggable("TouchTraceLog", 2)) {
                StringBuilder sb3 = new StringBuilder("drop DROP ");
                sb3.append(iArr[this.f9972e - 1] == i12 ? "EQUAL" : "BACKWARD");
                sb3.append(" prev=");
                sb3.append(d(this.f9972e - 1));
                sb3.append(" dropped=");
                sb3.append(c(f12, f13, i12));
                k.a.b("TouchTraceGesture", sb3.toString());
            }
            this.f9980m++;
            return;
        }
        float[] fArr = this.f9970c;
        float[] fArr2 = this.f9969b;
        if (i14 == 512) {
            int i15 = 1;
            for (int i16 = 2; i16 < this.f9972e; i16 += 2) {
                fArr2[i15] = fArr2[i16];
                fArr[i15] = fArr[i16];
                iArr[i15] = iArr[i16];
                i15++;
            }
            this.f9972e = i15;
        }
        int i17 = this.f9972e;
        fArr2[i17] = f12;
        fArr[i17] = f13;
        iArr[i17] = i12;
        this.f9972e = i17 + 1;
    }

    public final String b(int[] iArr, int i12) {
        StringBuilder sb2 = new StringBuilder(i12 * 16);
        for (int i13 = 0; i13 < i12; i13++) {
            if (i13 > 0) {
                sb2.append('|');
            }
            int i14 = iArr[i13];
            sb2.append(Math.round(this.f9969b[i14]));
            sb2.append(',');
            sb2.append(Math.round(this.f9970c[i14]));
            sb2.append(',');
            sb2.append(this.f9971d[i14]);
        }
        return sb2.toString();
    }

    public final String d(int i12) {
        return (i12 < 0 || i12 >= this.f9972e) ? "-" : c(this.f9969b[i12], this.f9970c[i12], this.f9971d[i12]);
    }
}
