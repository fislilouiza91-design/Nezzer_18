package yl;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class u implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ LoginInfo a;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ w.a c;

    public u(w.a aVar, LoginInfo loginInfo, Serializable serializable) {
        this.c = aVar;
        this.a = loginInfo;
        this.b = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "856441552")) {
            iSurgeon.surgeon$dispatch("856441552", new Object[]{this});
        } else {
            w.this.e.b(this.a, this.b);
        }
    }
}
