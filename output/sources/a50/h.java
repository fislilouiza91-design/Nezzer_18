package a50;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y40.c f151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile float f154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile float f155e;

    public h(y40.c cVar, long j12) {
        this.f151a = cVar;
        this.f152b = j12;
    }

    public final void a(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155934154")) {
            iSurgeon.surgeon$dispatch("155934154", new Object[]{this, Float.valueOf(f12)});
            return;
        }
        this.f155e = f12;
        y40.c cVar = this.f151a;
        if (cVar != null) {
            cVar.b((this.f154d + this.f155e) / 2.0f);
            if (this.f153c) {
                this.f151a.a();
            }
        }
        c.e("mAudioProgress:" + this.f155e, new Object[0]);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1865219016")) {
            iSurgeon.surgeon$dispatch("1865219016", new Object[]{this});
            return;
        }
        this.f153c = true;
        if (this.f151a == null || this.f155e != 1.0f) {
            return;
        }
        this.f151a.a();
    }

    public final void c(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220749483")) {
            iSurgeon.surgeon$dispatch("220749483", new Object[]{this, Long.valueOf(j12)});
            return;
        }
        if (this.f151a == null) {
            return;
        }
        float f12 = ((j12 / 1000.0f) - 0) / this.f152b;
        if (f12 < 0.0f) {
            f12 = 0.0f;
        }
        if (f12 > 1.0f) {
            f12 = 1.0f;
        }
        this.f154d = f12;
        this.f151a.b((this.f154d + this.f155e) / 2.0f);
        c.e("mEncodeProgress:" + this.f154d, new Object[0]);
    }
}
