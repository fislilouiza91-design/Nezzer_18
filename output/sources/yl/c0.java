package yl;

import com.alibaba.sky.auth.user.pojo.RetrievePasswordInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RetrievePasswordInfo f74332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e0.a f74333b;

    public c0(e0.a aVar, RetrievePasswordInfo retrievePasswordInfo) {
        this.f74333b = aVar;
        this.f74332a = retrievePasswordInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1815870483")) {
            iSurgeon.surgeon$dispatch("-1815870483", new Object[]{this});
        } else {
            e0.this.f74361a.a(this.f74332a);
        }
    }
}
