package com.google.zxing.qrcode.detector;

import com.google.zxing.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class FinderPatternFinder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hl1.b f46683a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f46685c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f46687e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f46684b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f46686d = new int[5];

    public static final class CenterComparator implements Serializable, Comparator<d> {
        private final float average;

        @Override // java.util.Comparator
        public int compare(d dVar, d dVar2) {
            int iCompare = Integer.compare(dVar2.f46701d, dVar.f46701d);
            if (iCompare != 0) {
                return iCompare;
            }
            return Float.compare(Math.abs(dVar.f46700c - this.average), Math.abs(dVar2.f46700c - this.average));
        }

        private CenterComparator(float f12) {
            this.average = f12;
        }
    }

    public static final class FurthestFromAverageComparator implements Serializable, Comparator<d> {
        private final float average;

        @Override // java.util.Comparator
        public int compare(d dVar, d dVar2) {
            return Float.compare(Math.abs(dVar2.f46700c - this.average), Math.abs(dVar.f46700c - this.average));
        }

        private FurthestFromAverageComparator(float f12) {
            this.average = f12;
        }
    }

    public FinderPatternFinder(hl1.b bVar, i iVar) {
        this.f46683a = bVar;
        this.f46687e = iVar;
    }

    public static float a(int[] iArr, int i12) {
        return ((i12 - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static void b(int[] iArr) {
        for (int i12 = 0; i12 < iArr.length; i12++) {
            iArr[i12] = 0;
        }
    }

    public static boolean c(int[] iArr) {
        int i12 = 0;
        for (int i13 = 0; i13 < 5; i13++) {
            int i14 = iArr[i13];
            if (i14 == 0) {
                return false;
            }
            i12 += i14;
        }
        if (i12 < 7) {
            return false;
        }
        float f12 = i12 / 7.0f;
        float f13 = f12 / 2.0f;
        return Math.abs(f12 - ((float) iArr[0])) < f13 && Math.abs(f12 - ((float) iArr[1])) < f13 && Math.abs((f12 * 3.0f) - ((float) iArr[2])) < 3.0f * f13 && Math.abs(f12 - ((float) iArr[3])) < f13 && Math.abs(f12 - ((float) iArr[4])) < f13;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final boolean d(int i12, int i13, int[] iArr) {
        boolean z12;
        float fA;
        ?? r16;
        char c12;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iA = (int) a(iArr, i13);
        int i19 = iArr[2];
        hl1.b bVar = this.f46683a;
        int i22 = bVar.f55075b;
        int[] iArr2 = this.f46686d;
        b(iArr2);
        int i23 = i12;
        while (i23 >= 0 && bVar.b(iA, i23)) {
            iArr2[2] = iArr2[2] + 1;
            i23--;
        }
        float fA2 = Float.NaN;
        if (i23 < 0) {
            fA = Float.NaN;
            r16 = 0;
        } else {
            while (true) {
                if (i23 < 0 || bVar.b(iA, i23)) {
                    z12 = false;
                    break;
                }
                z12 = false;
                int i24 = iArr2[1];
                if (i24 > i19) {
                    break;
                }
                iArr2[1] = i24 + 1;
                i23--;
            }
            if (i23 < 0 || iArr2[1] > i19) {
                fA = Float.NaN;
                r16 = z12;
            } else {
                while (i23 >= 0 && bVar.b(iA, i23)) {
                    int i25 = iArr2[z12 ? 1 : 0];
                    if (i25 > i19) {
                        break;
                    }
                    iArr2[z12 ? 1 : 0] = i25 + 1;
                    i23--;
                }
                if (iArr2[z12 ? 1 : 0] > i19) {
                    fA = Float.NaN;
                    r16 = z12;
                } else {
                    int i26 = i12 + 1;
                    while (i26 < i22 && bVar.b(iA, i26)) {
                        iArr2[2] = iArr2[2] + 1;
                        i26++;
                    }
                    if (i26 == i22) {
                        fA = Float.NaN;
                        r16 = z12;
                    } else {
                        while (i26 < i22 && !bVar.b(iA, i26)) {
                            int i27 = iArr2[3];
                            if (i27 >= i19) {
                                break;
                            }
                            iArr2[3] = i27 + 1;
                            i26++;
                        }
                        if (i26 == i22 || iArr2[3] >= i19) {
                            fA = Float.NaN;
                            r16 = z12;
                        } else {
                            while (i26 < i22 && bVar.b(iA, i26)) {
                                int i28 = iArr2[4];
                                if (i28 >= i19) {
                                    break;
                                }
                                iArr2[4] = i28 + 1;
                                i26++;
                            }
                            int i29 = iArr2[4];
                            if (i29 < i19 && Math.abs(((((iArr2[z12 ? 1 : 0] + iArr2[1]) + iArr2[2]) + iArr2[3]) + i29) - i18) * 5 < i18 * 2 && c(iArr2)) {
                                fA = a(iArr2, i26);
                                r16 = z12;
                            } else {
                                fA = Float.NaN;
                                r16 = z12;
                            }
                        }
                    }
                }
            }
        }
        if (!Float.isNaN(fA)) {
            int i32 = (int) fA;
            int i33 = iArr[2];
            b(iArr2);
            int i34 = iA;
            while (i34 >= 0 && bVar.b(i34, i32)) {
                iArr2[2] = iArr2[2] + 1;
                i34--;
            }
            int i35 = bVar.f55074a;
            if (i34 < 0) {
                c12 = 2;
            } else {
                while (true) {
                    if (i34 < 0 || bVar.b(i34, i32)) {
                        c12 = 2;
                        break;
                    }
                    c12 = 2;
                    int i36 = iArr2[1];
                    if (i36 > i33) {
                        break;
                    }
                    iArr2[1] = i36 + 1;
                    i34--;
                }
                if (i34 >= 0 && iArr2[1] <= i33) {
                    while (i34 >= 0 && bVar.b(i34, i32)) {
                        int i37 = iArr2[r16];
                        if (i37 > i33) {
                            break;
                        }
                        iArr2[r16] = i37 + 1;
                        i34--;
                    }
                    if (iArr2[r16] <= i33) {
                        int i38 = iA + 1;
                        while (i38 < i35 && bVar.b(i38, i32)) {
                            iArr2[c12] = iArr2[c12] + 1;
                            i38++;
                        }
                        if (i38 != i35) {
                            while (i38 < i35 && !bVar.b(i38, i32)) {
                                int i39 = iArr2[3];
                                if (i39 >= i33) {
                                    break;
                                }
                                iArr2[3] = i39 + 1;
                                i38++;
                            }
                            if (i38 != i35 && iArr2[3] < i33) {
                                while (i38 < i35 && bVar.b(i38, i32)) {
                                    int i42 = iArr2[4];
                                    if (i42 >= i33) {
                                        break;
                                    }
                                    iArr2[4] = i42 + 1;
                                    i38++;
                                }
                                int i43 = iArr2[4];
                                if (i43 < i33 && Math.abs(((((iArr2[r16] + iArr2[1]) + iArr2[c12]) + iArr2[3]) + i43) - i18) * 5 < i18 && c(iArr2)) {
                                    fA2 = a(iArr2, i38);
                                }
                            }
                        }
                    }
                }
            }
            if (!Float.isNaN(fA2)) {
                int i44 = (int) fA2;
                b(iArr2);
                int i45 = 0;
                while (i32 >= i45 && i44 >= i45 && bVar.b(i44 - i45, i32 - i45)) {
                    iArr2[c12] = iArr2[c12] + 1;
                    i45++;
                }
                if (iArr2[c12] != 0) {
                    while (i32 >= i45 && i44 >= i45 && !bVar.b(i44 - i45, i32 - i45)) {
                        iArr2[1] = iArr2[1] + 1;
                        i45++;
                    }
                    if (iArr2[1] != 0) {
                        while (i32 >= i45 && i44 >= i45 && bVar.b(i44 - i45, i32 - i45)) {
                            iArr2[r16] = iArr2[r16] + 1;
                            i45++;
                        }
                        if (iArr2[r16] != 0) {
                            int i46 = 1;
                            while (true) {
                                int i47 = i32 + i46;
                                i14 = bVar.f55075b;
                                if (i47 >= i14 || (i17 = i44 + i46) >= i35 || !bVar.b(i17, i47)) {
                                    break;
                                }
                                iArr2[c12] = iArr2[c12] + 1;
                                i46++;
                            }
                            while (true) {
                                int i48 = i32 + i46;
                                if (i48 >= i14 || (i16 = i44 + i46) >= i35 || bVar.b(i16, i48)) {
                                    break;
                                }
                                iArr2[3] = iArr2[3] + 1;
                                i46++;
                            }
                            if (iArr2[3] != 0) {
                                while (true) {
                                    int i49 = i32 + i46;
                                    if (i49 >= i14 || (i15 = i44 + i46) >= i35 || !bVar.b(i15, i49)) {
                                        break;
                                    }
                                    iArr2[4] = iArr2[4] + 1;
                                    i46++;
                                }
                                if (iArr2[4] != 0) {
                                    int i51 = 0;
                                    for (int i52 = 0; i52 < 5; i52++) {
                                        int i53 = iArr2[i52];
                                        if (i53 != 0) {
                                            i51 += i53;
                                        }
                                    }
                                    if (i51 >= 7) {
                                        float f12 = i51 / 7.0f;
                                        float f13 = f12 / 1.333f;
                                        if (Math.abs(f12 - iArr2[r16]) < f13 && Math.abs(f12 - iArr2[1]) < f13 && Math.abs((f12 * 3.0f) - iArr2[c12]) < 3.0f * f13 && Math.abs(f12 - iArr2[3]) < f13 && Math.abs(f12 - iArr2[4]) < f13) {
                                            float f14 = i18 / 7.0f;
                                            int i54 = 0;
                                            while (true) {
                                                ArrayList arrayList = this.f46684b;
                                                if (i54 >= arrayList.size()) {
                                                    arrayList.add(new d(fA2, fA, f14, 1));
                                                    i iVar = this.f46687e;
                                                    if (iVar != null) {
                                                        iVar.a();
                                                    }
                                                    return true;
                                                }
                                                d dVar = (d) arrayList.get(i54);
                                                if (Math.abs(fA - dVar.f46640b) <= f14) {
                                                    float f15 = dVar.f46639a;
                                                    if (Math.abs(fA2 - f15) <= f14) {
                                                        float f16 = dVar.f46700c;
                                                        float fAbs = Math.abs(f14 - f16);
                                                        if (fAbs <= 1.0f || fAbs <= f16) {
                                                            int i55 = dVar.f46701d;
                                                            int i56 = i55 + 1;
                                                            float f17 = i55;
                                                            float f18 = i56;
                                                            arrayList.set(i54, new d(((f15 * f17) + fA2) / f18, ((dVar.f46640b * f17) + fA) / f18, ((f17 * f16) + f14) / f18, i56));
                                                            return true;
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                                i54++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return r16;
    }

    public final boolean e() {
        ArrayList<d> arrayList = this.f46684b;
        int size = arrayList.size();
        float fAbs = 0.0f;
        int i12 = 0;
        float f12 = 0.0f;
        for (d dVar : arrayList) {
            if (dVar.f46701d >= 2) {
                i12++;
                f12 += dVar.f46700c;
            }
        }
        if (i12 >= 3) {
            float f13 = f12 / size;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                fAbs += Math.abs(((d) it.next()).f46700c - f13);
            }
            if (fAbs <= f12 * 0.05f) {
                return true;
            }
        }
        return false;
    }
}
