package ll1;

import android.taobao.windvane.jsbridge.api.d;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.j;
import com.google.zxing.pdf417.encoder.Compaction;
import hl1.b;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.EnumMap;
import java.util.Map;
import ml1.c;
import ml1.e;
import ml1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements j {
    public static b b(byte[][] bArr, int i) {
        int i2 = i * 2;
        int length = bArr[0].length + i2;
        int length2 = bArr.length + i2;
        b bVar = new b(length, length2);
        int[] iArr = bVar.d;
        int length3 = iArr.length;
        for (int i3 = 0; i3 < length3; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (length2 - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    bVar.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return bVar;
    }

    public static byte[][] c(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:112:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:146:0x0297  */
    /* JADX WARN: Code duplicated, block: B:147:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:151:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:152:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:153:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:156:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:159:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:161:0x0302 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x0304  */
    /* JADX WARN: Code duplicated, block: B:167:0x032a  */
    /* JADX WARN: Code duplicated, block: B:172:0x0341  */
    /* JADX WARN: Code duplicated, block: B:175:0x034f  */
    /* JADX WARN: Code duplicated, block: B:177:0x0352  */
    /* JADX WARN: Code duplicated, block: B:178:0x035d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0360  */
    /* JADX WARN: Code duplicated, block: B:182:0x036b  */
    /* JADX WARN: Code duplicated, block: B:183:0x036f  */
    /* JADX WARN: Code duplicated, block: B:186:0x0378  */
    /* JADX WARN: Code duplicated, block: B:188:0x038a A[LOOP:7: B:187:0x0388->B:188:0x038a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x045f A[LOOP:12: B:216:0x045d->B:217:0x045f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:220:0x047a  */
    /* JADX WARN: Code duplicated, block: B:221:0x0484  */
    /* JADX WARN: Code duplicated, block: B:244:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:246:0x050a  */
    /* JADX WARN: Code duplicated, block: B:252:0x018e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x01c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x01e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x033d A[EDGE_INSN: B:285:0x033d->B:170:0x033d BREAK  A[LOOP:6: B:155:0x02f0->B:169:0x0339], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0137  */
    /* JADX WARN: Code duplicated, block: B:57:0x013a  */
    /* JADX WARN: Code duplicated, block: B:59:0x013d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0143  */
    /* JADX WARN: Code duplicated, block: B:63:0x014d  */
    /* JADX WARN: Code duplicated, block: B:70:0x016a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0174  */
    /* JADX WARN: Code duplicated, block: B:79:0x0195  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c3 A[DONT_INVERT] */
    /* JADX WARN: Instruction removed from duplicated block: B:244:0x04ed, please report this as an issue */
    @Override // com.google.zxing.j
    public final b a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        int i3;
        int i4;
        int i5;
        int i6;
        CharacterSetECI characterSetECIByName;
        int length;
        int i7;
        boolean z;
        String str2;
        int i8;
        int i9;
        String string;
        int length2;
        float f;
        int i10;
        char c;
        int i11;
        int i12;
        StringBuilder sb;
        int i13;
        boolean z2;
        int iA;
        int i14;
        int i15;
        int i16;
        int[][] iArr;
        int i17;
        int i18;
        int[][] iArr2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        float f2;
        int i25;
        int iC;
        int i26;
        int length3;
        int i27;
        char c2;
        int i28;
        char c3;
        int length4;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        char cCharAt;
        int i35;
        int i36;
        char cCharAt2;
        char cCharAt3;
        int i37;
        int i38;
        if (barcodeFormat != BarcodeFormat.PDF_417) {
            throw new IllegalArgumentException("Can only encode PDF_417, but got ".concat(String.valueOf(barcodeFormat)));
        }
        Compaction compactionValueOf = Compaction.AUTO;
        EncodeHintType encodeHintType = EncodeHintType.PDF417_COMPACT;
        EnumMap enumMap = (EnumMap) map;
        boolean zBooleanValue = enumMap.containsKey(encodeHintType) ? Boolean.valueOf(enumMap.get(encodeHintType).toString()).booleanValue() : false;
        EncodeHintType encodeHintType2 = EncodeHintType.PDF417_COMPACTION;
        if (enumMap.containsKey(encodeHintType2)) {
            compactionValueOf = Compaction.valueOf(enumMap.get(encodeHintType2).toString());
        }
        EncodeHintType encodeHintType3 = EncodeHintType.PDF417_DIMENSIONS;
        if (enumMap.containsKey(encodeHintType3)) {
            ((c) enumMap.get(encodeHintType3)).getClass();
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        } else {
            i3 = 2;
            i4 = 30;
            i5 = 2;
            i6 = 30;
        }
        EncodeHintType encodeHintType4 = EncodeHintType.MARGIN;
        int i39 = enumMap.containsKey(encodeHintType4) ? Integer.parseInt(enumMap.get(encodeHintType4).toString()) : 30;
        EncodeHintType encodeHintType5 = EncodeHintType.ERROR_CORRECTION;
        int i40 = enumMap.containsKey(encodeHintType5) ? Integer.parseInt(enumMap.get(encodeHintType5).toString()) : 2;
        EncodeHintType encodeHintType6 = EncodeHintType.CHARACTER_SET;
        int[] iArr3 = null;
        Charset charsetForName = enumMap.containsKey(encodeHintType6) ? Charset.forName(enumMap.get(encodeHintType6).toString()) : null;
        String str3 = "Error correction level must be between 0 and 8!";
        if (i40 < 0 || i40 > 8) {
            throw new IllegalArgumentException("Error correction level must be between 0 and 8!");
        }
        int i41 = 1 << (i40 + 1);
        byte[] bArr = f.a;
        StringBuilder sb2 = new StringBuilder(str.length());
        Charset charset = f.e;
        if (charsetForName != null) {
            if (!charset.equals(charsetForName) && (characterSetECIByName = CharacterSetECI.getCharacterSetECIByName(charsetForName.name())) != null) {
                int value = characterSetECIByName.getValue();
                if (value >= 0 && value < 900) {
                    sb2.append((char) 927);
                    sb2.append((char) value);
                } else if (value < 810900) {
                    sb2.append((char) 926);
                    sb2.append((char) ((value / 900) - 1));
                    sb2.append((char) (value % 900));
                } else {
                    if (value >= 811800) {
                        throw new WriterException("ECI number not in valid range from 0..811799, but was ".concat(String.valueOf(value)));
                    }
                    sb2.append((char) 925);
                    sb2.append((char) (810900 - value));
                }
            }
            length = str.length();
            i7 = f.a.a[compactionValueOf.ordinal()];
            if (i7 != 1) {
                z = zBooleanValue;
                str2 = "Error correction level must be between 0 and 8!";
                i8 = i3;
                i9 = i39;
                f.c(0, length, 0, str, sb2);
            } else if (i7 != 2) {
                z = zBooleanValue;
                str2 = "Error correction level must be between 0 and 8!";
                i8 = i3;
                i9 = i39;
                byte[] bytes = str.getBytes(charsetForName);
                f.a(bytes.length, 1, sb2, bytes);
            } else if (i7 != 3) {
                i25 = 0;
                iC = 0;
                i26 = 0;
                while (i25 < length) {
                    length3 = str.length();
                    i27 = iC;
                    if (i25 < length3) {
                        cCharAt3 = str.charAt(i25);
                        i37 = 0;
                        i38 = i25;
                        for (c2 = '0'; cCharAt3 >= c2 && cCharAt3 <= '9' && i38 < length3; c2 = '0') {
                            i37++;
                            i38++;
                            if (i38 < length3) {
                                cCharAt3 = str.charAt(i38);
                            }
                        }
                        i28 = i37;
                    } else {
                        i28 = 0;
                    }
                    c3 = '\r';
                    if (i28 >= 13) {
                        sb2.append((char) 902);
                        f.b(sb2, i25, i28, str);
                        i25 += i28;
                        iC = 0;
                        i26 = 2;
                    } else {
                        length4 = str.length();
                        i29 = i25;
                        while (true) {
                            if (i29 < length4) {
                                i39 = i39;
                                cCharAt = str.charAt(i29);
                                str3 = str3;
                                i35 = i29;
                                i36 = 0;
                                while (i36 < c3) {
                                    if (cCharAt >= '0' || cCharAt > '9' || i35 >= length4) {
                                        c3 = '\r';
                                        break;
                                    }
                                    i36++;
                                    i35++;
                                    if (i35 < length4) {
                                        cCharAt = str.charAt(i35);
                                    }
                                    c3 = '\r';
                                }
                                if (i36 >= c3) {
                                    i30 = (i35 - i25) - i36;
                                    break;
                                }
                                if (i36 <= 0) {
                                    cCharAt2 = str.charAt(i35);
                                    if (cCharAt2 != '\t' || cCharAt2 == '\n' || cCharAt2 == c3 || (cCharAt2 >= ' ' && cCharAt2 <= '~')) {
                                        i29 = i35 + 1;
                                        c3 = '\r';
                                    } else {
                                        i29 = i35;
                                    }
                                } else {
                                    i29 = i35;
                                }
                            } else {
                                str3 = str3;
                                i39 = i39;
                            }
                            i30 = i29 - i25;
                            break;
                        }
                        if (i30 < 5 || i28 == length) {
                            i31 = i26;
                            if (i31 != 0) {
                                sb2.append((char) 900);
                                i32 = 0;
                                i26 = 0;
                            } else {
                                i26 = i31;
                                i32 = i27;
                            }
                            iC = f.c(i25, i30, i32, str, sb2);
                            i25 += i30;
                        } else {
                            CharsetEncoder charsetEncoderNewEncoder = charsetForName.newEncoder();
                            int length5 = str.length();
                            int i42 = i25;
                            while (i42 < length5) {
                                char cCharAt4 = str.charAt(i42);
                                int i43 = 0;
                                while (true) {
                                    if (i43 >= 13 || cCharAt4 < '0') {
                                        break;
                                    }
                                    if (cCharAt4 > '9' || (i34 = i42 + (i43 = i43 + 1)) >= length5) {
                                        break;
                                    }
                                    cCharAt4 = str.charAt(i34);
                                }
                                if (i43 >= 13) {
                                    break;
                                }
                                char cCharAt5 = str.charAt(i42);
                                if (!charsetEncoderNewEncoder.canEncode(cCharAt5)) {
                                    throw new WriterException("Non-encodable character detected: " + cCharAt5 + " (Unicode: " + ((int) cCharAt5) + ')');
                                }
                                i42++;
                            }
                            int i44 = i42 - i25;
                            if (i44 == 0) {
                                i44 = 1;
                            }
                            int i45 = i25 + i44;
                            byte[] bytes2 = str.substring(i25, i45).getBytes(charsetForName);
                            if (bytes2.length == 1) {
                                i33 = i26;
                                if (i33 == 0) {
                                    f.a(1, 0, sb2, bytes2);
                                    i26 = i33;
                                }
                                i25 = i45;
                                iC = i27;
                            } else {
                                i33 = i26;
                            }
                            f.a(bytes2.length, i33, sb2, bytes2);
                            i26 = 1;
                            i27 = 0;
                            i25 = i45;
                            iC = i27;
                        }
                        str3 = str3;
                        i39 = i39;
                    }
                }
                z = zBooleanValue;
                str2 = str3;
                i8 = i3;
                i9 = i39;
            } else {
                z = zBooleanValue;
                str2 = "Error correction level must be between 0 and 8!";
                i8 = i3;
                i9 = i39;
                sb2.append((char) 902);
                f.b(sb2, 0, length, str);
            }
            string = sb2.toString();
            length2 = string.length();
            f = BitmapDescriptorFactory.HUE_RED;
            for (i10 = i8; i10 <= i4; i10++) {
                i22 = length2 + 1 + i41;
                i23 = i22 / i10;
                i24 = i23 + 1;
                if (i10 * i24 < i22 + i10) {
                    i23 = i24;
                }
                if (i23 >= i5) {
                    break;
                }
                if (i23 <= i6) {
                    f2 = (((i10 * 17) + 69) * 0.357f) / (i23 * 2.0f);
                    if (iArr3 != null || Math.abs(f2 - 3.0f) <= Math.abs(f - 3.0f)) {
                        iArr3 = new int[]{i10, i23};
                        f = f2;
                    }
                }
            }
            if (iArr3 == null) {
                i19 = length2 + 1 + i41;
                i20 = i19 / i8;
                i21 = i20 + 1;
                if (i8 * i21 < i19 + i8) {
                    i20 = i21;
                }
                if (i20 < i5) {
                    c = 0;
                    iArr3 = new int[]{i8, i5};
                } else {
                    c = 0;
                }
            } else {
                c = 0;
            }
            if (iArr3 != null) {
                throw new WriterException("Unable to fit message in columns");
            }
            int i46 = iArr3[c];
            int i47 = iArr3[1];
            i11 = (i46 * i47) - i41;
            if (i11 > length2 + 1) {
                i12 = (i11 - length2) - 1;
            } else {
                i12 = 0;
            }
            if (length2 + i41 + 1 <= 929) {
                throw new WriterException("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
            }
            int i48 = length2 + i12 + 1;
            sb = new StringBuilder(i48);
            sb.append((char) i48);
            sb.append(string);
            for (i13 = 0; i13 < i12; i13++) {
                sb.append((char) 900);
            }
            String string2 = sb.toString();
            if (i40 >= 0 || i40 > 8) {
                throw new IllegalArgumentException(str2);
            }
            char[] cArr = new char[i41];
            int length6 = string2.length();
            for (int i49 = 0; i49 < length6; i49++) {
                int i50 = i41 - 1;
                int iCharAt = (string2.charAt(i49) + cArr[i50]) % 929;
                while (true) {
                    iArr2 = e.a;
                    if (i50 > 0) {
                        cArr[i50] = (char) ((cArr[i50 - 1] + (929 - ((iArr2[i40][i50] * iCharAt) % 929))) % 929);
                        i50--;
                    }
                }
                cArr[0] = (char) ((929 - ((iCharAt * iArr2[i40][0]) % 929)) % 929);
            }
            StringBuilder sb3 = new StringBuilder(i41);
            for (int i51 = i41 - 1; i51 >= 0; i51--) {
                char c4 = cArr[i51];
                if (c4 != 0) {
                    cArr[i51] = (char) (929 - c4);
                }
                sb3.append(cArr[i51]);
            }
            String string3 = sb3.toString();
            ml1.a aVar = new ml1.a(i47, i46);
            String strB = d.b(string2, string3);
            int i52 = 0;
            for (int i53 = 0; i53 < i47; i53++) {
                int i54 = i53 % 3;
                aVar.b++;
                ml1.d.a(130728, 17, aVar.a());
                if (i54 == 0) {
                    i15 = (i53 / 3) * 30;
                    iA = androidx.appcompat.widget.a.a(i47, 1, 3, i15);
                    i16 = i46 - 1;
                } else {
                    if (i54 == 1) {
                        i15 = (i53 / 3) * 30;
                        int i55 = i47 - 1;
                        iA = (i40 * 3) + i15 + (i55 % 3);
                        i16 = i55 / 3;
                    } else {
                        int i56 = (i53 / 3) * 30;
                        iA = (i46 - 1) + i56;
                        i14 = (i40 * 3) + i56 + ((i47 - 1) % 3);
                    }
                    iArr = ml1.d.a;
                    i17 = 17;
                    ml1.d.a(iArr[i54][iA], 17, aVar.a());
                    i18 = 0;
                    while (i18 < i46) {
                        ml1.d.a(iArr[i54][strB.charAt(i52)], i17, aVar.a());
                        i52++;
                        i18++;
                        i17 = 17;
                    }
                    if (z) {
                        ml1.d.a(260649, 1, aVar.a());
                    } else {
                        ml1.d.a(iArr[i54][i14], 17, aVar.a());
                        ml1.d.a(260649, 18, aVar.a());
                    }
                }
                i14 = i16 + i15;
                iArr = ml1.d.a;
                i17 = 17;
                ml1.d.a(iArr[i54][iA], 17, aVar.a());
                i18 = 0;
                while (i18 < i46) {
                    ml1.d.a(iArr[i54][strB.charAt(i52)], i17, aVar.a());
                    i52++;
                    i18++;
                    i17 = 17;
                }
                if (z) {
                    ml1.d.a(260649, 1, aVar.a());
                } else {
                    ml1.d.a(iArr[i54][i14], 17, aVar.a());
                    ml1.d.a(260649, 18, aVar.a());
                }
            }
            byte[][] bArrB = aVar.b(1, 4);
            if (bArrB[0].length < bArrB.length) {
                bArrB = c(bArrB);
                z2 = true;
            } else {
                z2 = false;
            }
            int length7 = 200 / bArrB[0].length;
            int length8 = 200 / bArrB.length;
            if (length7 >= length8) {
                length7 = length8;
            }
            if (length7 <= 1) {
                return b(bArrB, i9);
            }
            byte[][] bArrB2 = aVar.b(length7, length7 << 2);
            if (z2) {
                bArrB2 = c(bArrB2);
            }
            return b(bArrB2, i9);
        }
        charsetForName = charset;
        length = str.length();
        i7 = f.a.a[compactionValueOf.ordinal()];
        if (i7 != 1) {
            z = zBooleanValue;
            str2 = "Error correction level must be between 0 and 8!";
            i8 = i3;
            i9 = i39;
            f.c(0, length, 0, str, sb2);
        } else if (i7 != 2) {
            z = zBooleanValue;
            str2 = "Error correction level must be between 0 and 8!";
            i8 = i3;
            i9 = i39;
            byte[] bytes3 = str.getBytes(charsetForName);
            f.a(bytes3.length, 1, sb2, bytes3);
        } else if (i7 != 3) {
            i25 = 0;
            iC = 0;
            i26 = 0;
            while (i25 < length) {
                length3 = str.length();
                i27 = iC;
                if (i25 < length3) {
                    cCharAt3 = str.charAt(i25);
                    i37 = 0;
                    i38 = i25;
                    while (cCharAt3 >= c2) {
                        i37++;
                        i38++;
                        if (i38 < length3) {
                            cCharAt3 = str.charAt(i38);
                        }
                    }
                    i28 = i37;
                } else {
                    i28 = 0;
                }
                c3 = '\r';
                if (i28 >= 13) {
                    sb2.append((char) 902);
                    f.b(sb2, i25, i28, str);
                    i25 += i28;
                    iC = 0;
                    i26 = 2;
                } else {
                    length4 = str.length();
                    i29 = i25;
                    while (true) {
                        if (i29 < length4) {
                            i39 = i39;
                            cCharAt = str.charAt(i29);
                            str3 = str3;
                            i35 = i29;
                            i36 = 0;
                            while (i36 < c3) {
                                if (cCharAt >= '0') {
                                }
                                c3 = '\r';
                                break;
                            }
                            if (i36 >= c3) {
                                i30 = (i35 - i25) - i36;
                                break;
                            }
                            if (i36 <= 0) {
                                cCharAt2 = str.charAt(i35);
                                if (cCharAt2 != '\t') {
                                }
                                i29 = i35 + 1;
                                c3 = '\r';
                            } else {
                                i29 = i35;
                            }
                            if (i30 < 5) {
                                i31 = i26;
                                if (i31 != 0) {
                                    sb2.append((char) 900);
                                    i32 = 0;
                                    i26 = 0;
                                } else {
                                    i26 = i31;
                                    i32 = i27;
                                }
                                iC = f.c(i25, i30, i32, str, sb2);
                                i25 += i30;
                            } else {
                                i31 = i26;
                                if (i31 != 0) {
                                    sb2.append((char) 900);
                                    i32 = 0;
                                    i26 = 0;
                                } else {
                                    i26 = i31;
                                    i32 = i27;
                                }
                                iC = f.c(i25, i30, i32, str, sb2);
                                i25 += i30;
                            }
                            str3 = str3;
                            i39 = i39;
                        } else {
                            str3 = str3;
                            i39 = i39;
                        }
                        i30 = i29 - i25;
                        if (i30 < 5) {
                            i31 = i26;
                            if (i31 != 0) {
                                sb2.append((char) 900);
                                i32 = 0;
                                i26 = 0;
                            } else {
                                i26 = i31;
                                i32 = i27;
                            }
                            iC = f.c(i25, i30, i32, str, sb2);
                            i25 += i30;
                        } else {
                            i31 = i26;
                            if (i31 != 0) {
                                sb2.append((char) 900);
                                i32 = 0;
                                i26 = 0;
                            } else {
                                i26 = i31;
                                i32 = i27;
                            }
                            iC = f.c(i25, i30, i32, str, sb2);
                            i25 += i30;
                        }
                        str3 = str3;
                        i39 = i39;
                    }
                }
            }
            z = zBooleanValue;
            str2 = str3;
            i8 = i3;
            i9 = i39;
        } else {
            z = zBooleanValue;
            str2 = "Error correction level must be between 0 and 8!";
            i8 = i3;
            i9 = i39;
            sb2.append((char) 902);
            f.b(sb2, 0, length, str);
        }
        string = sb2.toString();
        length2 = string.length();
        f = BitmapDescriptorFactory.HUE_RED;
        while (i10 <= i4) {
            i22 = length2 + 1 + i41;
            i23 = i22 / i10;
            i24 = i23 + 1;
            if (i10 * i24 < i22 + i10) {
                i23 = i24;
            }
            if (i23 >= i5) {
                break;
                break;
            }
            if (i23 <= i6) {
                f2 = (((i10 * 17) + 69) * 0.357f) / (i23 * 2.0f);
                if (iArr3 != null) {
                }
                iArr3 = new int[]{i10, i23};
                f = f2;
            }
        }
        if (iArr3 == null) {
            i19 = length2 + 1 + i41;
            i20 = i19 / i8;
            i21 = i20 + 1;
            if (i8 * i21 < i19 + i8) {
                i20 = i21;
            }
            if (i20 < i5) {
                c = 0;
                iArr3 = new int[]{i8, i5};
            } else {
                c = 0;
            }
        } else {
            c = 0;
        }
        if (iArr3 != null) {
            throw new WriterException("Unable to fit message in columns");
        }
        int i410 = iArr3[c];
        int i411 = iArr3[1];
        i11 = (i410 * i411) - i41;
        if (i11 > length2 + 1) {
            i12 = (i11 - length2) - 1;
        } else {
            i12 = 0;
        }
        if (length2 + i41 + 1 <= 929) {
            throw new WriterException("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
        }
        int i412 = length2 + i12 + 1;
        sb = new StringBuilder(i412);
        sb.append((char) i412);
        sb.append(string);
        while (i13 < i12) {
            sb.append((char) 900);
        }
        String string4 = sb.toString();
        if (i40 >= 0) {
        }
        throw new IllegalArgumentException(str2);
    }
}
