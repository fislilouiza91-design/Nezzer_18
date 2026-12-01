package qs;

import com.airbnb.lottie.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b<T> implements k<Throwable> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f66728a;

    public b(c cVar) {
        this.f66728a = cVar;
    }

    @Override // com.airbnb.lottie.k
    public final void onResult(Throwable th2) {
        Throwable th3 = th2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1183475671")) {
            iSurgeon.surgeon$dispatch("1183475671", new Object[]{this, th3});
        } else {
            this.f66728a.a("download_failed");
        }
    }
}
