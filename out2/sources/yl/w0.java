package yl;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ LoginInfo a;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ y0.a c;

    public w0(y0.a aVar, LoginInfo loginInfo, Serializable serializable) {
        this.c = aVar;
        this.a = loginInfo;
        this.b = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-317170476")) {
            iSurgeon.surgeon$dispatch("-317170476", new Object[]{this});
        } else {
            y0.this.g.a(this.a, this.b);
        }
    }
}
