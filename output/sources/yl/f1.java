package yl;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f1 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f74371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g1.a f74372c;

    public f1(int i12, String str, g1.a aVar) {
        this.f74372c = aVar;
        this.f74370a = i12;
        this.f74371b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "996730329")) {
            iSurgeon.surgeon$dispatch("996730329", new Object[]{this});
        } else {
            g1.this.f74380e.a(this.f74370a, this.f74371b);
        }
    }
}
