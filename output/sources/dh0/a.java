package dh0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f51312a;

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1101789911") ? ((Boolean) iSurgeon.surgeon$dispatch("-1101789911", new Object[0])).booleanValue() : f51312a;
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1709390873")) {
            iSurgeon.surgeon$dispatch("-1709390873", new Object[]{Boolean.TRUE});
        } else {
            f51312a = true;
        }
    }
}
