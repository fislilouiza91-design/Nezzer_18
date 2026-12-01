package tg0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile j f69210a;

    public static j a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-283573726")) {
            return (j) iSurgeon.surgeon$dispatch("-283573726", new Object[0]);
        }
        if (f69210a == null) {
            synchronized (j.class) {
                try {
                    if (f69210a == null) {
                        f69210a = new j();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f69210a;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "851366692")) {
            iSurgeon.surgeon$dispatch("851366692", new Object[]{this, Boolean.TRUE});
        }
    }
}
