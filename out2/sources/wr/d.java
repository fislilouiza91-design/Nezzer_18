package wr;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    @NotNull
    public static final ConcurrentHashMap<String, b> b = new ConcurrentHashMap<>();

    @NotNull
    public final b a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2014099847")) {
            return (b) iSurgeon.surgeon$dispatch("2014099847", new Object[]{this, str});
        }
        ConcurrentHashMap<String, b> concurrentHashMap = b;
        b bVar = concurrentHashMap.get(str);
        if (bVar != null) {
            return bVar;
        }
        c cVar = new c(str);
        concurrentHashMap.put(str, cVar);
        return cVar;
    }
}
