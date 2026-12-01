package a50;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;
    public int b;
    public boolean c;
    public int d;
    public int e;

    public final boolean a(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1355039922")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1355039922", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        if (this.c) {
            return false;
        }
        if (i == 0) {
            this.e++;
            return false;
        }
        int i2 = this.b;
        int i3 = this.a;
        float f = (i3 - i2) / i3;
        int i4 = this.d;
        int i5 = this.e + i4;
        boolean z = Math.abs((((float) (i4 + 1)) / ((float) i5)) - f) < Math.abs((((float) i4) / ((float) (i5 + 1))) - f);
        if (z) {
            this.d++;
            return z;
        }
        this.e++;
        return z;
    }
}
