package cs0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import xp0.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c<I, O> implements h1.a<j, String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f50433a = new c();

    @Override // h1.a
    public final String apply(j jVar) {
        j jVar2 = jVar;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-807871819") ? (String) iSurgeon.surgeon$dispatch("-807871819", new Object[]{this, jVar2}) : jVar2.c();
    }
}
