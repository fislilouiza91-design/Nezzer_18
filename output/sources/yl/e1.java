package yl;

import com.alibaba.sky.auth.user.pojo.AccountActiveInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e1 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountActiveInfo f74363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g1.a f74364b;

    public e1(g1.a aVar, AccountActiveInfo accountActiveInfo) {
        this.f74364b = aVar;
        this.f74363a = accountActiveInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1490782504")) {
            iSurgeon.surgeon$dispatch("-1490782504", new Object[]{this});
        } else {
            g1.this.f74380e.b(this.f74363a);
        }
    }
}
