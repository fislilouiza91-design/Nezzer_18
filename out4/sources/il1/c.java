package il1;

import com.google.zxing.common.reedsolomon.ReedSolomonException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    public final a a;

    public c(a aVar) {
        this.a = aVar;
    }

    public final void a(int[] iArr, int i) throws ReedSolomonException {
        int[] iArr2;
        a aVar;
        int[] iArr3;
        int i2;
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            iArr2 = iArr;
        } else {
            int i3 = 1;
            while (i3 < length && iArr[i3] == 0) {
                i3++;
            }
            if (i3 == length) {
                iArr2 = new int[]{0};
            } else {
                int i4 = length - i3;
                int[] iArr4 = new int[i4];
                System.arraycopy(iArr, i3, iArr4, 0, i4);
                iArr2 = iArr4;
            }
        }
        int[] iArr5 = new int[i];
        int i5 = 0;
        boolean z = true;
        while (true) {
            aVar = this.a;
            if (i5 >= i) {
                break;
            }
            int i6 = aVar.a[aVar.g + i5];
            if (i6 == 0) {
                i2 = iArr2[iArr2.length - 1];
            } else if (i6 == 1) {
                int i7 = 0;
                for (int i8 : iArr2) {
                    a aVar2 = a.h;
                    i7 ^= i8;
                }
                i2 = i7;
            } else {
                int iC = iArr2[0];
                int length2 = iArr2.length;
                for (int i9 = 1; i9 < length2; i9++) {
                    iC = aVar.c(i6, iC) ^ iArr2[i9];
                }
                i2 = iC;
            }
            iArr5[(i - 1) - i5] = i2;
            if (i2 != 0) {
                z = false;
            }
            i5++;
        }
        if (z) {
            return;
        }
        b bVar = new b(aVar, iArr5);
        b bVarA = aVar.a(i, 1);
        if (bVarA.d() >= bVar.d()) {
            bVarA = bVar;
            bVar = bVarA;
        }
        b bVar2 = aVar.c;
        b bVar3 = aVar.d;
        b bVar4 = bVarA;
        b bVarA2 = bVar;
        b bVar5 = bVar4;
        b bVar6 = bVar2;
        while (bVar5.d() >= i / 2) {
            if (bVar5.e()) {
                throw new ReedSolomonException("r_{i-1} was zero");
            }
            int iB = aVar.b(bVar5.c(bVar5.d()));
            b bVarA3 = bVar2;
            while (bVarA2.d() >= bVar5.d() && !bVarA2.e()) {
                int iD = bVarA2.d() - bVar5.d();
                int iC2 = aVar.c(bVarA2.c(bVarA2.d()), iB);
                bVarA3 = bVarA3.a(aVar.a(iD, iC2));
                bVarA2 = bVarA2.a(bVar5.h(iD, iC2));
            }
            b bVarA4 = bVarA3.g(bVar3).a(bVar6);
            if (bVarA2.d() >= bVar5.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
            }
            b bVar7 = bVarA2;
            bVarA2 = bVar5;
            bVar5 = bVar7;
            bVar6 = bVar3;
            bVar3 = bVarA4;
        }
        int iC3 = bVar3.c(0);
        if (iC3 == 0) {
            throw new ReedSolomonException("sigmaTilde(0) was zero");
        }
        int iB2 = aVar.b(iC3);
        b[] bVarArr = {bVar3.f(iB2), bVar5.f(iB2)};
        b bVar8 = bVarArr[0];
        b bVar9 = bVarArr[1];
        int iD2 = bVar8.d();
        if (iD2 == 1) {
            iArr3 = new int[]{bVar8.c(1)};
        } else {
            int[] iArr6 = new int[iD2];
            int i10 = 0;
            for (int i11 = 1; i11 < aVar.e && i10 < iD2; i11++) {
                if (bVar8.b(i11) == 0) {
                    iArr6[i10] = aVar.b(i11);
                    i10++;
                }
            }
            if (i10 != iD2) {
                throw new ReedSolomonException("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            int iB3 = aVar.b(iArr3[i12]);
            int iC4 = 1;
            for (int i13 = 0; i13 < length3; i13++) {
                if (i12 != i13) {
                    int iC5 = aVar.c(iArr3[i13], iB3);
                    iC4 = aVar.c(iC4, (iC5 & 1) == 0 ? iC5 | 1 : iC5 & (-2));
                }
            }
            int iC6 = aVar.c(bVar9.b(iB3), aVar.b(iC4));
            iArr7[i12] = iC6;
            if (aVar.g != 0) {
                iArr7[i12] = aVar.c(iC6, iB3);
            }
        }
        for (int i14 = 0; i14 < iArr3.length; i14++) {
            int length4 = iArr.length - 1;
            int i15 = iArr3[i14];
            if (i15 == 0) {
                throw new IllegalArgumentException();
            }
            int i16 = length4 - aVar.b[i15];
            if (i16 < 0) {
                throw new ReedSolomonException("Bad error location");
            }
            iArr[i16] = iArr[i16] ^ iArr7[i14];
        }
    }
}
