package d5;

import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.AHEEngineConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements e.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f12770a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f12774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f12775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f12776g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12771b = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f12777h = new ArrayList();

    public b(@NonNull AHEEngineConfig aHEEngineConfig) {
        int iK = aHEEngineConfig.k();
        this.f12772c = (iK < 50 ? 50 : iK) / 50;
        this.f12774e = new ArrayList();
        this.f12775f = new ArrayList();
        this.f12776g = new ArrayList();
    }

    @Override // d5.e.b
    public final void a() {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-489618329")) {
            iSurgeon.surgeon$dispatch("-489618329", new Object[]{this});
            return;
        }
        if (this.f12770a == null || this.f12773d != this.f12772c) {
            this.f12773d++;
            return;
        }
        synchronized (this) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "20880034")) {
                iSurgeon2.surgeon$dispatch("20880034", new Object[]{this});
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1818352080")) {
                    zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-1818352080", new Object[]{this})).booleanValue();
                } else if (this.f12774e.size() <= 0 && this.f12775f.size() <= 0 && this.f12776g.size() <= 0) {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    ArrayList arrayList = this.f12774e;
                    ArrayList arrayList2 = this.f12775f;
                    ArrayList arrayList3 = this.f12776g;
                    c cVar = new c();
                    cVar.f12778a = arrayList;
                    cVar.f12779b = arrayList2;
                    cVar.f12780c = arrayList3;
                    c();
                    s5.c.m(new a(this, cVar));
                }
            }
        }
        this.f12773d = 0;
    }

    public final void b(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744613232")) {
            iSurgeon.surgeon$dispatch("1744613232", new Object[]{this, gVar});
            return;
        }
        ArrayList arrayList = this.f12777h;
        if (arrayList.contains(gVar)) {
            return;
        }
        arrayList.add(gVar);
    }

    public final synchronized void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-421266072")) {
            iSurgeon.surgeon$dispatch("-421266072", new Object[]{this});
            return;
        }
        this.f12774e = new ArrayList();
        this.f12775f = new ArrayList();
        this.f12776g = new ArrayList();
    }

    public final g d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1401946508") ? (g) iSurgeon.surgeon$dispatch("-1401946508", new Object[]{this}) : this.f12770a;
    }

    public final synchronized void e(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-883624999")) {
            iSurgeon.surgeon$dispatch("-883624999", new Object[]{this, fVar});
            return;
        }
        if (fVar.f12788a == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "125150582")) {
            iSurgeon2.surgeon$dispatch("125150582", new Object[]{this, fVar});
        } else if (fVar.f12788a != null) {
            this.f12776g.add(fVar);
        }
    }

    public final synchronized void f(o5.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1879369050")) {
            iSurgeon.surgeon$dispatch("1879369050", new Object[]{this, dVar});
            return;
        }
        if (dVar.b() && dVar.a() != null) {
            this.f12774e.add(dVar.a());
        } else if (dVar.a() != null) {
            this.f12775f.add(dVar.a());
        }
    }

    public final void g(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-647235524")) {
            iSurgeon.surgeon$dispatch("-647235524", new Object[]{this, gVar});
            return;
        }
        if (gVar != null) {
            this.f12770a = gVar;
            if (this.f12771b) {
                return;
            }
            e.d().f(this);
            this.f12771b = true;
        }
    }

    public final void h(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-107445533")) {
            iSurgeon.surgeon$dispatch("-107445533", new Object[]{this, gVar});
        } else if (this.f12771b) {
            if (gVar != null) {
                this.f12770a = null;
            }
            e.d().g(this);
            this.f12771b = false;
        }
    }
}
