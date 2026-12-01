package y5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f73778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f73779b;

    public b(e eVar, String str) {
        this.f73779b = eVar;
        this.f73778a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1215717677")) {
            iSurgeon.surgeon$dispatch("-1215717677", new Object[]{this});
        } else {
            this.f73779b.b(this.f73778a);
        }
    }
}
