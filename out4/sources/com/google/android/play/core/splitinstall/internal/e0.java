package com.google.android.play.core.splitinstall.internal;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import java.io.File;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e0 implements r, com.google.zxing.j {
    public static boolean a = false;
    public static boolean b = false;
    public static boolean c = false;
    public static boolean d = false;
    public static boolean e = false;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v39 */
    @Override // com.google.zxing.j
    public hl1.b a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) {
        int i3;
        int i4;
        int i5;
        int i6;
        byte[] bArr;
        hl1.b bVar;
        int i7;
        int i8;
        boolean z;
        int i9;
        int i10;
        int i11 = 0;
        int i12 = 3;
        int i13 = 2;
        int i14 = 1;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (barcodeFormat != BarcodeFormat.DATA_MATRIX) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(barcodeFormat)));
        }
        SymbolShapeHint symbolShapeHint = SymbolShapeHint.FORCE_NONE;
        EnumMap enumMap = (EnumMap) map;
        SymbolShapeHint symbolShapeHint2 = (SymbolShapeHint) enumMap.get(EncodeHintType.DATA_MATRIX_SHAPE);
        if (symbolShapeHint2 != null) {
            symbolShapeHint = symbolShapeHint2;
        }
        com.google.zxing.b bVar2 = (com.google.zxing.b) enumMap.get(EncodeHintType.MIN_SIZE);
        if (bVar2 == null) {
            bVar2 = null;
        }
        com.google.zxing.b bVar3 = (com.google.zxing.b) enumMap.get(EncodeHintType.MAX_SIZE);
        com.google.zxing.b bVar4 = bVar3 != null ? bVar3 : null;
        kl1.c[] cVarArr = {new dn.a(), new com.ugc.aaf.base.util.j(), new kl1.g(), new kl1.h(), new fx1.c(), new com.google.android.play.core.appupdate.d()};
        kl1.d dVar = new kl1.d(str);
        dVar.b = symbolShapeHint;
        dVar.c = bVar2;
        dVar.d = bVar4;
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            dVar.d((char) 236);
            dVar.i = 2;
            dVar.f += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            dVar.d((char) 237);
            dVar.i = 2;
            dVar.f += 7;
        }
        int i15 = 0;
        while (dVar.b()) {
            cVarArr[i15].a(dVar);
            int i16 = dVar.g;
            if (i16 >= 0) {
                dVar.g = -1;
                i15 = i16;
            }
        }
        StringBuilder sb = dVar.e;
        int length = sb.length();
        dVar.c(sb.length());
        int i17 = dVar.h.b;
        if (length < i17 && i15 != 0 && i15 != 5 && i15 != 4) {
            dVar.d((char) 254);
        }
        if (sb.length() < i17) {
            sb.append((char) 129);
        }
        while (sb.length() < i17) {
            int length2 = ((sb.length() + 1) * 149) % 253;
            int i18 = length2 + 130;
            if (i18 > 254) {
                i18 = length2 - 124;
            }
            sb.append((char) i18);
        }
        String string = sb.toString();
        kl1.f fVarF = kl1.f.f(string.length(), symbolShapeHint, bVar2, bVar4);
        int[] iArr = kl1.e.a;
        int length3 = string.length();
        int i19 = fVarF.b;
        if (length3 != i19) {
            throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
        }
        int i20 = fVarF.c;
        StringBuilder sb2 = new StringBuilder(i19 + i20);
        sb2.append(string);
        int iC = fVarF.c();
        if (iC == 1) {
            sb2.append(kl1.e.a(i20, string));
        } else {
            sb2.setLength(sb2.capacity());
            int[] iArr2 = new int[iC];
            int[] iArr3 = new int[iC];
            int[] iArr4 = new int[iC];
            int i21 = 0;
            while (i21 < iC) {
                int i22 = i21 + 1;
                iArr2[i21] = fVarF.a(i22);
                iArr3[i21] = fVarF.h;
                iArr4[i21] = 0;
                if (i21 > 0) {
                    iArr4[i21] = iArr4[i21 - 1] + iArr2[i21];
                }
                i21 = i22;
            }
            for (int i23 = 0; i23 < iC; i23++) {
                StringBuilder sb3 = new StringBuilder(iArr2[i23]);
                for (int i24 = i23; i24 < i19; i24 += iC) {
                    sb3.append(string.charAt(i24));
                }
                String strA = kl1.e.a(iArr3[i23], sb3.toString());
                int i25 = i23;
                int i26 = 0;
                while (i25 < iArr3[i23] * iC) {
                    sb2.setCharAt(i19 + i25, strA.charAt(i26));
                    i25 += iC;
                    i26++;
                }
            }
        }
        String string2 = sb2.toString();
        int iB = fVarF.b();
        int i27 = fVarF.d;
        int iE = fVarF.e();
        int i28 = fVarF.e;
        kl1.b bVar5 = new kl1.b(string2, iB * i27, iE * i28);
        int i29 = 4;
        int i30 = 0;
        int i31 = 0;
        while (true) {
            i3 = bVar5.c;
            i4 = bVar5.b;
            if (i29 == i4 && i30 == 0) {
                int i32 = i4 - 1;
                bVar5.a(i32, i11, i31, i14);
                bVar5.a(i32, i14, i31, i13);
                bVar5.a(i32, i13, i31, i12);
                bVar5.a(i11, i3 - 2, i31, 4);
                int i33 = i3 - 1;
                bVar5.a(i11, i33, i31, 5);
                bVar5.a(i14, i33, i31, 6);
                bVar5.a(i13, i33, i31, 7);
                bVar5.a(i12, i33, i31, 8);
                i31++;
            }
            i5 = i4 - 2;
            if (i29 == i5 && i30 == 0 && i3 % 4 != 0) {
                bVar5.a(i4 - 3, i11, i31, i14);
                bVar5.a(i5, i11, i31, i13);
                bVar5.a(i4 - 1, i11, i31, i12);
                bVar5.a(i11, i3 - 4, i31, 4);
                bVar5.a(i11, i3 - 3, i31, 5);
                bVar5.a(i11, i3 - 2, i31, 6);
                int i34 = i3 - 1;
                bVar5.a(i11, i34, i31, 7);
                bVar5.a(i14, i34, i31, 8);
                i31++;
            }
            if (i29 == i5 && i30 == 0 && i3 % 8 == 4) {
                bVar5.a(i4 - 3, i11, i31, i14);
                bVar5.a(i5, i11, i31, i13);
                bVar5.a(i4 - 1, i11, i31, 3);
                bVar5.a(i11, i3 - 2, i31, 4);
                int i35 = i3 - 1;
                bVar5.a(i11, i35, i31, 5);
                bVar5.a(i14, i35, i31, 6);
                i6 = 2;
                bVar5.a(2, i35, i31, 7);
                bVar5.a(3, i35, i31, 8);
                i31++;
            } else {
                i6 = 2;
            }
            if (i29 == i4 + 4 && i30 == i6 && i3 % 8 == 0) {
                int i36 = i4 - 1;
                bVar5.a(i36, 0, i31, i14);
                int i37 = i3 - 1;
                bVar5.a(i36, i37, i31, i6);
                int i38 = i3 - 3;
                bVar5.a(0, i38, i31, 3);
                int i39 = i3 - 2;
                bVar5.a(0, i39, i31, 4);
                bVar5.a(0, i37, i31, 5);
                bVar5.a(1, i38, i31, 6);
                bVar5.a(1, i39, i31, 7);
                bVar5.a(1, i37, i31, 8);
                i31++;
            }
            while (true) {
                bArr = bVar5.d;
                if (i29 < i4 && i30 >= 0 && bArr[(i29 * i3) + i30] < 0) {
                    bVar5.b(i29, i30, i31);
                    i31++;
                }
                int i40 = i29 - 2;
                int i41 = i30 + 2;
                if (i40 < 0 || i41 >= i3) {
                    break;
                }
                i29 = i40;
                i30 = i41;
            }
            int i42 = i29 - 1;
            int i43 = i30 + 5;
            while (true) {
                if (i42 >= 0 && i43 < i3 && bArr[(i42 * i3) + i43] < 0) {
                    bVar5.b(i42, i43, i31);
                    i31++;
                }
                int i44 = i42 + 2;
                int i45 = i43 - 2;
                if (i44 >= i4 || i45 < 0) {
                    break;
                }
                i42 = i44;
                i43 = i45;
            }
            i29 = i42 + 5;
            i30 = i43 - 1;
            if (i29 >= i4 && i30 >= i3) {
                break;
            }
            i11 = 0;
            i12 = 3;
            i13 = 2;
            i14 = 1;
        }
        int i46 = i3 - 1;
        int i47 = i4 - 1;
        if (bArr[(i47 * i3) + i46] < 0) {
            int i48 = (i47 * i3) + i46;
            byte b2 = (byte) 1;
            bArr[i48] = b2;
            bArr[(i5 * i3) + (i3 - 2)] = b2;
        }
        int iB2 = fVarF.b() * i27;
        int iE2 = fVarF.e() * i28;
        ol1.b bVar6 = new ol1.b(fVarF.d(), (fVarF.e() * i28) + (fVarF.e() << 1));
        int i49 = 0;
        int i50 = 0;
        while (i50 < iE2) {
            int i51 = i50 % i28;
            if (i51 == 0) {
                int i52 = 0;
                for (int i53 = 0; i53 < fVarF.d(); i53++) {
                    bVar6.c(i52, i49, i53 % 2 == 0);
                    i52++;
                }
                z = true;
                i49++;
            } else {
                z = true;
            }
            int i54 = 0;
            int i55 = 0;
            ?? r12 = z;
            while (i54 < iB2) {
                int i56 = i54 % i27;
                if (i56 == 0) {
                    i10 = i55;
                    bVar6.c(i55, i49, r12);
                    i10 = i55 + r12;
                }
                i10 = i55;
                bVar6.c(i10, i49, bArr[(i50 * i3) + i54] == r12);
                int i57 = i10 + 1;
                if (i56 == i27 - 1) {
                    bVar6.c(i57, i49, i50 % 2 == 0);
                    i55 = i10 + 2;
                } else {
                    i55 = i57;
                }
                i54++;
                r12 = 1;
            }
            int i58 = i49 + 1;
            if (i51 == i28 - 1) {
                int i59 = 0;
                for (int i60 = 0; i60 < fVarF.d(); i60++) {
                    bVar6.c(i59, i58, true);
                    i59++;
                }
                i9 = 1;
                i49 += 2;
            } else {
                i9 = 1;
                i49 = i58;
            }
            i50 += i9;
        }
        int i61 = bVar6.b;
        int iMax = Math.max(200, i61);
        int i62 = bVar6.c;
        int iMax2 = Math.max(200, i62);
        int iMin = Math.min(iMax / i61, iMax2 / i62);
        int iA = androidx.fragment.app.g0.a(i61, iMin, iMax, 2);
        int iA2 = androidx.fragment.app.g0.a(i62, iMin, iMax2, 2);
        if (200 < i62 || 200 < i61) {
            bVar = new hl1.b(i61, i62);
            i7 = 0;
            i8 = 0;
        } else {
            bVar = new hl1.b(200, 200);
            i7 = iA;
            i8 = iA2;
        }
        int[] iArr5 = bVar.d;
        int length4 = iArr5.length;
        for (int i63 = 0; i63 < length4; i63++) {
            iArr5[i63] = 0;
        }
        int i64 = i8;
        int i65 = 0;
        while (i65 < i62) {
            int i66 = i7;
            int i67 = 0;
            while (i67 < i61) {
                if (bVar6.a(i67, i65) == 1) {
                    bVar.d(i66, i64, iMin, iMin);
                }
                i67++;
                i66 += iMin;
            }
            i65++;
            i64 += iMin;
        }
        return bVar;
    }

    @Override // com.google.android.play.core.splitinstall.internal.r
    public boolean b(Object obj, File file, File file2) {
        return true;
    }
}
