package i5;

import com.ahe.android.hybridengine.widget.AHESliderLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f55703h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f55705j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f55711p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f55704i = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f55706k = 1000;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f55707l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f55708m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f55709n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f55710o = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f55712q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f55713r = false;

    @Override // i5.f, e5.b, h5.a
    public final void a(int i12, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1547469476")) {
            iSurgeon.surgeon$dispatch("1547469476", new Object[]{this, Long.valueOf(j12), Integer.valueOf(i12)});
            return;
        }
        if (j12 == AHESliderLayout.AHE_SLIDER_LAYOUT_AUTO_SCROLL) {
            this.f55705j = i12 != 0;
            return;
        }
        if (j12 == 5501313022839937951L) {
            this.f55706k = Math.max(0, i12);
            return;
        }
        if (j12 == 7816489696776271262L) {
            this.f55711p = Math.max(0, i12);
            return;
        }
        if (j12 == -3537170322378136036L) {
            this.f55703h = i12 != 0;
            return;
        }
        if (j12 == AHESliderLayout.AHE_SLIDER_LAYOUT_MANUAL_SWITCH_ENABLED) {
            this.f55704i = i12 != 0;
            return;
        }
        if (j12 == AHESliderLayout.AHESLIDERLAYOUT_DISABLEPAGESELECTANDSTARTTIMEONPRERENDER) {
            this.f55709n = i12 != 0;
            return;
        }
        if (j12 == AHESliderLayout.AHESLIDERLAYOUT_INTERCEPTTOUCHEVENT) {
            this.f55707l = i12;
            return;
        }
        if (j12 == AHESliderLayout.AHESLIDERLAYOUT_AVOIDINCESSANTSCROLL) {
            this.f55708m = i12 != 0;
            return;
        }
        if (j12 == AHESliderLayout.AHESLIDERLAYOUT_AVOIDINDEXDELTATOLARGE_ANDROID) {
            this.f55710o = i12 != 0;
            return;
        }
        if (j12 == AHESliderLayout.AHESLIDERLAYOUT_ISINTERCEPTMULTIPOINTTOUCH) {
            this.f55712q = i12 != 0;
        } else {
            if (j12 == AHESliderLayout.AHESLIDERLAYOUT_SCROLLWITHPOSTMSG) {
                return;
            }
            if (j12 == AHESliderLayout.AHESLIDERLAYOUT_OVERRIDECANSCROLLHORIZONTALLY) {
                this.f55713r = i12 != 0;
            } else {
                super.a(i12, j12);
            }
        }
    }

    @Override // i5.f, e5.b, h5.a
    public final void e(h5.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-26434419")) {
            iSurgeon.surgeon$dispatch("-26434419", new Object[]{this, aVar});
            return;
        }
        super.e(aVar);
        k kVar = (k) aVar;
        this.f55705j = kVar.f55705j;
        this.f55706k = kVar.f55706k;
        this.f55711p = kVar.f55711p;
        this.f55703h = kVar.f55703h;
        this.f55704i = kVar.f55704i;
        this.f55709n = kVar.f55709n;
        this.f55707l = kVar.f55707l;
        this.f55708m = kVar.f55708m;
        this.f55710o = kVar.f55710o;
        this.f55712q = kVar.f55712q;
        this.f55713r = kVar.f55713r;
    }

    public final int o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1739993994") ? ((Integer) iSurgeon.surgeon$dispatch("-1739993994", new Object[]{this})).intValue() : this.f55711p;
    }

    public final void p(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "63348052")) {
            iSurgeon.surgeon$dispatch("63348052", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f55711p = i12;
        }
    }
}
