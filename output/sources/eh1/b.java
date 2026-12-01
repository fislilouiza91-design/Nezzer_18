package eh1;

import java.util.Comparator;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class b implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        a aVar = (a) obj;
        a o11 = (a) obj2;
        i.e(o11, "o2");
        aVar.getClass();
        Long l12 = aVar.f52232c;
        if (l12 == null) {
            return -1;
        }
        long jLongValue = l12.longValue();
        Long l13 = o11.f52232c;
        if (l13 == null) {
            return 1;
        }
        return i.i(l13.longValue(), jLongValue);
    }
}
