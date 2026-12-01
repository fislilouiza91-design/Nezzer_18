package bh1;

import com.facebook.internal.instrument.InstrumentData;
import java.util.Comparator;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class c implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        InstrumentData instrumentData = (InstrumentData) obj;
        InstrumentData instrumentData2 = (InstrumentData) obj2;
        if (dh1.a.b(e.class)) {
            return 0;
        }
        try {
            i.e(instrumentData2, "o2");
            instrumentData.getClass();
            Long l = instrumentData.g;
            if (l == null) {
                return -1;
            }
            long jLongValue = l.longValue();
            Long l2 = instrumentData2.g;
            if (l2 == null) {
                return 1;
            }
            return i.i(l2.longValue(), jLongValue);
        } catch (Throwable th) {
            dh1.a.a(e.class, th);
            return 0;
        }
    }
}
