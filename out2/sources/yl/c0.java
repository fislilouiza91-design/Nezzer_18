package yl;

import com.alibaba.sky.auth.user.pojo.RetrievePasswordInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ RetrievePasswordInfo a;
    public final /* synthetic */ e0.a b;

    public c0(e0.a aVar, RetrievePasswordInfo retrievePasswordInfo) {
        this.b = aVar;
        this.a = retrievePasswordInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1815870483")) {
            iSurgeon.surgeon$dispatch("-1815870483", new Object[]{this});
        } else {
            e0.this.a.a(this.a);
        }
    }
}
