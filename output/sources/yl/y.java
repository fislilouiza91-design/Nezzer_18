package yl;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class y implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Serializable f74531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z.a f74532b;

    public y(Serializable serializable, z.a aVar) {
        this.f74532b = aVar;
        this.f74531a = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1551851371")) {
            iSurgeon.surgeon$dispatch("1551851371", new Object[]{this});
        } else {
            z.this.f74542b.a(this.f74531a);
        }
    }
}
