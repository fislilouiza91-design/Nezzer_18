package dh0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f51349a = false;

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "689396069") ? ((Boolean) iSurgeon.surgeon$dispatch("689396069", new Object[0])).booleanValue() : f51349a;
    }

    public static void b(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1584964229")) {
            iSurgeon.surgeon$dispatch("1584964229", new Object[]{Boolean.valueOf(z12)});
        } else {
            f51349a = z12;
        }
    }
}
