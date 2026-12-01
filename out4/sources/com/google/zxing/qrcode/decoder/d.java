package com.google.zxing.qrcode.decoder;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.google.android.play.core.splitinstall.internal.f0;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import java.util.ArrayList;
import java.util.Hashtable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    public final il1.c a = new il1.c(il1.a.l);

    /* JADX WARN: Code duplicated, block: B:141:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:158:0x031b  */
    /* JADX WARN: Code duplicated, block: B:159:0x031d  */
    /* JADX WARN: Code duplicated, block: B:162:0x0329 A[LOOP:19: B:169:0x0204->B:162:0x0329, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:202:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x030f A[SYNTHETIC] */
    public final hl1.d a(a aVar, Hashtable hashtable) throws ChecksumException, FormatException {
        int i;
        ArrayList arrayList;
        int i2;
        int iB;
        int iB2;
        ArrayList arrayList2;
        f fVarC = aVar.c();
        ErrorCorrectionLevel errorCorrectionLevel = aVar.b().a;
        e eVarB = aVar.b();
        f fVarC2 = aVar.c();
        DataMask dataMask = DataMask.values()[eVarB.b];
        hl1.b bVar = aVar.a;
        int i3 = bVar.b;
        dataMask.unmaskBitMatrix(bVar, i3);
        int i4 = fVarC2.a * 4;
        int i5 = i4 + 17;
        hl1.b bVar2 = new hl1.b(i5, i5);
        bVar2.d(0, 0, 9, 9);
        int i6 = i4 + 9;
        bVar2.d(i6, 0, 8, 9);
        bVar2.d(0, i6, 9, 8);
        int[] iArr = fVarC2.b;
        int iB3 = -1;
        int length = iArr.length;
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = iArr[i7] - 2;
            for (int i9 = 0; i9 < length; i9++) {
                if ((i7 != 0 || (i9 != 0 && i9 != length - 1)) && (i7 != length - 1 || i9 != 0)) {
                    bVar2.d(iArr[i9] - 2, i8, 5, 5);
                }
            }
        }
        int i10 = 6;
        bVar2.d(6, 9, 1, i4);
        bVar2.d(9, 6, i4, 1);
        if (fVarC2.a > 6) {
            int i11 = i4 + 6;
            bVar2.d(i11, 0, 3, 6);
            bVar2.d(0, i11, 6, 3);
        }
        int i12 = fVarC2.d;
        byte[] bArr = new byte[i12];
        int i13 = i3 - 1;
        int i14 = i13;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        boolean z = true;
        while (i14 > 0) {
            if (i14 == i10) {
                i14--;
            }
            int i18 = 0;
            while (i18 < i3) {
                int i19 = z ? i13 - i18 : i18;
                int i20 = i18;
                for (int i21 = 0; i21 < 2; i21++) {
                    int i22 = i14 - i21;
                    if (!bVar2.b(i22, i19)) {
                        i16++;
                        int i23 = i17 << 1;
                        int i24 = bVar.b(i22, i19) ? i23 | 1 : i23;
                        if (i16 == 8) {
                            bArr[i15] = (byte) i24;
                            i15++;
                            i16 = 0;
                            i17 = 0;
                        } else {
                            i17 = i24;
                        }
                    }
                }
                i18 = i20 + 1;
            }
            z = !z;
            i14 -= 2;
            i10 = 6;
        }
        if (i15 != i12) {
            throw FormatException.getFormatInstance();
        }
        if (i12 != fVarC.d) {
            throw new IllegalArgumentException();
        }
        f.b bVar3 = fVarC.c[errorCorrectionLevel.ordinal()];
        f.a[] aVarArr = bVar3.b;
        int i25 = 0;
        for (f.a aVar2 : aVarArr) {
            i25 += aVar2.a;
        }
        b[] bVarArr = new b[i25];
        int length2 = aVarArr.length;
        int i26 = 0;
        int i27 = 0;
        while (true) {
            i = bVar3.a;
            if (i27 >= length2) {
                break;
            }
            f.a aVar3 = aVarArr[i27];
            int i28 = 0;
            while (i28 < aVar3.a) {
                int i29 = aVar3.b;
                bVarArr[i26] = new b(i29, new byte[i + i29]);
                i28++;
                i26++;
                bVar3 = bVar3;
            }
            i27++;
        }
        int length3 = bVarArr[0].b.length;
        int i30 = i25 - 1;
        while (i30 >= 0 && bVarArr[i30].b.length != length3) {
            i30--;
        }
        int i31 = i30 + 1;
        int i32 = length3 - i;
        int i33 = 0;
        int i34 = 0;
        while (i33 < i32) {
            int i35 = i34;
            int i36 = 0;
            while (i36 < i26) {
                bVarArr[i36].b[i33] = bArr[i35];
                i36++;
                i35++;
            }
            i33++;
            i34 = i35;
        }
        int i37 = i31;
        while (i37 < i26) {
            bVarArr[i37].b[i32] = bArr[i34];
            i37++;
            i34++;
        }
        int length4 = bVarArr[0].b.length;
        while (i32 < length4) {
            int i38 = i34;
            int i39 = 0;
            while (i39 < i26) {
                bVarArr[i39].b[i39 < i31 ? i32 : i32 + 1] = bArr[i38];
                i39++;
                i38++;
            }
            i32++;
            i34 = i38;
        }
        int i40 = 0;
        for (int i41 = 0; i41 < i25; i41++) {
            i40 += bVarArr[i41].a;
        }
        byte[] bArr2 = new byte[i40];
        int i42 = 0;
        for (int i43 = 0; i43 < i25; i43++) {
            b bVar4 = bVarArr[i43];
            byte[] bArr3 = bVar4.b;
            int i44 = bVar4.a;
            int length5 = bArr3.length;
            int[] iArr2 = new int[length5];
            for (int i45 = 0; i45 < length5; i45++) {
                iArr2[i45] = bArr3[i45] & Draft_75.END_OF_FRAME;
            }
            try {
                this.a.a(iArr2, bArr3.length - i44);
                for (int i46 = 0; i46 < i44; i46++) {
                    bArr3[i46] = (byte) iArr2[i46];
                }
                int i47 = 0;
                while (i47 < i44) {
                    bArr2[i42] = bArr3[i47];
                    i47++;
                    i42++;
                }
            } catch (ReedSolomonException unused) {
                throw ChecksumException.getChecksumInstance();
            }
        }
        char[] cArr = c.a;
        hl1.c cVar = new hl1.c(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList3 = new ArrayList(1);
        int iB4 = -1;
        boolean z2 = false;
        CharacterSetECI characterSetECIByValue = null;
        while (true) {
            try {
                Mode modeForBits = cVar.a() < 4 ? Mode.TERMINATOR : Mode.forBits(cVar.b(4));
                int[] iArr3 = c.a.a;
                switch (iArr3[modeForBits.ordinal()]) {
                    case 5:
                        arrayList = arrayList3;
                        i2 = iB4;
                        if (modeForBits == Mode.TERMINATOR) {
                            String string = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList2 = null;
                            } else {
                                arrayList2 = arrayList;
                            }
                            return new hl1.d(bArr2, string, arrayList2, errorCorrectionLevel.toString(), iB3, i2);
                        }
                        iB4 = i2;
                        arrayList3 = arrayList;
                        break;
                        break;
                    case 6:
                    case 7:
                        arrayList = arrayList3;
                        i2 = iB4;
                        z2 = true;
                        if (modeForBits == Mode.TERMINATOR) {
                            String string2 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList2 = null;
                            } else {
                                arrayList2 = arrayList;
                            }
                            return new hl1.d(bArr2, string2, arrayList2, errorCorrectionLevel.toString(), iB3, i2);
                        }
                        iB4 = i2;
                        arrayList3 = arrayList;
                        break;
                        break;
                    case 8:
                        arrayList = arrayList3;
                        if (cVar.a() < 16) {
                            throw FormatException.getFormatInstance();
                        }
                        iB3 = cVar.b(8);
                        iB4 = cVar.b(8);
                        i2 = iB4;
                        if (modeForBits == Mode.TERMINATOR) {
                            String string3 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList2 = null;
                            } else {
                                arrayList2 = arrayList;
                            }
                            return new hl1.d(bArr2, string3, arrayList2, errorCorrectionLevel.toString(), iB3, i2);
                        }
                        iB4 = i2;
                        arrayList3 = arrayList;
                        break;
                        break;
                    case 9:
                        arrayList = arrayList3;
                        int iB5 = cVar.b(8);
                        if ((iB5 & 128) == 0) {
                            iB2 = iB5 & 127;
                        } else {
                            if ((iB5 & 192) == 128) {
                                iB2 = cVar.b(8) | ((iB5 & 63) << 8);
                            } else {
                                if ((iB5 & 224) != 192) {
                                    throw FormatException.getFormatInstance();
                                }
                                iB = cVar.b(16) | ((iB5 & 31) << 16);
                            }
                            characterSetECIByValue = CharacterSetECI.getCharacterSetECIByValue(iB);
                            if (characterSetECIByValue != null) {
                                throw FormatException.getFormatInstance();
                            }
                            i2 = iB4;
                            if (modeForBits == Mode.TERMINATOR) {
                                String string4 = sb.toString();
                                if (arrayList.isEmpty()) {
                                    arrayList2 = null;
                                } else {
                                    arrayList2 = arrayList;
                                }
                                return new hl1.d(bArr2, string4, arrayList2, errorCorrectionLevel.toString(), iB3, i2);
                            }
                            iB4 = i2;
                            arrayList3 = arrayList;
                        }
                        iB = iB2;
                        characterSetECIByValue = CharacterSetECI.getCharacterSetECIByValue(iB);
                        if (characterSetECIByValue != null) {
                            throw FormatException.getFormatInstance();
                        }
                        i2 = iB4;
                        if (modeForBits == Mode.TERMINATOR) {
                            String string5 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList2 = null;
                            } else {
                                arrayList2 = arrayList;
                            }
                            return new hl1.d(bArr2, string5, arrayList2, errorCorrectionLevel.toString(), iB3, i2);
                        }
                        iB4 = i2;
                        arrayList3 = arrayList;
                        break;
                        break;
                    case 10:
                        arrayList = arrayList3;
                        int iB6 = cVar.b(4);
                        int iB7 = cVar.b(modeForBits.getCharacterCountBits(fVarC));
                        if (iB6 == 1) {
                            c.c(cVar, sb, iB7);
                        }
                        i2 = iB4;
                        if (modeForBits == Mode.TERMINATOR) {
                            String string6 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList2 = null;
                            } else {
                                arrayList2 = arrayList;
                            }
                            return new hl1.d(bArr2, string6, arrayList2, errorCorrectionLevel.toString(), iB3, i2);
                        }
                        iB4 = i2;
                        arrayList3 = arrayList;
                        break;
                        break;
                    default:
                        int iB8 = cVar.b(modeForBits.getCharacterCountBits(fVarC));
                        int i48 = iArr3[modeForBits.ordinal()];
                        if (i48 == 1) {
                            arrayList = arrayList3;
                            c.e(cVar, sb, iB8);
                        } else if (i48 == 2) {
                            arrayList = arrayList3;
                            c.a(cVar, sb, iB8, z2);
                        } else if (i48 == 3) {
                            arrayList = arrayList3;
                            c.b(cVar, sb, iB8, characterSetECIByValue, arrayList, hashtable);
                        } else {
                            if (i48 != 4) {
                                throw FormatException.getFormatInstance();
                            }
                            c.d(cVar, sb, iB8);
                            arrayList = arrayList3;
                        }
                        i2 = iB4;
                        if (modeForBits == Mode.TERMINATOR) {
                            String string7 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList2 = null;
                            } else {
                                arrayList2 = arrayList;
                            }
                            return new hl1.d(bArr2, string7, arrayList2, errorCorrectionLevel.toString(), iB3, i2);
                        }
                        iB4 = i2;
                        arrayList3 = arrayList;
                        break;
                        break;
                }
            } catch (IllegalArgumentException unused2) {
                throw FormatException.getFormatInstance();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028 A[Catch: ChecksumException | FormatException -> 0x0050, TryCatch #2 {ChecksumException | FormatException -> 0x0050, blocks: (B:9:0x0011, B:10:0x0022, B:12:0x0028, B:13:0x002b, B:15:0x002f, B:17:0x0039, B:18:0x003f, B:20:0x0044), top: B:26:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x002f A[Catch: ChecksumException | FormatException -> 0x0050, TryCatch #2 {ChecksumException | FormatException -> 0x0050, blocks: (B:9:0x0011, B:10:0x0022, B:12:0x0028, B:13:0x002b, B:15:0x002f, B:17:0x0039, B:18:0x003f, B:20:0x0044), top: B:26:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0039 A[Catch: ChecksumException | FormatException -> 0x0050, TryCatch #2 {ChecksumException | FormatException -> 0x0050, blocks: (B:9:0x0011, B:10:0x0022, B:12:0x0028, B:13:0x002b, B:15:0x002f, B:17:0x0039, B:18:0x003f, B:20:0x0044), top: B:26:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x003f A[SYNTHETIC] */
    public final hl1.d b(hl1.b bVar, Hashtable hashtable) throws ChecksumException, FormatException {
        ChecksumException checksumException;
        int i;
        hl1.b bVar2;
        int i2;
        a aVar = new a(bVar);
        try {
            return a(aVar, hashtable);
        } catch (ChecksumException e) {
            checksumException = e;
            e = null;
            try {
                aVar.d();
                aVar.b = null;
                aVar.c = null;
                aVar.d = true;
                aVar.c();
                aVar.b();
                i = 0;
                while (true) {
                    bVar2 = aVar.a;
                    if (i < bVar2.a) {
                        hl1.d dVarA = a(aVar, hashtable);
                        dVarA.d = new f0();
                        return dVarA;
                    }
                    int i3 = i + 1;
                    for (i2 = i3; i2 < bVar2.b; i2++) {
                        if (bVar2.b(i, i2) != bVar2.b(i2, i)) {
                            bVar2.a(i2, i);
                            bVar2.a(i, i2);
                        }
                    }
                    i = i3;
                }
            } catch (ChecksumException | FormatException unused) {
                if (e != null) {
                    throw e;
                }
                throw checksumException;
            }
        } catch (FormatException e2) {
            e = e2;
            checksumException = null;
            aVar.d();
            aVar.b = null;
            aVar.c = null;
            aVar.d = true;
            aVar.c();
            aVar.b();
            i = 0;
            while (true) {
                bVar2 = aVar.a;
                if (i < bVar2.a) {
                    hl1.d dVarA2 = a(aVar, hashtable);
                    dVarA2.d = new f0();
                    return dVarA2;
                }
                int i4 = i + 1;
                while (i2 < bVar2.b) {
                    if (bVar2.b(i, i2) != bVar2.b(i2, i)) {
                        bVar2.a(i2, i);
                        bVar2.a(i, i2);
                    }
                }
                i = i4;
            }
        }
    }
}
