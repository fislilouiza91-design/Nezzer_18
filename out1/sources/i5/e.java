package i5;

import com.ahe.android.hybridengine.widget.AHEScrollerIndicator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends e5.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13912a = AHEScrollerIndicator.DEFAULT_INDICATOR_COLOR;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f13913b = 0.5d;

    @Override // e5.b, h5.a
    public final void a(int i10, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1308333932")) {
            iSurgeon.surgeon$dispatch("1308333932", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
        } else if (j10 == -5151416374116397110L) {
            this.f13912a = i10;
        } else {
            super.a(i10, j10);
        }
    }

    @Override // e5.b, h5.a
    public final void e(h5.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1318257467")) {
            iSurgeon.surgeon$dispatch("-1318257467", new Object[]{this, aVar});
        } else if (aVar instanceof e) {
            e eVar = (e) aVar;
            this.f13912a = eVar.f13912a;
            this.f13913b = eVar.f13913b;
        }
    }

    @Override // e5.b, h5.a
    public final void f(long j10, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-107339819")) {
            iSurgeon.surgeon$dispatch("-107339819", new Object[]{this, Long.valueOf(j10), Double.valueOf(d10)});
        } else if (j10 == AHEScrollerIndicator.AHE_SCROLLER_INDICATOR_INDICATOR_RATIO) {
            this.f13913b = d10 > 0.0d ? Math.min(1.0d, d10) : 0.5d;
        } else {
            super.f(j10, d10);
        }
    }

    public final int i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-172779589") ? ((Integer) iSurgeon.surgeon$dispatch("-172779589", new Object[]{this})).intValue() : this.f13912a;
    }

    public final double j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "882824718") ? ((Double) iSurgeon.surgeon$dispatch("882824718", new Object[]{this})).doubleValue() : this.f13913b;
    }
}
