package qe;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;
import sh0.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap<String, Boolean> f66405a = new ConcurrentHashMap<>();

    public static void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1702139426")) {
            iSurgeon.surgeon$dispatch("1702139426", new Object[]{str});
            return;
        }
        ConcurrentHashMap<String, Boolean> concurrentHashMap = f66405a;
        if (concurrentHashMap.size() >= 1024) {
            return;
        }
        concurrentHashMap.put(str, Boolean.TRUE);
    }

    public static boolean b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-305014073")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-305014073", new Object[]{str})).booleanValue();
        }
        if (str == null || !h.f68242f) {
            return false;
        }
        return f66405a.containsKey(str);
    }
}
