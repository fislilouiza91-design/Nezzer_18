package yl;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ LoginInfo a;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ r0.a c;

    public p0(r0.a aVar, LoginInfo loginInfo, Serializable serializable) {
        this.c = aVar;
        this.a = loginInfo;
        this.b = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "563038545")) {
            iSurgeon.surgeon$dispatch("563038545", new Object[]{this});
        } else {
            r0.this.f.b(this.a, this.b);
        }
    }
}
