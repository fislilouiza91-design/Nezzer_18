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
    public String f13914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13916c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13917d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13918e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13919f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13920g = 0;

    @Override // e5.b, h5.a
    public void a(int i10, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "383549885")) {
            iSurgeon.surgeon$dispatch("383549885", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == -3765027987112450965L) {
            this.f13915b = i10 != 0;
        } else if (j10 == -8352681166307095225L) {
            this.f13916c = i10 != 0;
        } else if (j10 == AHEScrollerLayout.AHE_SCROLLER_LAYOUT_ITEM_PREFETCH) {
            this.f13917d = i10 != 0;
        }
        if (j10 == AHEScrollerLayout.AHE_SCROLLER_LAYOUT_CONTENT_OFFSET) {
            this.f13918e = i10;
            return;
        }
        if (j10 == AHEScrollerLayout.AHESCROLLERLAYOUT_OPENSCROLLERANIMATION) {
            this.f13919f = i10 == 1;
            return;
        }
        if (j10 == AHEScrollerLayout.AHESCROLLERLAYOUT_IGNOREREPEATRENDER || j10 == AHEScrollerLayout.AHESCROLLERLAYOUT_DISABLECONTENTOFFSETRESET) {
            return;
        }
        if (j10 == -7199229155167727177L) {
            this.f13920g = i10;
        } else {
            super.a(i10, j10);
        }
    }

    @Override // e5.b, h5.a
    public final void b(long j10, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1436093862")) {
            iSurgeon.surgeon$dispatch("-1436093862", new Object[]{this, Long.valueOf(j10), obj});
        }
    }

    @Override // e5.b, h5.a
    public final void c(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "9483940")) {
            iSurgeon.surgeon$dispatch("9483940", new Object[]{this, Long.valueOf(j10), str});
        } else if (j10 == AHEScrollLayoutBase.AHE_SCROLL_LAYOUT_BASE_INDICATOR_ID) {
            this.f13914a = str;
        } else {
            super.c(j10, str);
        }
    }

    @Override // e5.b, h5.a
    public final void d(long j10, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1415690581")) {
            iSurgeon.surgeon$dispatch("1415690581", new Object[]{this, Long.valueOf(j10), jSONArray});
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
        this.f13914a = fVar.f13914a;
        this.f13915b = fVar.f13915b;
        this.f13918e = fVar.f13918e;
        this.f13917d = fVar.f13917d;
        this.f13919f = fVar.f13919f;
    }

    @Override // e5.b, h5.a
    public final void f(long j10, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1866319844")) {
            iSurgeon.surgeon$dispatch("1866319844", new Object[]{this, Long.valueOf(j10), Double.valueOf(d10)});
        }
    }

    @Override // e5.b, h5.a
    public final void g(long j10, long j11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1030750357")) {
            iSurgeon.surgeon$dispatch("1030750357", new Object[]{this, Long.valueOf(j10), Long.valueOf(j11)});
        }
    }

    @Override // e5.b, h5.a
    public final void h(long j10, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1074583255")) {
            iSurgeon.surgeon$dispatch("1074583255", new Object[]{this, Long.valueOf(j10), jSONObject});
        }
    }

    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-431761141") ? (String) iSurgeon.surgeon$dispatch("-431761141", new Object[]{this}) : this.f13914a;
    }

    public final int j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-900134878") ? ((Integer) iSurgeon.surgeon$dispatch("-900134878", new Object[]{this})).intValue() : this.f13920g;
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "995880473") ? ((Boolean) iSurgeon.surgeon$dispatch("995880473", new Object[]{this})).booleanValue() : this.f13917d;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1760745873") ? ((Boolean) iSurgeon.surgeon$dispatch("-1760745873", new Object[]{this})).booleanValue() : this.f13919f;
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2010469509") ? ((Boolean) iSurgeon.surgeon$dispatch("-2010469509", new Object[]{this})).booleanValue() : this.f13916c;
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1927867683") ? ((Boolean) iSurgeon.surgeon$dispatch("-1927867683", new Object[]{this})).booleanValue() : this.f13915b;
    }
}
