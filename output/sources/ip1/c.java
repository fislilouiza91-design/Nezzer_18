package ip1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends a<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ip1.a
    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1875196172")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1875196172", new Object[]{this})).intValue();
        }
        return 3;
    }

    @Override // ip1.a
    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "369414426")) {
            return ((Integer) iSurgeon.surgeon$dispatch("369414426", new Object[]{this})).intValue();
        }
        return 3;
    }

    public final c f(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-733163015")) {
            return (c) iSurgeon.surgeon$dispatch("-733163015", new Object[]{this, Integer.valueOf(i12)});
        }
        this.f56522a.put("height", Integer.valueOf(i12));
        return this;
    }

    public final c g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1800255437")) {
            return (c) iSurgeon.surgeon$dispatch("1800255437", new Object[]{this, str});
        }
        this.f56524c.put("localUrl", str);
        return this;
    }

    public final c h(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1442546042")) {
            return (c) iSurgeon.surgeon$dispatch("-1442546042", new Object[]{this, Integer.valueOf(i12)});
        }
        this.f56522a.put("width", Integer.valueOf(i12));
        return this;
    }
}
