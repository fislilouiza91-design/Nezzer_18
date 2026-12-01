package cs0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import xp0.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b<I, O> implements h1.a<j, Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f50432a = new b();

    @Override // h1.a
    public final Boolean apply(j jVar) {
        j jVar2 = jVar;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1193674441") ? (Boolean) iSurgeon.surgeon$dispatch("-1193674441", new Object[]{this, jVar2}) : jVar2.k();
    }
}
