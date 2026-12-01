package yl;

import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UserInfo f74523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f74524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z.a f74525c;

    public x(z.a aVar, UserInfo userInfo, Serializable serializable) {
        this.f74525c = aVar;
        this.f74523a = userInfo;
        this.f74524b = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-935661462")) {
            iSurgeon.surgeon$dispatch("-935661462", new Object[]{this});
        } else {
            z.this.f74542b.b(this.f74523a, this.f74524b);
        }
    }
}
