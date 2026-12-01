package oh;

import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static j f15124g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f15126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f15127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f15129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15130f;

    public static synchronized j a() {
        try {
            if (f15124g == null) {
                j jVar = new j();
                jVar.f15125a = false;
                jVar.f15126b = null;
                jVar.f15127c = null;
                jVar.f15128d = false;
                jVar.f15129e = null;
                jVar.f15130f = 0;
                f15124g = jVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f15124g;
    }

    public final int b() {
        int i10;
        h hVar = this.f15126b;
        if (hVar != null && (i10 = hVar.f15116c) == 2 && i10 == 2) {
            return hVar.f15117d;
        }
        return 0;
    }

    public final h c() {
        h hVarB;
        this.f15128d = true;
        this.f15127c = this.f15126b;
        mh.f fVarA = mh.f.a();
        fVarA.getClass();
        mh.a aVarB = mh.a.b();
        e eVar = null;
        if (aVarB.f14736d < aVarB.f14735c) {
            if (fVarA.f14754b == null) {
                mh.d dVar = new mh.d();
                dVar.f14749a = null;
                try {
                    dVar.f14749a = new mh.c();
                } catch (Throwable unused) {
                    ph.e.g();
                    dVar.f14749a = null;
                }
                fVarA.f14754b = dVar;
            }
            fVarA.f14755c = 2;
            eVar = fVarA.f14754b;
        } else {
            mh.a aVarB2 = mh.a.b();
            if (aVarB2.f14736d < aVarB2.f14734b) {
                if (fVarA.f14753a == null) {
                    mh.e eVar2 = new mh.e();
                    eVar2.f14751b = 0;
                    try {
                        h hVar = new h();
                        eVar2.f14750a = hVar;
                        hVar.f15114a = "s-adashx.ut.taobao.com";
                        hVar.f15116c = 2;
                        fh.c cVar = fh.c.E;
                        eVar2.a(ph.a.c(cVar.f13359b, "utanalytics_static_tnet_host_port"));
                        eVar2.a(ph.l.a(cVar.f13359b, "utanalytics_static_tnet_host_port"));
                    } catch (Throwable unused2) {
                    }
                    fVarA.f14753a = eVar2;
                }
                fVarA.f14755c = 1;
                eVar = fVarA.f14753a;
            } else {
                fVarA.f14755c = 0;
            }
        }
        this.f15129e = eVar;
        this.f15130f = mh.f.a().f14755c;
        e eVar3 = this.f15129e;
        if (eVar3 != null && (hVarB = eVar3.b()) != null) {
            this.f15125a = true;
            this.f15126b = hVarB;
            return hVarB;
        }
        if (this.f15125a) {
            com.alibaba.analytics.core.sync.b bVarC = com.alibaba.analytics.core.sync.b.c();
            if (bVarC.f8987e == -1) {
                bVarC.d();
            }
            if (bVarC.f8987e < 50) {
                com.alibaba.analytics.core.sync.b.c().d();
                this.f15125a = false;
            }
        }
        h hVarB2 = jh.e.a().b();
        if (hVarB2 != null) {
            this.f15126b = hVarB2;
            return hVarB2;
        }
        h hVar2 = i.d().f15119a;
        this.f15126b = hVar2;
        return hVar2;
    }

    public final void d(b bVar) {
        g gVar;
        if (fh.c.E.j() || this.f15126b == null) {
            return;
        }
        if (bVar.f15108f) {
            synchronized (g.class) {
                try {
                    if (g.f15112b == null) {
                        g gVar2 = new g();
                        gVar2.f15113a = false;
                        gVar2.b(com.alibaba.analytics.core.config.f.g().f("ut_sample_nw"));
                        com.alibaba.analytics.core.config.f.g().i("ut_sample_nw", gVar2);
                        g.f15112b = gVar2;
                    }
                    gVar = g.f15112b;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (gVar.f15113a && com.alibaba.analytics.core.config.p.c().e(19997, "_ut_nw")) {
                HashMap map = new HashMap();
                map.put("ct", CodeInputView.EMPTY_TEXT + bVar.f15104b);
                map.put("rt", CodeInputView.EMPTY_TEXT + bVar.f15105c);
                map.put("rs", CodeInputView.EMPTY_TEXT + bVar.f15106d);
                map.put("success", CodeInputView.EMPTY_TEXT + (bVar.a() ? 1 : 0));
                int i10 = this.f15130f;
                if (i10 == 2) {
                    int i11 = mh.f.a().f14756d;
                    map.put("sip", CodeInputView.EMPTY_TEXT + (i11 > 0 ? i11 : 0));
                }
                nh.b.f14890f.b(new Log("UT", "19997", "_ut_nw", CodeInputView.EMPTY_TEXT + b(), androidx.appcompat.view.menu.c.a(i10, CodeInputView.EMPTY_TEXT), map));
            }
        }
        int i12 = this.f15126b.f15116c;
        if (i12 == 2) {
            e eVar = this.f15129e;
            if (eVar != null) {
                eVar.c(bVar);
                return;
            }
            return;
        }
        if (i12 == 1) {
            jh.e.a().c(bVar);
        } else {
            i.d().c(bVar);
        }
    }
}
