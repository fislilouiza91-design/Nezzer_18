package nl1;

import androidx.core.app.q;
import androidx.fragment.app.g0;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.j;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.decoder.f;
import com.huawei.hms.framework.common.NetworkUtil;
import il1.d;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import ol1.c;
import ol1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements j {
    /* JADX WARN: Code duplicated, block: B:339:0x0625  */
    /* JADX WARN: Code duplicated, block: B:341:0x062c  */
    /* JADX WARN: Code duplicated, block: B:369:0x069d  */
    /* JADX WARN: Code duplicated, block: B:370:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:39:0x008a  */
    /* JADX WARN: Code duplicated, block: B:427:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:428:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:44:0x0099  */
    /* JADX WARN: Code duplicated, block: B:47:0x009f  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b4 A[EDGE_INSN: B:57:0x00b4->B:61:0x00be BREAK  A[LOOP:0: B:40:0x008d->B:54:0x00ac]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b9 A[EDGE_INSN: B:59:0x00b9->B:61:0x00be BREAK  A[LOOP:0: B:40:0x008d->B:54:0x00ac]] */
    /* JADX WARN: Code duplicated, block: B:60:0x00bc A[EDGE_INSN: B:60:0x00bc->B:61:0x00be BREAK  A[LOOP:0: B:40:0x008d->B:54:0x00ac]] */
    @Override // com.google.zxing.j
    public final hl1.b a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        Mode mode;
        int i3;
        f fVarC;
        int i4;
        int i5;
        byte[][] bArr;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        char c;
        CharacterSetECI characterSetECIByName;
        int i10;
        boolean z5;
        boolean z6;
        char cCharAt;
        int i11;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (barcodeFormat != BarcodeFormat.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(barcodeFormat)));
        }
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
        }
        ErrorCorrectionLevel errorCorrectionLevelValueOf = ErrorCorrectionLevel.L;
        EncodeHintType encodeHintType = EncodeHintType.ERROR_CORRECTION;
        if (map.containsKey(encodeHintType)) {
            errorCorrectionLevelValueOf = ErrorCorrectionLevel.valueOf(map.get(encodeHintType).toString());
        }
        EncodeHintType encodeHintType2 = EncodeHintType.MARGIN;
        int i12 = map.containsKey(encodeHintType2) ? Integer.parseInt(map.get(encodeHintType2).toString()) : 4;
        EncodeHintType encodeHintType3 = EncodeHintType.CHARACTER_SET;
        boolean zContainsKey = map.containsKey(encodeHintType3);
        String string = zContainsKey ? map.get(encodeHintType3).toString() : "ISO-8859-1";
        boolean zEquals = "Shift_JIS".equals(string);
        int[] iArr = c.a;
        if (!zEquals) {
            i10 = 0;
            z5 = false;
            z6 = false;
            while (true) {
                if (i10 >= str.length()) {
                    if (!z5) {
                        if (!z6) {
                            mode = Mode.BYTE;
                            break;
                        }
                        mode = Mode.NUMERIC;
                        break;
                    }
                    mode = Mode.ALPHANUMERIC;
                    break;
                }
                cCharAt = str.charAt(i10);
                if (cCharAt >= '0') {
                    if (cCharAt < '`') {
                        i11 = iArr[cCharAt];
                    } else {
                        i11 = -1;
                    }
                    if (i11 == -1) {
                        mode = Mode.BYTE;
                        break;
                    }
                    z5 = true;
                } else {
                    if (cCharAt < '`') {
                        i11 = iArr[cCharAt];
                    } else {
                        i11 = -1;
                    }
                    if (i11 == -1) {
                        mode = Mode.BYTE;
                        break;
                    }
                    z5 = true;
                }
                i10++;
            }
        } else {
            try {
                byte[] bytes = str.getBytes("Shift_JIS");
                int length = bytes.length;
                if (length % 2 != 0) {
                    i10 = 0;
                    z5 = false;
                    z6 = false;
                    while (true) {
                        if (i10 >= str.length()) {
                            if (!z5) {
                                if (!z6) {
                                    mode = Mode.BYTE;
                                    break;
                                }
                                mode = Mode.NUMERIC;
                                break;
                            }
                            mode = Mode.ALPHANUMERIC;
                            break;
                        }
                        cCharAt = str.charAt(i10);
                        if (cCharAt >= '0' || cCharAt > '9') {
                            if (cCharAt < '`') {
                                i11 = iArr[cCharAt];
                            } else {
                                i11 = -1;
                            }
                            if (i11 == -1) {
                                mode = Mode.BYTE;
                                break;
                            }
                            z5 = true;
                        } else {
                            z6 = true;
                        }
                        i10++;
                    }
                } else {
                    int i13 = 0;
                    while (true) {
                        if (i13 >= length) {
                            mode = Mode.KANJI;
                        } else {
                            int i14 = bytes[i13] & Draft_75.END_OF_FRAME;
                            if ((i14 < 129 || i14 > 159) && (i14 < 224 || i14 > 235)) {
                                i10 = 0;
                                z5 = false;
                                z6 = false;
                                while (true) {
                                    if (i10 >= str.length()) {
                                        if (!z5) {
                                            if (!z6) {
                                                mode = Mode.BYTE;
                                                break;
                                            }
                                            mode = Mode.NUMERIC;
                                            break;
                                        }
                                        mode = Mode.ALPHANUMERIC;
                                        break;
                                    }
                                    cCharAt = str.charAt(i10);
                                    if (cCharAt >= '0') {
                                        if (cCharAt < '`') {
                                            i11 = iArr[cCharAt];
                                        } else {
                                            i11 = -1;
                                        }
                                        if (i11 == -1) {
                                            mode = Mode.BYTE;
                                            break;
                                        }
                                        z5 = true;
                                    } else {
                                        if (cCharAt < '`') {
                                            i11 = iArr[cCharAt];
                                        } else {
                                            i11 = -1;
                                        }
                                        if (i11 == -1) {
                                            mode = Mode.BYTE;
                                            break;
                                        }
                                        z5 = true;
                                    }
                                    i10++;
                                }
                            } else {
                                i13 += 2;
                            }
                        }
                    }
                }
            } catch (UnsupportedEncodingException unused) {
            }
        }
        hl1.a aVar = new hl1.a();
        if (mode == Mode.BYTE && zContainsKey && (characterSetECIByName = CharacterSetECI.getCharacterSetECIByName(string)) != null) {
            aVar.b(Mode.ECI.getBits(), 4);
            aVar.b(characterSetECIByName.getValue(), 8);
        }
        EncodeHintType encodeHintType4 = EncodeHintType.GS1_FORMAT;
        if (map.containsKey(encodeHintType4) && Boolean.valueOf(map.get(encodeHintType4).toString()).booleanValue()) {
            i3 = 4;
            aVar.b(Mode.FNC1_FIRST_POSITION.getBits(), 4);
        } else {
            i3 = 4;
        }
        aVar.b(mode.getBits(), i3);
        hl1.a aVar2 = new hl1.a();
        int i15 = c.a.a[mode.ordinal()];
        if (i15 == 1) {
            int length2 = str.length();
            int i16 = 0;
            while (i16 < length2) {
                int iCharAt = str.charAt(i16) - '0';
                int i17 = i16 + 2;
                if (i17 < length2) {
                    aVar2.b(((str.charAt(i16 + 1) - '0') * 10) + (iCharAt * 100) + (str.charAt(i17) - '0'), 10);
                    i16 += 3;
                } else {
                    i16++;
                    if (i16 < length2) {
                        aVar2.b((iCharAt * 10) + (str.charAt(i16) - '0'), 7);
                        i16 = i17;
                    } else {
                        aVar2.b(iCharAt, 4);
                    }
                }
            }
        } else if (i15 == 2) {
            int length3 = str.length();
            int i18 = 0;
            while (i18 < length3) {
                char cCharAt2 = str.charAt(i18);
                int i19 = cCharAt2 < '`' ? iArr[cCharAt2] : -1;
                if (i19 == -1) {
                    throw new WriterException();
                }
                int i20 = i18 + 1;
                if (i20 < length3) {
                    char cCharAt3 = str.charAt(i20);
                    int i21 = cCharAt3 < '`' ? iArr[cCharAt3] : -1;
                    if (i21 == -1) {
                        throw new WriterException();
                    }
                    aVar2.b((i19 * 45) + i21, 11);
                    i18 += 2;
                } else {
                    aVar2.b(i19, 6);
                    i18 = i20;
                }
            }
        } else if (i15 == 3) {
            try {
                for (byte b : str.getBytes(string)) {
                    aVar2.b(b, 8);
                }
            } catch (UnsupportedEncodingException e) {
                throw new WriterException(e);
            }
        } else {
            if (i15 != 4) {
                throw new WriterException("Invalid mode: ".concat(String.valueOf(mode)));
            }
            try {
                byte[] bytes2 = str.getBytes("Shift_JIS");
                int length4 = bytes2.length;
                for (int i22 = 0; i22 < length4; i22 += 2) {
                    int i23 = ((bytes2[i22] & Draft_75.END_OF_FRAME) << 8) | (bytes2[i22 + 1] & Draft_75.END_OF_FRAME);
                    int i24 = (i23 < 33088 || i23 > 40956) ? (i23 < 57408 || i23 > 60351) ? -1 : i23 - 49472 : i23 - 33088;
                    if (i24 == -1) {
                        throw new WriterException("Invalid byte sequence");
                    }
                    aVar2.b(((i24 >> 8) * 192) + (i24 & 255), 13);
                }
            } catch (UnsupportedEncodingException e2) {
                throw new WriterException(e2);
            }
        }
        EncodeHintType encodeHintType5 = EncodeHintType.QR_VERSION;
        if (map.containsKey(encodeHintType5)) {
            fVarC = f.c(Integer.parseInt(map.get(encodeHintType5).toString()));
            int characterCountBits = mode.getCharacterCountBits(fVarC) + aVar.b + aVar2.b;
            int i25 = fVarC.d;
            f.b bVar = fVarC.c[errorCorrectionLevelValueOf.ordinal()];
            int i26 = 0;
            for (f.a aVar3 : bVar.b) {
                i26 += aVar3.a;
            }
            if (!(i25 - (i26 * bVar.a) >= (characterCountBits + 7) / 8)) {
                throw new WriterException("Data too big for requested version");
            }
        } else {
            int characterCountBits2 = mode.getCharacterCountBits(f.c(1)) + aVar.b + aVar2.b;
            int i27 = 1;
            while (true) {
                if (i27 > 40) {
                    throw new WriterException("Data too big");
                }
                f fVarC2 = f.c(i27);
                int i28 = fVarC2.d;
                f.b bVar2 = fVarC2.c[errorCorrectionLevelValueOf.ordinal()];
                f.a[] aVarArr = bVar2.b;
                int length5 = aVarArr.length;
                int i29 = 0;
                int i30 = 0;
                while (i29 < length5) {
                    int i31 = i29;
                    i30 += aVarArr[i31].a;
                    i29 = i31 + 1;
                }
                if (i28 - (i30 * bVar2.a) >= (characterCountBits2 + 7) / 8) {
                    int characterCountBits3 = mode.getCharacterCountBits(fVarC2) + aVar.b + aVar2.b;
                    int i32 = 1;
                    while (true) {
                        if (i32 > 40) {
                            throw new WriterException("Data too big");
                        }
                        f fVarC3 = f.c(i32);
                        int i33 = fVarC3.d;
                        f.b bVar3 = fVarC3.c[errorCorrectionLevelValueOf.ordinal()];
                        f.a[] aVarArr2 = bVar3.b;
                        int length6 = aVarArr2.length;
                        int i34 = 0;
                        int i35 = 0;
                        while (i34 < length6) {
                            int i36 = i34;
                            i35 += aVarArr2[i36].a;
                            i34 = i36 + 1;
                        }
                        if (i33 - (i35 * bVar3.a) >= (characterCountBits3 + 7) / 8) {
                            fVarC = fVarC3;
                            break;
                        }
                        i32++;
                    }
                } else {
                    i27++;
                }
            }
        }
        hl1.a aVar4 = new hl1.a();
        int i37 = aVar.b;
        aVar4.c(aVar4.b + i37);
        for (int i38 = 0; i38 < i37; i38++) {
            aVar4.a(aVar.d(i38));
        }
        int iE = mode == Mode.BYTE ? aVar2.e() : str.length();
        int characterCountBits4 = mode.getCharacterCountBits(fVarC);
        int i39 = 1 << characterCountBits4;
        if (iE >= i39) {
            StringBuilder sbA = androidx.recyclerview.widget.a.a(iE, " is bigger than ");
            sbA.append(i39 - 1);
            throw new WriterException(sbA.toString());
        }
        aVar4.b(iE, characterCountBits4);
        int i40 = aVar2.b;
        aVar4.c(aVar4.b + i40);
        for (int i41 = 0; i41 < i40; i41++) {
            aVar4.a(aVar2.d(i41));
        }
        f.b bVar4 = fVarC.c[errorCorrectionLevelValueOf.ordinal()];
        int i42 = 0;
        for (f.a aVar5 : bVar4.b) {
            i42 += aVar5.a;
        }
        int i43 = i42 * bVar4.a;
        int i44 = fVarC.d;
        int i45 = i44 - i43;
        int i46 = i45 << 3;
        if (aVar4.b > i46) {
            throw new WriterException("data bits cannot fit in the QR Code" + aVar4.b + " > " + i46);
        }
        for (int i47 = 0; i47 < 4 && aVar4.b < i46; i47++) {
            aVar4.a(false);
        }
        int i48 = aVar4.b & 7;
        if (i48 > 0) {
            while (i48 < 8) {
                aVar4.a(false);
                i48++;
            }
        }
        int iE2 = i45 - aVar4.e();
        for (int i49 = 0; i49 < iE2; i49++) {
            aVar4.b((i49 & 1) == 0 ? 236 : 17, 8);
        }
        if (aVar4.b != i46) {
            throw new WriterException("Bits size does not equal capacity");
        }
        int i50 = 0;
        for (f.a aVar6 : bVar4.b) {
            i50 += aVar6.a;
        }
        if (aVar4.e() != i45) {
            throw new WriterException("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i50);
        int i51 = 0;
        int i52 = 0;
        int iMax = 0;
        int iMax2 = 0;
        while (i51 < i50) {
            int[] iArr2 = new int[1];
            int i53 = i12;
            int[] iArr3 = new int[1];
            if (i51 >= i50) {
                throw new WriterException("Block ID too large");
            }
            int i54 = i44 % i50;
            int i55 = i50 - i54;
            int i56 = i44 / i50;
            int i57 = i45 / i50;
            int i58 = i57 + 1;
            int i59 = i56 - i57;
            int i60 = (i56 + 1) - i58;
            if (i59 != i60) {
                throw new WriterException("EC bytes mismatch");
            }
            if (i50 != i55 + i54) {
                throw new WriterException("RS blocks mismatch");
            }
            if (i44 != ((i58 + i60) * i54) + ((i57 + i59) * i55)) {
                throw new WriterException("Total bytes mismatch");
            }
            if (i51 < i55) {
                c = 0;
                iArr2[0] = i57;
                iArr3[0] = i59;
            } else {
                c = 0;
                iArr2[0] = i58;
                iArr3[0] = i60;
            }
            int i61 = iArr2[c];
            byte[] bArr2 = new byte[i61];
            int i62 = i52 << 3;
            int i63 = 0;
            while (i63 < i61) {
                int i64 = i51;
                int i65 = i63;
                int i66 = i62;
                int i67 = i50;
                int i68 = 0;
                for (int i69 = 0; i69 < 8; i69++) {
                    if (aVar4.d(i66)) {
                        i68 = (1 << (7 - i69)) | i68;
                    }
                    i66++;
                }
                bArr2[i65] = (byte) i68;
                i50 = i67;
                i51 = i64;
                i62 = i66;
                i63 = i65 + 1;
            }
            int i70 = i51;
            int i72 = i50;
            int i73 = iArr3[0];
            int[] iArr4 = new int[i61 + i73];
            for (int i74 = 0; i74 < i61; i74++) {
                iArr4[i74] = bArr2[i74] & Draft_75.END_OF_FRAME;
            }
            new d(il1.a.l).a(iArr4, i73);
            byte[] bArr3 = new byte[i73];
            int i75 = 0;
            while (i75 < i73) {
                int[] iArr5 = iArr4;
                bArr3[i75] = (byte) iArr5[i61 + i75];
                i75++;
                iArr4 = iArr5;
            }
            arrayList.add(new ol1.a(bArr2, bArr3));
            iMax = Math.max(iMax, i61);
            iMax2 = Math.max(iMax2, i73);
            i52 += iArr2[0];
            i51 = i70 + 1;
            i12 = i53;
            i50 = i72;
        }
        int i76 = i12;
        if (i45 != i52) {
            throw new WriterException("Data bytes does not match offset");
        }
        hl1.a aVar7 = new hl1.a();
        for (int i77 = 0; i77 < iMax; i77++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArr4 = ((ol1.a) it.next()).a;
                if (i77 < bArr4.length) {
                    aVar7.b(bArr4[i77], 8);
                }
            }
        }
        for (int i78 = 0; i78 < iMax2; i78++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArr5 = ((ol1.a) it2.next()).b;
                if (i78 < bArr5.length) {
                    aVar7.b(bArr5[i78], 8);
                }
            }
        }
        if (i44 != aVar7.e()) {
            StringBuilder sbA2 = q.a(i44, "Interleaving error: ", " and ");
            sbA2.append(aVar7.e());
            sbA2.append(" differ.");
            throw new WriterException(sbA2.toString());
        }
        int i79 = (fVarC.a * 4) + 17;
        ol1.b bVar5 = new ol1.b(i79, i79);
        int i80 = NetworkUtil.UNAVAILABLE;
        int i81 = 0;
        int i82 = -1;
        while (true) {
            i4 = bVar5.b;
            i5 = bVar5.c;
            if (i81 >= 8) {
                break;
            }
            e.a(aVar7, errorCorrectionLevelValueOf, fVarC, i81, bVar5);
            int iA = ol1.d.a(bVar5, false) + ol1.d.a(bVar5, true);
            int i83 = 0;
            int i84 = 0;
            while (true) {
                int i85 = i5 - 1;
                bArr = bVar5.a;
                if (i83 >= i85) {
                    break;
                }
                byte[] bArr6 = bArr[i83];
                int i86 = i84;
                int i87 = 0;
                while (i87 < i4 - 1) {
                    byte b2 = bArr6[i87];
                    int i88 = i87 + 1;
                    int i89 = i83;
                    if (b2 == bArr6[i88]) {
                        byte[] bArr7 = bArr[i89 + 1];
                        if (b2 == bArr7[i87] && b2 == bArr7[i88]) {
                            i86++;
                        }
                    }
                    i87 = i88;
                    i83 = i89;
                }
                i83++;
                i84 = i86;
            }
            int i90 = (i84 * 3) + iA;
            int i91 = 0;
            int i92 = 0;
            while (i91 < i5) {
                int i93 = 0;
                while (i93 < i4) {
                    byte[] bArr8 = bArr[i91];
                    int i94 = i92;
                    int i95 = i93 + 6;
                    if (i95 < i4) {
                        i6 = i90;
                        if (bArr8[i93] == 1 && bArr8[i93 + 1] == 0 && bArr8[i93 + 2] == 1 && bArr8[i93 + 3] == 1 && bArr8[i93 + 4] == 1 && bArr8[i93 + 5] == 0 && bArr8[i95] == 1) {
                            int iMax3 = Math.max(i93 - 4, 0);
                            int iMin = Math.min(i93, bArr8.length);
                            while (true) {
                                if (iMax3 >= iMin) {
                                    z3 = true;
                                    break;
                                }
                                int i96 = iMax3;
                                int i97 = iMin;
                                if (bArr8[i96] == 1) {
                                    z3 = false;
                                    break;
                                }
                                iMax3 = i96 + 1;
                                iMin = i97;
                            }
                            if (z3) {
                                i7 = i81;
                            } else {
                                i7 = i81;
                                int iMax4 = Math.max(i93 + 7, 0);
                                int iMin2 = Math.min(i93 + 11, bArr8.length);
                                while (true) {
                                    if (iMax4 >= iMin2) {
                                        z4 = true;
                                        break;
                                    }
                                    int i98 = iMax4;
                                    if (bArr8[iMax4] == 1) {
                                        z4 = false;
                                        break;
                                    }
                                    iMax4 = i98 + 1;
                                }
                                if (z4) {
                                }
                                i8 = i91 + 6;
                                if (i8 < i5) {
                                    byte b3 = 1;
                                    if (bArr[i91][i93] != 1 && bArr[i91 + 1][i93] == 0 && bArr[i91 + 2][i93] == 1 && bArr[i91 + 3][i93] == 1 && bArr[i91 + 4][i93] == 1 && bArr[i91 + 5][i93] == 0 && bArr[i8][i93] == 1) {
                                        int iMax5 = Math.max(i91 - 4, 0);
                                        int iMin3 = Math.min(i91, bArr.length);
                                        while (true) {
                                            if (iMax5 >= iMin3) {
                                                i9 = i91;
                                                z = true;
                                                break;
                                            }
                                            i9 = i91;
                                            if (bArr[iMax5][i93] == b3) {
                                                z = false;
                                                break;
                                            }
                                            iMax5++;
                                            i91 = i9;
                                            b3 = 1;
                                        }
                                        if (z) {
                                            i92++;
                                        } else {
                                            int iMax6 = Math.max(i9 + 7, 0);
                                            int iMin4 = Math.min(i9 + 11, bArr.length);
                                            while (true) {
                                                if (iMax6 >= iMin4) {
                                                    z2 = true;
                                                    break;
                                                }
                                                if (bArr[iMax6][i93] == 1) {
                                                    z2 = false;
                                                    break;
                                                }
                                                iMax6++;
                                            }
                                            if (z2) {
                                                i92++;
                                            }
                                        }
                                    } else {
                                        i9 = i91;
                                    }
                                } else {
                                    i9 = i91;
                                }
                                i93++;
                                i90 = i6;
                                i81 = i7;
                                i91 = i9;
                            }
                            i92 = i94 + 1;
                            i8 = i91 + 6;
                            if (i8 < i5) {
                                byte b4 = 1;
                                if (bArr[i91][i93] != 1) {
                                    i9 = i91;
                                } else {
                                    i9 = i91;
                                }
                            } else {
                                i9 = i91;
                            }
                            i93++;
                            i90 = i6;
                            i81 = i7;
                            i91 = i9;
                        }
                        i92 = i94;
                        i8 = i91 + 6;
                        if (i8 < i5) {
                            byte b5 = 1;
                            if (bArr[i91][i93] != 1) {
                                i9 = i91;
                            } else {
                                i9 = i91;
                            }
                        } else {
                            i9 = i91;
                        }
                        i93++;
                        i90 = i6;
                        i81 = i7;
                        i91 = i9;
                    } else {
                        i6 = i90;
                    }
                    i7 = i81;
                    i92 = i94;
                    i8 = i91 + 6;
                    if (i8 < i5) {
                        byte b6 = 1;
                        if (bArr[i91][i93] != 1) {
                            i9 = i91;
                        } else {
                            i9 = i91;
                        }
                    } else {
                        i9 = i91;
                    }
                    i93++;
                    i90 = i6;
                    i81 = i7;
                    i91 = i9;
                }
                i91++;
            }
            int i99 = i81;
            int i100 = (i92 * 40) + i90;
            int i101 = 0;
            for (int i102 = 0; i102 < i5; i102++) {
                byte[] bArr9 = bArr[i102];
                for (int i103 = 0; i103 < i4; i103++) {
                    int i104 = i101;
                    i101 = bArr9[i103] == 1 ? i104 + 1 : i104;
                }
            }
            int i105 = i5 * i4;
            int iAbs = (((Math.abs((i101 << 1) - i105) * 10) / i105) * 10) + i100;
            if (iAbs < i80) {
                i80 = iAbs;
                i82 = i99;
            }
            i81 = i99 + 1;
        }
        e.a(aVar7, errorCorrectionLevelValueOf, fVarC, i82, bVar5);
        int i106 = i76 << 1;
        int i107 = i4 + i106;
        int i108 = i106 + i5;
        int iMax7 = Math.max(i, i107);
        int iMax8 = Math.max(i2, i108);
        int iMin5 = Math.min(iMax7 / i107, iMax8 / i108);
        int iA2 = g0.a(i4, iMin5, iMax7, 2);
        int iA3 = g0.a(i5, iMin5, iMax8, 2);
        hl1.b bVar6 = new hl1.b(iMax7, iMax8);
        int i109 = 0;
        while (i109 < i5) {
            int i110 = iA2;
            int i111 = 0;
            while (i111 < i4) {
                if (bVar5.a(i111, i109) == 1) {
                    bVar6.d(i110, iA3, iMin5, iMin5);
                }
                i111++;
                i110 += iMin5;
            }
            i109++;
            iA3 += iMin5;
        }
        return bVar6;
    }
}
