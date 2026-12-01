package i5;

import com.ahe.android.hybridengine.widget.AHEScrollLayoutBase;
import com.ahe.android.hybridengine.widget.AHEScrollerLayout;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class f extends e5.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f55686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f55687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f55688c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f55689d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f55690e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f55691f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f55692g = 0;

    @Override // e5.b, h5.a
    public void a(int i12, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "383549885")) {
            iSurgeon.surgeon$dispatch("383549885", new Object[]{this, Long.valueOf(j12), Integer.valueOf(i12)});
            return;
        }
        if (j12 == -3765027987112450965L) {
            this.f55687b = i12 != 0;
        } else if (j12 == -8352681166307095225L) {
            this.f55688c = i12 != 0;
        } else if (j12 == AHEScrollerLayout.AHE_SCROLLER_LAYOUT_ITEM_PREFETCH) {
            this.f55689d = i12 != 0;
        }
        if (j12 == AHEScrollerLayout.AHE_SCROLLER_LAYOUT_CONTENT_OFFSET) {
            this.f55690e = i12;
            return;
        }
        if (j12 == AHEScrollerLayout.AHESCROLLERLAYOUT_OPENSCROLLERANIMATION) {
            this.f55691f = i12 == 1;
            return;
        }
        if (j12 == AHEScrollerLayout.AHESCROLLERLAYOUT_IGNOREREPEATRENDER || j12 == AHEScrollerLayout.AHESCROLLERLAYOUT_DISABLECONTENTOFFSETRESET) {
            return;
        }
        if (j12 == -7199229155167727177L) {
            this.f55692g = i12;
        } else {
            super.a(i12, j12);
        }
    }

    @Override // e5.b, h5.a
    public final void b(long j12, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1436093862")) {
            iSurgeon.surgeon$dispatch("-1436093862", new Object[]{this, Long.valueOf(j12), obj});
        }
    }

    @Override // e5.b, h5.a
    public final void c(long j12, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "9483940")) {
            iSurgeon.surgeon$dispatch("9483940", new Object[]{this, Long.valueOf(j12), str});
        } else if (j12 == AHEScrollLayoutBase.AHE_SCROLL_LAYOUT_BASE_INDICATOR_ID) {
            this.f55686a = str;
        } else {
            super.c(j12, str);
        }
    }

    @Override // e5.b, h5.a
    public final void d(long j12, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1415690581")) {
            iSurgeon.surgeon$dispatch("1415690581", new Object[]{this, Long.valueOf(j12), jSONArray});
        }
    }

    @Override // e5.b, h5.a
    public void e(h5.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "419259156")) {
            iSurgeon.surgeon$dispatch("419259156", new Object[]{this, aVar});
            return;
        }
        super.e(aVar);
        f fVar = (f) aVar;
        this.f55686a = fVar.f55686a;
        this.f55687b = fVar.f55687b;
        this.f55690e = fVar.f55690e;
        this.f55689d = fVar.f55689d;
        this.f55691f = fVar.f55691f;
    }

    @Override // e5.b, h5.a
    public final void f(long j12, double d12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1866319844")) {
            iSurgeon.surgeon$dispatch("1866319844", new Object[]{this, Long.valueOf(j12), Double.valueOf(d12)});
        }
    }

    @Override // e5.b, h5.a
    public final void g(long j12, long j13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1030750357")) {
            iSurgeon.surgeon$dispatch("1030750357", new Object[]{this, Long.valueOf(j12), Long.valueOf(j13)});
        }
    }

    @Override // e5.b, h5.a
    public final void h(long j12, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1074583255")) {
            iSurgeon.surgeon$dispatch("1074583255", new Object[]{this, Long.valueOf(j12), jSONObject});
        }
    }

    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-431761141") ? (String) iSurgeon.surgeon$dispatch("-431761141", new Object[]{this}) : this.f55686a;
    }

    public final int j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-900134878") ? ((Integer) iSurgeon.surgeon$dispatch("-900134878", new Object[]{this})).intValue() : this.f55692g;
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "995880473") ? ((Boolean) iSurgeon.surgeon$dispatch("995880473", new Object[]{this})).booleanValue() : this.f55689d;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1760745873") ? ((Boolean) iSurgeon.surgeon$dispatch("-1760745873", new Object[]{this})).booleanValue() : this.f55691f;
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2010469509") ? ((Boolean) iSurgeon.surgeon$dispatch("-2010469509", new Object[]{this})).booleanValue() : this.f55688c;
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1927867683") ? ((Boolean) iSurgeon.surgeon$dispatch("-1927867683", new Object[]{this})).booleanValue() : this.f55687b;
    }
}
