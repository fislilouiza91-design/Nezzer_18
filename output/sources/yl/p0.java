package yl;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LoginInfo f74459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f74460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r0.a f74461c;

    public p0(r0.a aVar, LoginInfo loginInfo, Serializable serializable) {
        this.f74461c = aVar;
        this.f74459a = loginInfo;
        this.f74460b = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "563038545")) {
            iSurgeon.surgeon$dispatch("563038545", new Object[]{this});
        } else {
            r0.this.f74477f.b(this.f74459a, this.f74460b);
        }
    }
}
