package nl1;

import androidx.fragment.app.g0;
import com.google.android.play.core.splitinstall.internal.f0;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.g;
import com.google.zxing.h;
import com.google.zxing.qrcode.decoder.d;
import com.google.zxing.qrcode.detector.c;
import hl1.e;
import java.util.ArrayList;
import java.util.Hashtable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static final h[] b = new h[0];
    public final d a = new d();

    public final g a(com.google.zxing.a aVar, Hashtable hashtable) throws NotFoundException, ChecksumException, FormatException {
        hl1.d dVarB;
        h[] hVarArr;
        int i;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4 = 31;
        d dVar = this.a;
        if (hashtable == null || !hashtable.containsKey(DecodeHintType.PURE_BARCODE)) {
            e eVarB = new c(aVar.a()).b(hashtable);
            dVarB = dVar.b(eVarB.a, hashtable);
            hVarArr = eVarB.b;
        } else {
            hl1.b bVarA = aVar.a();
            int i5 = 0;
            while (true) {
                iArr = bVarA.d;
                if (i5 >= iArr.length || iArr[i5] != 0) {
                    break;
                }
                i5++;
            }
            int length = iArr.length;
            int[] iArr3 = null;
            int i6 = bVarA.c;
            if (i5 == length) {
                iArr2 = null;
            } else {
                int i7 = i5 / i6;
                int i8 = (i5 % i6) << 5;
                int i9 = iArr[i5];
                int i10 = 0;
                while ((i9 << (31 - i10)) == 0) {
                    i10++;
                }
                iArr2 = new int[]{i8 + i10, i7};
            }
            int[] iArr4 = bVarA.d;
            int length2 = iArr4.length - 1;
            while (length2 >= 0 && iArr4[length2] == 0) {
                length2--;
            }
            if (length2 >= 0) {
                int i11 = length2 / i6;
                int i12 = (length2 % i6) << 5;
                while ((iArr4[length2] >>> i4) == 0) {
                    i4--;
                }
                iArr3 = new int[]{i12 + i4, i11};
            }
            if (iArr2 == null || iArr3 == null) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i13 = iArr2[0];
            int i14 = iArr2[1];
            boolean z = true;
            int i15 = 0;
            while (true) {
                i2 = bVarA.a;
                i3 = bVarA.b;
                if (i13 >= i2 || i14 >= i3) {
                    break;
                }
                if (z != bVarA.b(i13, i14)) {
                    i15++;
                    if (i15 == 5) {
                        break;
                    }
                    z = !z;
                }
                i13++;
                i14++;
            }
            if (i13 == i2 || i14 == i3) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i16 = iArr2[0];
            float f = (i13 - i16) / 7.0f;
            int i17 = iArr2[1];
            int i18 = iArr3[1];
            int i19 = iArr3[0];
            if (i16 >= i19 || i17 >= i18) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i20 = i18 - i17;
            if (i20 != i19 - i16 && (i19 = i16 + i20) >= i2) {
                throw NotFoundException.getNotFoundInstance();
            }
            int iRound = Math.round(((i19 - i16) + 1) / f);
            int iRound2 = Math.round((i20 + 1) / f);
            if (iRound <= 0 || iRound2 <= 0) {
                throw NotFoundException.getNotFoundInstance();
            }
            if (iRound2 != iRound) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i21 = (int) (f / 2.0f);
            int i22 = i17 + i21;
            int i23 = i16 + i21;
            int i24 = (((int) ((iRound - 1) * f)) + i23) - i19;
            if (i24 > 0) {
                if (i24 > i21) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i23 -= i24;
            }
            int i25 = (((int) ((iRound2 - 1) * f)) + i22) - i18;
            if (i25 > 0) {
                if (i25 > i21) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i22 -= i25;
            }
            hl1.b bVar = new hl1.b(iRound, iRound2);
            for (int i26 = 0; i26 < iRound2; i26++) {
                int i27 = ((int) (i26 * f)) + i22;
                for (int i28 = 0; i28 < iRound; i28++) {
                    if (bVarA.b(((int) (i28 * f)) + i23, i27)) {
                        bVar.c(i28, i26);
                    }
                }
            }
            dVarB = dVar.b(bVar, hashtable);
            hVarArr = b;
        }
        f0 f0Var = dVarB.d;
        if (g0.b(f0Var)) {
            f0Var.getClass();
            if (hVarArr.length >= 3) {
                h hVar = hVarArr[0];
                hVarArr[0] = hVarArr[2];
                hVarArr[2] = hVar;
            }
        }
        BarcodeFormat barcodeFormat = BarcodeFormat.AZTEC;
        g gVar = new g(dVarB.a);
        ArrayList arrayList = dVarB.b;
        if (arrayList != null) {
            gVar.a(ResultMetadataType.BYTE_SEGMENTS, arrayList);
        }
        String str = dVarB.c;
        if (str != null) {
            gVar.a(ResultMetadataType.ERROR_CORRECTION_LEVEL, str);
        }
        int i29 = dVarB.e;
        if (i29 >= 0 && (i = dVarB.f) >= 0) {
            gVar.a(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(i));
            gVar.a(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(i29));
        }
        return gVar;
    }
}
