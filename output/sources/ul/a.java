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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, b> f70747a = new HashMap<>();

    public static b a(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137884275")) {
            return (b) iSurgeon.surgeon$dispatch("-137884275", new Object[]{Long.valueOf(j12)});
        }
        HashMap<String, b> map = f70747a;
        b bVar = map != null ? map.get(String.valueOf(j12)) : null;
        l.e("a", "getCallback id: " + j12 + " callback: " + bVar, new Object[0]);
        return bVar;
    }

    public static void b(long j12, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1020549507")) {
            iSurgeon.surgeon$dispatch("1020549507", new Object[]{Long.valueOf(j12), bVar});
            return;
        }
        l.e("a", "put id: " + j12 + " callback: " + bVar, new Object[0]);
        synchronized (a.class) {
            try {
                HashMap<String, b> map = f70747a;
                if (map != null) {
                    map.put(String.valueOf(j12), bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void c(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-798734751")) {
            iSurgeon.surgeon$dispatch("-798734751", new Object[]{Long.valueOf(j12)});
            return;
        }
        l.e("a", e.b(j12, "remove id: "), new Object[0]);
        synchronized (a.class) {
            try {
                HashMap<String, b> map = f70747a;
                if (map != null) {
                    map.remove(String.valueOf(j12));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
