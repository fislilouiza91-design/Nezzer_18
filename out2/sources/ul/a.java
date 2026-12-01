package ul;

import androidx.credentials.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.HashMap;
import tl.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final HashMap<String, b> a = new HashMap<>();

    public static b a(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137884275")) {
            return (b) iSurgeon.surgeon$dispatch("-137884275", new Object[]{Long.valueOf(j)});
        }
        HashMap<String, b> map = a;
        b bVar = map != null ? map.get(String.valueOf(j)) : null;
        l.e("a", "getCallback id: " + j + " callback: " + bVar, new Object[0]);
        return bVar;
    }

    public static void b(long j, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1020549507")) {
            iSurgeon.surgeon$dispatch("1020549507", new Object[]{Long.valueOf(j), bVar});
            return;
        }
        l.e("a", "put id: " + j + " callback: " + bVar, new Object[0]);
        synchronized (a.class) {
            try {
                HashMap<String, b> map = a;
                if (map != null) {
                    map.put(String.valueOf(j), bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void c(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-798734751")) {
            iSurgeon.surgeon$dispatch("-798734751", new Object[]{Long.valueOf(j)});
            return;
        }
        l.e("a", e.b(j, "remove id: "), new Object[0]);
        synchronized (a.class) {
            try {
                HashMap<String, b> map = a;
                if (map != null) {
                    map.remove(String.valueOf(j));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
