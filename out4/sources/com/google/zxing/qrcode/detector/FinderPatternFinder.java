package com.google.zxing.qrcode.detector;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.zxing.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class FinderPatternFinder {
    public final hl1.b a;
    public boolean c;
    public final i e;
    public final ArrayList b = new ArrayList();
    public final int[] d = new int[5];

    public static final class CenterComparator implements Serializable, Comparator<d> {
        private final float average;

        @Override // java.util.Comparator
        public int compare(d dVar, d dVar2) {
            int iCompare = Integer.compare(dVar2.d, dVar.d);
            if (iCompare != 0) {
                return iCompare;
            }
            return Float.compare(Math.abs(dVar.c - this.average), Math.abs(dVar2.c - this.average));
        }

        private CenterComparator(float f) {
            this.average = f;
        }
    }

    public static final class FurthestFromAverageComparator implements Serializable, Comparator<d> {
        private final float average;

        @Override // java.util.Comparator
        public int compare(d dVar, d dVar2) {
            return Float.compare(Math.abs(dVar2.c - this.average), Math.abs(dVar.c - this.average));
        }

        private FurthestFromAverageComparator(float f) {
            this.average = f;
        }
    }

    public FinderPatternFinder(hl1.b bVar, i iVar) {
        this.a = bVar;
        this.e = iVar;
    }

    public static float a(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static void b(int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = 0;
        }
    }

    public static boolean c(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i < 7) {
            return false;
        }
        float f = i / 7.0f;
        float f2 = f / 2.0f;
        return Math.abs(f - ((float) iArr[0])) < f2 && Math.abs(f - ((float) iArr[1])) < f2 && Math.abs((f * 3.0f) - ((float) iArr[2])) < 3.0f * f2 && Math.abs(f - ((float) iArr[3])) < f2 && Math.abs(f - ((float) iArr[4])) < f2;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final boolean d(int i, int i2, int[] iArr) {
        boolean z;
        float fA;
        ?? r16;
        char c;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iA = (int) a(iArr, i2);
        int i8 = iArr[2];
        hl1.b bVar = this.a;
        int i9 = bVar.b;
        int[] iArr2 = this.d;
        b(iArr2);
        int i10 = i;
        while (i10 >= 0 && bVar.b(iA, i10)) {
            iArr2[2] = iArr2[2] + 1;
            i10--;
        }
        float fA2 = Float.NaN;
        if (i10 < 0) {
            fA = Float.NaN;
            r16 = 0;
        } else {
            while (true) {
                if (i10 < 0 || bVar.b(iA, i10)) {
                    z = false;
                    break;
                }
                z = false;
                int i11 = iArr2[1];
                if (i11 > i8) {
                    break;
                }
                iArr2[1] = i11 + 1;
                i10--;
            }
            if (i10 < 0 || iArr2[1] > i8) {
                fA = Float.NaN;
                r16 = z;
            } else {
                while (i10 >= 0 && bVar.b(iA, i10)) {
                    int i12 = iArr2[z ? 1 : 0];
                    if (i12 > i8) {
                        break;
                    }
                    iArr2[z ? 1 : 0] = i12 + 1;
                    i10--;
                }
                if (iArr2[z ? 1 : 0] > i8) {
                    fA = Float.NaN;
                    r16 = z;
                } else {
                    int i13 = i + 1;
                    while (i13 < i9 && bVar.b(iA, i13)) {
                        iArr2[2] = iArr2[2] + 1;
                        i13++;
                    }
                    if (i13 == i9) {
                        fA = Float.NaN;
                        r16 = z;
                    } else {
                        while (i13 < i9 && !bVar.b(iA, i13)) {
                            int i14 = iArr2[3];
                            if (i14 >= i8) {
                                break;
                            }
                            iArr2[3] = i14 + 1;
                            i13++;
                        }
                        if (i13 == i9 || iArr2[3] >= i8) {
                            fA = Float.NaN;
                            r16 = z;
                        } else {
                            while (i13 < i9 && bVar.b(iA, i13)) {
                                int i15 = iArr2[4];
                                if (i15 >= i8) {
                                    break;
                                }
                                iArr2[4] = i15 + 1;
                                i13++;
                            }
                            int i16 = iArr2[4];
                            if (i16 < i8 && Math.abs(((((iArr2[z ? 1 : 0] + iArr2[1]) + iArr2[2]) + iArr2[3]) + i16) - i7) * 5 < i7 * 2 && c(iArr2)) {
                                fA = a(iArr2, i13);
                                r16 = z;
                            } else {
                                fA = Float.NaN;
                                r16 = z;
                            }
                        }
                    }
                }
            }
        }
        if (!Float.isNaN(fA)) {
            int i17 = (int) fA;
            int i18 = iArr[2];
            b(iArr2);
            int i19 = iA;
            while (i19 >= 0 && bVar.b(i19, i17)) {
                iArr2[2] = iArr2[2] + 1;
                i19--;
            }
            int i20 = bVar.a;
            if (i19 < 0) {
                c = 2;
            } else {
                while (true) {
                    if (i19 < 0 || bVar.b(i19, i17)) {
                        c = 2;
                        break;
                    }
                    c = 2;
                    int i21 = iArr2[1];
                    if (i21 > i18) {
                        break;
                    }
                    iArr2[1] = i21 + 1;
                    i19--;
                }
                if (i19 >= 0 && iArr2[1] <= i18) {
                    while (i19 >= 0 && bVar.b(i19, i17)) {
                        int i22 = iArr2[r16];
                        if (i22 > i18) {
                            break;
                        }
                        iArr2[r16] = i22 + 1;
                        i19--;
                    }
                    if (iArr2[r16] <= i18) {
                        int i23 = iA + 1;
                        while (i23 < i20 && bVar.b(i23, i17)) {
                            iArr2[c] = iArr2[c] + 1;
                            i23++;
                        }
                        if (i23 != i20) {
                            while (i23 < i20 && !bVar.b(i23, i17)) {
                                int i24 = iArr2[3];
                                if (i24 >= i18) {
                                    break;
                                }
                                iArr2[3] = i24 + 1;
                                i23++;
                            }
                            if (i23 != i20 && iArr2[3] < i18) {
                                while (i23 < i20 && bVar.b(i23, i17)) {
                                    int i25 = iArr2[4];
                                    if (i25 >= i18) {
                                        break;
                                    }
                                    iArr2[4] = i25 + 1;
                                    i23++;
                                }
                                int i26 = iArr2[4];
                                if (i26 < i18 && Math.abs(((((iArr2[r16] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i26) - i7) * 5 < i7 && c(iArr2)) {
                                    fA2 = a(iArr2, i23);
                                }
                            }
                        }
                    }
                }
            }
            if (!Float.isNaN(fA2)) {
                int i27 = (int) fA2;
                b(iArr2);
                int i28 = 0;
                while (i17 >= i28 && i27 >= i28 && bVar.b(i27 - i28, i17 - i28)) {
                    iArr2[c] = iArr2[c] + 1;
                    i28++;
                }
                if (iArr2[c] != 0) {
                    while (i17 >= i28 && i27 >= i28 && !bVar.b(i27 - i28, i17 - i28)) {
                        iArr2[1] = iArr2[1] + 1;
                        i28++;
                    }
                    if (iArr2[1] != 0) {
                        while (i17 >= i28 && i27 >= i28 && bVar.b(i27 - i28, i17 - i28)) {
                            iArr2[r16] = iArr2[r16] + 1;
                            i28++;
                        }
                        if (iArr2[r16] != 0) {
                            int i29 = 1;
                            while (true) {
                                int i30 = i17 + i29;
                                i3 = bVar.b;
                                if (i30 >= i3 || (i6 = i27 + i29) >= i20 || !bVar.b(i6, i30)) {
                                    break;
                                }
                                iArr2[c] = iArr2[c] + 1;
                                i29++;
                            }
                            while (true) {
                                int i31 = i17 + i29;
                                if (i31 >= i3 || (i5 = i27 + i29) >= i20 || bVar.b(i5, i31)) {
                                    break;
                                }
                                iArr2[3] = iArr2[3] + 1;
                                i29++;
                            }
                            if (iArr2[3] != 0) {
                                while (true) {
                                    int i32 = i17 + i29;
                                    if (i32 >= i3 || (i4 = i27 + i29) >= i20 || !bVar.b(i4, i32)) {
                                        break;
                                    }
                                    iArr2[4] = iArr2[4] + 1;
                                    i29++;
                                }
                                if (iArr2[4] != 0) {
                                    int i33 = 0;
                                    for (int i34 = 0; i34 < 5; i34++) {
                                        int i35 = iArr2[i34];
                                        if (i35 != 0) {
                                            i33 += i35;
                                        }
                                    }
                                    if (i33 >= 7) {
                                        float f = i33 / 7.0f;
                                        float f2 = f / 1.333f;
                                        if (Math.abs(f - iArr2[r16]) < f2 && Math.abs(f - iArr2[1]) < f2 && Math.abs((f * 3.0f) - iArr2[c]) < 3.0f * f2 && Math.abs(f - iArr2[3]) < f2 && Math.abs(f - iArr2[4]) < f2) {
                                            float f3 = i7 / 7.0f;
                                            int i36 = 0;
                                            while (true) {
                                                ArrayList arrayList = this.b;
                                                if (i36 >= arrayList.size()) {
                                                    arrayList.add(new d(fA2, fA, f3, 1));
                                                    i iVar = this.e;
                                                    if (iVar != null) {
                                                        iVar.a();
                                                    }
                                                    return true;
                                                }
                                                d dVar = (d) arrayList.get(i36);
                                                if (Math.abs(fA - dVar.b) <= f3) {
                                                    float f4 = dVar.a;
                                                    if (Math.abs(fA2 - f4) <= f3) {
                                                        float f5 = dVar.c;
                                                        float fAbs = Math.abs(f3 - f5);
                                                        if (fAbs <= 1.0f || fAbs <= f5) {
                                                            int i37 = dVar.d;
                                                            int i38 = i37 + 1;
                                                            float f6 = i37;
                                                            float f7 = i38;
                                                            arrayList.set(i36, new d(((f4 * f6) + fA2) / f7, ((dVar.b * f6) + fA) / f7, ((f6 * f5) + f3) / f7, i38));
                                                            return true;
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                                i36++;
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
        ArrayList<d> arrayList = this.b;
        int size = arrayList.size();
        float fAbs = BitmapDescriptorFactory.HUE_RED;
        int i = 0;
        float f = BitmapDescriptorFactory.HUE_RED;
        for (d dVar : arrayList) {
            if (dVar.d >= 2) {
                i++;
                f += dVar.c;
            }
        }
        if (i >= 3) {
            float f2 = f / size;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                fAbs += Math.abs(((d) it.next()).c - f2);
            }
            if (fAbs <= f * 0.05f) {
                return true;
            }
        }
        return false;
    }
}
