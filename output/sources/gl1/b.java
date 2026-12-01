package gl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f53753a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(hl1.b bVar, int i12, int i13) {
        for (int i14 = 0; i14 < i13; i14 += 2) {
            int i15 = i12 - i14;
            int i16 = i15;
            while (true) {
                int i17 = i12 + i14;
                if (i16 <= i17) {
                    bVar.c(i16, i15);
                    bVar.c(i16, i17);
                    bVar.c(i15, i16);
                    bVar.c(i17, i16);
                    i16++;
                }
            }
        }
        int i18 = i12 - i13;
        bVar.c(i18, i18);
        int i19 = i18 + 1;
        bVar.c(i19, i18);
        bVar.c(i18, i19);
        int i22 = i12 + i13;
        bVar.c(i22, i18);
        bVar.c(i22, i19);
        bVar.c(i22, i22 - 1);
    }

    public static hl1.a b(hl1.a aVar, int i12, int i13) {
        il1.a aVar2;
        int i14 = aVar.f55073b / i13;
        if (i13 == 4) {
            aVar2 = il1.a.f56023k;
        } else if (i13 == 6) {
            aVar2 = il1.a.f56022j;
        } else if (i13 == 8) {
            aVar2 = il1.a.f56025m;
        } else if (i13 == 10) {
            aVar2 = il1.a.f56021i;
        } else {
            if (i13 != 12) {
                throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i13)));
            }
            aVar2 = il1.a.f56020h;
        }
        il1.d dVar = new il1.d(aVar2);
        int i15 = i12 / i13;
        int[] iArr = new int[i15];
        int i16 = aVar.f55073b / i13;
        for (int i17 = 0; i17 < i16; i17++) {
            int i18 = 0;
            for (int i19 = 0; i19 < i13; i19++) {
                i18 |= aVar.d((i17 * i13) + i19) ? 1 << ((i13 - i19) - 1) : 0;
            }
            iArr[i17] = i18;
        }
        dVar.a(iArr, i15 - i14);
        hl1.a aVar3 = new hl1.a();
        aVar3.b(0, i12 % i13);
        for (int i22 = 0; i22 < i15; i22++) {
            aVar3.b(iArr[i22], i13);
        }
        return aVar3;
    }

    public static hl1.a c(hl1.a aVar, int i12) {
        hl1.a aVar2 = new hl1.a();
        int i13 = aVar.f55073b;
        int i14 = (1 << i12) - 2;
        int i15 = 0;
        while (i15 < i13) {
            int i16 = 0;
            for (int i17 = 0; i17 < i12; i17++) {
                int i18 = i15 + i17;
                if (i18 >= i13 || aVar.d(i18)) {
                    i16 |= 1 << ((i12 - 1) - i17);
                }
            }
            int i19 = i16 & i14;
            if (i19 == i14) {
                aVar2.b(i19, i12);
            } else {
                if (i19 == 0) {
                    aVar2.b(i16 | 1, i12);
                } else {
                    aVar2.b(i16, i12);
                }
                i15 += i12;
            }
            i15--;
            i15 += i12;
        }
        return aVar2;
    }
}
