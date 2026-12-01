package vm;

import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements Comparator<b> {
    @Override // java.util.Comparator
    public final int compare(b bVar, b bVar2) {
        b bVar3 = bVar;
        b bVar4 = bVar2;
        if (bVar3 != bVar4) {
            if (bVar3 == null) {
                return -1;
            }
            if (bVar4 == null) {
                return 1;
            }
            int i12 = bVar3.f71571c;
            if (i12 < 0) {
                i12 = 0;
            }
            int i13 = bVar4.f71571c;
            if (i13 < 0) {
                i13 = 0;
            }
            if (i12 != i13) {
                return i12 - i13;
            }
            long j12 = bVar3.f71569a;
            long j13 = bVar4.f71569a;
            if (j12 > j13) {
                return 1;
            }
            if (j12 < j13) {
                return -1;
            }
        }
        return 0;
    }
}
