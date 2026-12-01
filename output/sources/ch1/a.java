package ch1;

import com.facebook.internal.instrument.InstrumentData;
import java.util.Comparator;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class a implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        InstrumentData instrumentData = (InstrumentData) obj;
        InstrumentData o11 = (InstrumentData) obj2;
        i.e(o11, "o2");
        instrumentData.getClass();
        Long l12 = instrumentData.f42602g;
        if (l12 == null) {
            return -1;
        }
        long jLongValue = l12.longValue();
        Long l13 = o11.f42602g;
        if (l13 == null) {
            return 1;
        }
        return i.i(l13.longValue(), jLongValue);
    }
}
