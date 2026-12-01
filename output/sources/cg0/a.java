package cg0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ConcurrentHashMap f6729a = new ConcurrentHashMap();

    public static void a(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-615397277")) {
            iSurgeon.surgeon$dispatch("-615397277", new Object[]{cVar});
            return;
        }
        if (cVar != null) {
            a aVar = (a) cVar;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1535820623")) {
                iSurgeon2.surgeon$dispatch("-1535820623", new Object[]{aVar});
                return;
            }
            Iterator it = aVar.f6729a.entrySet().iterator();
            while (it.hasNext()) {
                b bVar = (b) ((Map.Entry) it.next()).getValue();
                if (bVar != null) {
                    bVar.destroy();
                }
            }
        }
    }

    public static void b(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-594931189")) {
            iSurgeon.surgeon$dispatch("-594931189", new Object[]{cVar});
            return;
        }
        if (cVar != null) {
            a aVar = (a) cVar;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1665984521")) {
                iSurgeon2.surgeon$dispatch("1665984521", new Object[]{aVar});
                return;
            }
            Iterator it = aVar.f6729a.entrySet().iterator();
            while (it.hasNext()) {
                b bVar = (b) ((Map.Entry) it.next()).getValue();
                if (bVar != null) {
                    bVar.start();
                }
            }
        }
    }

    public static void c(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1806583759")) {
            iSurgeon.surgeon$dispatch("-1806583759", new Object[]{cVar});
            return;
        }
        if (cVar != null) {
            a aVar = (a) cVar;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1304155811")) {
                iSurgeon2.surgeon$dispatch("1304155811", new Object[]{aVar});
                return;
            }
            Iterator it = aVar.f6729a.entrySet().iterator();
            while (it.hasNext()) {
                b bVar = (b) ((Map.Entry) it.next()).getValue();
                if (bVar != null) {
                    bVar.stop();
                }
            }
        }
    }
}
