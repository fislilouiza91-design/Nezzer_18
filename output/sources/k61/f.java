package k61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, l61.c> f57554a = new HashMap<>();

    public static l61.c a(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2014972780")) {
            return (l61.c) iSurgeon.surgeon$dispatch("2014972780", new Object[]{Long.valueOf(j12)});
        }
        aj1.j.d("UselessCodeDelete", "SkyShellCallbackHolderGetCallback", null);
        HashMap<String, l61.c> map = f57554a;
        l61.c cVar = map != null ? map.get(String.valueOf(j12)) : null;
        com.aliexpress.service.utils.l.e("f", "getCallback id: " + j12 + " callback: " + cVar, new Object[0]);
        return cVar;
    }

    public static void b(long j12, l61.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2024751236")) {
            iSurgeon.surgeon$dispatch("2024751236", new Object[]{Long.valueOf(j12), cVar});
            return;
        }
        aj1.j.d("UselessCodeDelete", "SkyShellCallbackHolderPut", null);
        com.aliexpress.service.utils.l.e("f", "put id: " + j12 + " callback: " + cVar, new Object[0]);
        synchronized (f.class) {
            try {
                HashMap<String, l61.c> map = f57554a;
                if (map != null) {
                    map.put(String.valueOf(j12), cVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void c(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-728747221")) {
            iSurgeon.surgeon$dispatch("-728747221", new Object[]{Long.valueOf(j12)});
            return;
        }
        aj1.j.d("UselessCodeDelete", "SkyShellCallbackHolderRemove", null);
        com.aliexpress.service.utils.l.e("f", "remove id: " + j12, new Object[0]);
        synchronized (f.class) {
            try {
                HashMap<String, l61.c> map = f57554a;
                if (map != null) {
                    map.remove(String.valueOf(j12));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
