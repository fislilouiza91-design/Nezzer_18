package yl;

import com.alibaba.sky.auth.user.pojo.EmailVerifyResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class z0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ EmailVerifyResult a;
    public final /* synthetic */ a1.a b;

    public z0(a1.a aVar, EmailVerifyResult emailVerifyResult) {
        this.b = aVar;
        this.a = emailVerifyResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-610573483")) {
            iSurgeon.surgeon$dispatch("-610573483", new Object[]{this});
        } else {
            a1.this.e.onSuccess(this.a);
        }
    }
}
