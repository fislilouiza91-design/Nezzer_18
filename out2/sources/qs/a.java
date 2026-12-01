package qs;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a<T> implements k<com.airbnb.lottie.d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ LottieDrawable a;
    public final /* synthetic */ String b;
    public final /* synthetic */ c c;

    public a(LottieDrawable lottieDrawable, String str, c cVar) {
        this.a = lottieDrawable;
        this.b = str;
        this.c = cVar;
    }

    public final void onResult(Object obj) {
        com.airbnb.lottie.d dVar = (com.airbnb.lottie.d) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1379053906")) {
            iSurgeon.surgeon$dispatch("1379053906", new Object[]{this, dVar});
            return;
        }
        LottieDrawable lottieDrawable = this.a;
        lottieDrawable.l(dVar);
        e.a.put(this.b, lottieDrawable);
        this.c.b(lottieDrawable, false);
    }
}
