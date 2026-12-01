package yl;

import com.alibaba.sky.auth.user.pojo.FindAccountInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ FindAccountInfo a;
    public final /* synthetic */ h0.a b;

    public f0(h0.a aVar, FindAccountInfo findAccountInfo) {
        this.b = aVar;
        this.a = findAccountInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2109273490")) {
            iSurgeon.surgeon$dispatch("-2109273490", new Object[]{this});
        } else {
            h0.this.a.b(this.a);
        }
    }
}
