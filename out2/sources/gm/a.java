package gm;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final HashMap<String, hm.a> a = new HashMap<>();

    public static hm.a a(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-651876040")) {
            return (hm.a) iSurgeon.surgeon$dispatch("-651876040", new Object[]{Long.valueOf(j)});
        }
        HashMap<String, hm.a> map = a;
        hm.a aVar = map != null ? map.get(String.valueOf(j)) : null;
        Objects.toString(aVar);
        return aVar;
    }

    public static void b(long j, hm.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1171243702")) {
            iSurgeon.surgeon$dispatch("-1171243702", new Object[]{Long.valueOf(j), aVar});
            return;
        }
        Objects.toString(aVar);
        synchronized (a.class) {
            try {
                HashMap<String, hm.a> map = a;
                if (map != null) {
                    map.put(String.valueOf(j), aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void c(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-251007789")) {
            iSurgeon.surgeon$dispatch("-251007789", new Object[]{Long.valueOf(j)});
            return;
        }
        synchronized (a.class) {
            try {
                HashMap<String, hm.a> map = a;
                if (map != null) {
                    map.remove(String.valueOf(j));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
