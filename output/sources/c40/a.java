package c40;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile a f6374a;

    public static a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1301036493")) {
            return (a) iSurgeon.surgeon$dispatch("1301036493", new Object[0]);
        }
        if (f6374a == null) {
            synchronized (a.class) {
                try {
                    if (f6374a == null) {
                        f6374a = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f6374a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1038840324")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1038840324", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
