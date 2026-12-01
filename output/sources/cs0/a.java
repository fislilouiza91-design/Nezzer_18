package cs0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import xp0.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a<I, O> implements h1.a<j, Integer> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f50431a = new a();

    @Override // h1.a
    public final Integer apply(j jVar) {
        j jVar2 = jVar;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2034643048") ? (Integer) iSurgeon.surgeon$dispatch("2034643048", new Object[]{this, jVar2}) : jVar2.a();
    }
}
