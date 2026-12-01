package jr0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f57157a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f57158b = new g();

    public static f a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1883618591") ? (f) iSurgeon.surgeon$dispatch("1883618591", new Object[0]) : f57157a;
    }

    public static g b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "962399391") ? (g) iSurgeon.surgeon$dispatch("962399391", new Object[0]) : f57158b;
    }
}
