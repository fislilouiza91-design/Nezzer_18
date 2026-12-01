package il1;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f56036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f56037b;

    public d(a aVar) {
        this.f56036a = aVar;
        ArrayList arrayList = new ArrayList();
        this.f56037b = arrayList;
        arrayList.add(new b(aVar, new int[]{1}));
    }

    public final void a(int[] iArr, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i12;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        ArrayList arrayList = this.f56037b;
        int size = arrayList.size();
        a aVar = this.f56036a;
        if (i12 >= size) {
            b bVarG = (b) ah1.c.a(1, arrayList);
            for (int size2 = arrayList.size(); size2 <= i12; size2++) {
                bVarG = bVarG.g(new b(aVar, new int[]{1, aVar.f56026a[(size2 - 1) + aVar.f56032g]}));
                arrayList.add(bVarG);
            }
        }
        b bVar = (b) arrayList.get(i12);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        if (length == 0) {
            throw new IllegalArgumentException();
        }
        if (length > 1 && iArr2[0] == 0) {
            int i13 = 1;
            while (i13 < length && iArr2[i13] == 0) {
                i13++;
            }
            if (i13 == length) {
                iArr2 = new int[]{0};
            } else {
                int i14 = length - i13;
                int[] iArr3 = new int[i14];
                System.arraycopy(iArr2, i13, iArr3, 0, i14);
                iArr2 = iArr3;
            }
        }
        if (i12 < 0) {
            throw new IllegalArgumentException();
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2 + i12];
        for (int i15 = 0; i15 < length2; i15++) {
            iArr4[i15] = aVar.c(iArr2[i15], 1);
        }
        b bVar2 = new b(aVar, iArr4);
        if (!aVar.equals(bVar.f56033a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (bVar.e()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        int iB = aVar.b(bVar.c(bVar.d()));
        b bVarA = aVar.f56028c;
        while (bVar2.d() >= bVar.d() && !bVar2.e()) {
            int iD = bVar2.d() - bVar.d();
            int iC = aVar.c(bVar2.c(bVar2.d()), iB);
            b bVarH = bVar.h(iD, iC);
            bVarA = bVarA.a(aVar.a(iD, iC));
            bVar2 = bVar2.a(bVarH);
        }
        int[] iArr5 = new b[]{bVarA, bVar2}[1].f56034b;
        int length3 = i12 - iArr5.length;
        for (int i16 = 0; i16 < length3; i16++) {
            iArr[length + i16] = 0;
        }
        System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
    }
}
