package il1;

import com.google.zxing.common.reedsolomon.ReedSolomonException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f56035a;

    public c(a aVar) {
        this.f56035a = aVar;
    }

    public final void a(int[] iArr, int i12) throws ReedSolomonException {
        int[] iArr2;
        a aVar;
        int[] iArr3;
        int i13;
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            iArr2 = iArr;
        } else {
            int i14 = 1;
            while (i14 < length && iArr[i14] == 0) {
                i14++;
            }
            if (i14 == length) {
                iArr2 = new int[]{0};
            } else {
                int i15 = length - i14;
                int[] iArr4 = new int[i15];
                System.arraycopy(iArr, i14, iArr4, 0, i15);
                iArr2 = iArr4;
            }
        }
        int[] iArr5 = new int[i12];
        int i16 = 0;
        boolean z12 = true;
        while (true) {
            aVar = this.f56035a;
            if (i16 >= i12) {
                break;
            }
            int i17 = aVar.f56026a[aVar.f56032g + i16];
            if (i17 == 0) {
                i13 = iArr2[iArr2.length - 1];
            } else if (i17 == 1) {
                int i18 = 0;
                for (int i19 : iArr2) {
                    a aVar2 = a.f56020h;
                    i18 ^= i19;
                }
                i13 = i18;
            } else {
                int iC = iArr2[0];
                int length2 = iArr2.length;
                for (int i22 = 1; i22 < length2; i22++) {
                    iC = aVar.c(i17, iC) ^ iArr2[i22];
                }
                i13 = iC;
            }
            iArr5[(i12 - 1) - i16] = i13;
            if (i13 != 0) {
                z12 = false;
            }
            i16++;
        }
        if (z12) {
            return;
        }
        b bVar = new b(aVar, iArr5);
        b bVarA = aVar.a(i12, 1);
        if (bVarA.d() >= bVar.d()) {
            bVarA = bVar;
            bVar = bVarA;
        }
        b bVar2 = aVar.f56028c;
        b bVar3 = aVar.f56029d;
        b bVar4 = bVarA;
        b bVarA2 = bVar;
        b bVar5 = bVar4;
        b bVar6 = bVar2;
        while (bVar5.d() >= i12 / 2) {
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
            int i23 = 0;
            for (int i24 = 1; i24 < aVar.f56030e && i23 < iD2; i24++) {
                if (bVar8.b(i24) == 0) {
                    iArr6[i23] = aVar.b(i24);
                    i23++;
                }
            }
            if (i23 != iD2) {
                throw new ReedSolomonException("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i25 = 0; i25 < length3; i25++) {
            int iB3 = aVar.b(iArr3[i25]);
            int iC4 = 1;
            for (int i26 = 0; i26 < length3; i26++) {
                if (i25 != i26) {
                    int iC5 = aVar.c(iArr3[i26], iB3);
                    iC4 = aVar.c(iC4, (iC5 & 1) == 0 ? iC5 | 1 : iC5 & (-2));
                }
            }
            int iC6 = aVar.c(bVar9.b(iB3), aVar.b(iC4));
            iArr7[i25] = iC6;
            if (aVar.f56032g != 0) {
                iArr7[i25] = aVar.c(iC6, iB3);
            }
        }
        for (int i27 = 0; i27 < iArr3.length; i27++) {
            int length4 = iArr.length - 1;
            int i28 = iArr3[i27];
            if (i28 == 0) {
                throw new IllegalArgumentException();
            }
            int i29 = length4 - aVar.f56027b[i28];
            if (i29 < 0) {
                throw new ReedSolomonException("Bad error location");
            }
            iArr[i29] = iArr[i29] ^ iArr7[i27];
        }
    }
}
