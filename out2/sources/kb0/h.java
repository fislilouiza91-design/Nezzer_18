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
    public final SparseArray<a> a = new SparseArray<>();

    public static class a {
        public long a;
        public long b;
        public int c;
    }

    public static String a(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1510653273")) {
            return (String) iSurgeon.surgeon$dispatch("-1510653273", new Object[]{"bannerUrl", map});
        }
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Map map2 = (Map) entry.getValue();
                if (map2 != null && x.f(str)) {
                    sb.append("{");
                    sb.append("bannerUrl");
                    sb.append("=");
                    sb.append(str);
                    for (Map.Entry entry2 : map2.entrySet()) {
                        String str2 = (String) entry2.getKey();
                        String str3 = (String) entry2.getValue();
                        if (x.f(str2) && x.f(str3)) {
                            sb.append(",");
                            sb.append(str2);
                            sb.append("=");
                            sb.append(str3);
                        }
                    }
                    sb.append("}");
                }
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public final SparseArray<Long> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "860446978")) {
            return (SparseArray) iSurgeon.surgeon$dispatch("860446978", new Object[]{this});
        }
        SparseArray<a> sparseArray = this.a;
        if (sparseArray.size() == 0) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SparseArray<Long> sparseArray2 = new SparseArray<>();
        for (int i = 0; i < sparseArray.size(); i++) {
            a aVarValueAt = sparseArray.valueAt(i);
            if (aVarValueAt.c == 0) {
                if (jCurrentTimeMillis - aVarValueAt.b >= 300) {
                    aVarValueAt.a++;
                }
                aVarValueAt.c = 1;
            }
            if (aVarValueAt.a > 0) {
                sparseArray2.put(sparseArray.keyAt(i), new Long(aVarValueAt.a));
            }
        }
        sparseArray.clear();
        return sparseArray2;
    }

    public final void c(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-10968114")) {
            iSurgeon.surgeon$dispatch("-10968114", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        SparseIntArray sparseIntArray = new SparseIntArray();
        if (i < 0 || i2 <= 0) {
            return;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i + i3;
            sparseIntArray.put(i4, i4);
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
        int i = 0;
        while (true) {
            sparseArray = this.a;
            if (i >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i);
            a aVar = sparseArray.get(iKeyAt);
            if (sparseIntArray.get(iKeyAt, -1) >= 0) {
                if (aVar.c == 1) {
                    aVar.b = jCurrentTimeMillis;
                    aVar.c = 0;
                }
                sparseIntArray.delete(iKeyAt);
            } else if (aVar.c == 0) {
                aVar.c = 1;
                if (jCurrentTimeMillis - aVar.b >= 300) {
                    aVar.a++;
                }
            }
            i++;
        }
        for (int i2 = 0; i2 < sparseIntArray.size(); i2++) {
            a aVar2 = new a();
            aVar2.c = 0;
            aVar2.a = 0L;
            aVar2.b = jCurrentTimeMillis;
            sparseArray.put(sparseIntArray.keyAt(i2), aVar2);
        }
    }
}
