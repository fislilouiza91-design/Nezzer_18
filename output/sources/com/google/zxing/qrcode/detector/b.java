package com.google.zxing.qrcode.detector;

import com.google.zxing.i;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hl1.b f46689a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f46692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f46693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f46694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f46695g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f46697i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f46690b = new ArrayList(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f46696h = new int[3];

    public b(hl1.b bVar, int i12, int i13, int i14, int i15, float f12, i iVar) {
        this.f46689a = bVar;
        this.f46691c = i12;
        this.f46692d = i13;
        this.f46693e = i14;
        this.f46694f = i15;
        this.f46695g = f12;
        this.f46697i = iVar;
    }

    public final boolean a(int[] iArr) {
        float f12 = this.f46695g;
        float f13 = f12 / 2.0f;
        for (int i12 = 0; i12 < 3; i12++) {
            if (Math.abs(f12 - iArr[i12]) >= f13) {
                return false;
            }
        }
        return true;
    }

    public final a b(int i12, int i13, int[] iArr) {
        int i14 = iArr[0];
        int i15 = iArr[1];
        int i16 = iArr[2];
        int i17 = i14 + i15 + i16;
        float f12 = (i13 - i16) - (i15 / 2.0f);
        int i18 = (int) f12;
        int i19 = i15 * 2;
        hl1.b bVar = this.f46689a;
        int i22 = bVar.f55075b;
        int[] iArr2 = this.f46696h;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        int i23 = i12;
        while (i23 >= 0 && bVar.b(i18, i23)) {
            int i24 = iArr2[1];
            if (i24 > i19) {
                break;
            }
            iArr2[1] = i24 + 1;
            i23--;
        }
        float f13 = Float.NaN;
        if (i23 >= 0 && iArr2[1] <= i19) {
            while (i23 >= 0 && !bVar.b(i18, i23)) {
                int i25 = iArr2[0];
                if (i25 > i19) {
                    break;
                }
                iArr2[0] = i25 + 1;
                i23--;
            }
            if (iArr2[0] <= i19) {
                int i26 = i12 + 1;
                while (i26 < i22 && bVar.b(i18, i26)) {
                    int i27 = iArr2[1];
                    if (i27 > i19) {
                        break;
                    }
                    iArr2[1] = i27 + 1;
                    i26++;
                }
                if (i26 != i22 && iArr2[1] <= i19) {
                    while (i26 < i22 && !bVar.b(i18, i26)) {
                        int i28 = iArr2[2];
                        if (i28 > i19) {
                            break;
                        }
                        iArr2[2] = i28 + 1;
                        i26++;
                    }
                    int i29 = iArr2[2];
                    if (i29 <= i19 && Math.abs(((iArr2[0] + iArr2[1]) + i29) - i17) * 5 < i17 * 2 && a(iArr2)) {
                        f13 = (i26 - iArr2[2]) - (iArr2[1] / 2.0f);
                    }
                }
            }
        }
        if (Float.isNaN(f13)) {
            return null;
        }
        float f14 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        ArrayList<a> arrayList = this.f46690b;
        for (a aVar : arrayList) {
            if (Math.abs(f13 - aVar.f46640b) <= f14) {
                float f15 = aVar.f46639a;
                if (Math.abs(f12 - f15) <= f14) {
                    float f16 = aVar.f46688c;
                    float fAbs = Math.abs(f14 - f16);
                    if (fAbs <= 1.0f || fAbs <= f16) {
                        return new a((f15 + f12) / 2.0f, (aVar.f46640b + f13) / 2.0f, (f16 + f14) / 2.0f);
                    }
                } else {
                    continue;
                }
            }
        }
        arrayList.add(new a(f12, f13, f14));
        i iVar = this.f46697i;
        if (iVar == null) {
            return null;
        }
        iVar.a();
        return null;
    }
}
