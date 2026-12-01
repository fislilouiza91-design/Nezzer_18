package yl;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f1 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ g1.a c;

    public f1(int i, String str, g1.a aVar) {
        this.c = aVar;
        this.a = i;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "996730329")) {
            iSurgeon.surgeon$dispatch("996730329", new Object[]{this});
        } else {
            g1.this.e.a(this.a, this.b);
        }
    }
}
