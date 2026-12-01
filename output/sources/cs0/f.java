package cs0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import xp0.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f<I, O> implements h1.a<j, Float> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f50436a = new f();

    @Override // h1.a
    public final Float apply(j jVar) {
        j jVar2 = jVar;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-267810871") ? (Float) iSurgeon.surgeon$dispatch("-267810871", new Object[]{this, jVar2}) : jVar2.e();
    }
}
