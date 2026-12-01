package qs;

import com.airbnb.lottie.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b<T> implements k<Throwable> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ c a;

    public b(c cVar) {
        this.a = cVar;
    }

    public final void onResult(Object obj) {
        Throwable th = (Throwable) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1183475671")) {
            iSurgeon.surgeon$dispatch("1183475671", new Object[]{this, th});
        } else {
            this.a.a("download_failed");
        }
    }
}
