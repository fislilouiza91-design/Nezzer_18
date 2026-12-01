package da;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ba.b f12894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ia.b f12895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ba.e f12896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f12897d;

    public a(b bVar, ba.b bVar2, ia.b bVar3, ba.e eVar) {
        this.f12897d = bVar;
        this.f12894a = bVar2;
        this.f12895b = bVar3;
        this.f12896c = eVar;
    }

    public final void a(ba.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "135115645")) {
            iSurgeon.surgeon$dispatch("135115645", new Object[]{this, dVar});
            return;
        }
        b bVar = this.f12897d;
        bVar.getClass();
        this.f12896c.a(bVar.d(dVar, this.f12894a, this.f12895b), dVar.a());
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "858519233")) {
            iSurgeon.surgeon$dispatch("858519233", new Object[]{this});
        } else {
            this.f12896c.onFinish();
            this.f12897d.getClass();
        }
    }
}
