package gm;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, hm.a> f53768a = new HashMap<>();

    public static hm.a a(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-651876040")) {
            return (hm.a) iSurgeon.surgeon$dispatch("-651876040", new Object[]{Long.valueOf(j12)});
        }
        HashMap<String, hm.a> map = f53768a;
        hm.a aVar = map != null ? map.get(String.valueOf(j12)) : null;
        Objects.toString(aVar);
        return aVar;
    }

    public static void b(long j12, hm.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1171243702")) {
            iSurgeon.surgeon$dispatch("-1171243702", new Object[]{Long.valueOf(j12), aVar});
            return;
        }
        Objects.toString(aVar);
        synchronized (a.class) {
            try {
                HashMap<String, hm.a> map = f53768a;
                if (map != null) {
                    map.put(String.valueOf(j12), aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void c(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-251007789")) {
            iSurgeon.surgeon$dispatch("-251007789", new Object[]{Long.valueOf(j12)});
            return;
        }
        synchronized (a.class) {
            try {
                HashMap<String, hm.a> map = f53768a;
                if (map != null) {
                    map.remove(String.valueOf(j12));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
