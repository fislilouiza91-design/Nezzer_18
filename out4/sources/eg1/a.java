package eg1;

import androidx.core.app.q;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();

    public static void a() {
        a.clear();
        b.clear();
    }

    public static void b(String str) {
        HashMap map = a;
        if (map.containsKey(str)) {
            map.put(str, Double.valueOf(((float) (((Double) map.get(str)).doubleValue() - System.nanoTime())) / 1000000.0f));
        }
    }

    public static void c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("SrpLoad");
        arrayList.add("InitImage");
        arrayList.add("UploadImage");
        arrayList.add("FileSize");
        arrayList.add("H5Init");
        q.e("H5Mtop", "H5Render", "H5TfsKey", "UtilInitImage", arrayList);
        arrayList.add("Strike");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("PhotoFrom");
        xf1.f.a.h("SearchResultPage", arrayList, arrayList2);
        a.clear();
        b.clear();
    }

    public static void d(String str) {
        a.put(str, Double.valueOf(System.nanoTime()));
    }
}
