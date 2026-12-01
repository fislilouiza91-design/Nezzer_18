package anet.channel.strategy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile p f4057a;

    public static f a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-54223682")) {
            return (f) iSurgeon.surgeon$dispatch("-54223682", new Object[0]);
        }
        if (f4057a == null) {
            synchronized (n.class) {
                try {
                    if (f4057a == null) {
                        f4057a = new p();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f4057a;
    }
}
