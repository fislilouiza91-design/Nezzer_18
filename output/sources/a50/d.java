package a50;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f131e;

    public final boolean a(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1355039922")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1355039922", new Object[]{this, Integer.valueOf(i12)})).booleanValue();
        }
        if (this.f129c) {
            return false;
        }
        if (i12 == 0) {
            this.f131e++;
            return false;
        }
        int i13 = this.f128b;
        int i14 = this.f127a;
        float f12 = (i14 - i13) / i14;
        int i15 = this.f130d;
        int i16 = this.f131e + i15;
        boolean z12 = Math.abs((((float) (i15 + 1)) / ((float) i16)) - f12) < Math.abs((((float) i15) / ((float) (i16 + 1))) - f12);
        if (z12) {
            this.f130d++;
            return z12;
        }
        this.f131e++;
        return z12;
    }
}
