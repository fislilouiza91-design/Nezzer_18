package kb0;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<a> f57650a = new SparseArray<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f57651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f57652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57653c;
    }

    public static String a(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1510653273")) {
            return (String) iSurgeon.surgeon$dispatch("-1510653273", new Object[]{"bannerUrl", map});
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Map map2 = (Map) entry.getValue();
                if (map2 != null && x.f(str)) {
                    sb2.append("{");
                    sb2.append("bannerUrl");
                    sb2.append("=");
                    sb2.append(str);
                    for (Map.Entry entry2 : map2.entrySet()) {
                        String str2 = (String) entry2.getKey();
                        String str3 = (String) entry2.getValue();
                        if (x.f(str2) && x.f(str3)) {
                            sb2.append(",");
                            sb2.append(str2);
                            sb2.append("=");
                            sb2.append(str3);
                        }
                    }
                    sb2.append("}");
                }
            }
            return sb2.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public final SparseArray<Long> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "860446978")) {
            return (SparseArray) iSurgeon.surgeon$dispatch("860446978", new Object[]{this});
        }
        SparseArray<a> sparseArray = this.f57650a;
        if (sparseArray.size() == 0) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SparseArray<Long> sparseArray2 = new SparseArray<>();
        for (int i12 = 0; i12 < sparseArray.size(); i12++) {
            a aVarValueAt = sparseArray.valueAt(i12);
            if (aVarValueAt.f57653c == 0) {
                if (jCurrentTimeMillis - aVarValueAt.f57652b >= 300) {
                    aVarValueAt.f57651a++;
                }
                aVarValueAt.f57653c = 1;
            }
            if (aVarValueAt.f57651a > 0) {
                sparseArray2.put(sparseArray.keyAt(i12), new Long(aVarValueAt.f57651a));
            }
        }
        sparseArray.clear();
        return sparseArray2;
    }

    public final void c(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-10968114")) {
            iSurgeon.surgeon$dispatch("-10968114", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        SparseIntArray sparseIntArray = new SparseIntArray();
        if (i12 < 0 || i13 <= 0) {
            return;
        }
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = i12 + i14;
            sparseIntArray.put(i15, i15);
        }
        d(sparseIntArray);
    }

    public void d(SparseIntArray sparseIntArray) {
        SparseArray<a> sparseArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1175536796")) {
            iSurgeon.surgeon$dispatch("1175536796", new Object[]{this, sparseIntArray});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i12 = 0;
        while (true) {
            sparseArray = this.f57650a;
            if (i12 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i12);
            a aVar = sparseArray.get(iKeyAt);
            if (sparseIntArray.get(iKeyAt, -1) >= 0) {
                if (aVar.f57653c == 1) {
                    aVar.f57652b = jCurrentTimeMillis;
                    aVar.f57653c = 0;
                }
                sparseIntArray.delete(iKeyAt);
            } else if (aVar.f57653c == 0) {
                aVar.f57653c = 1;
                if (jCurrentTimeMillis - aVar.f57652b >= 300) {
                    aVar.f57651a++;
                }
            }
            i12++;
        }
        for (int i13 = 0; i13 < sparseIntArray.size(); i13++) {
            a aVar2 = new a();
            aVar2.f57653c = 0;
            aVar2.f57651a = 0L;
            aVar2.f57652b = jCurrentTimeMillis;
            sparseArray.put(sparseIntArray.keyAt(i13), aVar2);
        }
    }
}
