package d60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f50918a;

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1681107455") ? ((Boolean) iSurgeon.surgeon$dispatch("-1681107455", new Object[]{this})).booleanValue() : this.f50918a;
    }

    public final boolean b(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-362304886")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-362304886", new Object[]{this, Boolean.valueOf(z12)})).booleanValue();
        }
        if (!z12 || this.f50918a) {
            return false;
        }
        this.f50918a = true;
        return true;
    }
}
