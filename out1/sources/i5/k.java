package i5;

import com.ahe.android.hybridengine.widget.AHESliderLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f13931h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f13933j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13939p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13932i = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13934k = 1000;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f13935l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f13936m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f13937n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f13938o = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f13940q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f13941r = false;

    @Override // i5.f, e5.b, h5.a
    public final void a(int i10, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1547469476")) {
            iSurgeon.surgeon$dispatch("1547469476", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == AHESliderLayout.AHE_SLIDER_LAYOUT_AUTO_SCROLL) {
            this.f13933j = i10 != 0;
            return;
        }
        if (j10 == AHESliderLayout.AHE_SLIDER_LAYOUT_AUTO_SCROLL_INTERVAL) {
            this.f13934k = Math.max(0, i10);
            return;
        }
        if (j10 == AHESliderLayout.AHE_SLIDER_LAYOUT_PAGE_INDEX) {
            this.f13939p = Math.max(0, i10);
            return;
        }
        if (j10 == -3537170322378136036L) {
            this.f13931h = i10 != 0;
            return;
        }
        if (j10 == AHESliderLayout.AHE_SLIDER_LAYOUT_MANUAL_SWITCH_ENABLED) {
            this.f13932i = i10 != 0;
            return;
        }
        if (j10 == AHESliderLayout.AHESLIDERLAYOUT_DISABLEPAGESELECTANDSTARTTIMEONPRERENDER) {
            this.f13937n = i10 != 0;
            return;
        }
        if (j10 == AHESliderLayout.AHESLIDERLAYOUT_INTERCEPTTOUCHEVENT) {
            this.f13935l = i10;
            return;
        }
        if (j10 == AHESliderLayout.AHESLIDERLAYOUT_AVOIDINCESSANTSCROLL) {
            this.f13936m = i10 != 0;
            return;
        }
        if (j10 == AHESliderLayout.AHESLIDERLAYOUT_AVOIDINDEXDELTATOLARGE_ANDROID) {
            this.f13938o = i10 != 0;
            return;
        }
        if (j10 == AHESliderLayout.AHESLIDERLAYOUT_ISINTERCEPTMULTIPOINTTOUCH) {
            this.f13940q = i10 != 0;
        } else {
            if (j10 == AHESliderLayout.AHESLIDERLAYOUT_SCROLLWITHPOSTMSG) {
                return;
            }
            if (j10 == AHESliderLayout.AHESLIDERLAYOUT_OVERRIDECANSCROLLHORIZONTALLY) {
                this.f13941r = i10 != 0;
            } else {
                super.a(i10, j10);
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
        this.f13933j = kVar.f13933j;
        this.f13934k = kVar.f13934k;
        this.f13939p = kVar.f13939p;
        this.f13931h = kVar.f13931h;
        this.f13932i = kVar.f13932i;
        this.f13937n = kVar.f13937n;
        this.f13935l = kVar.f13935l;
        this.f13936m = kVar.f13936m;
        this.f13938o = kVar.f13938o;
        this.f13940q = kVar.f13940q;
        this.f13941r = kVar.f13941r;
    }

    public final int o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1739993994") ? ((Integer) iSurgeon.surgeon$dispatch("-1739993994", new Object[]{this})).intValue() : this.f13939p;
    }

    public final void p(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "63348052")) {
            iSurgeon.surgeon$dispatch("63348052", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f13939p = i10;
        }
    }
}
