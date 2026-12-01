package il1;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    public final a a;
    public final ArrayList b;

    public d(a aVar) {
        this.a = aVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new b(aVar, new int[]{1}));
    }

    public final void a(int[] iArr, int i) {
        if (i == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        a aVar = this.a;
        if (i >= size) {
            b bVarG = (b) ah1.c.a(1, arrayList);
            for (int size2 = arrayList.size(); size2 <= i; size2++) {
                bVarG = bVarG.g(new b(aVar, new int[]{1, aVar.a[(size2 - 1) + aVar.g]}));
                arrayList.add(bVarG);
            }
        }
        b bVar = (b) arrayList.get(i);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        if (length == 0) {
            throw new IllegalArgumentException();
        }
        if (length > 1 && iArr2[0] == 0) {
            int i2 = 1;
            while (i2 < length && iArr2[i2] == 0) {
                i2++;
            }
            if (i2 == length) {
                iArr2 = new int[]{0};
            } else {
                int i3 = length - i2;
                int[] iArr3 = new int[i3];
                System.arraycopy(iArr2, i2, iArr3, 0, i3);
                iArr2 = iArr3;
            }
        }
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2 + i];
        for (int i4 = 0; i4 < length2; i4++) {
            iArr4[i4] = aVar.c(iArr2[i4], 1);
        }
        b bVar2 = new b(aVar, iArr4);
        if (!aVar.equals(bVar.a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (bVar.e()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        int iB = aVar.b(bVar.c(bVar.d()));
        b bVarA = aVar.c;
        while (bVar2.d() >= bVar.d() && !bVar2.e()) {
            int iD = bVar2.d() - bVar.d();
            int iC = aVar.c(bVar2.c(bVar2.d()), iB);
            b bVarH = bVar.h(iD, iC);
            bVarA = bVarA.a(aVar.a(iD, iC));
            bVar2 = bVar2.a(bVarH);
        }
        int[] iArr5 = new b[]{bVarA, bVar2}[1].b;
        int length3 = i - iArr5.length;
        for (int i5 = 0; i5 < length3; i5++) {
            iArr[length + i5] = 0;
        }
        System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
    }
}
