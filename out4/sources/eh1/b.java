package eh1;

import java.util.Comparator;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class b implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        a aVar = (a) obj;
        a aVar2 = (a) obj2;
        i.e(aVar2, "o2");
        aVar.getClass();
        Long l = aVar.c;
        if (l == null) {
            return -1;
        }
        long jLongValue = l.longValue();
        Long l2 = aVar2.c;
        if (l2 == null) {
            return 1;
        }
        return i.i(l2.longValue(), jLongValue);
    }
}
