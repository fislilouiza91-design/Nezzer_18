package km0;

import android.util.SparseIntArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseIntArray f57865a = new SparseIntArray(4);

    public static g d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1037948785") ? (g) iSurgeon.surgeon$dispatch("-1037948785", new Object[]{0, 0, 0, 0}) : new g().a(2).a(4).a(6).a(8);
    }

    public final g a(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1826424386")) {
            return (g) iSurgeon.surgeon$dispatch("1826424386", new Object[]{this, Integer.valueOf(i12), 0});
        }
        this.f57865a.append(i12, 0);
        return this;
    }

    public final int b(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1989366959") ? ((Integer) iSurgeon.surgeon$dispatch("-1989366959", new Object[]{this, Integer.valueOf(i12)})).intValue() : this.f57865a.get(i12, 0);
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "504596481")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("504596481", new Object[]{this})).booleanValue();
        }
        return this.f57865a.size() == 1;
    }
}
