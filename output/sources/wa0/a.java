package wa0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.atomic.AtomicReference;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference<String> f71951a = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicReference<String> f71952b = new AtomicReference<>(null);

    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1133719166")) {
            return (String) iSurgeon.surgeon$dispatch("-1133719166", new Object[0]);
        }
        AtomicReference<String> atomicReference = f71951a;
        if (atomicReference.get() == null) {
            za0.b bVar = (za0.b) k.d(za0.b.class);
            String channel = (bVar == null || bVar.getChannel() == null) ? "play" : bVar.getChannel();
            while (!atomicReference.compareAndSet(null, channel) && atomicReference.get() == null) {
            }
        }
        return atomicReference.get();
    }

    public static String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1502358855")) {
            return (String) iSurgeon.surgeon$dispatch("-1502358855", new Object[0]);
        }
        AtomicReference<String> atomicReference = f71952b;
        if (atomicReference.get() == null) {
            za0.b bVar = (za0.b) k.d(za0.b.class);
            String str = a() + "@" + (bVar != null ? bVar.u() : "") + "_Android_" + b.c();
            while (!atomicReference.compareAndSet(null, str) && atomicReference.get() == null) {
            }
        }
        return atomicReference.get();
    }
}
