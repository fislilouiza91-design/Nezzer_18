package da;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ba.b f51125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ia.b f51126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ba.e f51127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f51128d;

    public a(b bVar, ba.b bVar2, ia.b bVar3, ba.e eVar) {
        this.f51128d = bVar;
        this.f51125a = bVar2;
        this.f51126b = bVar3;
        this.f51127c = eVar;
    }

    public final void a(ba.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "135115645")) {
            iSurgeon.surgeon$dispatch("135115645", new Object[]{this, dVar});
            return;
        }
        b bVar = this.f51128d;
        bVar.getClass();
        this.f51127c.a(bVar.d(dVar, this.f51125a, this.f51126b), dVar.a());
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "858519233")) {
            iSurgeon.surgeon$dispatch("858519233", new Object[]{this});
        } else {
            this.f51127c.onFinish();
            this.f51128d.getClass();
        }
    }
}
