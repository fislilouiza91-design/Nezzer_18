package fl1;

import androidx.core.os.l;
import androidx.fragment.app.g0;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.j;
import gl1.c;
import gl1.d;
import gl1.f;
import gl1.g;
import hl1.b;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements j {
    /* JADX WARN: Code duplicated, block: B:30:0x0087  */
    @Override // com.google.zxing.j
    public final b a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) {
        byte[] bArr;
        int i3;
        int i4;
        int i5;
        boolean z;
        int iAbs;
        int i6;
        hl1.a aVarC;
        hl1.a aVarB;
        int i7;
        int i8;
        int i9;
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        EncodeHintType encodeHintType = EncodeHintType.CHARACTER_SET;
        EnumMap enumMap = (EnumMap) map;
        if (enumMap.containsKey(encodeHintType)) {
            charsetForName = Charset.forName(enumMap.get(encodeHintType).toString());
        }
        EncodeHintType encodeHintType2 = EncodeHintType.ERROR_CORRECTION;
        int i10 = enumMap.containsKey(encodeHintType2) ? Integer.parseInt(enumMap.get(encodeHintType2).toString()) : 33;
        EncodeHintType encodeHintType3 = EncodeHintType.AZTEC_LAYERS;
        int i11 = enumMap.containsKey(encodeHintType3) ? Integer.parseInt(enumMap.get(encodeHintType3).toString()) : 0;
        if (barcodeFormat != BarcodeFormat.AZTEC) {
            throw new IllegalArgumentException("Can only encode AZTEC, but got ".concat(String.valueOf(barcodeFormat)));
        }
        d dVar = new d(str.getBytes(charsetForName));
        List<f> listSingletonList = Collections.singletonList(f.e);
        int i12 = 0;
        while (true) {
            bArr = dVar.a;
            int i13 = 4;
            i3 = 3;
            int i14 = 2;
            if (i12 >= bArr.length) {
                break;
            }
            int i15 = i12 + 1;
            byte b = i15 < bArr.length ? bArr[i15] : (byte) 0;
            byte b2 = bArr[i12];
            if (b2 != 13) {
                if (b2 != 44) {
                    if (b2 != 46) {
                        if (b2 == 58 && b == 32) {
                            i8 = 5;
                        } else {
                            i8 = 0;
                        }
                    } else if (b == 32) {
                        i8 = 3;
                    } else {
                        i8 = 0;
                    }
                } else if (b == 32) {
                    i8 = 4;
                } else {
                    i8 = 0;
                }
            } else if (b == 10) {
                i8 = 2;
            } else {
                i8 = 0;
            }
            if (i8 > 0) {
                LinkedList linkedList = new LinkedList();
                for (f fVar : listSingletonList) {
                    f fVarB = fVar.b(i12);
                    linkedList.add(fVarB.d(4, i8));
                    if (fVar.a != 4) {
                        linkedList.add(fVarB.e(4, i8));
                    }
                    if (i8 == 3 || i8 == 4) {
                        linkedList.add(fVarB.d(2, 16 - i8).d(2, 1));
                    }
                    if (fVar.c > 0) {
                        linkedList.add(fVar.a(i12).a(i15));
                    }
                }
                listSingletonList = d.a(linkedList);
                i12 = i15;
            } else {
                LinkedList linkedList2 = new LinkedList();
                for (f fVar2 : listSingletonList) {
                    char c = (char) (bArr[i12] & Draft_75.END_OF_FRAME);
                    int i16 = fVar2.a;
                    int[][] iArr = d.d;
                    boolean z2 = iArr[i16][c] > 0;
                    int i17 = 0;
                    f fVarB2 = null;
                    while (true) {
                        i9 = fVar2.a;
                        if (i17 > i13) {
                            break;
                        }
                        int i18 = iArr[i17][c];
                        if (i18 > 0) {
                            if (fVarB2 == null) {
                                fVarB2 = fVar2.b(i12);
                            }
                            if (!z2 || i17 == i9 || i17 == i14) {
                                linkedList2.add(fVarB2.d(i17, i18));
                            }
                            if (!z2 && d.e[i9][i17] >= 0) {
                                linkedList2.add(fVarB2.e(i17, i18));
                            }
                        }
                        i17++;
                        i13 = 4;
                        i14 = 2;
                    }
                    if (fVar2.c > 0 || iArr[i9][c] == 0) {
                        linkedList2.add(fVar2.a(i12));
                    }
                    i13 = 4;
                    i14 = 2;
                }
                listSingletonList = d.a(linkedList2);
            }
            i12++;
        }
        f fVar3 = (f) Collections.min(listSingletonList, new c());
        fVar3.getClass();
        LinkedList linkedList3 = new LinkedList();
        for (g gVar = fVar3.b(bArr.length).b; gVar != null; gVar = gVar.a) {
            linkedList3.addFirst(gVar);
        }
        hl1.a aVar = new hl1.a();
        Iterator it = linkedList3.iterator();
        while (it.hasNext()) {
            ((g) it.next()).a(aVar, bArr);
        }
        int i19 = aVar.b;
        int iA = com.alibaba.fastjson.serializer.b.a(i19, i10, 100, 11);
        int i20 = i19 + iA;
        int[] iArr2 = gl1.b.a;
        if (i11 != 0) {
            z = i11 < 0;
            iAbs = Math.abs(i11);
            if (iAbs > (z ? 4 : 32)) {
                throw new IllegalArgumentException(l.c(i11, "Illegal value ", " for layers"));
            }
            i6 = ((z ? 88 : 112) + (iAbs << 4)) * iAbs;
            i5 = iArr2[iAbs];
            int i21 = i6 - (i6 % i5);
            aVarC = gl1.b.c(aVar, i5);
            int i22 = aVarC.b;
            if (iA + i22 > i21) {
                throw new IllegalArgumentException("Data to large for user specified layer");
            }
            if (z && i22 > (i5 << 6)) {
                throw new IllegalArgumentException("Data to large for user specified layer");
            }
        } else {
            int i23 = 0;
            int i24 = 0;
            hl1.a aVarC2 = null;
            while (true) {
                if (i23 > 32) {
                    throw new IllegalArgumentException("Data too large for an Aztec code");
                }
                boolean z3 = i23 <= i3;
                int i25 = z3 ? i23 + 1 : i23;
                int i26 = ((z3 ? 88 : 112) + (i25 << 4)) * i25;
                if (i20 <= i26) {
                    if (aVarC2 == null || i24 != iArr2[i25]) {
                        i4 = iArr2[i25];
                        aVarC2 = gl1.b.c(aVar, i4);
                    } else {
                        i4 = i24;
                    }
                    int i27 = i26 - (i26 % i4);
                    if ((!z3 || aVarC2.b <= (i4 << 6)) && aVarC2.b + iA <= i27) {
                        i5 = i4;
                        z = z3;
                        iAbs = i25;
                        i6 = i26;
                        aVarC = aVarC2;
                        break;
                    }
                    i24 = i4;
                }
                i23++;
                i3 = 3;
            }
        }
        hl1.a aVarB2 = gl1.b.b(aVarC, i6, i5);
        int i28 = aVarC.b / i5;
        hl1.a aVar2 = new hl1.a();
        if (z) {
            aVar2.b(iAbs - 1, 2);
            aVar2.b(i28 - 1, 6);
            aVarB = gl1.b.b(aVar2, 28, 4);
        } else {
            aVar2.b(iAbs - 1, 5);
            aVar2.b(i28 - 1, 11);
            aVarB = gl1.b.b(aVar2, 40, 4);
        }
        int i29 = (z ? 11 : 14) + (iAbs << 2);
        int[] iArr3 = new int[i29];
        if (z) {
            for (int i30 = 0; i30 < i29; i30++) {
                iArr3[i30] = i30;
            }
            i7 = i29;
        } else {
            int i31 = i29 / 2;
            i7 = (((i31 - 1) / 15) * 2) + i29 + 1;
            int i32 = i7 / 2;
            for (int i33 = 0; i33 < i31; i33++) {
                int i34 = (i33 / 15) + i33;
                iArr3[(i31 - i33) - 1] = (i32 - i34) - 1;
                iArr3[i31 + i33] = i34 + i32 + 1;
            }
        }
        b bVar = new b(i7, i7);
        int i35 = 0;
        for (int i36 = 0; i36 < iAbs; i36++) {
            int i37 = ((iAbs - i36) << 2) + (z ? 9 : 12);
            for (int i38 = 0; i38 < i37; i38++) {
                int i39 = i38 << 1;
                for (int i40 = 0; i40 < 2; i40++) {
                    if (aVarB2.d(i35 + i39 + i40)) {
                        int i41 = i36 << 1;
                        bVar.c(iArr3[i41 + i40], iArr3[i41 + i38]);
                    }
                    if (aVarB2.d((i37 << 1) + i35 + i39 + i40)) {
                        int i42 = i36 << 1;
                        bVar.c(iArr3[i42 + i38], iArr3[((i29 - 1) - i42) - i40]);
                    }
                    if (aVarB2.d((i37 << 2) + i35 + i39 + i40)) {
                        int i43 = (i29 - 1) - (i36 << 1);
                        bVar.c(iArr3[i43 - i40], iArr3[i43 - i38]);
                    }
                    if (aVarB2.d((i37 * 6) + i35 + i39 + i40)) {
                        int i44 = i36 << 1;
                        bVar.c(iArr3[((i29 - 1) - i44) - i38], iArr3[i44 + i40]);
                    }
                }
            }
            i35 += i37 << 3;
        }
        int i45 = i7 / 2;
        if (z) {
            for (int i46 = 0; i46 < 7; i46++) {
                int i47 = (i45 - 3) + i46;
                if (aVarB.d(i46)) {
                    bVar.c(i47, i45 - 5);
                }
                if (aVarB.d(i46 + 7)) {
                    bVar.c(i45 + 5, i47);
                }
                if (aVarB.d(20 - i46)) {
                    bVar.c(i47, i45 + 5);
                }
                if (aVarB.d(27 - i46)) {
                    bVar.c(i45 - 5, i47);
                }
            }
        } else {
            for (int i48 = 0; i48 < 10; i48++) {
                int i49 = (i48 / 5) + (i45 - 5) + i48;
                if (aVarB.d(i48)) {
                    bVar.c(i49, i45 - 7);
                }
                if (aVarB.d(i48 + 10)) {
                    bVar.c(i45 + 7, i49);
                }
                if (aVarB.d(29 - i48)) {
                    bVar.c(i49, i45 + 7);
                }
                if (aVarB.d(39 - i48)) {
                    bVar.c(i45 - 7, i49);
                }
            }
        }
        if (z) {
            gl1.b.a(bVar, i45, 5);
        } else {
            gl1.b.a(bVar, i45, 7);
            int i50 = 0;
            int i51 = 0;
            while (i50 < (i29 / 2) - 1) {
                for (int i52 = i45 & 1; i52 < i7; i52 += 2) {
                    int i53 = i45 - i51;
                    bVar.c(i53, i52);
                    int i54 = i45 + i51;
                    bVar.c(i54, i52);
                    bVar.c(i52, i53);
                    bVar.c(i52, i54);
                }
                i50 += 15;
                i51 += 16;
            }
        }
        int i55 = bVar.a;
        int iMax = Math.max(200, i55);
        int i56 = bVar.b;
        int iMax2 = Math.max(200, i56);
        int iMin = Math.min(iMax / i55, iMax2 / i56);
        int iA2 = g0.a(i55, iMin, iMax, 2);
        int iA3 = g0.a(i56, iMin, iMax2, 2);
        b bVar2 = new b(iMax, iMax2);
        int i57 = 0;
        while (i57 < i56) {
            int i58 = iA2;
            int i59 = 0;
            while (i59 < i55) {
                if (bVar.b(i59, i57)) {
                    bVar2.d(i58, iA3, iMin, iMin);
                }
                i59++;
                i58 += iMin;
            }
            i57++;
            iA3 += iMin;
        }
        return bVar2;
    }
}
