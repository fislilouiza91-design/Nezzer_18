package yl;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class y implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Serializable a;
    public final /* synthetic */ z.a b;

    public y(Serializable serializable, z.a aVar) {
        this.b = aVar;
        this.a = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1551851371")) {
            iSurgeon.surgeon$dispatch("1551851371", new Object[]{this});
        } else {
            z.this.b.a(this.a);
        }
    }
}
