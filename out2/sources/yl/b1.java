package yl;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b1 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ LoginInfo a;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ d1.a c;

    public b1(d1.a aVar, LoginInfo loginInfo, Serializable serializable) {
        this.c = aVar;
        this.a = loginInfo;
        this.b = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903976490")) {
            iSurgeon.surgeon$dispatch("-903976490", new Object[]{this});
        } else {
            d1.this.h.a(this.a, this.b);
        }
    }
}
