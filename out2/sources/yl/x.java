package yl;

import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ UserInfo a;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ z.a c;

    public x(z.a aVar, UserInfo userInfo, Serializable serializable) {
        this.c = aVar;
        this.a = userInfo;
        this.b = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-935661462")) {
            iSurgeon.surgeon$dispatch("-935661462", new Object[]{this});
        } else {
            z.this.b.b(this.a, this.b);
        }
    }
}
