package x51;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f72812a;

    public a(b bVar) {
        this.f72812a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-796567681")) {
            iSurgeon.surgeon$dispatch("-796567681", new Object[]{this});
            return;
        }
        if (System.currentTimeMillis() - this.f72812a.f72815c > 10000) {
            this.f72812a.i();
        }
        b bVar = this.f72812a;
        bVar.f72814b.b(bVar.f72813a.h(), "default");
        Collection<c.a> collectionC = this.f72812a.f72813a.c();
        if (collectionC == null || collectionC.isEmpty()) {
            return;
        }
        for (c.a aVar : collectionC) {
            if (!aVar.f72827c) {
                this.f72812a.f72814b.b(aVar.f72826b, aVar.f72825a);
            }
        }
    }
}
