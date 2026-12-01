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
            int i = bVar3.c;
            if (i < 0) {
                i = 0;
            }
            int i2 = bVar4.c;
            if (i2 < 0) {
                i2 = 0;
            }
            if (i != i2) {
                return i - i2;
            }
            long j = bVar3.a;
            long j2 = bVar4.a;
            if (j > j2) {
                return 1;
            }
            if (j < j2) {
                return -1;
            }
        }
        return 0;
    }
}
