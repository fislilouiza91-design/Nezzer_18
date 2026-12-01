package yl;

import com.alibaba.sky.auth.user.pojo.AccountActiveInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e1 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AccountActiveInfo a;
    public final /* synthetic */ g1.a b;

    public e1(g1.a aVar, AccountActiveInfo accountActiveInfo) {
        this.b = aVar;
        this.a = accountActiveInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1490782504")) {
            iSurgeon.surgeon$dispatch("-1490782504", new Object[]{this});
        } else {
            g1.this.e.b(this.a);
        }
    }
}
