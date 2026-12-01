package com.ahe.android.hybridengine;

import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AHELongSparseArray<a1> f5195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AHELongSparseArray<String> f5196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AHELongSparseArray<v4.a> f5197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AHELongSparseArray<String> f5198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AHELongSparseArray<com.ahe.android.hybridengine.widget.u> f5199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AHELongSparseArray<String> f5200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AHELongSparseArray<com.ahe.android.hybridengine.widget.u> f5201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ub0.d.c f5202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ub0.d.d f5203i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ub0.d.b f5204j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ub0.d.a f5205k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ub0.g f5206l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ub0.i f5207m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ub0.e f5208n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5209o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5210p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5211q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ub0.d.f f5212r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ub0.d.e f5213s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ub0.b f5214t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ub0.j f5215u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ub0.l f5216v;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ub0.i f5217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ub0.e f5218b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public AHELongSparseArray<a1> f5219c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public AHELongSparseArray<String> f5220d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public AHELongSparseArray<v4.a> f5221e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public AHELongSparseArray<String> f5222f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public AHELongSparseArray<com.ahe.android.hybridengine.widget.u> f5223g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public AHELongSparseArray<String> f5224h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public AHELongSparseArray<com.ahe.android.hybridengine.widget.u> f5225i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public ub0.d.c f5226j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public ub0.d.d f5227k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public ub0.d.b f5228l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public ub0.d.a f5229m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public ub0.g f5230n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f5231o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f5232p = false;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f5233q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public ub0.l f5234r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public ub0.b f5235s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public ub0.d.f f5236t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public ub0.d.e f5237u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public ub0.j f5238v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public ub0.k f5239w;

        public final l a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "27608182")) {
                return (l) iSurgeon.surgeon$dispatch("27608182", new Object[]{this});
            }
            l lVar = new l();
            lVar.f5195a = this.f5219c;
            lVar.f5197c = this.f5221e;
            lVar.f5199e = this.f5223g;
            lVar.f5202h = this.f5226j;
            lVar.f5203i = this.f5227k;
            lVar.f5204j = this.f5228l;
            lVar.f5205k = this.f5229m;
            lVar.f5208n = this.f5218b;
            lVar.f5207m = this.f5217a;
            lVar.f5206l = this.f5230n;
            lVar.f5209o = this.f5231o;
            lVar.f5210p = this.f5232p;
            lVar.f5211q = this.f5233q;
            lVar.f5216v = this.f5234r;
            lVar.f5201g = this.f5225i;
            lVar.f5214t = this.f5235s;
            lVar.f5212r = this.f5236t;
            lVar.f5213s = this.f5237u;
            lVar.f5198d = this.f5222f;
            lVar.f5200f = this.f5224h;
            lVar.f5196b = this.f5220d;
            lVar.f5215u = this.f5238v;
            return lVar;
        }

        public final void b(ub0.i iVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2113858064")) {
            } else {
                this.f5217a = iVar;
            }
        }

        public final void c(ub0.k kVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-809478300")) {
            } else {
                this.f5239w = kVar;
            }
        }

        public final void d(ub0.j jVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "480319134")) {
            } else {
                this.f5238v = jVar;
            }
        }

        public final void e(AHELongSparseArray aHELongSparseArray) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1570194810")) {
            } else {
                this.f5222f = aHELongSparseArray;
            }
        }

        public final void f(AHELongSparseArray aHELongSparseArray) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2041568938")) {
            } else {
                this.f5221e = aHELongSparseArray;
            }
        }

        public final void g(AHELongSparseArray aHELongSparseArray) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "368496243")) {
            } else {
                this.f5220d = aHELongSparseArray;
            }
        }

        public final void h(AHELongSparseArray aHELongSparseArray) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1941643453")) {
            } else {
                this.f5219c = aHELongSparseArray;
            }
        }

        public final void i(ub0.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "205805514")) {
            } else {
                this.f5235s = bVar;
            }
        }

        public final void j(AHELongSparseArray aHELongSparseArray) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1525977537")) {
            } else {
                this.f5224h = aHELongSparseArray;
            }
        }

        public final void k(AHELongSparseArray aHELongSparseArray) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-916663951")) {
            } else {
                this.f5223g = aHELongSparseArray;
            }
        }

        public final void l(ub0.d.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1500693168")) {
            } else {
                this.f5226j = cVar;
            }
        }

        public final void m(ub0.e eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "103811061")) {
            } else {
                this.f5218b = eVar;
            }
        }

        public final void n(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1637971432")) {
            } else {
                this.f5231o = z10;
            }
        }

        public final void o() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1120342760")) {
            } else {
                this.f5232p = true;
            }
        }

        public final void p(ub0.d.f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1791740713")) {
            } else {
                this.f5236t = fVar;
            }
        }

        public final void q(ub0.d.e eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-238291182")) {
            } else {
                this.f5237u = eVar;
            }
        }

        public final void r(AHELongSparseArray aHELongSparseArray) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1320532458")) {
            } else {
                this.f5225i = aHELongSparseArray;
            }
        }

        public final void s(ub0.d.d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-661807514")) {
            } else {
                this.f5227k = dVar;
            }
        }

        public final void t(ub0.d.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1310910542")) {
            } else {
                this.f5229m = aVar;
            }
        }

        public final void u() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1356905656")) {
            } else {
                this.f5233q = 1;
            }
        }

        public final void v(ub0.g gVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1805163968")) {
            } else {
                this.f5230n = gVar;
            }
        }

        public final void w(ub0.l lVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-438023825")) {
            } else {
                this.f5234r = lVar;
            }
        }

        public final void x(ub0.d.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-299647040")) {
            } else {
                this.f5228l = bVar;
            }
        }
    }
}
