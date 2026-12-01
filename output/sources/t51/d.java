package t51;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68948c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f68947b = -1.0d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f68946a = (int) Math.ceil(20.0d);

    public final void a(double d12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722612816")) {
            iSurgeon.surgeon$dispatch("-722612816", new Object[]{this, Double.valueOf(d12)});
            return;
        }
        int i12 = this.f68948c;
        if (i12 > this.f68946a) {
            this.f68947b = Math.exp((Math.log(d12) * 0.05d) + (Math.log(this.f68947b) * 0.95d));
        } else if (i12 > 0) {
            double d13 = i12;
            double d14 = (0.95d * d13) / (d13 + 1.0d);
            this.f68947b = Math.exp((Math.log(d12) * (1.0d - d14)) + (Math.log(this.f68947b) * d14));
        } else {
            this.f68947b = d12;
        }
        this.f68948c++;
    }

    public final double b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1989657296") ? ((Double) iSurgeon.surgeon$dispatch("-1989657296", new Object[]{this})).doubleValue() : this.f68947b;
    }
}
