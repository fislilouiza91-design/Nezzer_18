package k0;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.mtop.IssrService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f14281d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile sr.c f14282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile sr.a f14283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile tr.e f14284c;

    public static c d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1240614156") ? (c) iSurgeon.surgeon$dispatch("1240614156", new Object[0]) : f14281d;
    }

    @Nullable
    public final f0.b a(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2106902489")) {
            return (f0.b) iSurgeon.surgeon$dispatch("2106902489", new Object[]{this, gVar});
        }
        if (this.f14284c != null) {
            return this.f14284c.a(gVar);
        }
        return null;
    }

    @Nullable
    public final a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-551966755")) {
            return (a) iSurgeon.surgeon$dispatch("-551966755", new Object[]{this});
        }
        if (this.f14282a != null) {
            return this.f14283b.a();
        }
        return null;
    }

    @Nullable
    public final IssrService c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1778603520")) {
            return (IssrService) iSurgeon.surgeon$dispatch("-1778603520", new Object[]{this});
        }
        if (this.f14282a != null) {
            return this.f14282a.a();
        }
        return null;
    }

    public final void e(sr.d dVar, sr.c cVar, sr.a aVar, tr.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-898786400")) {
            iSurgeon.surgeon$dispatch("-898786400", new Object[]{this, dVar, cVar, aVar, eVar});
            return;
        }
        this.f14282a = cVar;
        this.f14283b = aVar;
        this.f14284c = eVar;
        f.a(dVar);
    }
}
