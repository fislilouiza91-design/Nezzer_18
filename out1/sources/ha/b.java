package ha;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import la.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ du.b f13733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f13734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f13735c;

    public b(du.b bVar, String str, d dVar) {
        this.f13733a = bVar;
        this.f13734b = str;
        this.f13735c = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-502417470")) {
            iSurgeon.surgeon$dispatch("-502417470", new Object[]{this});
        } else {
            this.f13733a.getPVFeatureForSearch(a.f13730c, "Page_ProductList", this.f13734b, this.f13735c);
        }
    }
}
