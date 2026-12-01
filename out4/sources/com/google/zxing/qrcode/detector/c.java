package com.google.zxing.qrcode.detector;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.h;
import com.google.zxing.i;
import com.google.zxing.qrcode.decoder.f;
import hl1.e;
import hl1.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    public final hl1.b a;
    public i b;

    public c(hl1.b bVar) {
        this.a = bVar;
    }

    public final float a(d dVar, d dVar2) {
        int i = (int) dVar.a;
        int i2 = (int) dVar.b;
        int i3 = (int) dVar2.a;
        int i4 = (int) dVar2.b;
        float fE = e(i, i2, i3, i4);
        float fE2 = e((int) dVar2.a, i4, (int) dVar.a, i2);
        if (Float.isNaN(fE)) {
            return fE2 / 7.0f;
        }
        return Float.isNaN(fE2) ? fE / 7.0f : (fE + fE2) / 14.0f;
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0306  */
    /* JADX WARN: Code duplicated, block: B:148:0x0313  */
    /* JADX WARN: Code duplicated, block: B:176:0x0482  */
    /* JADX WARN: Code duplicated, block: B:178:0x0486 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x0488  */
    /* JADX WARN: Code duplicated, block: B:198:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:200:0x04cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:201:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:274:0x048e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x04d5 A[SYNTHETIC] */
    public final e b(Hashtable hashtable) throws NotFoundException, FormatException {
        ArrayList arrayList;
        int i;
        d dVar;
        d dVar2;
        d dVar3;
        float f;
        float f2;
        a aVarC;
        float f3;
        float f4;
        float f5;
        float f6;
        int i2;
        int iAbs;
        int i3 = 4;
        i iVar = hashtable == null ? null : (i) hashtable.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        this.b = iVar;
        hl1.b bVar = this.a;
        FinderPatternFinder finderPatternFinder = new FinderPatternFinder(bVar, iVar);
        boolean z = hashtable != null && hashtable.containsKey(DecodeHintType.TRY_HARDER);
        int i4 = bVar.b;
        int i5 = (i4 * 3) / 388;
        if (i5 < 3 || z) {
            i5 = 3;
        }
        int[] iArr = new int[5];
        int i6 = i5 - 1;
        boolean zE = false;
        while (true) {
            arrayList = finderPatternFinder.b;
            i = bVar.a;
            if (i6 >= i4 || zE) {
                break;
            }
            FinderPatternFinder.b(iArr);
            int i7 = 0;
            int i8 = 0;
            while (i7 < i) {
                if (bVar.b(i7, i6)) {
                    if ((i8 & 1) == 1) {
                        i8++;
                    }
                    iArr[i8] = iArr[i8] + 1;
                } else if ((i8 & 1) != 0) {
                    iArr[i8] = iArr[i8] + 1;
                } else if (i8 != i3) {
                    i8++;
                    iArr[i8] = iArr[i8] + 1;
                } else if (FinderPatternFinder.c(iArr) && finderPatternFinder.d(i6, i7, iArr)) {
                    if (finderPatternFinder.c) {
                        zE = finderPatternFinder.e();
                    } else {
                        if (arrayList.size() > 1) {
                            Iterator it = arrayList.iterator();
                            d dVar4 = null;
                            while (true) {
                                if (!it.hasNext()) {
                                    iAbs = 0;
                                    break;
                                }
                                d dVar5 = (d) it.next();
                                if (dVar5.d >= 2) {
                                    if (dVar4 != null) {
                                        finderPatternFinder.c = true;
                                        iAbs = ((int) (Math.abs(dVar4.a - dVar5.a) - Math.abs(dVar4.b - dVar5.b))) / 2;
                                        break;
                                    }
                                    dVar4 = dVar5;
                                }
                            }
                        } else {
                            iAbs = 0;
                        }
                        int i9 = iArr[2];
                        if (iAbs > i9) {
                            i6 += (iAbs - i9) - 2;
                            i7 = i - 1;
                        }
                    }
                    FinderPatternFinder.b(iArr);
                    i8 = 0;
                    i5 = 2;
                } else {
                    iArr[0] = iArr[2];
                    iArr[1] = iArr[3];
                    iArr[2] = iArr[4];
                    iArr[3] = 1;
                    iArr[4] = 0;
                    i8 = 3;
                }
                i7++;
                i3 = 4;
            }
            if (FinderPatternFinder.c(iArr) && finderPatternFinder.d(i6, i, iArr)) {
                int i10 = iArr[0];
                if (finderPatternFinder.c) {
                    i5 = i10;
                    zE = finderPatternFinder.e();
                } else {
                    i5 = i10;
                }
            }
            i6 += i5;
            i3 = 4;
        }
        int size = arrayList.size();
        if (size < 3) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (size > 3) {
            Iterator it2 = arrayList.iterator();
            float f7 = BitmapDescriptorFactory.HUE_RED;
            float f8 = BitmapDescriptorFactory.HUE_RED;
            while (it2.hasNext()) {
                float f9 = ((d) it2.next()).c;
                f7 += f9;
                f8 += f9 * f9;
            }
            float f10 = size;
            float f11 = f7 / f10;
            float fSqrt = (float) Math.sqrt((f8 / f10) - (f11 * f11));
            Collections.sort(arrayList, new FinderPatternFinder.FurthestFromAverageComparator(f11));
            float fMax = Math.max(0.2f * f11, fSqrt);
            int i11 = 0;
            while (i11 < arrayList.size() && arrayList.size() > 3) {
                if (Math.abs(((d) arrayList.get(i11)).c - f11) > fMax) {
                    arrayList.remove(i11);
                    i11--;
                }
                i11++;
            }
        }
        int i12 = 3;
        if (arrayList.size() > 3) {
            Iterator it3 = arrayList.iterator();
            float f12 = BitmapDescriptorFactory.HUE_RED;
            while (it3.hasNext()) {
                f12 += ((d) it3.next()).c;
            }
            Collections.sort(arrayList, new FinderPatternFinder.CenterComparator(f12 / arrayList.size()));
            i12 = 3;
            arrayList.subList(3, arrayList.size()).clear();
        }
        d dVar6 = (d) arrayList.get(0);
        d dVar7 = (d) arrayList.get(1);
        d dVar8 = (d) arrayList.get(2);
        d[] dVarArr = new d[i12];
        dVarArr[0] = dVar6;
        dVarArr[1] = dVar7;
        dVarArr[2] = dVar8;
        float fA = h.a(dVarArr[0], dVarArr[1]);
        float fA2 = h.a(dVarArr[1], dVarArr[2]);
        float fA3 = h.a(dVarArr[0], dVarArr[2]);
        if (fA2 >= fA && fA2 >= fA3) {
            dVar = dVarArr[0];
            dVar2 = dVarArr[1];
            dVar3 = dVarArr[2];
        } else if (fA3 < fA2 || fA3 < fA) {
            dVar = dVarArr[2];
            dVar2 = dVarArr[0];
            dVar3 = dVarArr[1];
        } else {
            dVar = dVarArr[1];
            dVar2 = dVarArr[0];
            dVar3 = dVarArr[2];
        }
        float f13 = dVar.a;
        float f14 = dVar3.a - f13;
        float f15 = dVar2.b;
        float f16 = dVar.b;
        if (((f15 - f16) * f14) - ((dVar2.a - f13) * (dVar3.b - f16)) < BitmapDescriptorFactory.HUE_RED) {
            d dVar9 = dVar3;
            dVar3 = dVar2;
            dVar2 = dVar9;
        }
        dVarArr[0] = dVar2;
        dVarArr[1] = dVar;
        dVarArr[2] = dVar3;
        float fA4 = (a(dVar, dVar2) + a(dVar, dVar3)) / 2.0f;
        if (fA4 < 1.0f) {
            throw NotFoundException.getNotFoundInstance();
        }
        float fA5 = h.a(dVar, dVar3) / fA4;
        int i13 = (int) (fA5 + (fA5 < BitmapDescriptorFactory.HUE_RED ? -0.5f : 0.5f));
        float fA6 = h.a(dVar, dVar2) / fA4;
        int i14 = (((int) (fA6 + (fA6 >= BitmapDescriptorFactory.HUE_RED ? 0.5f : -0.5f))) + i13) / 2;
        int i15 = i14 + 7;
        int i16 = i15 & 3;
        if (i16 == 0) {
            i15 = i14 + 8;
        } else if (i16 == 2) {
            i15 = i14 + 6;
        } else if (i16 == 3) {
            throw NotFoundException.getNotFoundInstance();
        }
        int[] iArr2 = f.e;
        if (i15 % 4 != 1) {
            throw FormatException.getFormatInstance();
        }
        try {
            f fVarC = f.c((i15 - 17) / 4);
            int i17 = (fVarC.a * 4) + 10;
            int length = fVarC.b.length;
            float f17 = dVar.a;
            float f18 = dVar3.b;
            float f19 = dVar3.a;
            float f20 = dVar2.b;
            float f21 = dVar2.a;
            if (length > 0) {
                f2 = f18;
                float f22 = 1.0f - (3.0f / i17);
                int iA = (int) androidx.appcompat.graphics.drawable.a.a((f19 - f17) + f21, f17, f22, f17);
                int iA2 = (int) androidx.appcompat.graphics.drawable.a.a((f18 - f16) + f20, f16, f22, f16);
                f = f17;
                int i18 = 4;
                while (true) {
                    if (i18 <= 16) {
                        try {
                            aVarC = c(fA4, i18, iA, iA2);
                            break;
                        } catch (NotFoundException unused) {
                            i18 <<= 1;
                        }
                    }
                }
                f3 = i15 - 3.5f;
                if (aVarC != null) {
                    f4 = aVarC.a;
                    f5 = aVarC.b;
                    f6 = f3 - 3.0f;
                } else {
                    f4 = (f19 - f) + f21;
                    f5 = (f2 - f16) + f20;
                    f6 = f3;
                }
                float f23 = f4;
                float f24 = f5;
                g gVarA = g.a(3.5f, 3.5f, f3, 3.5f, f6, f6, 3.5f, f3);
                float f25 = gVarA.e;
                float f26 = gVarA.i;
                float f27 = gVarA.f;
                float f28 = gVarA.h;
                float f29 = (f25 * f26) - (f27 * f28);
                float f30 = gVarA.g;
                float f31 = gVarA.d;
                float f32 = (f27 * f30) - (f31 * f26);
                float f33 = (f31 * f28) - (f25 * f30);
                float f34 = gVarA.c;
                float f35 = f34 * f28;
                float f36 = gVarA.b;
                float f37 = f35 - (f36 * f26);
                float f38 = gVarA.a;
                float f39 = (f26 * f38) - (f34 * f30);
                float f40 = (f30 * f36) - (f28 * f38);
                float f41 = (f36 * f27) - (f34 * f25);
                float f42 = (f34 * f31) - (f27 * f38);
                float f43 = (f38 * f25) - (f36 * f31);
                g gVarA2 = g.a(dVar.a, dVar.b, dVar3.a, dVar3.b, f23, f24, dVar2.a, dVar2.b);
                float f44 = gVarA2.a;
                a aVar = aVarC;
                float f45 = gVarA2.d;
                float f46 = gVarA2.g;
                float f47 = (f46 * f41) + (f45 * f37) + (f44 * f29);
                float f48 = (f46 * f42) + (f45 * f39) + (f44 * f32);
                float f49 = (f46 * f43) + (f45 * f40) + (f44 * f33);
                float f50 = gVarA2.b;
                float f51 = f50 * f29;
                float f52 = gVarA2.e;
                float f53 = (f52 * f37) + f51;
                float f54 = gVarA2.h;
                float f55 = (f54 * f41) + f53;
                float f56 = (f54 * f42) + (f52 * f39) + (f50 * f32);
                float f57 = (f54 * f43) + (f52 * f40) + (f50 * f33);
                float f58 = gVarA2.c;
                float f59 = f29 * f58;
                float f60 = gVarA2.f;
                float f61 = gVarA2.i;
                float f62 = (f41 * f61) + (f37 * f60) + f59;
                float f63 = (f42 * f61) + (f39 * f60) + (f58 * f32);
                float f64 = (f61 * f43) + (f60 * f40) + (f58 * f33);
                if (i15 > 0 || i15 <= 0) {
                    throw NotFoundException.getNotFoundInstance();
                }
                hl1.b bVar2 = new hl1.b(i15, i15);
                int i19 = i15 * 2;
                float[] fArr = new float[i19];
                int i20 = 0;
                while (i20 < i15) {
                    float f65 = i20 + 0.5f;
                    int i21 = 0;
                    while (i21 < i19) {
                        fArr[i21] = (i21 / 2) + 0.5f;
                        fArr[i21 + 1] = f65;
                        i21 += 2;
                        f64 = f64;
                    }
                    float f66 = f64;
                    for (int i22 = 0; i22 < i19; i22 += 2) {
                        float f67 = fArr[i22];
                        int i23 = i22 + 1;
                        float f68 = fArr[i23];
                        float f69 = (f63 * f68) + (f62 * f67) + f66;
                        fArr[i22] = (((f48 * f68) + (f47 * f67)) + f49) / f69;
                        fArr[i23] = (((f68 * f56) + (f67 * f55)) + f57) / f69;
                    }
                    int i24 = 0;
                    boolean z2 = true;
                    while (true) {
                        i2 = bVar.b;
                        if (i24 >= i19 || !z2) {
                            break;
                        }
                        int i25 = (int) fArr[i24];
                        int i26 = i24 + 1;
                        int i27 = i24;
                        int i28 = (int) fArr[i26];
                        d dVar10 = dVar;
                        if (i25 < -1 || i25 > i || i28 < -1 || i28 > i2) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        if (i25 == -1) {
                            fArr[i27] = 0.0f;
                        } else {
                            if (i25 == i) {
                                fArr[i27] = i - 1;
                            } else {
                                z2 = false;
                            }
                            if (i28 == -1) {
                                fArr[i26] = 0.0f;
                            } else {
                                if (i28 == i2) {
                                    fArr[i26] = i2 - 1;
                                }
                                i24 = i27 + 2;
                                dVar = dVar10;
                            }
                            z2 = true;
                            i24 = i27 + 2;
                            dVar = dVar10;
                        }
                        z2 = true;
                        if (i28 == -1) {
                            fArr[i26] = 0.0f;
                        } else {
                            if (i28 == i2) {
                                fArr[i26] = i2 - 1;
                            }
                            i24 = i27 + 2;
                            dVar = dVar10;
                        }
                        z2 = true;
                        i24 = i27 + 2;
                        dVar = dVar10;
                    }
                    d dVar11 = dVar;
                    int i29 = i19 - 2;
                    boolean z3 = true;
                    while (i29 >= 0 && z3) {
                        int i30 = (int) fArr[i29];
                        int i31 = i29 + 1;
                        int i32 = i29;
                        int i33 = (int) fArr[i31];
                        d dVar12 = dVar2;
                        if (i30 < -1 || i30 > i || i33 < -1 || i33 > i2) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        if (i30 == -1) {
                            fArr[i32] = 0.0f;
                        } else {
                            if (i30 == i) {
                                fArr[i32] = i - 1;
                            } else {
                                z3 = false;
                            }
                            if (i33 == -1) {
                                fArr[i31] = 0.0f;
                            } else {
                                if (i33 == i2) {
                                    fArr[i31] = i2 - 1;
                                }
                                i29 = i32 - 2;
                                dVar2 = dVar12;
                            }
                            z3 = true;
                            i29 = i32 - 2;
                            dVar2 = dVar12;
                        }
                        z3 = true;
                        if (i33 == -1) {
                            fArr[i31] = 0.0f;
                        } else {
                            if (i33 == i2) {
                                fArr[i31] = i2 - 1;
                            }
                            i29 = i32 - 2;
                            dVar2 = dVar12;
                        }
                        z3 = true;
                        i29 = i32 - 2;
                        dVar2 = dVar12;
                    }
                    d dVar13 = dVar2;
                    for (int i34 = 0; i34 < i19; i34 += 2) {
                        try {
                            if (bVar.b((int) fArr[i34], (int) fArr[i34 + 1])) {
                                bVar2.c(i34 / 2, i20);
                            }
                        } catch (ArrayIndexOutOfBoundsException unused2) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                    }
                    i20++;
                    f64 = f66;
                    dVar2 = dVar13;
                    dVar = dVar11;
                }
                d dVar14 = dVar;
                d dVar15 = dVar2;
                return new e(bVar2, aVar == null ? new h[]{dVar15, dVar14, dVar3} : new h[]{dVar15, dVar14, dVar3, aVar});
            }
            f = f17;
            f2 = f18;
            aVarC = null;
            f3 = i15 - 3.5f;
            if (aVarC != null) {
                f4 = aVarC.a;
                f5 = aVarC.b;
                f6 = f3 - 3.0f;
            } else {
                f4 = (f19 - f) + f21;
                f5 = (f2 - f16) + f20;
                f6 = f3;
            }
            float f210 = f4;
            float f211 = f5;
            g gVarA3 = g.a(3.5f, 3.5f, f3, 3.5f, f6, f6, 3.5f, f3);
            float f212 = gVarA3.e;
            float f213 = gVarA3.i;
            float f214 = gVarA3.f;
            float f215 = gVarA3.h;
            float f216 = (f212 * f213) - (f214 * f215);
            float f310 = gVarA3.g;
            float f311 = gVarA3.d;
            float f312 = (f214 * f310) - (f311 * f213);
            float f313 = (f311 * f215) - (f212 * f310);
            float f314 = gVarA3.c;
            float f315 = f314 * f215;
            float f316 = gVarA3.b;
            float f317 = f315 - (f316 * f213);
            float f318 = gVarA3.a;
            float f319 = (f213 * f318) - (f314 * f310);
            float f410 = (f310 * f316) - (f215 * f318);
            float f411 = (f316 * f214) - (f314 * f212);
            float f412 = (f314 * f311) - (f214 * f318);
            float f413 = (f318 * f212) - (f316 * f311);
            g gVarA4 = g.a(dVar.a, dVar.b, dVar3.a, dVar3.b, f210, f211, dVar2.a, dVar2.b);
            float f414 = gVarA4.a;
            a aVar2 = aVarC;
            float f415 = gVarA4.d;
            float f416 = gVarA4.g;
            float f417 = (f416 * f411) + (f415 * f317) + (f414 * f216);
            float f418 = (f416 * f412) + (f415 * f319) + (f414 * f312);
            float f419 = (f416 * f413) + (f415 * f410) + (f414 * f313);
            float f510 = gVarA4.b;
            float f511 = f510 * f216;
            float f512 = gVarA4.e;
            float f513 = (f512 * f317) + f511;
            float f514 = gVarA4.h;
            float f515 = (f514 * f411) + f513;
            float f516 = (f514 * f412) + (f512 * f319) + (f510 * f312);
            float f517 = (f514 * f413) + (f512 * f410) + (f510 * f313);
            float f518 = gVarA4.c;
            float f519 = f216 * f518;
            float f610 = gVarA4.f;
            float f611 = gVarA4.i;
            float f612 = (f411 * f611) + (f317 * f610) + f519;
            float f613 = (f412 * f611) + (f319 * f610) + (f518 * f312);
            float f614 = (f611 * f413) + (f610 * f410) + (f518 * f313);
            if (i15 > 0) {
            }
            throw NotFoundException.getNotFoundInstance();
        } catch (IllegalArgumentException unused3) {
            throw FormatException.getFormatInstance();
        }
    }

    public final a c(float f, float f2, int i, int i2) throws NotFoundException {
        hl1.b bVar;
        a aVarB;
        a aVarB2;
        int i3 = (int) (f2 * f);
        int iMax = Math.max(0, i - i3);
        hl1.b bVar2 = this.a;
        int iMin = Math.min(bVar2.a - 1, i + i3) - iMax;
        float f3 = 3.0f * f;
        if (iMin < f3) {
            throw NotFoundException.getNotFoundInstance();
        }
        int iMax2 = Math.max(0, i2 - i3);
        int iMin2 = Math.min(bVar2.b - 1, i2 + i3) - iMax2;
        if (iMin2 < f3) {
            throw NotFoundException.getNotFoundInstance();
        }
        b bVar3 = new b(this.a, iMax, iMax2, iMin, iMin2, f, this.b);
        int i4 = bVar3.e;
        int i5 = bVar3.c;
        int i6 = i4 + i5;
        int i7 = bVar3.f;
        int i8 = (i7 / 2) + bVar3.d;
        int[] iArr = new int[3];
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = ((i9 & 1) == 0 ? (i9 + 1) / 2 : -((i9 + 1) / 2)) + i8;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i11 = i5;
            while (true) {
                bVar = bVar3.a;
                if (i11 >= i6 || bVar.b(i11, i10)) {
                    break;
                }
                i11++;
            }
            int i12 = 0;
            while (i11 < i6) {
                if (!bVar.b(i11, i10)) {
                    if (i12 == 1) {
                        i12++;
                    }
                    iArr[i12] = iArr[i12] + 1;
                } else if (i12 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i12 != 2) {
                    i12++;
                    iArr[i12] = iArr[i12] + 1;
                } else {
                    if (bVar3.a(iArr) && (aVarB2 = bVar3.b(i10, i11, iArr)) != null) {
                        return aVarB2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i12 = 1;
                }
                i11++;
            }
            if (bVar3.a(iArr) && (aVarB = bVar3.b(i10, i6, iArr)) != null) {
                return aVarB;
            }
        }
        ArrayList arrayList = bVar3.b;
        if (arrayList.isEmpty()) {
            throw NotFoundException.getNotFoundInstance();
        }
        return (a) arrayList.get(0);
    }

    public final float d(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        double dSqrt;
        int i10 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int iAbs = Math.abs(i7 - i5);
        int i11 = i8 - i6;
        int iAbs2 = Math.abs(i11);
        int i12 = (-iAbs) / 2;
        int i13 = i5 < i7 ? 1 : -1;
        int i14 = i6 < i8 ? 1 : -1;
        int i15 = i7 + i13;
        int i16 = i5;
        int i17 = i6;
        int i18 = 0;
        while (true) {
            if (i16 == i15) {
                i9 = i5;
                break;
            }
            boolean z2 = z;
            i9 = i5;
            int i19 = i6;
            if ((i18 == i10) == this.a.b(z ? i17 : i16, z ? i16 : i17)) {
                if (i18 == 2) {
                    int i20 = i16 - i9;
                    int i21 = i17 - i19;
                    dSqrt = Math.sqrt((i21 * i21) + (i20 * i20));
                } else {
                    i18++;
                }
                return (float) dSqrt;
            }
            i12 += iAbs2;
            if (i12 > 0) {
                if (i17 == i8) {
                    break;
                }
                i17 += i14;
                i12 -= iAbs;
            }
            i16 += i13;
            i5 = i9;
            i6 = i19;
            z = z2;
            i10 = 1;
        }
        if (i18 != 2) {
            return Float.NaN;
        }
        int i22 = i15 - i9;
        dSqrt = Math.sqrt((i11 * i11) + (i22 * i22));
        return (float) dSqrt;
    }

    public final float e(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float fD = d(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        hl1.b bVar = this.a;
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = bVar.a;
            if (i5 >= i7) {
                float f3 = ((i7 - 1) - i) / (i5 - i);
                int i8 = i7 - 1;
                f = f3;
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f4 = i2;
        int i9 = (int) (f4 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f4 / (i2 - i9);
        } else {
            int i10 = bVar.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (d(i, i2, (int) (((i5 - i) * f2) + i), i6) + fD) - 1.0f;
    }
}
