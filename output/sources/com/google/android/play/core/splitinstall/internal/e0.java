package com.google.android.play.core.splitinstall.internal;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import com.uc.webview.base.cyclone.BSError;
import java.io.File;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e0 implements r, com.google.zxing.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f46243a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f46244b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f46245c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f46246d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f46247e = false;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v39 */
    @Override // com.google.zxing.j
    public hl1.b a(String str, BarcodeFormat barcodeFormat, int i12, int i13, Map map) {
        int i14;
        int i15;
        int i16;
        int i17;
        byte[] bArr;
        hl1.b bVar;
        int i18;
        int i19;
        boolean z12;
        int i22;
        int i23;
        int i24 = 0;
        int i25 = 3;
        int i26 = 2;
        int i27 = 1;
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
        dVar.f57822b = symbolShapeHint;
        dVar.f57823c = bVar2;
        dVar.f57824d = bVar4;
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            dVar.d((char) 236);
            dVar.f57829i = 2;
            dVar.f57826f += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            dVar.d((char) 237);
            dVar.f57829i = 2;
            dVar.f57826f += 7;
        }
        int i28 = 0;
        while (dVar.b()) {
            cVarArr[i28].a(dVar);
            int i29 = dVar.f57827g;
            if (i29 >= 0) {
                dVar.f57827g = -1;
                i28 = i29;
            }
        }
        StringBuilder sb2 = dVar.f57825e;
        int length = sb2.length();
        dVar.c(sb2.length());
        int i32 = dVar.f57828h.f57836b;
        if (length < i32 && i28 != 0 && i28 != 5 && i28 != 4) {
            dVar.d((char) 254);
        }
        if (sb2.length() < i32) {
            sb2.append((char) 129);
        }
        while (sb2.length() < i32) {
            int length2 = ((sb2.length() + 1) * 149) % 253;
            int i33 = length2 + 130;
            if (i33 > 254) {
                i33 = length2 + BSError.BSDIFF_NEW_FILE_INVALID_SIZE;
            }
            sb2.append((char) i33);
        }
        String string = sb2.toString();
        kl1.f fVarF = kl1.f.f(string.length(), symbolShapeHint, bVar2, bVar4);
        int[] iArr = kl1.e.f57830a;
        int length3 = string.length();
        int i34 = fVarF.f57836b;
        if (length3 != i34) {
            throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
        }
        int i35 = fVarF.f57837c;
        StringBuilder sb3 = new StringBuilder(i34 + i35);
        sb3.append(string);
        int iC = fVarF.c();
        if (iC == 1) {
            sb3.append(kl1.e.a(i35, string));
        } else {
            sb3.setLength(sb3.capacity());
            int[] iArr2 = new int[iC];
            int[] iArr3 = new int[iC];
            int[] iArr4 = new int[iC];
            int i36 = 0;
            while (i36 < iC) {
                int i37 = i36 + 1;
                iArr2[i36] = fVarF.a(i37);
                iArr3[i36] = fVarF.f57842h;
                iArr4[i36] = 0;
                if (i36 > 0) {
                    iArr4[i36] = iArr4[i36 - 1] + iArr2[i36];
                }
                i36 = i37;
            }
            for (int i38 = 0; i38 < iC; i38++) {
                StringBuilder sb4 = new StringBuilder(iArr2[i38]);
                for (int i39 = i38; i39 < i34; i39 += iC) {
                    sb4.append(string.charAt(i39));
                }
                String strA = kl1.e.a(iArr3[i38], sb4.toString());
                int i42 = i38;
                int i43 = 0;
                while (i42 < iArr3[i38] * iC) {
                    sb3.setCharAt(i34 + i42, strA.charAt(i43));
                    i42 += iC;
                    i43++;
                }
            }
        }
        String string2 = sb3.toString();
        int iB = fVarF.b();
        int i44 = fVarF.f57838d;
        int iE = fVarF.e();
        int i45 = fVarF.f57839e;
        kl1.b bVar5 = new kl1.b(string2, iB * i44, iE * i45);
        int i46 = 4;
        int i47 = 0;
        int i48 = 0;
        while (true) {
            i14 = bVar5.f57819c;
            i15 = bVar5.f57818b;
            if (i46 == i15 && i47 == 0) {
                int i49 = i15 - 1;
                bVar5.a(i49, i24, i48, i27);
                bVar5.a(i49, i27, i48, i26);
                bVar5.a(i49, i26, i48, i25);
                bVar5.a(i24, i14 - 2, i48, 4);
                int i51 = i14 - 1;
                bVar5.a(i24, i51, i48, 5);
                bVar5.a(i27, i51, i48, 6);
                bVar5.a(i26, i51, i48, 7);
                bVar5.a(i25, i51, i48, 8);
                i48++;
            }
            i16 = i15 - 2;
            if (i46 == i16 && i47 == 0 && i14 % 4 != 0) {
                bVar5.a(i15 - 3, i24, i48, i27);
                bVar5.a(i16, i24, i48, i26);
                bVar5.a(i15 - 1, i24, i48, i25);
                bVar5.a(i24, i14 - 4, i48, 4);
                bVar5.a(i24, i14 - 3, i48, 5);
                bVar5.a(i24, i14 - 2, i48, 6);
                int i52 = i14 - 1;
                bVar5.a(i24, i52, i48, 7);
                bVar5.a(i27, i52, i48, 8);
                i48++;
            }
            if (i46 == i16 && i47 == 0 && i14 % 8 == 4) {
                bVar5.a(i15 - 3, i24, i48, i27);
                bVar5.a(i16, i24, i48, i26);
                bVar5.a(i15 - 1, i24, i48, 3);
                bVar5.a(i24, i14 - 2, i48, 4);
                int i53 = i14 - 1;
                bVar5.a(i24, i53, i48, 5);
                bVar5.a(i27, i53, i48, 6);
                i17 = 2;
                bVar5.a(2, i53, i48, 7);
                bVar5.a(3, i53, i48, 8);
                i48++;
            } else {
                i17 = 2;
            }
            if (i46 == i15 + 4 && i47 == i17 && i14 % 8 == 0) {
                int i54 = i15 - 1;
                bVar5.a(i54, 0, i48, i27);
                int i55 = i14 - 1;
                bVar5.a(i54, i55, i48, i17);
                int i56 = i14 - 3;
                bVar5.a(0, i56, i48, 3);
                int i57 = i14 - 2;
                bVar5.a(0, i57, i48, 4);
                bVar5.a(0, i55, i48, 5);
                bVar5.a(1, i56, i48, 6);
                bVar5.a(1, i57, i48, 7);
                bVar5.a(1, i55, i48, 8);
                i48++;
            }
            while (true) {
                bArr = bVar5.f57820d;
                if (i46 < i15 && i47 >= 0 && bArr[(i46 * i14) + i47] < 0) {
                    bVar5.b(i46, i47, i48);
                    i48++;
                }
                int i58 = i46 - 2;
                int i59 = i47 + 2;
                if (i58 < 0 || i59 >= i14) {
                    break;
                }
                i46 = i58;
                i47 = i59;
            }
            int i60 = i46 - 1;
            int i62 = i47 + 5;
            while (true) {
                if (i60 >= 0 && i62 < i14 && bArr[(i60 * i14) + i62] < 0) {
                    bVar5.b(i60, i62, i48);
                    i48++;
                }
                int i63 = i60 + 2;
                int i64 = i62 - 2;
                if (i63 >= i15 || i64 < 0) {
                    break;
                }
                i60 = i63;
                i62 = i64;
            }
            i46 = i60 + 5;
            i47 = i62 - 1;
            if (i46 >= i15 && i47 >= i14) {
                break;
            }
            i24 = 0;
            i25 = 3;
            i26 = 2;
            i27 = 1;
        }
        int i65 = i14 - 1;
        int i66 = i15 - 1;
        if (bArr[(i66 * i14) + i65] < 0) {
            int i67 = (i66 * i14) + i65;
            byte b12 = (byte) 1;
            bArr[i67] = b12;
            bArr[(i16 * i14) + (i14 - 2)] = b12;
        }
        int iB2 = fVarF.b() * i44;
        int iE2 = fVarF.e() * i45;
        ol1.b bVar6 = new ol1.b(fVarF.d(), (fVarF.e() * i45) + (fVarF.e() << 1));
        int i68 = 0;
        int i69 = 0;
        while (i69 < iE2) {
            int i72 = i69 % i45;
            if (i72 == 0) {
                int i73 = 0;
                for (int i74 = 0; i74 < fVarF.d(); i74++) {
                    bVar6.c(i73, i68, i74 % 2 == 0);
                    i73++;
                }
                z12 = true;
                i68++;
            } else {
                z12 = true;
            }
            int i75 = 0;
            int i76 = 0;
            ?? r12 = z12;
            while (i75 < iB2) {
                int i77 = i75 % i44;
                if (i77 == 0) {
                    i23 = i76;
                    bVar6.c(i76, i68, r12);
                    i23 = i76 + r12;
                }
                i23 = i76;
                bVar6.c(i23, i68, bArr[(i69 * i14) + i75] == r12);
                int i78 = i23 + 1;
                if (i77 == i44 - 1) {
                    bVar6.c(i78, i68, i69 % 2 == 0);
                    i76 = i23 + 2;
                } else {
                    i76 = i78;
                }
                i75++;
                r12 = 1;
            }
            int i79 = i68 + 1;
            if (i72 == i45 - 1) {
                int i81 = 0;
                for (int i82 = 0; i82 < fVarF.d(); i82++) {
                    bVar6.c(i81, i79, true);
                    i81++;
                }
                i22 = 1;
                i68 += 2;
            } else {
                i22 = 1;
                i68 = i79;
            }
            i69 += i22;
        }
        int i83 = bVar6.f64914b;
        int iMax = Math.max(200, i83);
        int i84 = bVar6.f64915c;
        int iMax2 = Math.max(200, i84);
        int iMin = Math.min(iMax / i83, iMax2 / i84);
        int iA = androidx.fragment.app.g0.a(i83, iMin, iMax, 2);
        int iA2 = androidx.fragment.app.g0.a(i84, iMin, iMax2, 2);
        if (200 < i84 || 200 < i83) {
            bVar = new hl1.b(i83, i84);
            i18 = 0;
            i19 = 0;
        } else {
            bVar = new hl1.b(200, 200);
            i18 = iA;
            i19 = iA2;
        }
        int[] iArr5 = bVar.f55077d;
        int length4 = iArr5.length;
        for (int i85 = 0; i85 < length4; i85++) {
            iArr5[i85] = 0;
        }
        int i86 = i19;
        int i87 = 0;
        while (i87 < i84) {
            int i88 = i18;
            int i89 = 0;
            while (i89 < i83) {
                if (bVar6.a(i89, i87) == 1) {
                    bVar.d(i88, i86, iMin, iMin);
                }
                i89++;
                i88 += iMin;
            }
            i87++;
            i86 += iMin;
        }
        return bVar;
    }

    @Override // com.google.android.play.core.splitinstall.internal.r
    public boolean b(Object obj, File file, File file2) {
        return true;
    }
}
