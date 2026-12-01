package qi;

import android.content.Context;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Paint f15492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f15493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15498h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f15499i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Context f15500j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f15501k;

    public static c a(@NonNull Paint paint, @NonNull Paint paint2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1466838148")) {
            return (c) iSurgeon.surgeon$dispatch("1466838148", new Object[]{paint, paint2});
        }
        c cVar = new c();
        cVar.f15491a = false;
        cVar.f15494d = 0;
        cVar.f15495e = 0;
        cVar.f15496f = -16777216;
        cVar.f15497g = -16777216;
        cVar.f15498h = 0;
        cVar.f15499i = -1;
        cVar.f15501k = 0;
        cVar.f15492b = paint2;
        cVar.f15493c = paint;
        return cVar;
    }

    public final b b() {
        a aVar;
        a kVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1900476338")) {
            return (b) iSurgeon.surgeon$dispatch("-1900476338", new Object[]{this});
        }
        int i10 = this.f15501k;
        Paint paint = this.f15492b;
        Paint paint2 = this.f15493c;
        if (i10 == 1) {
            kVar = new f(paint2, paint);
        } else {
            if (i10 == 2) {
                h hVar = new h(paint2, paint);
                hVar.f15514m = " ";
                hVar.f15515n = 0.0f;
                hVar.f15516o = new Paint();
                hVar.f15517p = new Paint();
                hVar.f15518q = new Paint();
                hVar.f15520s = false;
                aVar = hVar;
            } else if (i10 == 4) {
                kVar = new d(paint2, paint);
            } else if (i10 == 3) {
                g gVar = new g(paint2, paint);
                gVar.f15513o = false;
                aVar = gVar;
            } else if (i10 == 5) {
                kVar = new l(paint2, paint);
            } else if (i10 == 6) {
                kVar = new e(paint2, paint);
            } else if (i10 == 7) {
                kVar = new j(this.f15500j, paint2, paint);
            } else if (i10 == 8) {
                kVar = new k(this.f15500j, paint2, paint);
            } else {
                i iVar = new i(paint2, paint);
                iVar.f15521m = ":";
                iVar.f15522n = 0.0f;
                kVar = iVar;
            }
            kVar = aVar;
        }
        kVar.k(this.f15495e);
        kVar.o(this.f15494d);
        kVar.l(this.f15498h);
        kVar.p(this.f15491a);
        kVar.q(this.f15497g);
        kVar.m(this.f15496f);
        kVar.n(this.f15499i);
        kVar.h();
        return kVar;
    }

    public final b c(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1681796171")) {
            return (b) iSurgeon.surgeon$dispatch("-1681796171", new Object[]{this, aVar});
        }
        aVar.r(this.f15493c);
        aVar.j(this.f15492b);
        aVar.k(this.f15495e);
        aVar.o(this.f15494d);
        aVar.l(this.f15498h);
        aVar.p(this.f15491a);
        aVar.q(this.f15497g);
        aVar.m(this.f15496f);
        aVar.n(this.f15499i);
        aVar.h();
        return aVar;
    }

    public final c d(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1082101048")) {
            return (c) iSurgeon.surgeon$dispatch("-1082101048", new Object[]{this, context});
        }
        this.f15500j = context;
        return this;
    }

    public final c e(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "989976495")) {
            return (c) iSurgeon.surgeon$dispatch("989976495", new Object[]{this, Integer.valueOf(i10)});
        }
        this.f15495e = i10;
        return this;
    }

    public final c f(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416223102")) {
            return (c) iSurgeon.surgeon$dispatch("1416223102", new Object[]{this, Integer.valueOf(i10)});
        }
        this.f15498h = i10;
        return this;
    }

    public final c g(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1244127363")) {
            return (c) iSurgeon.surgeon$dispatch("-1244127363", new Object[]{this, Integer.valueOf(i10)});
        }
        this.f15496f = i10;
        return this;
    }

    public final c h(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1864539969")) {
            return (c) iSurgeon.surgeon$dispatch("-1864539969", new Object[]{this, Integer.valueOf(i10)});
        }
        this.f15499i = i10;
        return this;
    }

    public final c i(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "507951910")) {
            return (c) iSurgeon.surgeon$dispatch("507951910", new Object[]{this, Integer.valueOf(i10)});
        }
        this.f15494d = i10;
        return this;
    }

    public final c j(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709387537")) {
            return (c) iSurgeon.surgeon$dispatch("1709387537", new Object[]{this, Boolean.valueOf(z10)});
        }
        this.f15491a = z10;
        return this;
    }

    public final c k(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-333283416")) {
            return (c) iSurgeon.surgeon$dispatch("-333283416", new Object[]{this, Integer.valueOf(i10)});
        }
        this.f15497g = i10;
        return this;
    }

    public final c l(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "40131648")) {
            return (c) iSurgeon.surgeon$dispatch("40131648", new Object[]{this, Integer.valueOf(i10)});
        }
        this.f15501k = i10;
        return this;
    }
}
