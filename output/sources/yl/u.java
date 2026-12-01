package yl;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class u implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LoginInfo f74491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f74492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w.a f74493c;

    public u(w.a aVar, LoginInfo loginInfo, Serializable serializable) {
        this.f74493c = aVar;
        this.f74491a = loginInfo;
        this.f74492b = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "856441552")) {
            iSurgeon.surgeon$dispatch("856441552", new Object[]{this});
        } else {
            w.this.f74517e.b(this.f74491a, this.f74492b);
        }
    }
}
